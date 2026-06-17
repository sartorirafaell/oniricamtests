package com.oniricam.data.factory;

import com.oniricam.model.SubscribersModel;
import java.util.UUID;

public class SubscriberDataFactory {
    public static SubscribersModel criarAssinanteValido() {
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        return new SubscribersModel(
                "teste" + uniqueId + "@email.com",
                "Nome" + uniqueId,
                "Sobrenome" + uniqueId
        );
    }
    public static SubscribersModel criarAssinanteSemEmail() {
        return new SubscribersModel(null, "Nome", "Sobrenome");
    }
    public static SubscribersModel criarAssinanteEmailInvalido() {
        return new SubscribersModel("email-invalido", "Nome", "Sobrenome");
    }
    public static SubscribersModel criarAssinanteCamposVazios() {
        return new SubscribersModel("", "", "");
    }
}