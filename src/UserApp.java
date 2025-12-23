
import java.util.*;
import java.util.stream.Collectors;

public class UserApp {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<User> users = new ArrayList<>();

        do {
            try {
                System.out.print("Enter ID: ");
                String id = scanner.nextLine();



                System.out.print("Enter username: ");
                String username = scanner.nextLine();

                System.out.print("Enter email: ");
                String email = scanner.nextLine();

                System.out.print("Enter password: ");
                String password = scanner.nextLine();

                System.out.print("Enter role [ADMIN, USER, SUBSCRIBER]: ");
                String role = scanner.nextLine(); // ADMIN,USER

                Set<String> roles = Arrays.stream(role.split(","))
                        .collect(Collectors.toSet());

                User user = new User(id, username, email, password, roles);



                validUser(user);
                users.add(user);
                users.forEach(data -> System.out.println("User: " + data));

            }catch (InvalidIdException | InvalidUsernameException | InvalidEmailException | InvalidPasswordException | InvalidRolesException e)
            {
                System.out.println(e.getMessage());
            }
        } while(true);
    }




    public static void validUser(User user)throws InvalidIdException,InvalidUsernameException,InvalidEmailException,InvalidPasswordException,InvalidRolesException{

        if(!user.getId().startsWith("ISTAD-"))
            throw new InvalidIdException("Id must be start with ISTAD-");

        String username = user.getUserName();
        if(username.length()<5)
            throw new InvalidUsernameException("Username at leas 5 characters");

        String regex = "^[A-Za-z_]+$";
        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+.[A-Za-z]{2,}$";
        String passwordRegex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$";

        if(!username.matches(regex))
            throw new InvalidUsernameException("Username accept only letter and _");

        if(!user.getEmail().matches(emailRegex))
            throw new InvalidEmailException("Email invalid format");

        if(user.getPassword().length() < 8)
            throw new InvalidPasswordException("Password must be at least 8 character");


        if(!user.getPassword().matches(passwordRegex))
            throw new InvalidPasswordException("Password must be uppercase, lowercase number, sign");

        Set<String> allowedRoles =
                Set.of("ADMIN", "USER", "SUBSCRIBER");

        for (String role : user.getRoles()) {
            if (!allowedRoles.contains(role)) {
                throw new InvalidRolesException(
                        "Role must be : ADMIN, USER, SUBSCRIBER"
                );
            }
        }


    }
}
