package com.example.auctionsystem.crud1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@CrossOrigin(allowedHeaders = "*")
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;  // ✅ Removed unnecessary `UserServiceImpl` reference
    @PostMapping("/create")
    public String createUser(@RequestBody UserDTO userDTO) {
        return userService.createUser(userDTO);
    }
    @GetMapping("/get/{id}")
    public UserDTO getUser(@PathVariable Long id) {
        return userService.getUser(id);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }
    @PutMapping("/update/{id}")
    public String updateUser(@PathVariable Long id, @RequestBody UserDTO userDTO) {
        return userService.updateUser(id, userDTO);
    }
    // ✅ Fixed Naming Conventions & Method Calls  
    @GetMapping("/startwith")
    public List<User> startWith(@RequestParam String name) {
        return userService.start(name);
    }
    @GetMapping("/endwith")
    public List<User> endWith(@RequestParam String name) {
        return userService.end(name);
    }
    @GetMapping("/containsdata")
    public List<User> containsData(@RequestParam String name) {
        return userService.nameContains(name);
    }
    @GetMapping("/iscontainingdata")
    public List<User> isContainingData(@RequestParam String name) {
        return userService.isContaining(name);
    }

    @GetMapping("/notcontains")
    public List<User> notContainsName(@RequestParam String name) {  // ✅ Fixed incorrect method call
        return userService.notContains(name);
    }
    @GetMapping("/notcontaining")
    public List<User> notContainingName(@RequestParam String name) {  // ✅ Fixed incorrect method call
        return userService.notContaining(name);
    }
    @GetMapping("/notlike")
    public List<User> notLikeName(@RequestParam String name) {
        return userService.notLike(name);
    }
    @GetMapping("/and")
    public List<User> retrieveSpecific(@RequestParam String name, @RequestParam long amount) {
        return userService.retrieveSpecific(name, amount);
    }
    @GetMapping("/or")
    public List<User> retrieveSpecificOr(@RequestParam String name, @RequestParam long amount) {
        return userService.retrieveSpecificOr(name, amount);
    }
}
