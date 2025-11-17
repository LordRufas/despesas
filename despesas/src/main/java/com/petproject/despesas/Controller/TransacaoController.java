package com.petproject.despesas.Controller;

import com.petproject.despesas.Model.Requests.createTransacaoRequest;
import com.petproject.despesas.Model.Requests.deleteTransacaoRequest;
import com.petproject.despesas.Model.Requests.getTransacaoRequest;
import com.petproject.despesas.Model.Requests.updateTransacaoRequest;
import com.petproject.despesas.Model.Responses.createTransacaoResponse;
import com.petproject.despesas.Model.Responses.deleteTransacaoResponse;
import com.petproject.despesas.Model.Responses.getTransacaoResponse;
import com.petproject.despesas.Model.Responses.updateTransacaoResponse;
import com.petproject.despesas.Services.Transacao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import static com.petproject.despesas.Exceptions.Exceptions.missingInputsException;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
public class TransacaoController implements TransacaoInterface{

    public Transacao transacao;

    @Autowired
    public TransacaoController(Transacao transacao) {
        this.transacao = transacao;
    }


    @Override
    public ResponseEntity<getTransacaoResponse> getTransacaoByUser(HttpServletRequest request, HttpServletResponse response,@RequestBody getTransacaoRequest input) {
        if(input.getUserId() == 0){
            return ResponseEntity.badRequest()
                    .body(new getTransacaoResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body(transacao.getTransacaoByUser(input.getUserId(), input.isReceita()));
    }

    @Override
    public ResponseEntity<updateTransacaoResponse> updateTrancacao(HttpServletRequest request, HttpServletResponse response,@RequestBody updateTransacaoRequest input) {
        if(input.getId() == 0 || input.getDate() == null || input.getTypeId() == 0 || input.getValue() == 0 ){
            return ResponseEntity.badRequest()
                    .body(new updateTransacaoResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body(transacao.updateTrancacao(input.getId() ,input.getDate() ,input.getTypeId() ,input.getValue() , input.isReceita()));
    }

    @Override
    public ResponseEntity<deleteTransacaoResponse> deleteTransacao(HttpServletRequest request, HttpServletResponse response,@RequestBody deleteTransacaoRequest input) {
        if(input.getId() == 0){
            return ResponseEntity.badRequest()
                    .body(new deleteTransacaoResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body(transacao.deleteTransacao(input.getId(), input.isReceita()));
    }

    @Override
    public ResponseEntity<createTransacaoResponse> createTransacao(HttpServletRequest request, HttpServletResponse response,@RequestBody createTransacaoRequest input) {
        if(input.getUserId() == 0 || input.getDate() == null || input.getTypeId() == 0 || input.getValue() == 0){
            return ResponseEntity.badRequest()
                    .body(new createTransacaoResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body(transacao.createTransacao(input.getUserId() ,input.getDate() ,input.getTypeId() ,input.getValue() , input.isReceita()));
    }
}
