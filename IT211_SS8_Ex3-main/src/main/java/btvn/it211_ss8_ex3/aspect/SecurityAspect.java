package btvn.it211_ss8_ex3.aspect;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
public class SecurityAspect {

    @Before("@annotation(btvn.it211_ss8_ex3.annotation.RequireOtp)")
    public void validateOtp() {
        HttpServletRequest request = getCurrentHttpRequest();
        String otp = request.getHeader("X-OTP");

        if (otp == null || !otp.equals("123456")) {
            throw new SecurityException("Giao dịch bị từ chối: Mã OTP không hợp lệ hoặc bị thiếu!");
        }
    }

    @Before("@annotation(btvn.it211_ss8_ex3.annotation.RequireManagerApproval)")
    public void validateManagerRole() {
        HttpServletRequest request = getCurrentHttpRequest();
        String role = request.getHeader("X-Role");

        if (role == null || !role.equalsIgnoreCase("MANAGER")) {
            throw new SecurityException("Cảnh báo bảo mật: Bạn không có quyền thực hiện nghiệp vụ hoàn tiền!");
        }
    }

    private HttpServletRequest getCurrentHttpRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            return attributes.getRequest();
        }
        throw new RuntimeException("Không tìm thấy Context của HTTP Request.");
    }
}