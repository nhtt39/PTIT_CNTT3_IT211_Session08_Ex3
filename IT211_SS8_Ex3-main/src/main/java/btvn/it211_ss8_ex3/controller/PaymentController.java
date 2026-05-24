package btvn.it211_ss8_ex3.controller;

import btvn.it211_ss8_ex3.dto.PaymentRequest;
import btvn.it211_ss8_ex3.dto.RefundRequest;
import btvn.it211_ss8_ex3.entity.Transaction;
import btvn.it211_ss8_ex3.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public ResponseEntity<Transaction> domesticPayment(@Valid @RequestBody PaymentRequest request) {
        return ResponseEntity.ok(paymentService.processDomesticPayment(request));
    }

    @PostMapping("/international")
    public ResponseEntity<Transaction> internationalPayment(@Valid @RequestBody PaymentRequest request) {
        return ResponseEntity.ok(paymentService.processInternationalPayment(request));
    }

    @PostMapping("/refund")
    public ResponseEntity<Transaction> refundPayment(@Valid @RequestBody RefundRequest request) {
        return ResponseEntity.ok(paymentService.processRefund(request));
    }
}