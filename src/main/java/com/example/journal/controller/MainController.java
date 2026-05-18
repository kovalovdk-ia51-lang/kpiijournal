package com.example.journal.controller;

import com.example.journal.model.User;
import com.example.journal.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
public class MainController {

    private final UserRepository userRepository;

    public MainController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/")
    public String home() { return "index"; }

    @GetMapping("/login")
    public String loginPage() { return "login"; }

    @PostMapping("/login")
    public String processLogin(@RequestParam String username, @RequestParam String password, Model model) {
        User user = userRepository.findByLogin(username);
        if (user != null && user.getPassword().equals(password)) {
            if ("TEACHER".equals(user.getRole())) {
                model.addAttribute("teacherName", "Степанов Андрій Сергійович");
                model.addAttribute("students", userRepository.findAll());
                return "teacher";
            } else if ("STUDENT".equals(user.getRole())) {
                model.addAttribute("student", user);
                return "student";
            }
        }
        model.addAttribute("error", "Неправильний логін або пароль!");
        return "login";
    }

    @PostMapping("/student/upload-avatar")
    public String uploadAvatar(@RequestParam("studentId") Long studentId, @RequestParam("avatarFile") MultipartFile file, Model model) {
        if (!file.isEmpty()) {
            try {
                String uploadDirectory = "uploads/";
                File dir = new File(uploadDirectory);
                if (!dir.exists()) dir.mkdirs();

                String fileName = studentId + "_" + file.getOriginalFilename();
                Path path = Paths.get(uploadDirectory + fileName);
                Files.write(path, file.getBytes());

                User student = userRepository.findById(studentId).orElse(null);
                if (student != null) {
                    student.setAvatarUrl("/uploads/" + fileName);
                    userRepository.save(student);
                    model.addAttribute("student", student);
                }
            } catch (IOException e) { e.printStackTrace(); }
        }
        return "student";
    }

    @PostMapping("/teacher/save-grades")
    public String saveGrades(@RequestParam Long studentId,
                             @RequestParam(required = false) Integer gradeProgramming,
                             @RequestParam(required = false) Integer gradeAlgorithms,
                             @RequestParam(required = false) String attestation1,
                             @RequestParam(required = false) String attestation2,
                             @RequestParam(required = false) Integer semesterProgramming,
                             @RequestParam(required = false) Integer semesterAlgorithms) {

        User student = userRepository.findById(studentId).orElse(null);
        if (student != null) {
            if (gradeProgramming != null) student.setGradeProgramming(gradeProgramming);
            if (gradeAlgorithms != null) student.setGradeAlgorithms(gradeAlgorithms);
            if (attestation1 != null) student.setAttestation1(attestation1);
            if (attestation2 != null) student.setAttestation2(attestation2);
            if (semesterProgramming != null) student.setSemesterProgramming(semesterProgramming);
            if (semesterAlgorithms != null) student.setSemesterAlgorithms(semesterAlgorithms);

            userRepository.save(student);
        }
        return "redirect:/";
    }

    @PostMapping("/teacher/add-student")
    public String addStudent(@RequestParam String fullName,
                             @RequestParam String login,
                             @RequestParam String password) {
        User newStudent = new User();
        newStudent.setFullName(fullName);
        newStudent.setLogin(login);
        newStudent.setPassword(password);
        newStudent.setRole("STUDENT");
        userRepository.save(newStudent);
        return "redirect:/";
    }

    // =========================================================
    // НОВИЙ МЕТОД: ВИДАЛЕННЯ СТУДЕНТА ВИКЛАДАЧЕМ
    // =========================================================
    @PostMapping("/teacher/delete-student")
    public String deleteStudent(@RequestParam Long studentId) {
        // Видаляємо користувача з бази за його ID
        userRepository.deleteById(studentId);
        return "redirect:/";
    }
}