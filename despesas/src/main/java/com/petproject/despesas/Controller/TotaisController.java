package com.petproject.despesas.Controller;

import com.petproject.despesas.Exceptions.Exceptions;
import com.petproject.despesas.Model.Requests.TotaisByUserRequest;
import com.petproject.despesas.Model.Responses.TotaisByUserResponse;
import com.petproject.despesas.Services.Totais;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.petproject.despesas.Exceptions.Exceptions.*;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
public class TotaisController implements TotaisInterface{

    private final Totais totais;

    @Autowired
    public TotaisController(Totais totais) {
        this.totais = totais;
    }


    @GetMapping("/totais/byUser")
    @Override
    public ResponseEntity<TotaisByUserResponse> getTotaisByUser(HttpServletRequest request, HttpServletResponse response, TotaisByUserRequest input) {
      /*  if(isSessionInvalid(request))
            return ResponseEntity.ok()
                    .body(new TotaisByUserResponse(invalidSession));
*/
        if(input.getUser_id() == 0)
            return ResponseEntity.ok()
                    .body(new TotaisByUserResponse(missingInputsException));

        return ResponseEntity.ok()
                    .body( totais.getTotaisByUser(input.getUser_id()));
    }

    @Override
    public ResponseEntity<TotaisByUserResponse> addTotais(HttpServletRequest request, HttpServletResponse response, TotaisByUserRequest input) {
        return null;
    }

    @Override
    public ResponseEntity<TotaisByUserResponse> updateTotais(HttpServletRequest request, HttpServletResponse response, TotaisByUserRequest input) {
        return null;
    }

    @Override
    public ResponseEntity<TotaisByUserResponse> deleteTotais(HttpServletRequest request, HttpServletResponse response, TotaisByUserRequest input) {
        return null;
    }


    private boolean isSessionInvalid(HttpServletRequest request){
        if(request.getAttribute("sessionId") == null)
            return true;
        else {
            //TODO
            return false;
        }
    }
}
