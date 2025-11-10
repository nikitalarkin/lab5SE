package com.example.applications.controller;

import com.example.applications.model.ApplicationRequest;
import com.example.applications.model.Operators;
import com.example.applications.repository.ApplicationRequestRepository;
import com.example.applications.repository.OperatorsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/operators")
public class OperatorsController {
    private final OperatorsRepository operatorsRepository;
    private final ApplicationRequestRepository requestRepository;

    @Autowired
    public OperatorsController(OperatorsRepository operatorsRepository, ApplicationRequestRepository requestRepository) {
        this.operatorsRepository = operatorsRepository;
        this.requestRepository = requestRepository;
    }

    @GetMapping
    public List<Operators> getAllOperators() {
        return operatorsRepository.findAll();
    }

    @GetMapping("/{id}")
    public Operators getOperatorById(@PathVariable Long id) {
        return operatorsRepository.findById(id).orElse(null);
    }
    @PostMapping
    public Operators addOperator(@RequestBody Operators operator) {
        return operatorsRepository.save(operator);
    }

    @PutMapping("/{operatorId}/assign/{requestId}")
    public ApplicationRequest assignOperatorToRequest(@PathVariable Long operatorId, @PathVariable Long requestId) {
        Optional<Operators> operator = operatorsRepository.findById(operatorId);
        Optional<ApplicationRequest> request = requestRepository.findById(requestId);

        if (operator.isPresent() && request.isPresent()) {
            ApplicationRequest existingRequest = request.get();
            existingRequest.getOperators().add(operator.get());
            existingRequest.setHandled(true);
            return requestRepository.save(existingRequest);}
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteOperator(@PathVariable Long id) {
        if (operatorsRepository.existsById(id)) {
            operatorsRepository.deleteById(id);
            return "Оператор с ID " + id + " успешно удалён.";
        } else {return "Оператор с таким ID не найден.";}
    }
}
