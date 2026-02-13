package br.com.flavioasp77.apipaymant.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentResponse {
  private String status;
  private String message;
}
