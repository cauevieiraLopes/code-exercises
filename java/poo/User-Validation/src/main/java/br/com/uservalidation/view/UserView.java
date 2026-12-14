package br.com.uservalidation.view;

import br.com.uservalidation.model.User;

import java.util.Scanner;

public class UserView {
    private final Scanner sc = new Scanner(System.in);

    public void apresentacao() {
        System.out.println("===== CRIAÇÃO DE USUÁRIO ");
    }

    public String getNameUser() {
        System.out.print("Nome: ");
        return sc.nextLine().trim().toUpperCase().replaceAll("\\s+", " ");
    }

    public String getEmailUser() {
        System.out.print("E-mail: ");
        return sc.nextLine().trim().toLowerCase().replaceAll("\\s+", " ");
    }

    public String getPasswordUser() {
        System.out.print("Senha: ");
        return sc.nextLine().trim().replaceAll("\\s+", " ");
    }

    public void exibicaoResultado(User user, boolean usuarioValido) {
        StringBuilder builder = new StringBuilder();

        if (usuarioValido) {
            builder.append("\n===== Conta criada com sucesso! =====\n");

        }else {
            builder.append("\n===== Ocorreu um erro na criação da conta! =====\n");
        }

        System.out.print(builder);
        builder.delete(0,builder.length());

        if (usuarioValido) {
            confirmacaoUsuario(user);
        }
    }

    public void confirmacaoUsuario(User user) {
        String email, senha;
        StringBuilder builder = new StringBuilder();

        System.out.print("E-mail: ");
        email = sc.nextLine().toLowerCase().trim();

        System.out.print("Senha: ");
        senha = sc.nextLine().trim();

        if (email.equals(user.getEmail()) && senha.equals(user.getSenha())) {
            builder.append("\nInformações da conta").append("\nNome: ").append(user.getNome())
                    .append("\nE-mail: ").append(user.getEmail()).append("\nSenha: ").append(user.getSenha());

            System.out.print(builder);
        } else {
            System.out.println("Senha ou E-mail incorreto!");
            confirmacaoUsuario(user);
        }
    }
}
