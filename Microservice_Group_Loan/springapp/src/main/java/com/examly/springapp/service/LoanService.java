package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Customer;
import com.examly.springapp.model.Loan;
import com.examly.springapp.model.LoanType;
import com.examly.springapp.repository.CustomerRepo;
import com.examly.springapp.repository.LoanRepo;
import com.examly.springapp.repository.LoanTypeRepo;

@Service
public class LoanService {

    @Autowired
    private LoanRepo loanRepo;

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private LoanTypeRepo loanTypeRepo;

    public Loan addLoan(Loan loan) {
        attachRelations(loan);
        return loanRepo.save(loan);
    }

    public List<Loan> getAllLoans() {
        return loanRepo.findAll();
    }

    public Loan getLoanById(Long id) {
        return loanRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
    }

    public List<Loan> getLoansByStatus(String status) {
        return loanRepo.findByStatus(status);
    }

    public Loan updateLoan(Long id, Loan updated) {
        Loan existing = getLoanById(id);
        existing.setLoanAmount(updated.getLoanAmount());
        existing.setInterestRate(updated.getInterestRate());
        existing.setTenureMonths(updated.getTenureMonths());
        existing.setStatus(updated.getStatus());

        if (updated.getCustomer() != null) {
            existing.setCustomer(resolveCustomer(updated.getCustomer().getCustomerId()));
        }
        if (updated.getLoanType() != null) {
            existing.setLoanType(resolveLoanType(updated.getLoanType().getLoanTypeId()));
        }

        return loanRepo.save(existing);
    }

    private void attachRelations(Loan loan) {
        if (loan.getCustomer() != null) {
            loan.setCustomer(resolveCustomer(loan.getCustomer().getCustomerId()));
        }
        if (loan.getLoanType() != null) {
            loan.setLoanType(resolveLoanType(loan.getLoanType().getLoanTypeId()));
        }
    }

    private Customer resolveCustomer(Long id) {
        return customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    private LoanType resolveLoanType(Long id) {
        return loanTypeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("LoanType not found"));
    }
}
