package api.example.apibackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import api.example.apibackend.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
