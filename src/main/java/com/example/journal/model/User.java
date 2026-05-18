package com.example.journal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String login;
    private String password;
    private String role;
    private String avatarUrl;

    // Поточні оцінки (бали)
    private Integer gradeProgramming;
    private Integer gradeAlgorithms;

    // Результати календарного контролю (Атестації)
    private String attestation1;
    private String attestation2;

    // Семестровий контроль (Іспити)
    private Integer semesterProgramming;
    private Integer semesterAlgorithms;

    // ==========================================
    //          ГЕТТЕРИ ТА СЕТТЕРИ
    // ==========================================

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public Integer getGradeProgramming() { return gradeProgramming; }
    public void setGradeProgramming(Integer gradeProgramming) { this.gradeProgramming = gradeProgramming; }

    public Integer getGradeAlgorithms() { return gradeAlgorithms; }
    public void setGradeAlgorithms(Integer gradeAlgorithms) { this.gradeAlgorithms = gradeAlgorithms; }

    public String getAttestation1() { return attestation1; }
    public void setAttestation1(String attestation1) { this.attestation1 = attestation1; }

    public String getAttestation2() { return attestation2; }
    public void setAttestation2(String attestation2) { this.attestation2 = attestation2; }

    public Integer getSemesterProgramming() { return semesterProgramming; }
    public void setSemesterProgramming(Integer semesterProgramming) { this.semesterProgramming = semesterProgramming; }

    public Integer getSemesterAlgorithms() { return semesterAlgorithms; }
    public void setSemesterAlgorithms(Integer semesterAlgorithms) { this.semesterAlgorithms = semesterAlgorithms; }
}