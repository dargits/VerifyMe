package moewage.com.isme.service.impl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import moewage.com.isme.model.Role;
import moewage.com.isme.model.User;
import moewage.com.isme.dto.request.UserRequest;
import moewage.com.isme.dto.response.BaseResponse;
import moewage.com.isme.repository.RoleRepository;
import moewage.com.isme.repository.UserRepository;
import moewage.com.isme.service.UserService;
import moewage.com.isme.config.AppContant;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }
    

    @Override
    public BaseResponse<String> register(UserRequest userRequest) {
        BaseResponse<String> response = new BaseResponse<>();
        String email = userRequest.getEmail();
        String account = userRequest.getAccount();
        String password = userRequest.getPassword();
        String displayName = userRequest.getDisplayName();
        if( account == null || account.isEmpty() || password == null || password.isEmpty() || email == null || email.isEmpty() || displayName == null || displayName.isEmpty()) {
            response.setMessage("Tài khoản, mật khẩu, email và tên hiển thị không được để trống.");
            return response;
        }

        if( password.length() < 6){
            response.setMessage("Mật khẩu phải có ít nhất 6 ký tự.");
            return response;
        }

        if(!isValidEmail(email)){
            response.setMessage("Email không đúng định dạng.");
            return response;
        }
        if(userRepository.existsByAccount(account)){
            response.setMessage("Tài khoản: "+account+" đã tồn tại.");
            return response;
        }
        if(userRepository.existsByEmail(email)){
            response.setMessage("Email: "+email+" đã được sử dụng.");
            return response;
        }
        Role role = roleRepository.findByName(AppContant.ROLE_USER);
        User user = new User();
        user.setRole(role);
        user.setDisplayName(displayName);
        user.setVerified(false);
        user.setEmail(email);
        user.setPassword(encoder.encode(password));
        user.setAccount(account);
        response.setData("Success");
        userRepository.save(user);
        response.setMessage("Đăng ký thành công.");
        return response;
    }



    public BaseResponse<String> login(UserRequest userRequest) {
        BaseResponse<String> response = new BaseResponse<>();
        String account = userRequest.getAccount();
        String password = userRequest.getPassword();

        if (account == null || account.isEmpty() || password == null || password.isEmpty()) {
            response.setMessage("Tài khoản và mật khẩu không được để trống.");
            return response;
        }

        User user = userRepository.findByAccount(account);
        if (user == null) {
            response.setMessage("Tài khoản không tồn tại.");
            return response;
        }

        if (!encoder.matches(password, user.getPassword())) {
            response.setMessage("Mật khẩu không đúng.");
            return response;
        }

        response.setData("Success");
        response.setMessage("Đăng nhập thành công.");
        return response;
    }
        public static boolean isValidEmail(String email) {
            if (email == null || email.trim().isEmpty()) {
                return false;
            }

            String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";

            return email.matches(emailRegex);
        
    }

}
