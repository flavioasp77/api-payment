package br.com.flavioasp77.apipaymant.service.strategy;

import br.com.flavioasp77.apipaymant.domain.PaymentType;
import br.com.flavioasp77.apipaymant.dto.PaymentRequest;
import br.com.flavioasp77.apipaymant.dto.PaymentResponse;
import org.springframework.stereotype.Component;

@Component
public class BilletPaymentStrategy implements PaymentStrategy {

  @Override
  public PaymentType getPaymentType() {
    return PaymentType.BILLET;
  }

  @Override
  public PaymentResponse pay(PaymentRequest paymentRequest) {
    return PaymentResponse.builder()
        .status("SUCCESS")
        .message("Pagamento via boleto realizado com sucesso!")
        .build();
  }
}
