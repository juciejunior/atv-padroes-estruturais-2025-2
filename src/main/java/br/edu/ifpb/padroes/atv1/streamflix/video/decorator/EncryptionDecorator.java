package br.edu.ifpb.padroes.atv1.streamflix.video.decorator;

import br.edu.ifpb.padroes.atv1.streamflix.video.VideoComponent;

public class EncryptionDecorator extends VideoDecorator {
    public EncryptionDecorator(VideoComponent wrappee) {
        super(wrappee);
    }

    @Override
    public void play() {
        super.play();
        System.out.println("[Premium] Encrypting video stream...");
    }
}
