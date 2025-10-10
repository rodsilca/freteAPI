package com.fretecorreios.freteapi.services;

import com.fretecorreios.freteapi.entities.FreteSimulations;
import com.fretecorreios.freteapi.entities.User;
import com.fretecorreios.freteapi.repositories.FreteSimulationsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FreteService {
    @Autowired
    private FreteSimulationsRepository freteSimulationsRepository;

    public FreteSimulations calcularFrete(String cepOrigem, String cepDestino, double peso, User user){
        double distanciaSimulada = Math.abs(cepDestino.hashCode() - cepOrigem.hashCode()) %1000;
        double valorFrete = 10 + (peso *2) + (distanciaSimulada /100);

        FreteSimulations simulacao = new FreteSimulations();
        simulacao.setCepOrigem(cepOrigem);
        simulacao.setCepDestino(cepDestino);
        simulacao.setPeso(peso);
        simulacao.setValorFrete(valorFrete);
        simulacao.setDataSimulacao(LocalDateTime.now());
        simulacao.setUser(user);

        return freteSimulationsRepository.save(simulacao);
    }

    public List<FreteSimulations> listarPorUsuario(User user){
        return  freteSimulationsRepository.findByUser(user);
    }
}
