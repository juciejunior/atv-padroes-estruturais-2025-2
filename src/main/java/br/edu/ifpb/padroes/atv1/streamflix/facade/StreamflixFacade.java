package br.edu.ifpb.padroes.atv1.streamflix.facade;

import br.edu.ifpb.padroes.atv1.streamflix.Video;
import br.edu.ifpb.padroes.atv1.streamflix.auth.AuthenticationService;
import br.edu.ifpb.padroes.atv1.streamflix.converter.VideoConverter;
import br.edu.ifpb.padroes.atv1.streamflix.storage.VideoStorage;
import br.edu.ifpb.padroes.atv1.streamflix.stream.StreamingService;
import br.edu.ifpb.padroes.atv1.streamflix.subtitle.SubtitleService;

public class StreamflixFacade {

    private final AuthenticationService auth;
    private final VideoStorage storage;
    private final VideoConverter converter;
    private final SubtitleService subtitles;
    private final StreamingService streaming;

    public StreamflixFacade(VideoStorage storage) {
        this.auth = new AuthenticationService();
        this.storage = storage;
        this.converter = new VideoConverter();
        this.subtitles = new SubtitleService();
        this.streaming = new StreamingService();
    }

    public Video watchVideo(String userId, String token, String container, String videoId, String format, String language) {
        if (!auth.authenticate(userId, token)) {
            throw new SecurityException("User not authenticated");
        }

        byte[] rawVideo = storage.download(container, videoId);
        byte[] convertedVideo = converter.convert(rawVideo, format);

        String subs = subtitles.getSubtitles(videoId, language);
        System.out.println("Loaded subtitles: " + subs);

        Video video = new Video(videoId, "Movie Title", convertedVideo);
        video.play();
        streaming.startStream(convertedVideo);
        return video;
    }
}
