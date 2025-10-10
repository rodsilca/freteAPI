package com.fretecorreios.freteapi.repositories;

import com.fretecorreios.freteapi.entities.FreteSimulations;
import com.fretecorreios.freteapi.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FreteSimulationsRepository extends JpaRepository<FreteSimulations,Long> {
    List<FreteSimulations> findByUser(User user);
}
