package br.edu.ifpb.padroes.atv1.streamflix.video.decorator;

import br.edu.ifpb.padroes.atv1.streamflix.video.VideoComponent;

public abstract class VideoDecorator implements VideoComponent {
    protected final VideoComponent wrappee;

    protected VideoDecorator(VideoComponent wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public void play() {
        wrappee.play();
    }
}
