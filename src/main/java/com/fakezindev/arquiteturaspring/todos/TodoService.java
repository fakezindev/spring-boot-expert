package com.fakezindev.arquiteturaspring.todos;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

@Service
public class TodoService {


    private TodoRepository todoRepository;
    private TodoValidator validator;
    private MailSender mailSender;

    public TodoService(TodoRepository todoRepository, TodoValidator validator, MailSender mailSender) {
        this.validator = validator;
        this.mailSender = mailSender;
        this.todoRepository = todoRepository;
    }

    public TodoEntity salvar(TodoEntity novoTodo) {
        validator.validar(novoTodo);
        return todoRepository.save(novoTodo);
    }

    public void atualizarStatus(TodoEntity todo) {
        todoRepository.save(todo);
        String status = todo.getConcluido() == Boolean.TRUE ? "Concluido": "Não concluído";
        mailSender.enviar("Todo " + todo.getDescricao() + "foi atualizado para " + status);

    }

    public TodoEntity buscarPorId(@PathVariable("id") Integer id) {
        return todoRepository.findById(id).orElse(null);
    }
}
