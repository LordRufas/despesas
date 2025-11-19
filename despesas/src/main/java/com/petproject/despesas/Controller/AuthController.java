package com.petproject.despesas.Controller;

import com.petproject.despesas.Model.Requests.LoginRequest;
import com.petproject.despesas.Model.Requests.UserRequest;
import com.petproject.despesas.Model.Responses.LoginResponse;
import com.petproject.despesas.Repository.database.AuthRepository;
import com.petproject.despesas.Repository.excel.ExcelRepository;
import com.petproject.despesas.Services.Auth;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.petproject.despesas.Exceptions.Exceptions.*;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
public class AuthController implements AuthInterface{

    @Autowired
    private final Auth auth;


    @Autowired
    public AuthController(AuthRepository repository, ExcelRepository excelRepository) {
        this.auth = new Auth(repository, excelRepository);
    }

    @PostMapping("/doLogin")
    @Override
    public ResponseEntity<LoginResponse> doLogin(HttpServletRequest request,HttpServletResponse response,@RequestBody LoginRequest input) {
        if (input.getUsername() == null || input.getPassword() == null) {
            return ResponseEntity.badRequest()
                    .body(new LoginResponse(missingInputsException, null));//;createJsonResponse("400", "Username or password is null"));
        }

        LoginResponse dbResponse = auth.doLogin(input.getUsername(), input.getPassword());
        if(dbResponse.getStatusCode() == 200) {
            return ResponseEntity.ok()
                    .body(new LoginResponse(dbResponse.getStatusCode(), dbResponse.getStatusMessage(), dbResponse.getSessionId(), dbResponse.getId()));
        }
        return ResponseEntity.ok()
                .body(new LoginResponse(dbResponse.getStatusCode(), dbResponse.getStatusMessage(), null,-1));


    }

    @PostMapping("/createUser")
    @Override
    public ResponseEntity<LoginResponse> createUser(HttpServletRequest request,HttpServletResponse response,@RequestBody UserRequest input) {
        if (input.getUsername() == null || input.getPassword() == null) {
            return ResponseEntity.badRequest()
                    .body(new LoginResponse(missingInputsException, null));
        }

        LoginResponse dbResponse = auth.createUser(input.getUsername(), input.getPassword());
        if(dbResponse.getStatusCode() == 200) {
            return ResponseEntity.ok()
                    .body(new LoginResponse(dbResponse.getStatusCode(), dbResponse.getStatusMessage(), dbResponse.getSessionId(), dbResponse.getId()));
        }
        return ResponseEntity.ok()
                .body(new LoginResponse(dbResponse.getStatusCode(), dbResponse.getStatusMessage(), null,-1));


    }
}
