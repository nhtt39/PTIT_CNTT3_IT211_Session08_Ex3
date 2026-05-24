package btvn.it211_ss8_ex3.service;

import btvn.it211_ss8_ex3.annotation.RequireManagerApproval;
import btvn.it211_ss8_ex3.annotation.RequireOtp;
import btvn.it211_ss8_ex3.dto.PaymentRequest;
import btvn.it211_ss8_ex3.dto.RefundRequest;
import btvn.it211_ss8_ex3.entity.Transaction;
import btvn.it211_ss8_ex3.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final TransactionRepository transactionRepository;

    public Transaction processDomesticPayment(PaymentRequest request) {
        return saveTransaction(request.getAmount(), request.getCurrency(), "DOMESTIC");
    }

    @RequireOtp
    public Transaction processInternationalPayment(PaymentRequest request) {
        return saveTransaction(request.getAmount(), request.getCurrency(), "INTERNATIONAL");
    }

    @RequireManagerApproval
    public Transaction processRefund(RefundRequest request) {
        return saveTransaction(request.getAmount(), "VND", "REFUND");
    }

    private Transaction saveTransaction(Double amount, String currency, String type) {
        Transaction transaction = new Transaction();
        transaction.setTransactionCode("TXN" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        transaction.setAmount(amount);
        transaction.setCurrency(currency);
        transaction.setType(type);
        return transactionRepository.save(transaction);
    }
}