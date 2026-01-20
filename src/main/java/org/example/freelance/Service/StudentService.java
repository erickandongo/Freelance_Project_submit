package org.example.freelance.Service;
import org.example.freelance.DAO.StudentDAO;

public class StudentService {
    public static boolean signup(String fullName, String email, String password) {

        if (StudentDAO.emailExists(email)) {
            return false; // email already exists
        }
        return StudentDAO.insertStudent(fullName, email, password);
    }
    public static int ActiveGigsService(){
        int activeGig = StudentDAO.getActiveGigStudent();

        return activeGig;
    }

    public static int WatchedGigsService(){
        int watchedGig = StudentDAO.getWatchedGigStudent();

        return watchedGig;
    }

    public static int CompletedGigsService(int studentId) {
        return StudentDAO.getCompletedGigStudent(studentId);
    }

}
