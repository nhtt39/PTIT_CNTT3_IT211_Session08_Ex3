package btvn.it211_ss8_ex3.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RefundRequest {
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Mã giao dịch chứa kí tự không hợp lệ! Phát hiện nghi ngờ SQL Injection/XSS.")
    private String transactionCode;

    @NotNull(message = "Số tiền hoàn không được để trống")
    @Min(value = 1, message = "Số tiền hoàn phải lớn hơn 0")
    private Double amount;
}