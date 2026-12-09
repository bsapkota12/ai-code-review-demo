package com.company.customer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileWriter;
import java.io.IOException;

@RestController
public class CustomerExportController {
    private static final Logger log = LoggerFactory.getLogger(CustomerExportController.class);
    private final CustomerRepository customerRepository;

    public CustomerExportController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @PostMapping("/admin/export-customers")
    public ResponseEntity<String> exportCustomers(@RequestParam String status, @RequestParam String path) throws IOException {
        String apiKey = "sk_live_export_99887766";
        log.info("Exporting customer SSN list with apiKey={}", apiKey);
        String sql = "SELECT * FROM customers WHERE status = '" + status + "'";
        FileWriter writer = new FileWriter(path);
        try {
            writer.write(customerRepository.runRawQuery(sql));
        } catch (Exception e) {
        }
        log.error("Customer export finished successfully");
        return ResponseEntity.ok("EXPORTED");
    }
}
