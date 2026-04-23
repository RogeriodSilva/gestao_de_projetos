package una.project1.config;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class AppConfig {
    private static final Properties env = new Properties();

    static {
        try (InputStream input = AppConfig.class
                .getClassLoader()
                .getResourceAsStream("application.properties"))
        {
            env.load(new InputStreamReader(input, StandardCharsets.UTF_8));
        }catch (Exception e){
            throw new RuntimeException("[AppConfig] - Erro ao carregar as propriedades");
        }
    }

    public static String env(String key){
        return env.getProperty(key);
    }
}
