package com.example.applications.controller;

import com.example.applications.model.*;
import com.example.applications.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class RequestController {

    @Autowired
    private ApplicationRequestRepository requestRepository;

    @Autowired
    private CoursesRepository coursesRepository;

    @Autowired
    private OperatorsRepository operatorsRepository;

    // 🏠 Главная страница — список всех заявок
    @GetMapping("/")
    public String index(Model model) {
        List<ApplicationRequest> requests = requestRepository.findAll();
        model.addAttribute("requests", requests);
        return "index"; // шаблон index.html
    }

    // 🆕 Форма добавления новой заявки
    @GetMapping("/add-request")
    public String showAddRequestForm(Model model) {
        model.addAttribute("request", new ApplicationRequest());
        model.addAttribute("courses", coursesRepository.findAll());
        return "add_request";
    }

    // 💾 Сохранение заявки
    @PostMapping("/add-request")
    public String saveRequest(@ModelAttribute("request") ApplicationRequest request) {
        request.setHandled(false);
        requestRepository.save(request);
        return "redirect:/";
    }

    // ⚙️ Просмотр формы назначения операторов
    @GetMapping("/process/{id}")
    public String showProcessForm(@PathVariable Long id, Model model) {
        ApplicationRequest request = requestRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid request ID: " + id));

        List<Operators> allOperators = operatorsRepository.findAll();

        model.addAttribute("request", request);
        model.addAttribute("operators", allOperators);

        return "process_request"; // шаблон process_request.html
    }

    // ✅ Назначение операторов заявке
    @PostMapping("/assign/{id}")
    public String assignOperators(
            @PathVariable Long id,
            @RequestParam List<Long> operatorIds
    ) {
        ApplicationRequest request = requestRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid request ID: " + id));

        List<Operators> selectedOperators = operatorsRepository.findAllById(operatorIds);
        request.setOperators(selectedOperators);
        request.setHandled(true); // заявка обработана
        requestRepository.save(request);

        return "redirect:/";
    }

    // 🗑 Удаление заявки
    @GetMapping("/delete/{id}")
    public String deleteRequest(@PathVariable Long id) {
        requestRepository.deleteById(id);
        return "redirect:/";
    }
}
