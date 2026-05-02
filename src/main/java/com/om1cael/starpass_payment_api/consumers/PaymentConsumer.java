package com.om1cael.starpass_payment_api.consumers;

import com.om1cael.starpass_payment_api.dtos.PaymentResult;
import com.om1cael.starpass_payment_api.models.PaymentRequest;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class PaymentConsumer {
    final RabbitTemplate rabbitTemplate;

    public PaymentConsumer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = "payment.request")
    public void handlePayment(PaymentRequest paymentRequest) {
        boolean isPaymentAllowed = new Random().nextBoolean();

        Long purchaseId = paymentRequest.purchaseId();

        if(isPaymentAllowed) {
            System.out.println("Payment " + purchaseId + " allowed, price $" + paymentRequest.price());
            rabbitTemplate.convertAndSend("orders.topic", "payment.handled", new PaymentResult(true, purchaseId));
        } else {
            System.out.println("Payment " + purchaseId + " not allowed.");
            rabbitTemplate.convertAndSend("orders.topic", "payment.handled", new PaymentResult(false, purchaseId));
        }
    }
}
