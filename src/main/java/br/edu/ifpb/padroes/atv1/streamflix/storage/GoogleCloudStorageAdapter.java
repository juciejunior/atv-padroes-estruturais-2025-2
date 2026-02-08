package br.edu.ifpb.padroes.atv1.streamflix.storage;

import br.edu.ifpb.padroes.atv1.streamflix.services.GoogleCloudStorage;

public class GoogleCloudStorageAdapter implements VideoStorage {
    private final GoogleCloudStorage gcs;

    public GoogleCloudStorageAdapter(GoogleCloudStorage gcs) {
        this.gcs = gcs;
    }

    @Override
    public byte[] download(String container, String key) {
        return gcs.retrieveFile(container, key);
    }

    @Override
    public void upload(String container, String key, byte[] data) {
        gcs.storeFile(container, key, data);
    }
}
