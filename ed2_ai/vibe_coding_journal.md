# Vibe Coding Process Journal

## 1. Initial Goal Prompt

> Build a polished Java Swing desktop application for a course final project. It must have at least 5 distinct `JFrame` windows with clear navigation, local file persistence, strong UI/UX, organized code, and complete documentation of the AI-assisted development process.

## 2. Requirement Decomposition

The rubric was broken into five goals:

1. Build more than 5 windows and keep navigation seamless.
2. Save and load real user data from the local file system.
3. Create a polished, visually consistent interface.
4. Organize code into packages with reusable classes.
5. Document the prompting process, iteration, and reflection.

## 3. Main Prompt Iterations

### Iteration 1

> Create a Java Swing productivity application with multiple windows, navigation, and local file storage.

**AI output result:** Too generic.

**Human evaluation:** The first direction was functional but not strong enough for exemplary UI/UX or reflection requirements.

**Action taken:** Refined the prompt to explicitly target the highest rubric band.

### Iteration 2

> Upgrade the project to exemplary quality. Use 5+ windows, premium visual styling, validation, feedback dialogs, modular packages, and a submission-ready structure including README and AI reflection.

**AI output result:** Much closer to the rubric target.

**Human evaluation:** Better structure and clearer deliverables, but needed stronger emphasis on persistence details and documentation.

**Action taken:** Refined again to include save/load edge cases, screenshot guidance, and reflection content.

### Iteration 3

> Finalize the project as a polished Java Swing coursework submission with 5 windows, file persistence, clear feedback, analytics, and a documented vibe-coding process showing accepted, modified, and reviewed AI-generated output.

**AI output result:** Produced a coherent final project scope.

**Human evaluation:** Accepted as the implementation baseline, then reviewed manually for completeness.

### Iteration 4

> Upgrade the visual identity to a cyberpunk technology style with neon borders, cyan-magenta glow, highlighted typography, and a buffered page-switching effect.

**AI output result:** Added stronger art direction and a transition layer.

**Human evaluation:** Accepted because it aligned with the request for a more advanced interface while still staying within Swing.

### Iteration 5

> Strictly align the current codebase with the assignment images and rubric. Keep the existing multi-window Swing structure, but refine the borders into a stronger cyber-tech style, adjust font colors to match the provided reference, improve page-switch animation, and make sure the prompting process is explicitly recorded for submission.

**AI output result:** Proposed a final polish pass focused on theme rendering, transition animation, persistence robustness, and documentation updates.

**Human evaluation:** Accepted with review. The direction was useful, but the implementation still required checking that visuals stayed readable, navigation remained stable, and documentation honestly reflected what was actually changed.

### Iteration 6

> Upgrade the Focus Timer so the duration can be set precisely to the minute, add a visible countdown, and trigger a reminder when the session ends. After implementation, re-check the remaining submission items and required files.

**AI output result:** Reworked the focus screen into a real countdown flow with minute-accurate input, pause/reset controls, and a completion reminder.

**Human evaluation:** Accepted because it adds a clearly demonstrable functional feature for the assignment while remaining stable and easy to explain during submission.

### Iteration 7

> I am about to finish this assignment. What exactly do I need to submit? Please help me prepare the submission materials.

**AI output result:** Shifted the work from implementation into delivery preparation. This round produced a submission checklist, screenshot plan, and clearer separation between required files and supporting evidence files.

**Human evaluation:** Accepted with review. The structure was useful, but the final submission list still had to be checked against the actual rubric and the files that really existed in the project directory.

### Iteration 8

> 1. What is the Analytics page, and how does its scoring work?  
> 2. Some text sits on backgrounds that are too bright, so the text is hard to read. Adjust the colors.  
> 3. The text in the Journal section is truncated and not fully visible. The teacher suggested opening the window in fullscreen by default.  
> 4. What are the functions of Focus Sessions and Journal Entries?  
> 5. The AI prompt journal markdown file should only contain prompts given to AI and reflection. It should not include grading-style or self-scoring content.

**AI output result:** Triggered a second-stage refinement based on real use feedback rather than planned feature work. The response clarified Analytics semantics, improved UI readability, improved Journal display, and tightened the documentation boundary for the AI prompt log.

**Human evaluation:** This round was especially important because it came from real use of the program. It exposed practical problems that were not obvious from static code review alone.

**Action taken:** Treated these as evidence of genuine human-AI collaboration. The changes were not invented in advance; they came from actually opening the program, noticing confusion, and asking for targeted fixes.

### Iteration 9

> 1. On the right side of Task Board, the selected items under Priority and Status still appear inside pale boxes, and the text is still hard to read.  
> 2. The background of Astra Planner message boxes is too gray or too dark, so the text is hard to read.  
**AI output result:** Forced another pass on contrast and visible behavior. This round focused on combo-box rendering and dialog readability.

**Human evaluation:** Accepted with caution. This round proved that a styling fix is not always complete after the first attempt. Real UI issues often need another pass after visual re-checking.

**Action taken:** Continued refining `Theme.java` and `Dialogs.java` so the fixes were easier to notice in actual use.

### Iteration 10

> Review my assignment submission requirements again and record the prompts from the recent revision rounds plus the actual code issues into the related documentation files.

**AI output result:** Updated the supporting documents so the later real prompts and the real issues discovered during review were reflected in the documentation rather than only in code changes.

**Human evaluation:** Accepted because the rubric asks for the AI-prompting journey, not just the finished software. Recording later corrections was necessary for honesty and completeness.

### Iteration 11

> The teacher requires the AI prompt journal markdown file to follow a specific layout and style, with all reflection placed together at the end as one major section.

**AI output result:** Reorganized the prompt log into the exact structure requested by the teacher: Initial Goal Prompt, Main Prompt Iterations, and Reflection.

**Human evaluation:** Accepted. This was not a code feature request, but it was important for submission quality because formatting and evidence presentation are part of the deliverable.

### Iteration 12

> Unify both files, make them more detailed, and make sure the content stays truthful. You can review the earlier prompts I actually sent and the real modification process.

**AI output result:** Triggered a final documentation pass that aligned both journal files and grounded them in the actual prompt trail plus the real implementation changes.

**Human evaluation:** Accepted. This round improved authenticity by requiring the documentation to match what was actually asked and what was actually changed.

### Iteration 13

> 1. Delete the Settings page, and remove every related reference in the whole project, including documentation and interface text.  
> 2. When switching pages, the window first expands from a smaller size to fullscreen. The app already starts in fullscreen, but every page switch repeats that small-window-to-fullscreen animation. This bug needs to be fixed.

**AI output result:** Reduced the project from 6 windows to 5 by removing the Settings screen and related references, then adjusted the transition logic so a new frame inherits the current full-screen bounds instead of appearing as a smaller window first.

**Human evaluation:** Accepted. This round corrected both project scope and actual runtime behavior. The removal request had to be reflected not only in Java code, but also in README, screenshot guidance, and both reflection documents.

**Action taken:** Deleted `SettingsFrame.java`, removed the Settings navigation/control flow, cleaned all related documentation, and revised the transition code in `AppFrame.java`.

### Iteration 14

> For tasks that are already finished, what should I do and how can I update their status?

**AI output result:** Revealed a real product gap rather than a styling issue: existing tasks could not be updated after creation because the table was read-only and there was no action to change state.

**Human evaluation:** Important finding. This was a usability problem discovered in realistic use, and it showed that the task workflow was incomplete even though the page looked polished.

### Iteration 15

> Add that feature.

**AI output result:** Added a direct `Mark Completed` action to the task board so the selected task can be updated to `COMPLETED` without recreating it.

**Human evaluation:** Accepted. This was a high-value fix because it addressed a real missing interaction with a small and understandable code change.

**Action taken:** Updated `TaskBoardFrame.java` to add a new button, validate row selection, update the selected `TaskItem`, refresh the table, and keep the result visible.

### Iteration 16

> Update the markdown files again to include the latest prompts, iteration results, and reflections.

**AI output result:** Triggered another documentation sync so the latest removal, bug fix, and task-completion feature were recorded consistently across the prompt journal and the formal reflection journal.

**Human evaluation:** Accepted. This round matters because the rubric asks for process evidence, and late-stage corrections should also appear in the written record rather than being hidden in the code only.

### Iteration 17

> Add one more change: earlier you added a complete-task button, but on the Dashboard page the right-side Upcoming Priorities list still shows completed tasks. That causes clutter when there are many finished items. Please make completed tasks disappear from that panel, either by removing them from the list or by handling them as history. After finishing the feature, update the markdown files again.

**AI output result:** Refined the dashboard logic so `Upcoming Priorities` only shows active tasks. Completed tasks remain in the saved data for metrics and history, but they no longer stay in the dashboard's active-priority panel.

**Human evaluation:** Accepted. This was a sensible refinement because the earlier completion feature exposed a second-order UX issue: once task status could be changed, the dashboard also had to respect that status and avoid mixing completed work into the list of current priorities.

**Action taken:** Updated `DashboardFrame.java` to filter out tasks with `COMPLETED` status from the right-side summary panel and show a clean empty-state message when no active priorities remain.

### Iteration 18

> Delete `Save To File` and `Reload From File` from the Task Board page. Then launch the interface again, confirm there is no issue, and update the markdown files once more.

**AI output result:** Simplified the Task Board controls so the page now focuses on task creation and task completion rather than repeating file operations that already exist elsewhere in the application.

**Human evaluation:** Accepted. This was a reasonable cleanup because the file buttons made the task form feel busier than necessary. Removing them reduced visual clutter without affecting the underlying persistence system.

**Action taken:** Removed the two file-operation buttons and their listeners from `TaskBoardFrame.java`, recompiled the project, and relaunched the application to confirm the screen still opens correctly.

### Iteration 19

> There is another small issue: some tasks were already marked as completed in this run, but after restarting the app they become unfinished again.

**AI output result:** Exposed a persistence gap rather than a rendering issue. The task status changed correctly in memory, but the updated state was not being written back to `planner-data.txt` immediately after the completion action.

**Human evaluation:** Important bug. This affected trust in the workflow because a completed task looked correct during the session but silently reverted after restart. That kind of problem matters more than cosmetic issues because it makes the task board unreliable.

**Action taken:** Added `saveDataSilently(...)` in `ApplicationController.java` and called it after task creation and task completion inside `TaskBoardFrame.java` so status changes persist across restarts without requiring the user to press a separate save button.

### Iteration 20

> There is another small issue: in the Task Board page, when I select a task, the information on the right such as title and category should automatically fill in and display the details of the selected task.

**AI output result:** Improved the Task Board interaction by linking table selection to the detail form. The right-side inputs now display the selected task's title, category, priority, status, due date, effort hours, and notes.

**Human evaluation:** Accepted. This was a practical usability refinement because the existing layout visually suggested that the form and table were connected, but the screen did not actually mirror the selected record. The new behavior makes the page feel coherent and reduces confusion.

**Action taken:** Added a `ListSelectionListener`, created a `populateFormFromSelection(...)` helper, and refreshed the table in a way that preserves selection so the form continues to reflect the current task after add and complete actions.

## 4. Accepted AI Contributions

The following ideas were accepted with little change:

- Using a dashboard plus specialty windows instead of unrelated screens
- Building a shared navigation panel for consistency
- Using a reusable theme system for premium styling
- Using a single controller to manage navigation and persistence
- Storing data in a local text file for straightforward save/load behavior
- Adding a cyberpunk neon visual system to improve presentation quality
- Using a single prompt-driven workflow to expand from features into submission preparation

## 5. Modified AI Contributions

The following AI suggestions were adjusted rather than accepted blindly:

- The project theme was changed to a more polished "Astra Planner" identity
- The UI language was tuned to feel more premium and submission-ready
- Persistence was simplified into a clear custom text format for easier explanation and grading
- Validation and feedback were strengthened to match rubric wording
- Documentation was expanded to explicitly mention prompts, iterations, and reflection
- The page transition effect was kept short and buffered to avoid hurting usability
- The final visual pass was tuned against reference images instead of relying on generic "cyberpunk" styling
- The focus timer was upgraded from simple logging to a minute-accurate countdown with reminder behavior
- Analytics wording was rewritten so the page reads as usage statistics rather than assignment grading
- Journal display was revised so long reflection text is easier to read
- The AI prompt journal was reformatted to follow the teacher's requested layout instead of the earlier internal layout
- The project scope was revised from 6 windows to 5 after the Settings page was intentionally removed
- The task workflow was improved by adding a direct "Mark Completed" action for existing tasks
- The transition logic was revised so full-screen page switching no longer replays a small-window-to-fullscreen expansion effect
- The dashboard was refined so completed tasks no longer clutter the "Upcoming Priorities" panel
- The Task Board controls were simplified by removing redundant file-operation buttons from that page
- The task workflow was made more reliable by auto-saving task changes immediately after add and complete actions
- The Task Board form was connected to table selection so the selected task details automatically appear on the right side

## 6. Rejected AI Ideas

Several possible additions were intentionally not included:

- Database integration: unnecessary for the rubric and over-engineered
- Networking or cloud sync: unrelated to the assignment goals
- Excessively complex custom rendering: risky for stability and not required
- Extra windows with weak educational value: avoided in favor of focused, meaningful screens
- Grading-style content inside the AI prompt log: rejected because the teacher wanted prompts plus reflection, not self-scoring
- Keeping the Settings page after it was explicitly removed by the user: rejected in favor of a leaner 5-window structure

## 7. Reflection on Human-AI Collaboration

AI support was useful for accelerating structure, naming, and UI planning, but the project still required human judgment. The main human responsibility was interpreting the rubric precisely and deciding what counted as exemplary rather than merely functional.

A key lesson from this process is that AI output should be reviewed critically. Good results came from refining prompts, rejecting unnecessary complexity, and adjusting generated structure to fit the assignment exactly. The strongest value of vibe coding was rapid iteration, not blind automation.

The workflow also showed that "working code" and "submission-ready code" are not the same thing. After the core application existed, later prompts had to deal with explanation, clarity, contrast, documentation boundaries, and packaging. Those later revisions are an important part of the real collaboration story because they show the student did not stop at the first acceptable-looking output.

Another lesson is that authentic review often happens after interaction, not only during planning. Several issues were only discovered once the interface was actually opened and checked visually, such as unreadable combo-box states, dark dialog backgrounds, truncated Journal content, the fullscreen transition bug, and the lack of a direct completion action for existing tasks. AI helped implement revisions quickly, but the decision to revise came from human observation.

This also showed that one fix can reveal a second issue. After the direct completion action was added, the dashboard still presented completed tasks as if they were upcoming priorities. That created noise rather than useful guidance. The better design decision was to preserve completed tasks in the data model for analytics and save/load history, while hiding them from the panel that is supposed to show only active work.

It also became clear that feature completeness does not always mean every page should expose every action. Even though file persistence is an important requirement, repeating `Save To File` and `Reload From File` inside Task Board made the layout heavier than necessary. A cleaner interface came from keeping task-specific actions on the task page and leaving broader file operations to other parts of the app.

The final review rounds also reinforced that interaction details matter as much as major features. A completion button is not enough if the updated state is lost after restart, and a two-panel task screen is not fully convincing if selecting a row does not populate the related fields. These were small requests in wording, but they corrected important gaps in persistence and interface feedback.

## 8. Strengths of the Final Workflow

- Fast conversion of rubric requirements into implementation tasks
- Strong consistency across packages and windows
- Easier generation of polished UI patterns and repeated components
- Faster production of supporting documentation
- Better presentation quality through directed visual iteration
- Easier late-stage refinement because shared theme code could update all windows together

## 9. Limitations and Risks

- AI can under-specify edge cases unless prompted carefully
- Generated code may appear complete before it is fully verified
- Styling ideas can become overcomplicated without human restraint
- Documentation quality depends on honest reflection rather than auto-generated filler

## 10. Real Issues Found During Review And How They Were Handled

The later review rounds found several concrete issues that had to be corrected after the main implementation looked "done":

- **Analytics clarity issue:** the page could be mistaken for an assignment grade. The wording was revised so it now explains that the page only shows application statistics, such as task completion rate, average focus minutes, average energy score, and recorded session count.
- **Readability issue:** some backgrounds and highlight layers were too dark or too bright for reliable reading. Theme colors and component rendering were adjusted to improve contrast in the shared styling system.
- **Task Board combo-box issue:** the `Priority` and `Status` drop-down controls had poor readability because the selected area and popup list were not styled strongly enough. This led to custom combo-box styling in the shared theme code.
- **Journal issue:** longer reflection text was visually truncated. The base frame now opens maximized, and the journal table uses multi-line rendering to display longer content more clearly.
- **Dialog visibility issue:** some prompt dialogs felt too dark, so dialog styling was connected to the theme system as well.
- **Transition bug:** page switching could visually replay a smaller window expanding to fullscreen. The transition code was revised so the new frame inherits the current full-screen bounds before being shown.
- **Task status workflow gap:** existing tasks could be created with a status, but they could not be updated afterward. A direct completion action was added to the task board.
- **Dashboard clutter issue:** once task completion became editable, completed tasks still remained visible inside `Upcoming Priorities`. The dashboard was corrected so only unfinished tasks appear there, while completed tasks remain available for metrics and saved history.
- **Task Board clutter issue:** after more features were added, the page accumulated too many controls. The file-operation buttons were removed from this screen so the layout stays focused on task-related actions.
- **Task persistence issue:** marking a task as completed changed the visible state during the current run, but the status was not saved automatically. Silent persistence was added after task creation and task completion so restart behavior now matches what the user last saw.
- **Task-detail sync issue:** selecting a task row did not populate the right-side form, even though the interface implied a master-detail layout. A selection listener was added so the form now mirrors the chosen task immediately.
- **Documentation boundary issue:** the AI prompt journal markdown file originally risked being interpreted as a rubric self-assessment. It was rewritten so it now contains only prompts and reflection, while formal structured evaluation stays in `vibe_coding_journal.md`.

These issues are important evidence of meaningful human-AI collaboration because they show that generated work was reviewed in actual use, not accepted blindly after the first implementation pass.

## 11. Real Implementation Evidence

The final project history can be connected to concrete implementation changes in the codebase:

- `FocusTimerFrame.java` was expanded from a simple logging screen into a minute-accurate countdown with pause/reset behavior, progress feedback, and an end-of-session reminder.
- `Theme.java` became the main center for visual iteration, including cyberpunk framing, typography colors, contrast tuning, combo-box rendering, and multiple theme moods.
- `AppFrame.java` was updated so windows open maximized and page switching uses a buffered animated transition.
- `ApplicationController.java`, `NavigationPanel.java`, and the project documentation were revised together when the Settings page was removed from the final structure.
- `TaskBoardFrame.java` was updated so a selected task can be marked as completed directly from the interface.
- `TaskBoardFrame.java` was later simplified again by removing the local file-operation buttons from that page while keeping task creation and completion actions.
- `ApplicationController.java` was expanded with a silent-save helper so UI actions can persist data immediately without always showing an extra manual save workflow.
- `TaskBoardFrame.java` was updated again so task add and complete actions trigger automatic persistence, preventing completed items from reverting after restart.
- `TaskBoardFrame.java` was also connected to table-selection events so the right-side form auto-fills with the selected task details.
- `DashboardFrame.java` was updated so the right-side priority panel filters out completed tasks and shows an empty-state hint when everything is done.
- `JournalFrame.java` was revised with a multi-line table renderer so longer reflective text can be read instead of appearing cut off.
- `AnalyticsFrame.java` was updated so the screen explains how its numbers work and clarifies that the page is not assignment grading.
- `DashboardFrame.java` wording was refined so summary labels are easier to interpret.
- `Dialogs.java` was updated so prompt dialogs better match the chosen theme and remain readable.

This evidence matters because it connects prompt evolution to actual code changes rather than leaving the documentation at an abstract level.

## 12. Ethical and Academic Reflection

AI assistance should support learning, not replace it. In this project, the tool was used to accelerate drafting, structure, and iteration, while the human role remained responsible for quality control, rubric alignment, and final review. That keeps the work transparent and academically defensible.

The project also shows an academically defensible use of AI because the final result was shaped by repeated critique. The student did not simply accept the first generated version. Instead, later prompts corrected unclear wording, poor readability, insufficient visual feedback, documentation mismatch, and submission formatting. That pattern demonstrates supervision and judgment rather than passive copying.

## 13. Final Self-Assessment Against the Rubric

- **Core Functionality & Navigation:** 5 windows with shared navigation and buffered switching
- **File I/O:** Local save/load implemented through `data/planner-data.txt`
- **UI/UX:** Consistent cyberpunk theme, glow borders, neon typography colors, spacing, validation, and feedback dialogs
- **Latest Polish Pass:** Reference-based border styling, amber highlight typography, and stronger transition animation documented and applied
- **Focus Timer Upgrade:** Minute-accurate countdown, live remaining time display, and end-of-session reminder added
- **Code Quality:** Organized packages for controller, model, persistence, UI, and utilities
- **Vibe Coding Reflection:** Prompt evolution, acceptance/rejection decisions, and reflective evaluation included

## 14. Prompt Evidence Appendix

To make the prompting process transparent, this submission keeps two layers of evidence:

- `vibe_coding_journal.md`: cleaned and structured reflection document for grading
- the AI prompt journal markdown file: prompt-only plus reflection log, without rubric self-scoring content
- the raw prompt notes text file: short raw prompt notes captured during the actual implementation process

Examples of meaningful human review decisions:

- **Accepted:** the idea of using 5 specialized windows with shared navigation
- **Modified:** the visual direction was adjusted to better match the provided reference images rather than staying generic
- **Modified:** the focus screen was upgraded from simple logging to a real minute-accurate countdown with reminder behavior
- **Rejected:** database and cloud features were intentionally left out because they did not help the rubric

This appendix is included so the submission shows not only polished reflection, but also concrete evidence that the AI prompting process was iterative, reviewed, and selective rather than copied blindly.
