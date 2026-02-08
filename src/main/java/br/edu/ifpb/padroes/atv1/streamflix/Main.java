package br.edu.ifpb.padroes.atv1.streamflix;

import br.edu.ifpb.padroes.atv1.streamflix.facade.StreamflixFacade;
import br.edu.ifpb.padroes.atv1.streamflix.services.AWSS3Service;
import br.edu.ifpb.padroes.atv1.streamflix.services.GoogleCloudStorage;
import br.edu.ifpb.padroes.atv1.streamflix.storage.AwsS3StorageAdapter;
import br.edu.ifpb.padroes.atv1.streamflix.storage.GoogleCloudStorageAdapter;
import br.edu.ifpb.padroes.atv1.streamflix.storage.VideoStorage;

public class Main {

    public static void main(String[] args) {
        String userId = "user123";
        String token = "token-ok";
        String videoId = "video-001";

        // Teste 1: Adapter AWS + Facade
        System.out.println("\n--- Watching with AWS Adapter ---");
        VideoStorage aws = new AwsS3StorageAdapter(new AWSS3Service());
        StreamflixFacade facadeAws = new StreamflixFacade(aws);
        facadeAws.watchVideo(userId, token, "videos-bucket", videoId, "MP4", "pt-BR");

        // Teste 2: Adapter Google + Facade (mesmo fluxo, sem duplicar código no cliente)
        System.out.println("\n--- Watching with Google Cloud Adapter ---");
        VideoStorage gcs = new GoogleCloudStorageAdapter(new GoogleCloudStorage());
        StreamflixFacade facadeGcs = new StreamflixFacade(gcs);
        facadeGcs.watchVideo(userId, token, "my-project", "video-XYZ", "MP4", "pt-BR");
        
    }
}
