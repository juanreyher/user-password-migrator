package university.jala.application;

import university.jala.domain.model.User;
import university.jala.infrastructure.persistence.UserRepository;
import university.jala.infrastructure.security.BCryptPasswordEncoder;

import java.util.List;

public class MigratePasswordsService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public MigratePasswordsService(UserRepository userRepository,
                                   BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void migrate() {
        List<User> users = userRepository.findAll();

        for (User user : users) {
            String currentPassword = user.getPassword();

            if (!passwordEncoder.isHashed(currentPassword)) {
                String newHash = passwordEncoder.hash(currentPassword);
                userRepository.updatePassword(user.getId(), newHash);
                System.out.println("Migrado usuario con id=" + user.getId());
            } else {
                System.out.println("Usuario con id=" + user.getId() + " ya tiene hash. Saltando...");
            }
        }
    }
}