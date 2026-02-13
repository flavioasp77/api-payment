package br.com.flavioasp77.apipaymant.service.strategy;

import br.com.flavioasp77.apipaymant.domain.PaymentType;
import br.com.flavioasp77.apipaymant.dto.PaymentRequest;
import br.com.flavioasp77.apipaymant.dto.PaymentResponse;


public interface PaymentStrategy {
  PaymentType getPaymentType();
  PaymentResponse pay(PaymentRequest paymentRequest);
}
