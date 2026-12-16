package com.jproject.todolist;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    @Autowired
    private TarefaRepository tarefaRepository;

    // Get data from the database with http get request
    @GetMapping
    // Filter tasks by completion status using a query parameter
    public List<Tarefa> listarTarefas(@RequestParam(required = false) Boolean concluida){
        if (concluida != null) {
        return tarefaRepository.findByConcluida(concluida);
        } else {
        return tarefaRepository.findAll();
        }}
    


    // Insert data into the database with http post request
    @PostMapping
    public Tarefa criarTarefa(@Valid @RequestBody Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    // Update data in the database with http put request
    @PutMapping("/{id}")
    public Tarefa atualizarTarefa(@PathVariable Long id, @Valid @RequestBody Tarefa tarefaAtualizada) {
        Tarefa tarefaExistente = tarefaRepository.findById(id).orElseThrow(() -> new TarefaNaoEncontradaException("Tarefa não encontrada com o ID: " + id));
        tarefaExistente.setTitulo(tarefaAtualizada.getTitulo());
        tarefaExistente.setDescricao(tarefaAtualizada.getDescricao());
        tarefaExistente.setConcluida(tarefaAtualizada.isConcluida());
        return tarefaRepository.save(tarefaExistente);
    }

    // Delete data from the database with http delete request
    @DeleteMapping("/{id}")
    public void deletarTarefa(@PathVariable Long id) {
        if (tarefaRepository.existsById(id)){
            tarefaRepository.deleteById(id);
        } else {
            throw new TarefaNaoEncontradaException("Tarefa não encontrada com o ID: " + id);
        }}

}
