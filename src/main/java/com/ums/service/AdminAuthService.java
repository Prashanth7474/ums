package com.ums.service;

import com.ums.dao.AdminAuthDao;

import com.ums.dao.FacultyDao;
import com.ums.dao.HODDao;
import com.ums.dao.NonFacultyDao;
import com.ums.dao.StudentDao;
import com.ums.dto.*;
import com.ums.expection.InvalidOTPException;
import com.ums.repository.FacultyRepository;
import com.ums.util.EmailUtil;
import com.ums.util.JwtUtil;
import com.ums.util.OtpUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AdminAuthService {

    @Autowired
    private AdminAuthDao adminAuthDao;

    @Autowired
    private HODDao hodDao;

     
    @Autowired
    private FacultyDao facultyDao;
    
//    @Autowired
//    private FacultyRepository facultyRepository;
    
    @Autowired
    private NonFacultyDao nonFacultyDao;


    @Autowired
    private StudentDao studentDao;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private EmailUtil emailUtil;

    private Map<String, String> otpStore = new HashMap<>();

    public AdminLoginResponseDTO login(AdminLoginRequestDTO dto) {
        AdminRegistrationRequestDTO admin = adminAuthDao.findByEmail(dto.getEmail());
        if (admin == null || !passwordEncoder.matches(dto.getPassword(), admin.getPassword())) {
            return new AdminLoginResponseDTO("Invalid Credentials", false);
        }
        String token = jwtUtil.generateTokenForAdmin(admin.getId(), admin.getEmail(), admin.getRole(), admin.getPosition());
        return new AdminLoginResponseDTO("Login Successful", true, token);
    }

    public AdminLoginResponseDTO forgotPassword(ForgotPasswordRequestDTO dto) {
        AdminRegistrationRequestDTO admin = adminAuthDao.findByEmail(dto.getEmail());
        if (admin == null) {
            return new AdminLoginResponseDTO("Email not registered", false);
        }
        String otp = OtpUtil.generateOtp();
        otpStore.put(dto.getEmail(), otp);
        emailUtil.sendEmail(dto.getEmail(), "Reset OTP", "Your OTP: " + otp);
        return new AdminLoginResponseDTO("OTP sent to email", true, null);
    }

    public AdminLoginResponseDTO verifyOtp(OTPVerificationRequestDTO dto) {
        String otp = dto.getOtp();
        String email = null;

        for (Map.Entry<String, String> entry : otpStore.entrySet()) {
            if (entry.getValue().equals(otp)) {
                email = entry.getKey();
                break;
            }
        }

        if (email == null) {
            throw new InvalidOTPException("Invalid OTP");
        }
        AdminRegistrationRequestDTO admin = adminAuthDao.findByEmail(email);
        String resetToken = jwtUtil.generateTokenForSuperAdmin(email, admin.getRole());
        return new AdminLoginResponseDTO("OTP Verified", true, resetToken);
    }

    public AdminLoginResponseDTO resetPassword(String token, ResetPasswordRequestDTO dto) {
        String email = jwtUtil.extractEmail(token);
        if (!dto.getNewPassword().equals(dto.getConfirmPassword())) {
            return new AdminLoginResponseDTO("Passwords do not match", false);
        }
        String encodedPwd = passwordEncoder.encode(dto.getNewPassword());
        adminAuthDao.updatePassword(email, encodedPwd);
        AdminRegistrationRequestDTO admin = adminAuthDao.findByEmail(email);
        String newLoginToken = jwtUtil.generateTokenForSuperAdmin(email, admin.getRole());
        return new AdminLoginResponseDTO("Password Reset Successfully", true, newLoginToken);
    }

 // ✅ Create HOD (already present)
    public AdminLoginResponseDTO registerHOD(HODRegistrationRequestDTO dto) {
        boolean exists = hodDao.existsByEmail(dto.getEmail());
        if (exists) {
            return new AdminLoginResponseDTO("HOD with this email already exists", false);
        }
        dto.setPassword(passwordEncoder.encode(dto.getPassword()));
        HODRegistrationRequestDTO savedHod = hodDao.saveHOD(dto);
        if (savedHod != null) {
            return new AdminLoginResponseDTO("HOD Registered Successfully", true);
        } else {
            return new AdminLoginResponseDTO("Failed to Register HOD", false);
        }
    }

    // ✅ Get All HODs
    public List<HODRegistrationRequestDTO> getAllHODs() {
        return hodDao.getAllHODs();
    }

    // ✅ Get HOD by ID
    public HODRegistrationRequestDTO getHODById(Long id) {
        return hodDao.getHODById(id);
    }

    // ✅ Update HOD
    public AdminLoginResponseDTO updateHOD(HODRegistrationRequestDTO dto) {
        HODRegistrationRequestDTO existingHOD = hodDao.getHODById(dto.getId());
        if (existingHOD == null) {
            return new AdminLoginResponseDTO("HOD not found", false);
        }

        // Update fields (ensure password is re-hashed if changed)
        existingHOD.setDepartmentId(dto.getDepartmentId());
        existingHOD.setName(dto.getName());
        existingHOD.setEmail(dto.getEmail());
        existingHOD.setPosition(dto.getPosition());

        // re-hash password if it's provided new:
        if (!dto.getPassword().equals(existingHOD.getPassword())) {
            existingHOD.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        hodDao.saveHOD(existingHOD);
        return new AdminLoginResponseDTO("HOD Updated Successfully", true);
    }

    // ✅ Delete HOD
    public AdminLoginResponseDTO deleteHOD(Long id) {
        HODRegistrationRequestDTO existingHOD = hodDao.getHODById(id);
        if (existingHOD == null) {
            return new AdminLoginResponseDTO("HOD not found", false);
        }
        hodDao.deleteHOD(id);
        return new AdminLoginResponseDTO("HOD Deleted Successfully", true);
    }


    
   

    public AdminLoginResponseDTO registerFaculty(FacultyRegistrationRequestDTO dto) {
        if (facultyDao.existsByEmail(dto.getEmail())) {
            return new AdminLoginResponseDTO("Faculty already exists", false);
        }
        dto.setPassword(passwordEncoder.encode(dto.getPassword()));
        facultyDao.saveFaculty(dto);
        return new AdminLoginResponseDTO("Faculty Registered Successfully", true);
    }

    public Map<String, Object> getAllFaculty(int page, int limit) {
        Pageable pageable = PageRequest.of(page - 1, limit);
        Page<FacultyRegistrationRequestDTO> facultyPage = facultyDao.getAllFaculty(pageable);
        Map<String, Object> response = new HashMap<>();
        response.put("data", facultyPage.getContent());
        response.put("total_count", facultyPage.getTotalElements());
        response.put("total_pages", facultyPage.getTotalPages());
        response.put("current_page", page);
        return response;
    }

    public FacultyRegistrationRequestDTO getFacultyById(Long id) {
        return facultyDao.getFacultyById(id);
    }

    public AdminLoginResponseDTO updateFaculty(FacultyRegistrationRequestDTO dto) {
    	FacultyRegistrationRequestDTO existing = facultyDao.getFacultyById(dto.getId());
    	facultyDao.saveFaculty(existing);

        if (existing == null) {
            return new AdminLoginResponseDTO("Faculty not found", false);
        }

        existing.setFacultyId(dto.getFacultyId());
        existing.setEmail(dto.getEmail());
        existing.setName(dto.getName());
        existing.setDepartment(dto.getDepartment());
        existing.setRole(dto.getRole());

        // Check if password is updated (avoid rehashing a hashed password)
        if (!dto.getPassword().equals(existing.getPassword())) {
            existing.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        facultyDao.saveFaculty(existing); // JPA managed save
        return new AdminLoginResponseDTO("Faculty updated successfully", true);
    }


    public AdminLoginResponseDTO deleteFaculty(Long id) {
        FacultyRegistrationRequestDTO existing = facultyDao.getFacultyById(id);
        if (existing == null) return new AdminLoginResponseDTO("Faculty not found", false);
        facultyDao.deleteFaculty(id);
        return new AdminLoginResponseDTO("Faculty deleted successfully", true);
    }

    
   
    public StudentRegistrationResponseDTO registerStudent(StudentRegistrationRequestDTO dto) {
        if (dto.getId() != null) {
            return new StudentRegistrationResponseDTO("ID should not be passed while registering a new student", false);
        }

        if (studentDao.existsByEmail(dto.getEmail())) {
            return new StudentRegistrationResponseDTO("Student with this email already exists", false);
        }

        // ✅ Encode password before saving
        dto.setPassword(passwordEncoder.encode(dto.getPassword()));

        // ✅ Set fixed role
        dto.setRole("STUDENT");

        StudentRegistrationRequestDTO saved = studentDao.saveStudent(dto);
        if (saved != null) {
            return new StudentRegistrationResponseDTO("Student Registered Successfully", true);
        }
        return new StudentRegistrationResponseDTO("Failed to Register Student", false);
    }


    // ✅ Get All Students
    public Map<String, Object> getAllStudents(int page, int limit) {
        Pageable pageable = PageRequest.of(page - 1, limit);
        Page<StudentRegistrationRequestDTO> studentPage = studentDao.getAllStudents(pageable);
        Map<String, Object> response = new HashMap<>();
        response.put("data", studentPage.getContent());
        response.put("total_count", studentPage.getTotalElements());
        response.put("total_pages", studentPage.getTotalPages());
        response.put("current_page", page);
        return response;
    }

    // ✅ Get Student by ID
    public StudentRegistrationRequestDTO getStudentById(Long id) {
        return studentDao.getStudentById(id);
    }

    // ✅ Update Student
    public StudentRegistrationResponseDTO updateStudent(StudentRegistrationRequestDTO dto) {
        StudentRegistrationRequestDTO existing = studentDao.getStudentById(dto.getId());
        if (existing == null) {
            return new StudentRegistrationResponseDTO("Student not found", false);
        }

        // Update fields
        existing.setStudentId(dto.getStudentId());
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setAge(dto.getAge());
        existing.setPhoneNumber(dto.getPhoneNumber());
        existing.setGender(dto.getGender());
        existing.setAdministration(dto.getAdministration());
        existing.setDob(dto.getDob());
        existing.setFatherName(dto.getFatherName());
        existing.setMotherName(dto.getMotherName());
        existing.setFatherMobile(dto.getFatherMobile());
        existing.setDepartment(dto.getDepartment());
        existing.setAddress(dto.getAddress());
        existing.setRole("STUDENT"); // ✅ always fixed

        // ✅ Encode new password only if it is different
        if (!dto.getPassword().equals(existing.getPassword())) {
            existing.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        studentDao.saveStudent(existing);
        return new StudentRegistrationResponseDTO("Student updated successfully", true);
    }


    // ✅ Delete Student
    public StudentRegistrationResponseDTO deleteStudent(Long id) {
        StudentRegistrationRequestDTO existing = studentDao.getStudentById(id);
        if (existing == null) {
            return new StudentRegistrationResponseDTO("Student not found", false);
        }

        studentDao.deleteStudent(id);
        return new StudentRegistrationResponseDTO("Student deleted successfully", true);
    }

    
 // ✅ Register Non-Faculty
    public NonFacultyRegistrationResponseDTO registerNonFaculty(NonFacultyRegistrationRequestDTO dto) {
        if (dto.getId() != null) {
            return new NonFacultyRegistrationResponseDTO("ID should not be passed when registering", false);
        }

        if (nonFacultyDao.existsByEmail(dto.getEmail())) {
            return new NonFacultyRegistrationResponseDTO("Non-Faculty with this email already exists", false);
        }

        dto.setPassword(passwordEncoder.encode(dto.getPassword()));
        dto.setRole("NON_FACULTY"); // ✅ Fixed role

        NonFacultyRegistrationRequestDTO saved = nonFacultyDao.save(dto);
        return new NonFacultyRegistrationResponseDTO("Non-Faculty Registered Successfully", true);
    }

    // ✅ Get All Non-Faculty
    public List<NonFacultyRegistrationRequestDTO> getAllNonFaculty() {
        return nonFacultyDao.getAll();
    }

    // ✅ Get by ID
    public NonFacultyRegistrationRequestDTO getNonFacultyById(Long id) {
        return nonFacultyDao.getById(id);
    }

    // ✅ Update
    public NonFacultyRegistrationResponseDTO updateNonFaculty(NonFacultyRegistrationRequestDTO dto) {
        NonFacultyRegistrationRequestDTO existing = nonFacultyDao.getById(dto.getId());
        if (existing == null) {
            return new NonFacultyRegistrationResponseDTO("Non-Faculty not found", false);
        }

        existing.setNonFacultyId(dto.getNonFacultyId());
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setPhoneNumber(dto.getPhoneNumber());
        existing.setDepartment(dto.getDepartment());
        existing.setDesignation(dto.getDesignation());
        existing.setAddress(dto.getAddress());
        existing.setGender(dto.getGender());
        existing.setRole("NON_FACULTY");

        if (!dto.getPassword().equals(existing.getPassword())) {
            existing.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        nonFacultyDao.save(existing);
        return new NonFacultyRegistrationResponseDTO("Non-Faculty updated successfully", true);
    }

    // ✅ Delete
    public NonFacultyRegistrationResponseDTO deleteNonFaculty(Long id) {
        NonFacultyRegistrationRequestDTO existing = nonFacultyDao.getById(id);
        if (existing == null) {
            return new NonFacultyRegistrationResponseDTO("Non-Faculty not found", false);
        }

        nonFacultyDao.delete(id);
        return new NonFacultyRegistrationResponseDTO("Non-Faculty deleted successfully", true);
    }

    
}