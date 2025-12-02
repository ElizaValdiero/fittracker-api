package com.fittracker.fittracker_api.repository;

import com.fittracker.fittracker_api.entity.Treino;
import com.fittracker.fittracker_api.entity.StatusTreino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface TreinoRepository extends JpaRepository<Treino, Long> {
    List<Treino> findByStatus(StatusTreino status);
    Optional<Treino> findById(Long id);
}

