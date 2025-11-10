package com.petproject.despesas.Controller;

import com.petproject.despesas.Exceptions.Response;
import com.petproject.despesas.Repository.AuthRepository;
import com.petproject.despesas.Services.Auth;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import static com.petproject.despesas.Util.Utilities.createJsonResponse;

@RestController
@CrossOrigin(origins = "*")
public class AuthController implements AuthInterface{

    private Auth auth;

    @Autowired
    public AuthController(AuthRepository repository) {
        this.auth = new Auth(repository);
    }

    @GetMapping("/doLogin")
    @Override
    public String doLogin(String username, String password) {
        if (username == null || password == null) {
            return createJsonResponse("400", "Username or password is null");
        }

        Response response = auth.doLogin(username, password);

        return createJsonResponse(String.valueOf(response.getCode()), response.getMessage());

    }
}
