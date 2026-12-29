package com.supply365.common.utilities;

import java.util.UUID;

public class SystemUtility {
    public static String generateId(String prefix) {
        String randomId = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 4)
                .toUpperCase();

        return prefix.toUpperCase() + "-" + randomId;
    }


}
