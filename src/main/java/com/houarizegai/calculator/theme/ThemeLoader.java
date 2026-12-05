package com.houarizegai.calculator.theme;

import com.houarizegai.calculator.theme.properties.Theme;
import com.houarizegai.calculator.theme.properties.ThemeList;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.dataformat.yaml.YAMLMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

public class ThemeLoader {

    private ThemeLoader() {
        throw new AssertionError("Constructor is not allowed");
    }

    public static Map<String, Theme> loadThemes() {
        ObjectMapper mapper = new YAMLMapper();
        // Read from the classpath, so that themes load whatever the working directory (jar, Git run, bundle)
        try (InputStream in = ThemeLoader.class.getResourceAsStream("/application.yaml")) {
            if (in == null) {
                return Collections.emptyMap();
            }
            ThemeList themeList = mapper.readValue(in, ThemeList.class);
            return themeList.getThemesAsMap();
        } catch (IOException | JacksonException e) {
            return Collections.emptyMap();
        }
    }
}
