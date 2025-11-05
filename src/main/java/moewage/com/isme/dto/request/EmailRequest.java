package moewage.com.isme.dto.request;

import lombok.Data;
// @Data là annotation của Lombok, tự động tạo getter, setter, toString

@Data 
public class EmailRequest {
    private String to;
    private String subject;
    private String body;
}