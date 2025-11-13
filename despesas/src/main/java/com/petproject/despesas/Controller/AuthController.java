package com.petproject.despesas.Controller;

import com.petproject.despesas.Model.Requests.LoginRequest;
import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.Responses.LoginResponse;
import com.petproject.despesas.Repository.AuthRepository;
import com.petproject.despesas.Services.Auth;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.petproject.despesas.Exceptions.Exceptions.*;
import static com.petproject.despesas.Util.Utilities.*;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
public class AuthController implements AuthInterface{

    private final Auth auth;

    @Autowired
    public AuthController(AuthRepository repository) {
        this.auth = new Auth(repository);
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

            String sessionid = generateRandomToken();
            auth.saveSession(sessionid, input.getUsername());
            return ResponseEntity.ok()
                    .body(new LoginResponse(dbResponse.getStatusCode(), dbResponse.getStatusMessage(), dbResponse.getSessionId(), dbResponse.getId()));
        }
        return ResponseEntity.ok()
                .body(new LoginResponse(dbResponse.getStatusCode(), dbResponse.getStatusMessage(), null,-1));


    }
}
