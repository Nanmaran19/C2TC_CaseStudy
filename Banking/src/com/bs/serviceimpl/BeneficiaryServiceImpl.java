
package com.bs.serviceimpl;

import java.util.*;
import com.bs.entity.Beneficiary;
import com.bs.service.BeneficiaryService;

public class BeneficiaryServiceImpl implements BeneficiaryService {

    private Map<Integer, Beneficiary> beneficiaries = new HashMap<>();

    @Override
    public void addBeneficiary(Beneficiary beneficiary) {

        if (beneficiary == null) {
            System.out.println("❌ Beneficiary cannot be null.");
            return;
        }

        if (isDuplicateBeneficiary(
                beneficiary.getCustomerID(),
                beneficiary.getAccountNumber())) {

            System.out.println("❌ Beneficiary already exists for this customer.");
            return;
        }

        beneficiaries.put(beneficiary.getBeneficiaryID(), beneficiary);
    }

    @Override
    public boolean isDuplicateBeneficiary(int customerId, String accountNumber) {

        for (Beneficiary b : beneficiaries.values()) {
            if (b.getCustomerID() == customerId &&
                b.getAccountNumber().equals(accountNumber)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Beneficiary> getBeneficiariesByCustomerId(int customerId) {
        List<Beneficiary> list = new ArrayList<>();
        for (Beneficiary b : beneficiaries.values()) {
            if (b.getCustomerID() == customerId) {
                list.add(b);
            }
        }
        return list;
    }

    @Override
    public Collection<Beneficiary> getAllBeneficiaries() {
        return beneficiaries.values();
    }
}