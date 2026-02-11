package br.edu.ifpb.padroes.atv1.streamflix.storage;

import br.edu.ifpb.padroes.atv1.streamflix.services.AWSS3Service;

public class AwsS3StorageAdapter implements VideoStorage {
    private final AWSS3Service s3;

    public AwsS3StorageAdapter(AWSS3Service s3) {
        this.s3 = s3;
    }

    @Override
    public byte[] download(String container, String key) {
        return s3.downloadFromS3(container, key);
    }

    @Override
    public void upload(String container, String key, byte[] data) {
        s3.uploadToS3(container, key, data);
    }
}
