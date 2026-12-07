# Guidance Counseling Appointment System (MSU-IIT)

Java backend (data structures + algorithms) + HTML/CSS/JS frontend. No external libraries. Needs **JDK 17+**.

## Run in VS Code
1. Open this project folder in VS Code.
2. In **Run and Debug**, select **Run Counseling System** and press **F5**.
3. Open http://localhost:8080 in a browser and select **Sign up** to create an account.

## Run from the terminal (from this folder)
    New-Item -ItemType Directory -Force out
    javac -d out src/*.java
    java -cp out Main
Then open http://localhost:8080.

## Where the DSA is
| File | What |
|---|---|
| `ScheduleCalendar.java` | **Array** (calendar[32]) + **Binary Search** on sorted slots |
| `AppointmentList.java` | **Linked List** (insert/delete/traverse) + **Linear Search** + **Insertion Sort** |
| `WaitQueue.java` | **Queue** (FIFO waitlist per slot) |
| `UndoStack.java` | **Stack** (LIFO undo) |
| `Main.java` | Routes: insert (book), retrieve (list/search), update (reschedule/received), delete (cancel/expire) |

## Edit
- Counselor schedule: `ScheduleCalendar.java` (minutes from midnight, 810 = 1:30 PM)
- Form deadline: `DEADLINE_MS` in `Main.java`
- Look and feel: `web/style.css`
Data is kept in memory (resets when the server restarts).
