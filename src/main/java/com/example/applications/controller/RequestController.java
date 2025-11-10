package com.example.applications.controller;

import com.example.applications.model.ApplicationRequest;
import com.example.applications.model.Courses;
import com.example.applications.model.Operators;
import com.example.applications.repository.ApplicationRequestRepository;
import com.example.applications.repository.CoursesRepository;
import com.example.applications.repository.OperatorsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class RequestController {

    private final ApplicationRequestRepository requestRepository;
    private final CoursesRepository coursesRepository;
    private final OperatorsRepository operatorsRepository;

    @Autowired
    public RequestController(ApplicationRequestRepository requestRepository, CoursesRepository coursesRepository, OperatorsRepository operatorsRepository) {
        this.requestRepository = requestRepository;
        this.coursesRepository = coursesRepository;
        this.operatorsRepository = operatorsRepository;
    }


    @GetMapping
    public List<ApplicationRequest> getAllRequests() {
        return requestRepository.findAll();}

    @GetMapping("/{id}")
    public ApplicationRequest getRequestById(@PathVariable Long id) {
        return requestRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Request not found with id: " + id));
    }

    @PostMapping
    public ApplicationRequest addRequest(@RequestBody ApplicationRequest request) {
        request.setHandled(false);
        return requestRepository.save(request);
    }
    @PutMapping("/{id}")
    public ApplicationRequest updateRequest(@PathVariable Long id, @RequestBody ApplicationRequest updatedRequest) {
        ApplicationRequest existing = requestRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Request not found with id: " + id));
        existing.setUserName(updatedRequest.getUserName());
        existing.setPhone(updatedRequest.getPhone());
        existing.setCourse(updatedRequest.getCourse());
        existing.setHandled(updatedRequest.isHandled());

        return requestRepository.save(existing);
    }

    @PutMapping("/{id}/assign")
    public ApplicationRequest assignOperators(@PathVariable Long id, @RequestBody List<Long> operatorIds) {
        ApplicationRequest request = requestRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Request not found with id: " + id));
        List<Operators> selectedOperators = operatorsRepository.findAllById(operatorIds);
        request.setOperators(selectedOperators);
        request.setHandled(true);
        return requestRepository.save(request);
    }
    @DeleteMapping("/{id}")
    public String deleteRequest(@PathVariable Long id) {
        if (requestRepository.existsById(id)) {
            requestRepository.deleteById(id);
            return "Request with ID " + id + " deleted successfully.";
        } else {return "Request not found.";}
    }

    @GetMapping("/courses")
    public List<Courses> getCourses() {
        return coursesRepository.findAll();
    }
    @GetMapping("/operators")
    public List<Operators> getOperators() {
        return operatorsRepository.findAll();
    }
}
