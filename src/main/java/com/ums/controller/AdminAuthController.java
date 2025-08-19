package com.ums.controller;
import com.ums.dto.*;
import com.ums.service.AdminAuthService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/auth")
public class AdminAuthController {

    @Autowired
    private AdminAuthService adminAuthService;

    @PostMapping("/login")
    public AdminLoginResponseDTO login(@RequestBody @Valid AdminLoginRequestDTO dto) {
        return adminAuthService.login(dto);
    }

    @PostMapping("/forgot-password")
    public AdminLoginResponseDTO forgotPassword(@RequestBody @Valid ForgotPasswordRequestDTO dto) {
        return adminAuthService.forgotPassword(dto);
    }

    @PostMapping("/verify-otp")
    public AdminLoginResponseDTO verifyOtp(@RequestBody @Valid OTPVerificationRequestDTO dto) {
        return adminAuthService.verifyOtp(dto);
    }

    @PostMapping("/reset-password")
    public AdminLoginResponseDTO resetPassword(@RequestHeader("Authorization") String token,
                                              @RequestBody @Valid ResetPasswordRequestDTO dto) {
        return adminAuthService.resetPassword(token.substring(7), dto);
    }

 // ✅ Create HOD
    @PostMapping("/register-hod")
    public AdminLoginResponseDTO registerHOD(@Valid @RequestBody HODRegistrationRequestDTO dto) {
        return adminAuthService.registerHOD(dto);
    }

    // ✅ Get All HODs
    @GetMapping("/hods")
    public List<HODRegistrationRequestDTO> getAllHODs() {
        return adminAuthService.getAllHODs();
    }

    // ✅ Get HOD by ID
    @GetMapping("/hod/{id}")
    public HODRegistrationRequestDTO getHODById(@PathVariable Long id) {
        return adminAuthService.getHODById(id);
    }

    // ✅ Update HOD
    @PutMapping("/update-hod")
    public AdminLoginResponseDTO updateHOD(@Valid @RequestBody HODRegistrationRequestDTO dto) {
        return adminAuthService.updateHOD(dto);
    }

    // ✅ Delete HOD
    @DeleteMapping("/delete-hod/{id}")
    public AdminLoginResponseDTO deleteHOD(@PathVariable Long id) {
        return adminAuthService.deleteHOD(id);
    }

    
    
    @PostMapping("/register-faculty")
    public AdminLoginResponseDTO registerFaculty(@RequestBody @Valid FacultyRegistrationRequestDTO dto) {
        return adminAuthService.registerFaculty(dto);
    }
   

    @GetMapping("/faculty")
    public Map<String, Object> getAllFaculty(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int limit) {
        return adminAuthService.getAllFaculty(page, limit);
    }

    @GetMapping("/faculty/{id}")
    public FacultyRegistrationRequestDTO getFacultyById(@PathVariable Long id) {
        return adminAuthService.getFacultyById(id);
    }

    @PutMapping("/update-faculty")
    public AdminLoginResponseDTO updateFaculty(@RequestBody @Valid FacultyRegistrationRequestDTO dto) {
        return adminAuthService.updateFaculty(dto);
    }

    @DeleteMapping("/delete-faculty/{id}")
    public AdminLoginResponseDTO deleteFaculty(@PathVariable Long id) {
        return adminAuthService.deleteFaculty(id);
    }

    
    
 // ✅ Register Student
    @PostMapping("/register-student")
    public StudentRegistrationResponseDTO registerStudent(@RequestBody @Valid StudentRegistrationRequestDTO dto) {
        return adminAuthService.registerStudent(dto);
    }

    // ✅ Get All Students
    @GetMapping("/students")
    public Map<String, Object> getAllStudents(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int limit) {
        return adminAuthService.getAllStudents(page, limit);
    }

    // ✅ Get Student by ID
    @GetMapping("/students/{id}")
    public StudentRegistrationRequestDTO getStudentById(@PathVariable Long id) {
        return adminAuthService.getStudentById(id);
    }

    // ✅ Update Student
    @PutMapping("/update-student")
    public StudentRegistrationResponseDTO updateStudent(@RequestBody @Valid StudentRegistrationRequestDTO dto) {
        return adminAuthService.updateStudent(dto);
    }

    // ✅ Delete Student
    @DeleteMapping("/delete-student/{id}")
    public StudentRegistrationResponseDTO deleteStudent(@PathVariable Long id) {
        return adminAuthService.deleteStudent(id);
    }

    
 // ✅ Register Non-Faculty
    @PostMapping("/register-non-faculty")
    public NonFacultyRegistrationResponseDTO registerNonFaculty(
            @RequestBody @Valid NonFacultyRegistrationRequestDTO dto) {
        return adminAuthService.registerNonFaculty(dto);
    }

    // ✅ Get All Non-Faculty
    @GetMapping("/non-faculty")
    public List<NonFacultyRegistrationRequestDTO> getAllNonFaculty() {
        return adminAuthService.getAllNonFaculty();
    }

    // ✅ Get by ID
    @GetMapping("/non-faculty/{id}")
    public NonFacultyRegistrationRequestDTO getNonFacultyById(@PathVariable Long id) {
        return adminAuthService.getNonFacultyById(id);
    }

    // ✅ Update
    @PutMapping("/update-non-faculty")
    public NonFacultyRegistrationResponseDTO updateNonFaculty(
            @RequestBody @Valid NonFacultyRegistrationRequestDTO dto) {
        return adminAuthService.updateNonFaculty(dto);
    }

    // ✅ Delete
    @DeleteMapping("/delete-non-faculty/{id}")
    public NonFacultyRegistrationResponseDTO deleteNonFaculty(@PathVariable Long id) {
        return adminAuthService.deleteNonFaculty(id);
    }

    
    
}