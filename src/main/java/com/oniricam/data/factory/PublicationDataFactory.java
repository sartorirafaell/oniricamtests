package com.oniricam.data.factory;

import com.oniricam.model.PublicationsModel;
import java.util.UUID;

public class PublicationDataFactory {

    public static PublicationsModel criarPublicacaoValida() {
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        return new PublicationsModel(
                "Título da Publicação " + uniqueId,
                "https://conteudo.com/artigo-" + uniqueId,
                "https://imagem.com/banner" + uniqueId + ".jpg"
        );
    }
    public static PublicationsModel criarPublicacaoSemTitulo() {
        return new PublicationsModel(null, "https://conteudo.com/artigo", "https://imagem.com/banner.jpg");
    }
    public static PublicationsModel criarPublicacaoCamposVazios() {
        return new PublicationsModel("", "", "");
    }
}