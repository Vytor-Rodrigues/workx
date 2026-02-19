package tech.workx.service;

import jakarta.enterprise.context.ApplicationScoped;
import tech.workx.exception.UserNotFoundException;
import tech.workx.model.UserModel;
import tech.workx.repository.UserRepository;

import java.util.List;
import java.util.UUID;


@ApplicationScoped
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserModel createUser(UserModel userModel){
        userRepository.persist(userModel);
        return userModel;
    }

    public List<UserModel> findAll(Integer page, Integer pageSize){
         return userRepository.findAll().page(page, pageSize).list();
    }

    public UserModel findById(UUID userId) {
        return (UserModel) userRepository.findByIdOptional(userId).orElseThrow(UserNotFoundException::new);
    }

    public UserModel updateUser(UUID userId, UserModel userModel) {

        var user = findById(userId);

        user.setUsername(userModel.getUsername());

        userRepository.persist(user);

        return user;
    }

    public void deleteById(UUID userId) {

        var user = findById(userId);

        userRepository.deleteById(user.getUserid());

    }
}
