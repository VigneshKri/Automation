package core;

import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Page;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@AllArgsConstructor(access = AccessLevel.PROTECTED)
public abstract class BaseFramework {

    // Base class for the framework
    // Implement singleton pattern for page objects
    private static final Map<Class<?>, Object> instances = new ConcurrentHashMap<>();

    // Playwright utils
    // Playwright and Page instances
    @Getter
    @Setter
    private static Playwright playwright;
    private static Page page;

    public static <T> T getInstance(Class<T> clazz) {
        return clazz.cast(instances.computeIfAbsent(clazz, c -> {
            try {
                return c.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException("Failed to create instance of " + c.getName(), e);
            }
        }));
    }

    public static <T extends BasePage> T getPage(Class<T> pageClass) {
        return getInstance(pageClass);
    }

    public static void setPageObject(Page pg) {
        page = pg;
    }

    public static Page getPageObject() {
        return page;
    }
}

