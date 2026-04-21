package com.example.b5.controller;

import com.example.b5.model.Doctor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    private final List<Doctor> doctors = new CopyOnWriteArrayList<>();

    @Value("${server.port:8080}")
    private String serverPort;

    @Value("${server.servlet.context-path:/}")
    private String contextPath;

    public DoctorController() {
        doctors.add(new Doctor("BS001", "Nguyễn Văn An", "Tim mạch", 8,
                "0912345678", "Hà Nội", LocalDate.of(2020, 3, 12), "doctor1.jpg"));
        doctors.add(new Doctor("BS002", "Trần Thị Bình", "Nhi khoa", 5,
                "0988777666", "Đà Nẵng", LocalDate.of(2021, 7, 1), "doctor2.jpg"));
    }

    @GetMapping
    public String listDoctors(@RequestParam(name = "phone", required = false) String phone, Model model) {
        List<Doctor> displayedDoctors = new ArrayList<>(doctors);
        if (phone != null && !phone.isBlank()) {
            displayedDoctors.removeIf(doctor -> !doctor.getPhoneNumber().contains(phone.trim()));
        }

        model.addAttribute("doctors", displayedDoctors);
        model.addAttribute("phone", phone == null ? "" : phone);
        model.addAttribute("serverPort", serverPort);
        model.addAttribute("contextPath", contextPath);
        return "list-doctors";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        model.addAttribute("formAction", "/doctors/add");
        model.addAttribute("title", "Thêm mới bác sĩ");
        model.addAttribute("isEdit", false);
        return "add-doctor";
    }

    @PostMapping("/add")
    public String addDoctor(@ModelAttribute("doctor") Doctor doctor, RedirectAttributes redirectAttributes) {
        if (isInvalidDoctor(doctor)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Dữ liệu không hợp lệ. Vui lòng kiểm tra lại");
            return "redirect:/doctors/add";
        }

        if (findDoctorById(doctor.getDoctorId()).isPresent()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Mã bác sĩ đã tồn tại");
            return "redirect:/doctors/add";
        }

        doctors.add(doctor);
        redirectAttributes.addFlashAttribute("successMessage", "Thêm bác sĩ thành công");
        return "redirect:/doctors";
    }

    @GetMapping("/edit/{doctorId}")
    public String showEditForm(@PathVariable String doctorId, Model model, RedirectAttributes redirectAttributes) {
        Optional<Doctor> doctorOptional = findDoctorById(doctorId);
        if (doctorOptional.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy bác sĩ cần sửa");
            return "redirect:/doctors";
        }

        model.addAttribute("doctor", doctorOptional.get());
        model.addAttribute("formAction", "/doctors/edit/" + doctorId);
        model.addAttribute("title", "Cập nhật thông tin bác sĩ");
        model.addAttribute("isEdit", true);
        return "add-doctor";
    }

    @PostMapping("/edit/{doctorId}")
    public String updateDoctor(@PathVariable String doctorId,
                               @ModelAttribute("doctor") Doctor updatedDoctor,
                               RedirectAttributes redirectAttributes) {
        Optional<Doctor> doctorOptional = findDoctorById(doctorId);
        if (doctorOptional.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy bác sĩ để cập nhật");
            return "redirect:/doctors";
        }

        if (isInvalidDoctor(updatedDoctor)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Dữ liệu không hợp lệ. Vui lòng kiểm tra lại");
            return "redirect:/doctors/edit/" + doctorId;
        }

        Doctor doctor = doctorOptional.get();
        doctor.setDoctorId(updatedDoctor.getDoctorId());
        doctor.setName(updatedDoctor.getName());
        doctor.setSpecialty(updatedDoctor.getSpecialty());
        doctor.setYearsExperience(updatedDoctor.getYearsExperience());
        doctor.setPhoneNumber(updatedDoctor.getPhoneNumber());
        doctor.setAddress(updatedDoctor.getAddress());
        doctor.setJoinDate(updatedDoctor.getJoinDate());
        doctor.setAvatarFileName(updatedDoctor.getAvatarFileName());

        redirectAttributes.addFlashAttribute("successMessage", "Cập nhật bác sĩ thành công");
        return "redirect:/doctors";
    }

    private Optional<Doctor> findDoctorById(String doctorId) {
        return doctors.stream()
                .filter(doctor -> doctor.getDoctorId() != null && doctor.getDoctorId().equalsIgnoreCase(doctorId))
                .findFirst();
    }

    private boolean isInvalidDoctor(Doctor doctor) {
        return doctor == null
                || doctor.getDoctorId() == null || doctor.getDoctorId().isBlank()
                || doctor.getName() == null || doctor.getName().isBlank()
                || doctor.getSpecialty() == null || doctor.getSpecialty().isBlank()
                || doctor.getYearsExperience() == null || doctor.getYearsExperience() < 0
                || doctor.getPhoneNumber() == null || doctor.getPhoneNumber().isBlank()
                || doctor.getAddress() == null || doctor.getAddress().isBlank()
                || doctor.getJoinDate() == null
                || doctor.getAvatarFileName() == null || doctor.getAvatarFileName().isBlank();
    }
}

