package com.banking.account.controller;

import com.banking.account.service.BankInfoService;
import com.banking.common.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/bank")
@RequiredArgsConstructor
public class BankInfoController {

    private final BankInfoService bankInfoService;

    @GetMapping("/company-name")
    public ResponseEntity<ApiResponse<Map<String, String>>> getCompanyName() {
        // TODO: migrate from COBOL GETCOMPY — get company name logic
        String companyName = bankInfoService.getCompanyName();
        return ResponseEntity.ok(ApiResponse.success(Map.of("companyName", companyName)));
    }

    @GetMapping("/sort-code")
    public ResponseEntity<ApiResponse<Map<String, String>>> getSortCode() {
        // TODO: migrate from COBOL GETSCODE — get sort code logic
        String sortCode = bankInfoService.getSortCode();
        return ResponseEntity.ok(ApiResponse.success(Map.of("sortCode", sortCode)));
    }
}
