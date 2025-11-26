package com.petproject.despesas.Controller;

import com.petproject.despesas.Model.Requests.CreateTransacaoRequest;
import com.petproject.despesas.Model.Requests.DeleteTransacaoRequest;
import com.petproject.despesas.Model.Requests.GetTransacaoRequest;
import com.petproject.despesas.Model.Requests.UpdateTransacaoRequest;
import com.petproject.despesas.Model.Responses.createTransacaoResponse;
import com.petproject.despesas.Model.Responses.deleteTransacaoResponse;
import com.petproject.despesas.Model.Responses.getTransacaoResponse;
import com.petproject.despesas.Model.Responses.updateTransacaoResponse;
import com.petproject.despesas.Services.Transacao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.petproject.despesas.Exceptions.Exceptions.missingInputsException;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
public class TransacaoController implements TransacaoInterface{

    @Autowired
    public Transacao transacao;

    @Autowired
    public TransacaoController(Transacao transacao) {
        this.transacao = transacao;
    }


    @GetMapping("/transacao/byUser")
    @Override
    public ResponseEntity<getTransacaoResponse> getTransacaoByUser(HttpServletRequest request, HttpServletResponse response,@RequestBody GetTransacaoRequest input) {
        if(input.getUserId() == 0 || input.getUsername() == null){
            return ResponseEntity.badRequest()
                    .body(new getTransacaoResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body(transacao.getTransacaoByUser(input.getUserId(),input.getUsername(), input.isReceita()));
    }

    @PostMapping("/transacao/updateTransacao")
    @Override
    public ResponseEntity<updateTransacaoResponse> updateTrancacao(HttpServletRequest request, HttpServletResponse response,@RequestBody UpdateTransacaoRequest input) {
        return ResponseEntity.ok()
                .body(transacao.updateTrancacao(input.getId(),input.getDate() ,input.getTypeId() ,input.getValue() , input.isReceita()));
    }

    @PostMapping("/transacao/updateTransacao/valor")
    @Override
    public ResponseEntity<updateTransacaoResponse> updateTrancacaoValor(HttpServletRequest request, HttpServletResponse response,@RequestBody UpdateTransacaoRequest input) {
        return ResponseEntity.ok()
                .body(transacao.updateTrancacaoByValor(input.getUsername(),input.getTipo(), input.getDate(),input.getValue(), input.getTotal(), input.getNewValor() , input.isReceita()));
    }

    @PostMapping("/transacao/updateTransacao/data")
    @Override
    public ResponseEntity<updateTransacaoResponse> updateTrancacaoData(HttpServletRequest request, HttpServletResponse response,@RequestBody UpdateTransacaoRequest input) {
        return ResponseEntity.ok()
                .body(transacao.updateTrancacaoByData(input.getUsername(),input.getTipo(), input.getDate(),input.getValue(), input.getTotal(), input.getNewDate() , input.isReceita()));
    }

    @PostMapping("/transacao/updateTransacao/nome")
    @Override
    public ResponseEntity<updateTransacaoResponse> updateTrancacaoNome(HttpServletRequest request, HttpServletResponse response,@RequestBody UpdateTransacaoRequest input) {
        return ResponseEntity.ok()
                .body(transacao.updateTrancacaoByNome(input.getUsername(),input.getTipo(), input.getDate(),input.getValue(), input.getTotal(), input.getNewNome() , input.isReceita()));
    }

    @PostMapping("/transacao/updateTransacao/total")
    @Override
    public ResponseEntity<updateTransacaoResponse> updateTrancacaoTotal(HttpServletRequest request, HttpServletResponse response,@RequestBody UpdateTransacaoRequest input) {
        return ResponseEntity.ok()
                .body(transacao.updateTrancacaoByTotal(input.getUsername(),input.getTipo(), input.getDate(),input.getValue(), input.getTotal(), input.getNewTotal() , input.isReceita()));
    }

    @PostMapping("/transacao/deleteTransacao")
    @Override
    public ResponseEntity<deleteTransacaoResponse> deleteTransacao(HttpServletRequest request, HttpServletResponse response,@RequestBody DeleteTransacaoRequest input) {
        return ResponseEntity.ok()
                .body(transacao.deleteTransacao(input.getId(),input.getUsername(),input.getName(), input.getData(), input.getValor(), input.getTotal(), input.isReceita()));
    }

    @PostMapping("/transacao/createTransacao")
    @Override
    public ResponseEntity<createTransacaoResponse> createTransacao(HttpServletRequest request, HttpServletResponse response,@RequestBody CreateTransacaoRequest input) {
        return ResponseEntity.ok()
                .body(transacao.createTransacao(input.getUserId() ,input.getUsername(),input.getDate() ,input.getTypeId(), input.getNome() ,input.getValue(), input.getTotal() , input.isReceita()));
    }

}
