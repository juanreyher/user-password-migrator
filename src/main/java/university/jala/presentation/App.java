package university.jala.presentation;

import university.jala.application.MigratePasswordsService;
import university.jala.infrastructure.persistence.UserRepository;
import university.jala.infrastructure.persistence.UserRepositoryJdbc;
import university.jala.infrastructure.security.BCryptPasswordEncoder;

public class App {

    public static void main(String[] args) {
        UserRepository userRepository = new UserRepositoryJdbc();
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        MigratePasswordsService service = new MigratePasswordsService(userRepository, passwordEncoder);

        System.out.println("Starting password migration...");
        service.migrate();
        System.out.println("Password migration completed ✅");
    }
}
