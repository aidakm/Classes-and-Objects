import java.util.ArrayList;

class Course {
    private String name;
    private String instructor;
    private int credits;

    public Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    public String getName() {
        return name;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getCredits() {
        return credits;
    }

    @Override
    public String toString() {
        return "Course{name='" + name + "', instructor='" + instructor + "', credits=" + credits + "}";
    }
}

class AssignmentTask {
    private String title;
    private Course course;
    private int estimatedHours;
    private int daysUntilDue;
    private boolean completed;

    public AssignmentTask(String title, Course course, int estimatedHours, int daysUntilDue) {
        this.title = title;
        this.course = course;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public Course getCourse() {
        return course;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public int getDaysUntilDue() {
        return daysUntilDue;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public boolean isUrgent() {
        return daysUntilDue <= 2 && !completed;
    }

    @Override
    public String toString() {
        return "AssignmentTask{title='" + title +
                "', course='" + course.getName() +
                "', estHours=" + estimatedHours +
                ", dueIn=" + daysUntilDue +
                ", completed=" + completed + "}";
    }
}

class StudySession {
    private Course course;
    private int minutes;

    public StudySession(Course course, int minutes) {
        this.course = course;
        this.minutes = minutes;
    }

    public Course getCourse() {
        return course;
    }

    public int getMinutes() {
        return minutes;
    }

    public double hours() {
        return minutes / 60.0;
    }

    @Override
    public String toString() {
        return "StudySession{course='" + course.getName() +
                "', minutes=" + minutes + "}";
    }
}

public class CampusLifeApp {
    public static void main(String[] args) {

        // Create courses
        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course discrete = new Course("Discrete Math", "Dr. Smith", 5);
        Course english = new Course("English", "Ms. Brown", 3);

        ArrayList<Course> courses = new ArrayList<>();
        courses.add(oop);
        courses.add(discrete);
        courses.add(english);

        // Create assignments
        ArrayList<AssignmentTask> tasks = new ArrayList<>();
        tasks.add(new AssignmentTask("Lab 1", oop, 3, 1));
        tasks.add(new AssignmentTask("Project", oop, 10, 5));
        tasks.add(new AssignmentTask("Homework 2", discrete, 4, 2));
        tasks.add(new AssignmentTask("Essay", english, 2, 0));
        tasks.add(new AssignmentTask("Quiz Prep", discrete, 3, 4));

        // Create study sessions
        ArrayList<StudySession> sessions = new ArrayList<>();
        sessions.add(new StudySession(oop, 90));
        sessions.add(new StudySession(discrete, 120));
        sessions.add(new StudySession(english, 60));
        sessions.add(new StudySession(oop, 60));

        // 1️⃣ Print all courses
        System.out.println("=== Courses ===");
        for (Course c : courses) {
            System.out.println(c);
        }

        // 2️⃣ Print all assignments and highlight urgent ones
        System.out.println("\n=== Assignments ===");
        for (AssignmentTask t : tasks) {
            if (t.isUrgent()) {
                System.out.println(t + "  ***URGENT***");
            } else {
                System.out.println(t);
            }
        }
        // 3️⃣ Total estimated hours remaining
        int totalRemainingHours = 0;
        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) {
                totalRemainingHours += t.getEstimatedHours();
            }
        }

        System.out.println("\nTotal remaining estimated hours: " + totalRemainingHours);

        // 4️⃣ Total study time per course
        System.out.println("\n=== Study Time Per Course ===");
        for (Course c : courses) {
            double totalHours = 0;
            for (StudySession s : sessions) {
                if (s.getCourse().equals(c)) {
                    totalHours += s.hours();
                }
            }
            System.out.println(c.getName() + ": " + totalHours + " hours");
        }

        // 5️⃣ Mark one assignment as completed
        System.out.println("\nMarking 'Lab 1' as completed...\n");
        tasks.get(0).markCompleted();

        // Recalculate remaining hours
        totalRemainingHours = 0;
        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) {
                totalRemainingHours += t.getEstimatedHours();
            }
        }

        System.out.println("Updated assignment:");
        System.out.println(tasks.get(0));
        System.out.println("\nNew total remaining estimated hours: " + totalRemainingHours);
    }
}