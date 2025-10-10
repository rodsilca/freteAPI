package com.fretecorreios.freteapi.controllers;

import com.fretecorreios.freteapi.entities.FreteSimulations;
import com.fretecorreios.freteapi.entities.User;
import com.fretecorreios.freteapi.repositories.UserRepository;
import com.fretecorreios.freteapi.services.FreteService;
import com.fretecorreios.freteapi.services.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/frete")
public class FreteController {
    @Autowired
    private FreteService freteService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/simular")
    public ResponseEntity<?> simularFrete(@RequestParam String cepOrigem, @RequestParam String cepDestino, @RequestParam double peso, Authentication authentication){
        String username = authentication.getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        FreteSimulations simulations = freteService.calcularFrete(cepOrigem,cepDestino,peso,user);
        return ResponseEntity.ok(simulations);
    }

    @GetMapping("/historico")
    public ResponseEntity<?> listarFretes(Authentication authentication){
        String username = authentication.getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        List<FreteSimulations> simulations = freteService.listarPorUsuario(user);
        return ResponseEntity.ok(simulations);
    }

}
