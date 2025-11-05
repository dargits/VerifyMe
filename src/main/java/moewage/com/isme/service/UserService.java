package moewage.com.isme.service;

import moewage.com.isme.dto.request.UserRequest;
import moewage.com.isme.dto.response.BaseResponse;


public interface UserService {
    public BaseResponse<String> register(UserRequest userRequest);

    public BaseResponse<String> login(UserRequest userRequest);
}
