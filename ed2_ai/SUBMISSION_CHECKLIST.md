# Submission Checklist

## 1. Required Files

According to the current rubric, the submission should include at least the following:

1. All `.java` source files under `src`
2. `README.md`
3. `vibe_coding_journal.md`

Recommended supporting materials:

- `data/planner-data.txt` to demonstrate local save/load behavior
- Screenshots inside `docs/screenshots` to strengthen the UI/UX presentation
- The raw prompt notes text file in the project root as prompt evidence
- The AI prompt journal markdown file in the project root as process evidence

## 2. Suggested Submission Package

Recommended zip structure:

```text
ed2_ai/
├─ src/
├─ data/
│  └─ planner-data.txt
├─ docs/
│  └─ screenshots/
├─ README.md
├─ vibe_coding_journal.md
└─ SUBMISSION_CHECKLIST.md
```

If the instructor explicitly does not want compiled output, you can exclude:

- `out/`

## 2.5. How To Submit The Vibe Coding Reflection

This part of the rubric is best supported by two layers of material:

1. `vibe_coding_journal.md`
   - This is the formal, structured reflection document
   - It is the main document for direct instructor review
2. Supporting evidence files
   - The raw prompt notes text file in the project root
   - The AI prompt journal markdown file in the project root

This structure helps cover the rubric expectations more clearly:

- The initial goal prompt
- How prompts evolved through iteration
- Which AI outputs were accepted, modified, or rejected
- How human judgment was applied instead of blind copying
- Reflection on strengths, limitations, and ethical issues

Additional notes:

- The AI prompt journal markdown file should contain only AI prompts plus human reflection
- Do not include rubric self-scoring, predicted marks, or grading-style content in that file
- Keep the more formal and more complete structured evaluation inside `vibe_coding_journal.md`

## 3. Screenshot Preparation

Capture at least these 5 screenshots:

1. `01-dashboard.png`
2. `02-task-board.png`
3. `03-focus-timer.png`
4. `04-journal.png`
5. `05-analytics.png`

Screenshot recommendations:

- Capture the full window rather than only small sections
- Keep the cyber-tech borders and navigation rail visible
- Show some real sample data instead of leaving every page empty
- Include at least one screenshot that reflects the UI after a page switch
- `03-focus-timer.png` is strongest when it shows the countdown running or the reminder just after it triggers

## 4. Steps Before Submission

1. Run the project again and confirm that all 5 windows open correctly
2. Enter at least one record in Task Board, Focus Timer, and Journal
3. Click save and confirm that `data/planner-data.txt` has been updated
4. Close and reopen the program to confirm the data reloads correctly
5. Save the screenshots into `docs/screenshots`
6. Make sure `README.md` and `vibe_coding_journal.md` are included in the final package

## 5. What README Should Clearly Show

`README.md` already covers most requirements, but it is still worth checking that the instructor can immediately see:

- What the project is
- Which windows are included
- How to build and run it
- Where local data is stored
- Where screenshots are stored
- Which files contain the AI prompting and reflection record

## 6. Current Completion Review

The project already includes:

- 5 windows
- Page navigation
- Local file save/load
- Cyber-tech UI styling
- Page-switching animation
- README
- Prompt logs and reflection documents

The main manual items still left are:

- Finalize the screenshots
- Run the program and save once so `data/planner-data.txt` is generated or updated
- Package the submission according to the instructor's requirements

Real issues that were already handled during the latest review rounds:

- Analytics wording was clarified so it reads as statistics rather than grading
- Task Board drop-down readability was improved further
- Journal long-text display was fixed through default maximized opening plus multi-line rendering
- The AI prompt journal file was cleaned so it only keeps prompts plus reflection

## 6.5. These Steps Must Be Done Manually

These are the parts you still need to complete manually:

### 1. Generate The Saved Data File

You need to:

1. Run the program
2. Enter at least one item in `Task Board`, `Focus Timer`, and `Journal`
3. Click `Save To File` on one of the pages

After that, you should see:

- `data/planner-data.txt`

### 2. Capture Screenshots

Capture the full windows manually and save them to:

- `docs/screenshots`

Recommended filenames:

- `01-dashboard.png`
- `02-task-board.png`
- `03-focus-timer.png`
- `04-journal.png`
- `05-analytics.png`

### 3. Verify The New Focus Timer Feature

To demonstrate that the minute-accurate timer and reminder feature is complete, use this flow:

1. Open `Focus Timer`
2. Set the minutes to `1`
3. Enter a task title
4. Click `Start Timer`
5. Wait for the countdown to finish and the reminder dialog to appear
6. Save the screenshot as `03-focus-timer.png`

## 7. Final Submission Recommendation

Unless the instructor says otherwise, the recommended submission package is:

- `src`
- `data`
- `docs/screenshots`
- `README.md`
- `vibe_coding_journal.md`
- `SUBMISSION_CHECKLIST.md`
- the raw prompt notes text file in the project root
- the AI prompt journal markdown file in the project root

This gives the instructor the fullest submission package and makes it easier to verify that the rubric requirements are met.
