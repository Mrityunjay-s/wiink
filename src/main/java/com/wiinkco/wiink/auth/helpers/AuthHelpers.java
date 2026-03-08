package com.wiinkco.wiink.auth.helpers;

import java.util.UUID;

public class AuthHelpers {

    public static UUID parseUUID(String id) {
        return UUID.fromString(id);
    }
}
