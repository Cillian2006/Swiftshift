package com.swiftshift.api.service;

import com.swiftshift.api.model.Worker;
import com.swiftshift.api.repository.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WorkerService {

    private final WorkerRepository workerRepository;

    public List<Worker> getAll() {
        return workerRepository.findAll();
    }

    public Optional<Worker> getById(Long id) {
        return workerRepository.findById(id);
    }

    public Worker create(Worker worker) {
        return workerRepository.save(worker);
    }

    public Optional<Worker> update(Long id, Worker worker) {
        if (!workerRepository.existsById(id)) return Optional.empty();
        worker.setId(id);
        return Optional.of(workerRepository.save(worker));
    }

    public boolean delete(Long id) {
        if (!workerRepository.existsById(id)) return false;
        workerRepository.deleteById(id);
        return true;
    }
}