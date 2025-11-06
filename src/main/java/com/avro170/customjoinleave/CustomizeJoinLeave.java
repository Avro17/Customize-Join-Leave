package com.avro170.customizejoinleave;

import net.fabricmc.api.ClientModInitializer;
import com.avro170.customizejoinleave.config.ModConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CustomizeJoinLeave implements ClientModInitializer {

    public static final String MOD_ID = "customizejoinleave";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static ModConfig config;

    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing Customize Join Leave mod");
        config = ModConfig.load();
        LOGGER.info("Customize Join Leave mod initialized successfully");
    }
}