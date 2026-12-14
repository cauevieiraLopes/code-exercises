
package br.com.uservalidation.validation;

import br.com.uservalidation.model.User;

public class NameValidation extends Validator implements Validation {

    @Override
    public boolean validacao(String entrada) {
        return entrada != null && !entrada.isBlank();
    }

    @Override
    public boolean validar(User user) {

        if (!validacao(user.getNome())) {
            return false;
        }

        return proximo == null || proximo.validar(user);
    }
}
