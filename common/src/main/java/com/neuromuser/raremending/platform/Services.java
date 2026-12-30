package com.neuromuser.raremending.platform;

import com.neuromuser.raremending.RareMending;
import com.neuromuser.raremending.platform.services.IPlatformHelper;

import java.util.ServiceLoader;

public final class Services {
    public static final IPlatformHelper PLATFORM = load(IPlatformHelper.class);

    private Services() {
    }

    public static <T> T load(Class<T> clazz) {
        T loadedService = ServiceLoader.load(clazz)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Failed to load service for " + clazz.getName()));
        RareMending.LOGGER.debug("Loaded {} for service {}", loadedService, clazz);
        return loadedService;
    }
}
