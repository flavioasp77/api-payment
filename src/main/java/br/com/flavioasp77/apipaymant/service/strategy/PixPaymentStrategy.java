package br.com.flavioasp77.apipaymant.service.strategy;

import br.com.flavioasp77.apipaymant.domain.PaymentType;
import br.com.flavioasp77.apipaymant.dto.PaymentRequest;
import br.com.flavioasp77.apipaymant.dto.PaymentResponse;
import org.springframework.stereotype.Component;

@Component
public class PixPaymentStrategy implements PaymentStrategy {
  @Override
  public PaymentType getPaymentType() {
    return PaymentType.PIX;
  }

  @Override
  public PaymentResponse pay(PaymentRequest paymentRequest) {
    // Implementação específica para pagamento via PIX
    // Aqui você pode adicionar a lógica de integração com o sistema de pagamento PIX
    return PaymentResponse.builder()
        .status("SUCCESS")
        .message("Pagamento via PIX realizado com sucesso!")
        .build();
  }

}
