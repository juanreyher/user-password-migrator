package university.jala.infrastructure.security;

import org.mindrot.jbcrypt.BCrypt;

public class BCryptPasswordEncoder {

    public String hash(String plainPassword) {
        return BCrypt.hashpw(plainPassword, BCrypt.gensalt());
    }

    public boolean matches(String plainPassword, String hashedPassword) {
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }

    public boolean isHashed(String password) {
        return password != null &&
                password.length() == 60 &&
                (password.startsWith("$2a$") ||
                        password.startsWith("$2b$") ||
                        password.startsWith("$2y$"));
    }
}
