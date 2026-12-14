
package br.com.uservalidation.validation;

import br.com.uservalidation.model.User;

public class PasswordValidation extends Validator implements Validation {

    @Override
    public boolean validacao(String entrada) {
        return entrada != null &&
                !entrada.isBlank() &&
                entrada.length() >= 8;
    }

    @Override
    public boolean validar(User user) {

        if (!validacao(user.getSenha())) {
            return false;
        }

        return proximo == null || proximo.validar(user);
    }
}
