package com.attendance.service;

import com.attendance.dto.UserDTO;
import com.attendance.entity.Student;
import com.attendance.entity.User;
import com.attendance.repository.StudentRepository;
import com.attendance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.attendance.config.SecurityConfig;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
  private final UserRepository userRepository;
  @Autowired
  private StudentRepository studentRepository;
  private final PasswordEncoder passwordEncoder;
  @Autowired
  public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
      this.userRepository = userRepository;
      this.passwordEncoder = passwordEncoder;
  }
    private UserDTO toDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        // NEVER return password in DTO!
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setRole(user.getRole());
        return dto;
    }

    private User toEntity(UserDTO dto) {
        User user = new User();
        user.setId(dto.getId()); // ID might be null for creation
        user.setEmail(dto.getEmail());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setRole(dto.getRole());
        // Password encoding will be handled separately for create/update
        return user;
    }


    @Transactional
  public UserDTO createUser(User user) {
      if(userRepository.existsById(user.getId())){
          throw new IllegalStateException("User already exists!");
      }

       user.setPassword(passwordEncoder.encode(user.getPassword()));
       User savedUser=userRepository.save(user);

       return toDTO(savedUser);
  }




  //Logic for Register Student
  @Transactional
  public UserDTO registerStudent(User user,String branch,int sem) {
      Student student = new Student();
      student.setId(user.getId());
      //student.setUser(user);
      student.setPassword(user.getPassword());
      student.setFirstName(user.getFirstName());
      student.setLastName(user.getLastName());
      student.setEmail(user.getEmail());
      student.setBranch(branch);
      student.setSem(sem);
      studentRepository.save(student);
      return toDTO(user);
  }


  public UserDTO loginUser(String email, String password){
      User validUser = userRepository.findByEmail(email);

      if (validUser != null && passwordEncoder.matches(password, validUser.getPassword())) {
          return toDTO(validUser);
      }


      return null;


  }



}
