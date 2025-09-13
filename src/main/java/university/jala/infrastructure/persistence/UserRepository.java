package university.jala.infrastructure.persistence;

import university.jala.domain.model.User;

import java.util.List;

public interface UserRepository {
    List<User> findAll();
    void updatePassword(String userId, String newPassword);
}