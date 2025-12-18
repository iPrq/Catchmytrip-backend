package com.iprq.catchmytrip.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
public record AuthAccount(
        @Id String id,
        String name,
        @Indexed(unique = true) String email,
        String passwordHash
) {
}
