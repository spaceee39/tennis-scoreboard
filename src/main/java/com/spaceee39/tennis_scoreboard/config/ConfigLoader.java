package com.spaceee39.tennis_scoreboard.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    public static Properties loadConfig(){
        Properties properties = new Properties();
        try (
            InputStream stream = ConfigLoader.class.getClassLoader().getResourceAsStream("application.properties");
            ){
            if (stream == null){
                throw new IllegalStateException("Application properties is null or not found.");
            }
            properties.load(stream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return properties;
    }

}
