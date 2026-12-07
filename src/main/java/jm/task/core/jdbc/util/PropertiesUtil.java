package jm.task.core.jdbc.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import static java.lang.System.getProperty;

public final class PropertiesUtil {
    public static final String PROPERTIES_FILE = "application.properties";

    public static String getUrl() {
        return getProperty("db.url");
    }

    public static String getUser() {
        return getProperty("db.username");
    }
    public static String getPassword() {
        return getProperty("db.password");
    }

    private PropertiesUtil(){
    }

    public static String getProperty(String key){
        try (var inputStream = PropertiesUtil.class.getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (inputStream==null){
                throw new IllegalStateException("Фаил"+PROPERTIES_FILE+ "не найден");
            }
            Properties properties =new Properties();
            properties.load(inputStream);
            return properties.getProperty(key);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
