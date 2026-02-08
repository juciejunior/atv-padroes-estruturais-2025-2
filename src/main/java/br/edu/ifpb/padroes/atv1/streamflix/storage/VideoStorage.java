package br.edu.ifpb.padroes.atv1.streamflix.storage;

public interface VideoStorage {
    byte[] download(String container, String key);
    void upload(String container, String key, byte[] data);
}
