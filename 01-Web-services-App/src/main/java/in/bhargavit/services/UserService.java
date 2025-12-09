package in.bhargavit.services;

import in.bhargavit.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    public User createUser(User user);
    public List<User>getAllUser();
    Optional<User> getUserDtls(Integer id);
    public User updateUserDtls(Integer id,User newuser);
}
