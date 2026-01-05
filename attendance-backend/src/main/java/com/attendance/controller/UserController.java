package com.attendance.controller;

import com.attendance.dto.UserDTO;
import com.attendance.entity.Faculty;
import com.attendance.entity.Student;
import com.attendance.entity.User;
import com.attendance.enums.Role;
import com.attendance.repository.FacultyRepository;
import com.attendance.repository.StudentRepository;
import com.attendance.repository.UserRepository;
import com.attendance.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.Optional;

@Controller
@CrossOrigin(origins = "*")
@RequestMapping("/admin/users")
public class UserController {
    private final UserService userService;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private FacultyRepository facultyRepository;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    //@PreAuthorize("hasRole('ADMIN')")


    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestParam String userId,
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String role,

            // Student extra fields
            @RequestParam(required = false) String branch,
            @RequestParam(required = false) Integer sem,

            // Faculty extra fields
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String subject,

            // Event Coordinator extra fields
            @RequestParam(required = false) String eventName,
            Model model

    ) {

        // 1. Create base user
        User user = new User();
        user.setId(userId);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPassword(password);
        Role roleP = Role.valueOf(role.toUpperCase());
        user.setRole(roleP);

        UserDTO savedUser = userService.createUser(user);

        // 2. Save based on role
        if (roleP==Role.STUDENT) {

                Student student = new Student();
            student.setId(userId);

            // student personal details
            student.setFirstName(firstName);
            student.setLastName(lastName);
            student.setEmail(email);

            // encoded password (from saved user)
            student.setPassword(password);

            // student extra fields
            student.setBranch(branch);
            student.setSem(sem);

            // One-to-One relation
             // student.setUser(user);

              studentRepository.save(student);

           // userService.registerStudent(user, branch, sem);
        }
        else if (roleP==Role.FACULTY) {
            Faculty faculty = new Faculty();
            faculty.setId(userId);
            faculty.setFirstName(firstName);
            faculty.setLastName(lastName);
            faculty.setEmail(email);
            faculty.setPassword(password);
            faculty.setDepartment(department);
            faculty.setSubject(subject);
            facultyRepository.save(faculty);


           // userService.registerFaculty(user, department, subject);
        }
        else if (roleP==Role.EVENT_COORDINATOR) {
          ///  userService.registerEventCoordinator(user, eventName);
        }
        model.addAttribute("successMsg", "User Registered Successfully!");
        model.addAttribute("redirectUrl", "/login");

        return ResponseEntity.ok("User Registered Successfully");


    }



    //Student Register
    //@PostMapping("/registerStudent")
    /*public ResponseEntity<UserDTO> registerStudent(@ModelAttribute User user,String branch,int sem,Model model) {
       //UserDTO createdUser =userService.createUser(user);
      // if (createdUser!=null && user.getRole().equals(Role.STUDENT) ) {
          UserDTO registerStudent= userService.registerStudent(user,branch,sem);
           model.addAttribute("successMsg", "Student registered successfully");
       //} else {
      //     model.addAttribute("errorMsg", "Registration failed");
       //}

       return new ResponseEntity<>(registerStudent,HttpStatus.CREATED);
    }*/





    //login

    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            Model model) {
        UserDTO validUser = userService.loginUser(email, password);
        if (validUser == null) {
            model.addAttribute("errorMsg", "Invalid Email or Password");
            return "login";
        }


        if (validUser.getRole().equals("STUDENT")) {

        Student student = studentRepository
                .findById(validUser.getId())
                .orElse(null);

        model.addAttribute("student", student);

        // TEMP empty list (until attendance implemented)
        ///  model.addAttribute("attendanceList", new ArrayList<>());

        return "student-profile";
    }
        if(validUser.getRole().equals("FACULTY")) {

            //List<User> students = userService.getStudentsByFacultyId(id);
           // model.addAttribute("students", students);
            //model.addAttribute("isCoordinator", fullUser.isEventCoordinator());

            return "faculty-profile";
        }
        if(validUser.getRole().equals("ADMIN")) {
            return "admin-dashboard";
        }

        else
        {
            model.addAttribute("errorMsg", "Enter Correct Email & Password");
            return "login";
        }
       // return "login";
    }


}
