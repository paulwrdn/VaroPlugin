package de.paulwrdn.varo.util;

import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;

public class MessageUtil {
    private static final String PREFIX  = ConfigManager.getString(ConfigKey.PREFIX) + " §7 ";

    private MessageUtil() {

    }

    public static String format(String msg) {
        return PREFIX + (msg == null ? "" : msg);
    }

    public String getPrefix(){
        return PREFIX;
    }
}
