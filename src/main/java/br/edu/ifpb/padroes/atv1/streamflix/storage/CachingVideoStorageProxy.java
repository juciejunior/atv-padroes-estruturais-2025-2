package br.edu.ifpb.padroes.atv1.streamflix.storage;

import java.util.HashMap;
import java.util.Map;

public class CachingVideoStorageProxy implements VideoStorage {

    private final VideoStorage realStorage;
    private final Map<String, byte[]> cache = new HashMap<>();

    public CachingVideoStorageProxy(VideoStorage realStorage) {
        this.realStorage = realStorage;
    }

    @Override
    public byte[] download(String container, String key) {
        String cacheKey = container + ":" + key;

        if (cache.containsKey(cacheKey)) {
            System.out.println("[Proxy] Cache HIT for " + cacheKey + " (using cached data)");
            return cache.get(cacheKey);
        }

        System.out.println("[Proxy] Cache MISS for " + cacheKey + " (fetching from external service)");
        byte[] data = realStorage.download(container, key);
        cache.put(cacheKey, data);
        return data;
    }

    @Override
    public void upload(String container, String key, byte[] data) {
        System.out.println("[Proxy] Upload bypass cache for " + container + ":" + key);
        realStorage.upload(container, key, data);
    }
}
