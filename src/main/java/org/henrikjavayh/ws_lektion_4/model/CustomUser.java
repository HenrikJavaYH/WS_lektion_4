package org.henrikjavayh.ws_lektion_4.model;

public record CustomUser(


        int id,
        String username,
        String password,
        boolean accountEnabled
) {


}
