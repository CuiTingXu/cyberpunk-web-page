package com.vibecoding.astraplanner.persistence;

import com.vibecoding.astraplanner.model.FocusSession;
import com.vibecoding.astraplanner.model.JournalEntry;
import com.vibecoding.astraplanner.model.PlannerData;
import com.vibecoding.astraplanner.model.PriorityLevel;
import com.vibecoding.astraplanner.model.TaskItem;
import com.vibecoding.astraplanner.model.TaskStatus;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles local file persistence using a simple text format.
 */
public class DataStore {
    private static final String FILE_NAME = "data/planner-data.txt";
    private static final String SECTION_META = "[META]";
    private static final String SECTION_TASK = "[TASK]";
    private static final String SECTION_SESSION = "[SESSION]";
    private static final String SECTION_JOURNAL = "[JOURNAL]";

    private final Path filePath;

    public DataStore() {
        this.filePath = Paths.get(FILE_NAME);
    }

    public PlannerData load() throws IOException {
        ensureParentDirectory();
        if (!Files.exists(filePath) || Files.size(filePath) == 0) {
            return seedData();
        }

        PlannerData data = new PlannerData();
        List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);
        for (int index = 0; index < lines.size(); index++) {
            String rawLine = lines.get(index);
            String line = rawLine.trim();
            if (line.isEmpty()) {
                continue;
            }
            try {
                if (line.startsWith(SECTION_META)) {
                    applyMeta(data, splitPayload(line));
                } else if (line.startsWith(SECTION_TASK)) {
                    data.getTasks().add(parseTask(splitPayload(line)));
                } else if (line.startsWith(SECTION_SESSION)) {
                    data.getSessions().add(parseSession(splitPayload(line)));
                } else if (line.startsWith(SECTION_JOURNAL)) {
                    data.getJournalEntries().add(parseJournal(splitPayload(line)));
                } else {
                    throw new IOException("Unknown section tag: " + line);
                }
            } catch (RuntimeException exception) {
                throw new IOException("Malformed planner data at line " + (index + 1) + ": " + rawLine, exception);
            }
        }
        return data;
    }

    public void save(PlannerData data) throws IOException {
        ensureParentDirectory();
        List<String> lines = new ArrayList<>();
        lines.add(SECTION_META + join(data.getProfileName(), data.getThemeMood(), data.getCurrentWeek().toString()));
        for (TaskItem task : data.getTasks()) {
            lines.add(SECTION_TASK + join(task.getTitle(), task.getCategory(), task.getPriority().name(),
                    task.getStatus().name(), task.getDueDate().toString(), String.valueOf(task.getEffortHours()), task.getNotes()));
        }
        for (FocusSession session : data.getSessions()) {
            lines.add(SECTION_SESSION + join(session.getTaskTitle(), String.valueOf(session.getDurationMinutes()),
                    String.valueOf(session.getEnergyScore()), session.getFinishedAt().toString()));
        }
        for (JournalEntry entry : data.getJournalEntries()) {
            lines.add(SECTION_JOURNAL + join(entry.getDate().toString(), entry.getHighlight(),
                    entry.getChallenge(), entry.getNextAction()));
        }
        Files.write(filePath, lines, StandardCharsets.UTF_8);
    }

    private void ensureParentDirectory() throws IOException {
        Path parent = filePath.getParent();
        if (parent != null && !Files.exists(parent)) {
            Files.createDirectories(parent);
        }
    }

    private PlannerData seedData() {
        PlannerData data = new PlannerData();
        data.getTasks().add(new TaskItem("Finalize Swing project", "Coursework", PriorityLevel.HIGH,
                TaskStatus.IN_PROGRESS, LocalDate.now().plusDays(2), 6, "Complete all windows and documentation."));
        data.getTasks().add(new TaskItem("Prepare screenshots", "Submission", PriorityLevel.MEDIUM,
                TaskStatus.PLANNED, LocalDate.now().plusDays(3), 2, "Capture each window for README."));
        data.getSessions().add(new FocusSession("Finalize Swing project", 50, 9, LocalDateTime.now().minusHours(2)));
        data.getJournalEntries().add(new JournalEntry(LocalDate.now(), "Designed a polished UI system.",
                "Balancing feature depth and simplicity.", "Review file persistence edge cases."));
        return data;
    }

    private void applyMeta(PlannerData data, String[] payload) {
        requireLength(payload, 3, SECTION_META);
        data.setProfileName(unescape(payload[0]));
        data.setThemeMood(unescape(payload[1]));
        data.setCurrentWeek(LocalDate.parse(payload[2]));
    }

    private TaskItem parseTask(String[] payload) {
        requireLength(payload, 7, SECTION_TASK);
        return new TaskItem(
                unescape(payload[0]),
                unescape(payload[1]),
                PriorityLevel.valueOf(payload[2]),
                TaskStatus.valueOf(payload[3]),
                LocalDate.parse(payload[4]),
                Integer.parseInt(payload[5]),
                unescape(payload[6])
        );
    }

    private FocusSession parseSession(String[] payload) {
        requireLength(payload, 4, SECTION_SESSION);
        return new FocusSession(
                unescape(payload[0]),
                Integer.parseInt(payload[1]),
                Integer.parseInt(payload[2]),
                LocalDateTime.parse(payload[3])
        );
    }

    private JournalEntry parseJournal(String[] payload) {
        requireLength(payload, 4, SECTION_JOURNAL);
        return new JournalEntry(
                LocalDate.parse(payload[0]),
                unescape(payload[1]),
                unescape(payload[2]),
                unescape(payload[3])
        );
    }

    private void requireLength(String[] payload, int expected, String section) {
        if (payload.length < expected) {
            throw new IllegalArgumentException(section + " expected at least " + expected + " fields but found " + payload.length);
        }
    }

    private String[] splitPayload(String line) {
        return line.substring(line.indexOf(']') + 1).split("\\|", -1);
    }

    private String join(String... values) {
        StringBuilder builder = new StringBuilder();
        for (int index = 0; index < values.length; index++) {
            if (index > 0) {
                builder.append('|');
            }
            builder.append(escape(values[index] == null ? "" : values[index]));
        }
        return builder.toString();
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\")
                .replace("|", "\\p")
                .replace("\n", "\\n")
                .replace("\r", "");
    }

    private String unescape(String value) {
        StringBuilder builder = new StringBuilder();
        boolean escaped = false;
        for (int index = 0; index < value.length(); index++) {
            char current = value.charAt(index);
            if (escaped) {
                if (current == 'p') {
                    builder.append('|');
                } else if (current == 'n') {
                    builder.append('\n');
                } else {
                    builder.append(current);
                }
                escaped = false;
            } else if (current == '\\') {
                escaped = true;
            } else {
                builder.append(current);
            }
        }
        return builder.toString();
    }
}
