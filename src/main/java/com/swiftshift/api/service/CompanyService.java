package com.swiftshift.api.service;

import com.swiftshift.api.model.Company;
import com.swiftshift.api.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private final CompanyRepository companyRepository;

    public List<Company> getAll() {
        return companyRepository.findAll();
    }

    public Optional<Company> getById(Long id) {
        return companyRepository.findById(id);
    }

    public Company create(Company company) {
        return companyRepository.save(company);
    }

    public Optional<Company> update(Long id, Company company) {
        if (!companyRepository.existsById(id)) {
            return Optional.empty();
        }
        company.setId(id);
        return Optional.of(companyRepository.save(company));
    }

    public boolean delete(Long id) {
        if (!companyRepository.existsById(id)) {
            return false;
        }
        companyRepository.deleteById(id);
        return true;
    }
}