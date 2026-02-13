package br.com.flavioasp77.apipaymant.service;

import br.com.flavioasp77.apipaymant.domain.PaymentType;
import br.com.flavioasp77.apipaymant.dto.PaymentRequest;
import br.com.flavioasp77.apipaymant.dto.PaymentResponse;
import br.com.flavioasp77.apipaymant.service.strategy.PaymentStrategy;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {
  private final Map<PaymentType, PaymentStrategy> paymentStrategies;

  @Autowired
  public PaymentService(List<PaymentStrategy> paymentStrategies) {
    this.paymentStrategies = paymentStrategies.stream()
        .collect(Collectors.toMap(PaymentStrategy::getPaymentType,
            Function.identity(), (duplicate, existing) -> existing));
  }

  public PaymentResponse processPayment(PaymentRequest paymentRequest) {
    PaymentStrategy strategy = paymentStrategies.get(paymentRequest.getPaymentType());
    if (strategy == null) {
      throw new IllegalArgumentException("Tipo de pagamento não suportado: " + paymentRequest.getPaymentType());
    }
    return strategy.pay(paymentRequest);
  }
}
