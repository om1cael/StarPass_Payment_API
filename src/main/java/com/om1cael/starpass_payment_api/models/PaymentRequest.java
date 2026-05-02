package com.om1cael.starpass_payment_api.models;

import java.math.BigDecimal;

public record PaymentRequest(Long purchaseId, BigDecimal price) {
}
