package com.bs.service;

import java.util.Collection;
import java.util.List;
import com.bs.entity.Beneficiary;

public interface BeneficiaryService {
    void addBeneficiary(Beneficiary beneficiary);
    List<Beneficiary> getBeneficiariesByCustomerId(int customerId);
    Collection<Beneficiary> getAllBeneficiaries();
    boolean isDuplicateBeneficiary(int customerID, String accountNumber);
}
