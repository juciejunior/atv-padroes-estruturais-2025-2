package br.edu.ifpb.padroes.atv1.streamflix;

import br.edu.ifpb.padroes.atv1.streamflix.facade.StreamflixFacade;
import br.edu.ifpb.padroes.atv1.streamflix.services.AWSS3Service;
import br.edu.ifpb.padroes.atv1.streamflix.services.GoogleCloudStorage;
import br.edu.ifpb.padroes.atv1.streamflix.storage.AwsS3StorageAdapter;
import br.edu.ifpb.padroes.atv1.streamflix.storage.GoogleCloudStorageAdapter;
import br.edu.ifpb.padroes.atv1.streamflix.storage.VideoStorage;
import br.edu.ifpb.padroes.atv1.streamflix.storage.CachingVideoStorageProxy;

import br.edu.ifpb.padroes.atv1.streamflix.video.VideoComponent;
import br.edu.ifpb.padroes.atv1.streamflix.video.decorator.WatermarkDecorator;
import br.edu.ifpb.padroes.atv1.streamflix.video.decorator.AnalyticsDecorator;
import br.edu.ifpb.padroes.atv1.streamflix.video.decorator.EncryptionDecorator;

public class Main {

    public static void main(String[] args) {
        String userId = "user123";
        String token = "token-ok";
        String videoId = "video-001";

        // Q1 e Q2 — Adapter + Facade (AWS)
        System.out.println("\n--- Q1/Q2: Watching with AWS Adapter ---");
        VideoStorage aws = new AwsS3StorageAdapter(new AWSS3Service());
        StreamflixFacade facadeAws = new StreamflixFacade(aws);
        Video video = facadeAws.watchVideo(userId, token, "videos-bucket", videoId, "MP4", "pt-BR");

        // Q1 e Q2 — Adapter + Facade (Google Cloud)
        System.out.println("\n--- Q1/Q2: Watching with Google Cloud Adapter ---");
        VideoStorage gcs = new GoogleCloudStorageAdapter(new GoogleCloudStorage());
        StreamflixFacade facadeGcs = new StreamflixFacade(gcs);
        facadeGcs.watchVideo(userId, token, "my-project", "video-XYZ", "MP4", "pt-BR");

        // Q3 — Decorator
        System.out.println("\n--- Q3: Premium Video Decorators ---");
        VideoComponent premium =
                new EncryptionDecorator(
                        new AnalyticsDecorator(
                                new WatermarkDecorator(video)
                        )
                );
        premium.play();

        // Q4 — Proxy (cache)
        System.out.println("\n--- Q4: Proxy Cache Test ---");
        VideoStorage cachedAws =
                new CachingVideoStorageProxy(new AwsS3StorageAdapter(new AWSS3Service()));
        StreamflixFacade facadeCached = new StreamflixFacade(cachedAws);

        facadeCached.watchVideo(userId, token, "videos-bucket", "video-cache", "MP4", "pt-BR");
        facadeCached.watchVideo(userId, token, "videos-bucket", "video-cache", "MP4", "pt-BR");
    }
}
