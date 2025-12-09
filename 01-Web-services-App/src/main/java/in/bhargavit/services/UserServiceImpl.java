package in.bhargavit.services;

import in.bhargavit.entity.User;
import in.bhargavit.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;
    @Override
    public User createUser(User user) {

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserDtls(Integer id) {
        return userRepository.findById(id);
    }

    @Override
    public User updateUserDtls(Integer id, User newuser) {
        User user1 = userRepository.findById(id).orElse(null);
        if (user1!=null){
            return userRepository.save(newuser);
        }else {
            return null;
        }

    }
}
