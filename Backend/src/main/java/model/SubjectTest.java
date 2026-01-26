package model;
import dao.SubjectDAO;
import dao.SubtopicDAO;

public class SubjectTest {

    public static void main(String[] args) {

        SubjectDAO subjectDAO = new SubjectDAO();
        SubtopicDAO subtopicDAO = new SubtopicDAO();

        int planId = 1; // existing weekly plan

        Subject subject = new Subject(planId, "Data Structures", 12);
        boolean subjectAdded = subjectDAO.addSubject(subject);
        System.out.println("Subject added: " + subjectAdded);

        int subjectId = 1; // temporary (later fetch from DB)

        Subtopic s1 = new Subtopic(subjectId, "Arrays", 3, false);
        Subtopic s2 = new Subtopic(subjectId, "Linked List", 3, false);

        subtopicDAO.addSubtopic(subjectId, s1);
        subtopicDAO.addSubtopic(subjectId, s2);

        System.out.println("Subtopics added");
    }
}
