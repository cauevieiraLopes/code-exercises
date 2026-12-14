package br.com.uservalidation.validation;

import br.com.uservalidation.model.User;

public abstract class Validator {

    protected Validator proximo;

    public Validator definirProximo(Validator proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public abstract boolean validar(User user);
}
