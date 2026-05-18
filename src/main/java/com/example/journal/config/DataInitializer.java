package com.example.journal.config;

import com.example.journal.model.User;
import com.example.journal.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    // Весна (Spring) автоматично передасть сюди наш репозиторій
    public DataInitializer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Перевіряємо, якщо в базі ще немає користувачів — додаємо їх
        if (userRepository.count() == 0) {

            // Створюємо викладача
            User teacher = new User();
            teacher.setFullName("Іван Іванович (Викладач)");
            teacher.setLogin("teacher");
            teacher.setPassword("1111"); // у реальних проєктах тут пароль хешують, але для курсової підійде так
            teacher.setRole("TEACHER");
            userRepository.save(teacher);

            // Створюємо студента
            User student = new User();
            student.setFullName("Дмитро (Студент)");
            student.setLogin("student");
            student.setPassword("2222");
            student.setRole("STUDENT");
            userRepository.save(student);

            System.out.println(">> [База Даних] Тестові користувачі успішно створені!");
        }
    }
}