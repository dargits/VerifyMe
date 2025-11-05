package moewage.com.isme.dto.request;

import lombok.Data;

@Data
public class UserRequest {
    private String account;
    private String password;
    private String displayName;
    private String email;
}
