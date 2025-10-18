package api.example.apibackend.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import api.example.apibackend.model.Tarefa;
import api.example.apibackend.repository.TarefaRepository;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaRepository repository;

    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    // Listar todas as tarefas
    @GetMapping
    public List<Tarefa> listar() {
        return repository.findAll();
    }

    // Buscar tarefa por ID
    @GetMapping("/{id}")
    public Tarefa buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com o ID: " + id));
    }

    // Criar nova tarefa
    @PostMapping
    public Tarefa criar(@RequestBody Tarefa tarefa) {
        return repository.save(tarefa);
    }

    // Atualizar tarefa existente
    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @RequestBody Tarefa tarefa) {
        Tarefa existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com o ID: " + id));

        existente.setNomeDaTarefa(tarefa.getNomeDaTarefa());
        existente.setResponsavelPelaTarefa(tarefa.getResponsavelPelaTarefa());
        existente.setDataEntrega(tarefa.getDataEntrega());

        return repository.save(existente);
    }

    // Deletar tarefa por ID
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
