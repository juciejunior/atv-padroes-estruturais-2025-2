package br.edu.ifpb.padroes.atv1.streamflix;

import br.edu.ifpb.padroes.atv1.streamflix.facade.StreamflixFacade;
import br.edu.ifpb.padroes.atv1.streamflix.storage.VideoStorage;

public class StreamflixClient {

    private final StreamflixFacade facade;
    private final String container;

    public StreamflixClient(VideoStorage storage, String container) {
        this.facade = new StreamflixFacade(storage);
        this.container = container;
    }

    public void watchVideo(String userId, String token, String videoId) {
        facade.watchVideo(userId, token, container, videoId, "MP4", "pt-BR");
    }
}
