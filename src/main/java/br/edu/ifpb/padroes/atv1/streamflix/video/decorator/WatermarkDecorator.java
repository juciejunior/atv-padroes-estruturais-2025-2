package br.edu.ifpb.padroes.atv1.streamflix.video.decorator;

import br.edu.ifpb.padroes.atv1.streamflix.video.VideoComponent;

public class WatermarkDecorator extends VideoDecorator {
    public WatermarkDecorator(VideoComponent wrappee) {
        super(wrappee);
    }

    @Override
    public void play() {
        super.play();
        System.out.println("[Premium] Applying watermark...");
    }
}
