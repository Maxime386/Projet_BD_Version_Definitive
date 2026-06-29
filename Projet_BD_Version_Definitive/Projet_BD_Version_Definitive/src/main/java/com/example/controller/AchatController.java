package com.example.controller;

import com.example.DTO.AchatRequest;
import com.example.service.AchatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/achats")
@CrossOrigin(origins = "*")
public class AchatController {

    @Autowired
    private AchatService achatService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> effectuerAchat(@RequestBody AchatRequest request) {
        Map<String, Object> response = new HashMap<>();
        try {
            achatService.validerAchat(request); //appelle l'achat service pour vérifier que tout est bon
            response.put("success", true);
            response.put("message", "Félicitations, l'achat a été validé avec succès !");
            return ResponseEntity.ok(response);
        } catch (IllegalStateException | IllegalArgumentException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Une erreur interne est survenue. Veuillez réessayer plus tard.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
