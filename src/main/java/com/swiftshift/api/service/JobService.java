package com.swiftshift.api.service;

import com.swiftshift.api.model.Job;
import com.swiftshift.api.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;

    public List<Job> getAll() {
        return jobRepository.findAll();
    }

    public Optional<Job> getById(Long id) {
        return jobRepository.findById(id);
    }

    public Job create(Job job) {
        return jobRepository.save(job);
    }

    public Optional<Job> update(Long id, Job job) {
        if (!jobRepository.existsById(id)) return Optional.empty();
        job.setId(id);
        return Optional.of(jobRepository.save(job));
    }

    public boolean delete(Long id) {
        if (!jobRepository.existsById(id)) return false;
        jobRepository.deleteById(id);
        return true;
    }
}
