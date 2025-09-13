package university.jala.infrastructure.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DbConfig {
    private static String url;
    private static String user;
    private static String password;

    static {
        try (InputStream input = DbConfig.class.getClassLoader()
                .getResourceAsStream("application.properties")) {

            Properties prop = new Properties();
            if (input == null) {
                throw new RuntimeException("No se encontró application.properties");
            }
            prop.load(input);

            url = prop.getProperty("db.url");
            user = prop.getProperty("db.user");
            password = prop.getProperty("db.password");

        } catch (IOException ex) {
            throw new RuntimeException("Error cargando configuración de BD", ex);
        }
    }

    public static String getUrl() {
        return url;
    }

    public static String getUser() {
        return user;
    }

    public static String getPassword() {
        return password;
    }
}

