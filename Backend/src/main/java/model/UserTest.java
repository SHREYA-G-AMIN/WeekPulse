package model;
import dao.UserDAO;
public class UserTest {
    public static void main(String[] args){
        UserDAO userDAO=new UserDAO();
        //Create user
        User user=new User(0,"Alice","alice@example.com","password123");
        boolean created=userDAO.createUser(user);
        System.out.println("User created: "+created);

        // Fetch user
        User fetchedUser=userDAO.getUserByEmail("alice@example.com");
        if(fetchedUser!=null){
            System.out.println("User fetched: "+fetchedUser.getName()+", "+fetchedUser.getEmail());
        }else{
            System.out.println("user not found");
        }
    }
}

