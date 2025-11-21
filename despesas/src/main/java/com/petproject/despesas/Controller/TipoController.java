package com.petproject.despesas.Controller;

import com.petproject.despesas.Model.Requests.addTipoRequest;
import com.petproject.despesas.Model.Requests.deleteTipoRequest;
import com.petproject.despesas.Model.Requests.getTipoRequest;
import com.petproject.despesas.Model.Requests.updateTipoRequest;
import com.petproject.despesas.Model.Responses.addTipoResponse;
import com.petproject.despesas.Model.Responses.deleteTipoResponse;
import com.petproject.despesas.Model.Responses.getTipoResponse;
import com.petproject.despesas.Model.Responses.updateTipoResponse;
import com.petproject.despesas.Services.Tipo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import static com.petproject.despesas.Exceptions.Exceptions.missingInputsException;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
public class TipoController {

    @Autowired
    private Tipo tipo;

    @Autowired
    public TipoController(Tipo tipo) {
        this.tipo = tipo;
    }

    @GetMapping("tipo/get")
    public ResponseEntity<getTipoResponse> getTipo(HttpServletRequest request, HttpServletResponse response, @RequestBody getTipoRequest input){
        if(input.getUsername() == null)
            return ResponseEntity.badRequest()
                    .body(new getTipoResponse(missingInputsException));
        return ResponseEntity.ok()
                .body(tipo.getTipo(input.getUsername()));
    }

    @PostMapping("tipo/add")
    public ResponseEntity<addTipoResponse> addTipo(HttpServletRequest request, HttpServletResponse response, @RequestBody addTipoRequest input){
        if(input.getNome() == null)
            return ResponseEntity.badRequest()
                    .body(new addTipoResponse(missingInputsException));
        return ResponseEntity.ok()
                .body(tipo.addTipo(input.getUsername(), input.getNome()));
    }

    @PostMapping("tipo/update")
    public ResponseEntity<updateTipoResponse> updateTipo(HttpServletRequest request, HttpServletResponse response, @RequestBody updateTipoRequest input){
        if(input.getOldName() == null || input.getNewName() == null)
            return ResponseEntity.badRequest()
                    .body(new updateTipoResponse(missingInputsException));
        return ResponseEntity.ok()
                .body(tipo.updateTipo(input.getUsername(),input.getId(), input.getOldName(), input.getNewName()));
    }

    @PostMapping("tipo/delete")
    public ResponseEntity<deleteTipoResponse> deleteTipo(HttpServletRequest request, HttpServletResponse response, @RequestBody deleteTipoRequest input){
        if(input.getNome() == null)
            return ResponseEntity.badRequest()
                    .body(new deleteTipoResponse(missingInputsException));
        return ResponseEntity.ok()
                .body(tipo.deleteTipo(input.getId(),input.getUsername(),input.getNome()));
    }




}
