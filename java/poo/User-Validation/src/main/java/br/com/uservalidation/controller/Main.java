package br.com.uservalidation.controller;

import br.com.uservalidation.services.ServiceUser;
import br.com.uservalidation.view.UserView;

public class Main {
    public static void main(String[] args) {
        UserView userView = new UserView();
        ServiceUser serviceUser = new ServiceUser(userView);

        userView.apresentacao();
        serviceUser.createUser();


    }
}
