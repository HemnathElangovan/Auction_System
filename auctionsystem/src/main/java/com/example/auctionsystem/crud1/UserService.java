package com.example.auctionsystem.crud1;
import java.util.List;
public interface UserService {
    String createUser(UserDTO userDTO);
    UserDTO getUser(Long id);
    String deleteUser(Long id);
    String updateUser(Long id, UserDTO userDTO);
    List<User> start(String name);
    List<User> end(String name);
    List<User> nameContains(String name);
    List<User> isContaining(String name);
    List<User> notContains(String name);
    List<User> notContaining(String name);
    List<User> notLike(String name);
    List<User> retrieveSpecific(String name, long amount);
    List<User> retrieveSpecificOr(String name, long amount);
}
