package br.com.flavioasp77.apipaymant.dto;
import br.com.flavioasp77.apipaymant.domain.PaymentType;
import java.math.BigDecimal;
import lombok.Data;

@Data
public class PaymentRequest {
  private PaymentType paymentType;
  private BigDecimal amount;
  private String description;
}
