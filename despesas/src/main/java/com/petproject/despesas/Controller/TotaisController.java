package com.petproject.despesas.Controller;

import com.petproject.despesas.Model.Requests.AddTotaisRequest;
import com.petproject.despesas.Model.Requests.DeleteTotaisRequest;
import com.petproject.despesas.Model.Requests.TotaisByUserRequest;
import com.petproject.despesas.Model.Requests.UpdateTotaisRequest;
import com.petproject.despesas.Model.Responses.AddTotaisResponse;
import com.petproject.despesas.Model.Responses.DeleteTotaisResponse;
import com.petproject.despesas.Model.Responses.TotaisByUserResponse;
import com.petproject.despesas.Model.Responses.UpdateTotaisResponse;
import com.petproject.despesas.Services.Totais;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.petproject.despesas.Exceptions.Exceptions.*;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
public class TotaisController implements TotaisInterface{

    @Autowired
    private final Totais totais;

    @Autowired
    public TotaisController(Totais totais) {
        this.totais = totais;
    }


    @PostMapping("/totais/byUser")
    @Override
    public ResponseEntity<TotaisByUserResponse> getTotaisByUser(HttpServletRequest request, HttpServletResponse response, TotaisByUserRequest input) {
      /*  if(isSessionInvalid(request))
            return ResponseEntity.ok()
                    .body(new TotaisByUserResponse(invalidSession));
*/

        return ResponseEntity.ok()
                    .body( totais.getTotaisByUser( input.getUsername()));
    }

    @PostMapping("/totais/addTotais")
    @Override
    public ResponseEntity<AddTotaisResponse> addTotais(HttpServletRequest request, HttpServletResponse response, @RequestBody AddTotaisRequest input) {
       if(input.getNome() == null || input.getValor() == null || input.getUsername() == null)
            return ResponseEntity.badRequest()
                    .body(new AddTotaisResponse(missingInputsException));

        return ResponseEntity.ok()
                .body( totais.addTotais(input.getUsername(), input.getNome(), input.getValor()));
    }

    @PostMapping("/totais/updateValorTotal")
    @Override
    public ResponseEntity<UpdateTotaisResponse> updateValorTotal(HttpServletRequest request, HttpServletResponse response,@RequestBody  UpdateTotaisRequest input) {
        if(input.getOldNome() == null){
            return ResponseEntity.badRequest()
                    .body(new UpdateTotaisResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body( totais.updateTotais(input.getUsername(), input.getOldNome(),input.getNewNome(), input.getValor()));
    }

    @PostMapping("/totais/subtractValorTotal")
    @Override
    public ResponseEntity<UpdateTotaisResponse> subtractValorTotal(HttpServletRequest request, HttpServletResponse response,@RequestBody  UpdateTotaisRequest input) {
        if(input.getOldNome() == null){
            return ResponseEntity.badRequest()
                    .body(new UpdateTotaisResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body( totais.subtractTotais(input.getUsername(), input.getOldNome(),input.getNewNome(), input.getValor()));
    }

    @PostMapping("/totais/changeValorTotal")
    @Override
    public ResponseEntity<UpdateTotaisResponse> changeValorTotal(HttpServletRequest request, HttpServletResponse response,@RequestBody  UpdateTotaisRequest input) {
        if(input.getOldNome() == null){
            return ResponseEntity.badRequest()
                    .body(new UpdateTotaisResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body( totais.changeTotais(input.getUsername(), input.getOldNome(),input.getNewNome(), input.getValor()));
    }

    @PostMapping("/totais/updateNomeTotal")
    @Override
    public ResponseEntity<UpdateTotaisResponse> updateNomeTotal(HttpServletRequest request, HttpServletResponse response,@RequestBody  UpdateTotaisRequest input) {
        if(input.getOldNome() == null){
            return ResponseEntity.badRequest()
                    .body(new UpdateTotaisResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body( totais.updateTotais(input.getUsername(),input.getOldNome(),input.getNewNome(), input.getValor()));
    }

    @PostMapping("/totais/deleteTotais")
    @Override
    public ResponseEntity<DeleteTotaisResponse> deleteTotais(HttpServletRequest request, HttpServletResponse response,@RequestBody  DeleteTotaisRequest input) {
        if(input.getName() == ""){
            return ResponseEntity.badRequest()
                    .body(new DeleteTotaisResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body( totais.deleteTotais( input.getUsername(), input.getName()));

    }
}
