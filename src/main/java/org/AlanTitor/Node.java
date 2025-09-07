package org.AlanTitor;

import java.time.LocalDateTime;

public class Node<V> {
    private V value;
    private LocalDateTime created;
    private Integer willExpireInSeconds;

    public Node(V value, Integer TTL_Seconds){
        this.value = value;
        created = LocalDateTime.now();
        this.willExpireInSeconds = TTL_Seconds;
    }

    public V getValue() {
        return value;
    }

    public boolean isExpired(){
        LocalDateTime expiry = created.plusSeconds(willExpireInSeconds);
        return LocalDateTime.now().isAfter(expiry);
    }
}
