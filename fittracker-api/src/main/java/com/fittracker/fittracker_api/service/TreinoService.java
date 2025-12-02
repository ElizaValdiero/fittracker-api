package com.fittracker.fittracker_api.service;


import com.fittracker.fittracker_api.entity.Treino;
import com.fittracker.fittracker_api.entity.StatusTreino;
import com.fittracker.fittracker_api.repository.TreinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TreinoService {

    @Autowired
    private TreinoRepository treinoRepository;

    public Treino criarTreino(Treino treino) {
        return treinoRepository.save(treino);
    }

    public List<Treino> listarTodos() {
        return treinoRepository.findAll();
    }

    public Optional<Treino> obterPorId(Long id) {
        return treinoRepository.findById(id);
    }

    public List<Treino> obterPorStatus(StatusTreino status) {
        return treinoRepository.findByStatus(status);
    }

    public Treino atualizarTreino(Long id, Treino treinoAtualizado) {
        Optional<Treino> treino = treinoRepository.findById(id);
        if (treino.isPresent()) {
            Treino t = treino.get();
            t.setNome(treinoAtualizado.getNome());
            t.setExercicios(treinoAtualizado.getExercicios());
            t.setNumeroSeries(treinoAtualizado.getNumeroSeries());
            t.setRepeticoes(treinoAtualizado.getRepeticoes());
            t.setDescansoSegundos(treinoAtualizado.getDescansoSegundos());
            t.setDataVencimento(treinoAtualizado.getDataVencimento());
            return treinoRepository.save(t);
        }
        return null;
    }

    public Treino atualizarStatus(Long id, StatusTreino novoStatus) {
        Optional<Treino> treino = treinoRepository.findById(id);
        if (treino.isPresent()) {
            Treino t = treino.get();
            t.setStatus(novoStatus);
            return treinoRepository.save(t);
        }
        return null;
    }

    public void deletarTreino(Long id) {
        treinoRepository.deleteById(id);
    }
}