package project.user.management.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import project.user.management.dto.UsersRequestDto;
import project.user.management.dto.UsersResponseDto;
import project.user.management.entity.Users;
import project.user.management.repository.UsersRepository;

@Service
public class UsersServiceImplementation implements UsersService {

    private final PasswordEncoder passwordEncoder;

	UsersRepository repo;
	
	public UsersServiceImplementation(UsersRepository repo, PasswordEncoder passwordEncoder) {
		super();
		this.repo = repo;
		this.passwordEncoder = passwordEncoder;
	}
	

	@Override
	public String register(UsersRequestDto userDto) {
		if (repo.existsByUsername(userDto.getUsername())) {
	        return "Username already exists";
	    }
	    if (repo.existsByEmail(userDto.getEmail())) {
	        return "Email already exists";
	    }
	    if (repo.existsByMobile(userDto.getMobile())) {
	        return "Mobile already exists";
	    }

	    Users u = new Users();
	    u.setUsername(userDto.getUsername());
	    u.setEmail(userDto.getEmail());
	    u.setPassword(passwordEncoder.encode(userDto.getPassword()));
	    u.setMobile(userDto.getMobile());
	    u.setDob(userDto.getDob());
	    u.setGender(userDto.getGender());
	    u.setAddress(userDto.getAddress());
	    u.setDpUrl(userDto.getDpUrl());

	    repo.save(u);
	    return "User Registered Successfully";
	}

	@Override
	public UsersResponseDto searchUser(Long id) {
		Optional<Users> optionalUser = repo.findById(id);
		if (optionalUser.isPresent()) { 
			Users user = optionalUser.get(); 
			UsersResponseDto dto = new UsersResponseDto(); 
			dto.setUsername(user.getUsername()); 
			dto.setEmail(user.getEmail()); 
			dto.setMobile(user.getMobile()); 
			dto.setDob(user.getDob()); 
			dto.setGender(user.getGender()); 
			dto.setAddress(user.getAddress()); 
			dto.setDpUrl(user.getDpUrl()); 
			return dto; 
			} 
		    else { 
		    	throw new RuntimeException("User not found with id: " + id); 
		    } 
	}

	@Override
	public List<UsersResponseDto> viewAllUsers() {
		List<Users> usersList = repo.findAll();
		List<UsersResponseDto> responseList = new ArrayList<>();
		
		for (Users user : usersList) { 
			UsersResponseDto dto = new UsersResponseDto(); 
			dto.setUsername(user.getUsername()); 
			dto.setEmail(user.getEmail()); 
			dto.setMobile(user.getMobile()); 
			dto.setDob(user.getDob()); 
			dto.setGender(user.getGender()); 
			dto.setAddress(user.getAddress()); 
			dto.setDpUrl(user.getDpUrl()); 
			responseList.add(dto); 
			} 
		    return responseList; 
	}

	@Override
	public String updateUser(Users user) {
	    repo.save(user);
		return "User updated Successfully";
	}

	@Override
	public String deleteUser(Long id) {
		if (!repo.existsById(id)) {
			return "User not found";
		}
		
		repo.deleteById(id);
		return "User deleted Successfully";
	}
	
	

}
