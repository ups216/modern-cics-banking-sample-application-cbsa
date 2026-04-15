package com.banking.account.service;

import com.banking.account.model.BankControl;
import com.banking.account.repository.ControlRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BankInfoService {

    private final ControlRepository controlRepository;

    public String getCompanyName() {
        // TODO: migrate from COBOL GETCOMPY — get company name logic
        return controlRepository.findByName("COMPNAME")
                .map(BankControl::getValueStr)
                .orElse("UNKNOWN BANK");
    }

    public String getSortCode() {
        // TODO: migrate from COBOL GETSCODE — get sort code logic
        return controlRepository.findByName("SORTCODE")
                .map(BankControl::getValueStr)
                .orElse("000000");
    }
}
