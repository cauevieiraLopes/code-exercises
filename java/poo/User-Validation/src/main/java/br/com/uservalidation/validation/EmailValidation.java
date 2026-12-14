
package br.com.uservalidation.validation;

import br.com.uservalidation.model.User;

public class EmailValidation extends Validator implements Validation {

    @Override
    public boolean validacao(String entrada) {

        if (entrada == null || entrada.isBlank()) {
            return false;
        }

        return entrada.matches(
                "^[A-Za-z0-9._%+-]+@gmail\\.com$"
        );
    }

    @Override
    public boolean validar(User user) {

        if (!validacao(user.getEmail())) {
            return false;
        }

        return proximo == null || proximo.validar(user);
    }
}
