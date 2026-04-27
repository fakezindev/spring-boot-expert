package com.fakezindev.arquiteturaspring;

import com.fakezindev.arquiteturaspring.todos.TodoEntity;
import com.fakezindev.arquiteturaspring.todos.TodoValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Lazy
@Component
@Scope("singleton")
public class BeanGerenciado {

    @Autowired
    private TodoValidator validator;

    @Autowired
    private AppProperties properties;

    @Autowired
    public BeanGerenciado(TodoValidator validator) {
        this.validator = validator;
        String variavel = properties.getVariavel();
        Integer valor1 = properties.getValor1();
    }

    public void utilizar() {
        var todo = new TodoEntity();
        validator.validar(todo);
    }

    @Autowired
    public void setValidator(TodoValidator validator) {
        this.validator = validator;
    }
}
