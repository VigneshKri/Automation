package core.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import core.model.LoginData;
import org.apache.commons.lang3.RandomStringUtils;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class TestDataUtils {

    public static String getRandomName() {
        return RandomStringUtils.randomAlphabetic(10);
    }

    public static String getRandomName(int stringLength) {
        return RandomStringUtils.randomAlphabetic(stringLength);
    }

    public static LoginData generateLoginData() {
        return LoginData.builder()
                .name("Test" + getRandomName())
                .email("sample-email" + getRandomName())
                .address("Sample Address " + getRandomName())
                .dropdownValue("india")
                .build();
    }
}
