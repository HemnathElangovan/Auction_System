package com.example.auctionsystem.crud1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public String createUser(UserDTO userDTO) {
        User user = new User();
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setPassword(userDTO.getPassword());
        user.setContactNumber(userDTO.getContactNumber());
        user.setAddress(userDTO.getAddress());
        user.setAmount(userDTO.getAmount() != null ? userDTO.getAmount() : 0L);

        userRepository.save(user);
        sendWelcomeEmail(user.getEmail(), user.getName());
        return "User Created Successfully";
    }

    private void sendWelcomeEmail(String to, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Welcome to Auction System");
        message.setText("Dear " + name + ",\n\nThank you for registering. We are glad to have you!\n\nBest Regards,\nAuction System Team");
        mailSender.send(message);
    }

    @Override
    public UserDTO getUser(Long id) {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            UserDTO userDTO = new UserDTO();
            userDTO.setId(user.getUserId());
            userDTO.setName(user.getName());
            userDTO.setEmail(user.getEmail());
            userDTO.setContactNumber(user.getContactNumber());
            userDTO.setAddress(user.getAddress());
            userDTO.setAmount(user.getAmount());
            return userDTO;
        } else {
            throw new RuntimeException("User not found");
        }
    }

    @Override
    public String deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return "User Deleted Successfully";
        }
        return "User Not Found";
    }

    @Override
    public String updateUser(Long id, UserDTO userDTO) {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            user.setName(userDTO.getName());
            user.setEmail(userDTO.getEmail());
            user.setContactNumber(userDTO.getContactNumber());
            user.setAddress(userDTO.getAddress());
            user.setAmount(userDTO.getAmount());
            userRepository.save(user);
            return "User Updated Successfully";
        }
        return "User Not Found";
    }

    @Override
    public List<User> retrieveSpecific(String name, long amount) {
        return userRepository.findByNameAndAmount(name, amount);
    }

	@Override
	public List<User> start(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<User> end(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<User> nameContains(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<User> isContaining(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<User> notContains(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<User> notContaining(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<User> notLike(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<User> retrieveSpecificOr(String name, long amount) {
		// TODO Auto-generated method stub
		return null;
	}
}
