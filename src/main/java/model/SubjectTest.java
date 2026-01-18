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

        int subjectId = 1; // fetched manually for now

        Subtopic s1 = new Subtopic(subjectId, "Arrays", 3);
        Subtopic s2 = new Subtopic(subjectId, "Linked List", 3);

        subtopicDAO.addSubtopic(s1);
        subtopicDAO.addSubtopic(s2);

        System.out.println("Subtopics added");
    }
}

