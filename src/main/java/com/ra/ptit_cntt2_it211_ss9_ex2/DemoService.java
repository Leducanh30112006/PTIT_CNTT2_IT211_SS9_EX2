package com.ra.ptit_cntt2_it211_ss9_ex2;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DemoService {
    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);
    public void applyCode(String userId, String code) {
        if (code == null) {
            logger.warn("Mã giảm giá không hợp lệ (null). userId={}", userId);
            return;
        }
        if (code.equals("VIP")) {
            logger.info("Áp dụng thành công cho user: {}", userId);
        } else if (code.equals("EXPIRED")) {
            logger.warn("Mã giảm giá đã hết hạn: {} (userId={})", code, userId);
        } else {
            logger.error("Lỗi chết logic/database khi check mã: {} (userId={})", code, userId);
        }
    }
}