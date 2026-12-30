package com.neuromuser.raremending;

import com.neuromuser.raremending.platform.Services;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RareMending {
    public static final String MOD_ID = "raremending";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static RareMendingConfig CONFIG;

    private RareMending() {
    }

    public static void init() {
        CONFIG = RareMendingConfig.load(Services.PLATFORM.getConfigDir());
    }
}
