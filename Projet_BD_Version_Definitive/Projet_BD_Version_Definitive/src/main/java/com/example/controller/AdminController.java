package com.example.controller;

import com.example.model.AchatAnnonce;
import com.example.model.Annonce;
import com.example.model.User;
import com.example.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // Route 1 : GET /api/admin/users
    @GetMapping("/users")
    public List<User> get_all_user() {
        return adminService.get_all_user();
    }

    // Route 2 : GET /api/admin/users/{id}/achats
    @GetMapping("/users/{id}/achats")
    public List<AchatAnnonce> get_purchase_user(@PathVariable Integer id) {
        return adminService.get_purchase_user(id);
    }

    // Route 3 : POST /api/admin/wallet/credit
    @PostMapping("/wallet/credit")
    public ResponseEntity<String> crediter_wallet(@RequestBody Map<String, Object> body) {
        Integer idUser = Integer.valueOf(body.get("idUser").toString());
        int montant = Integer.parseInt(body.get("montant").toString());
        String resultat = adminService.crediter_client(idUser, montant);
        if (resultat.startsWith("ERREUR")) {
            return ResponseEntity.badRequest().body(resultat);
        }
        return ResponseEntity.ok(resultat);
    }

    // Route 4 : GET /api/admin/annonces
    @GetMapping("/annonces")
    public List<Annonce> get_all_annonces() {
        return adminService.get_all_annonces();
    }
}
