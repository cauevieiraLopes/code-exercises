package br.com.uservalidation.services;

import br.com.uservalidation.model.User;
import br.com.uservalidation.validation.EmailValidation;
import br.com.uservalidation.validation.NameValidation;
import br.com.uservalidation.validation.PasswordValidation;
import br.com.uservalidation.view.UserView;

public class ServiceUser {

    private final UserView userView;

    //Declaração da classe de exibição e leitura no terminal
    //Evita de chamar o objeto várias vezes
    public ServiceUser(UserView userView) {
        this.userView = userView;
    }

    public void createUser() {
        String name = userView.getNameUser();
        String email = userView.getEmailUser();
        String password = userView.getPasswordUser();

        User user = new User(name, email, password);

        validarUsuario(user);
    }

    public void validarUsuario(User user) {

        NameValidation nome = new NameValidation();
        EmailValidation email = new EmailValidation();
        PasswordValidation senha = new PasswordValidation();

        nome.definirProximo(email)
                .definirProximo(senha);

        boolean usuarioValido = nome.validar(user);

        resultado(user, usuarioValido);
    }

    public void resultado(User user, boolean usuarioValido) {
        userView.exibicaoResultado(user, usuarioValido);
    }
}