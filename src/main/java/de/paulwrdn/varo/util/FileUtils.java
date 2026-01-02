package de.paulwrdn.varo.util;

import java.io.File;

public class FileUtils {

    public static boolean deleteFile(File file){

        if (file == null || !file.exists()) return false;

        if (file.isDirectory()) {
            File[] files = file.listFiles();
            if (files != null) {
                for (File f : files) {
                    if (!deleteFile(f)) return false;
                }
            }
        }
        return file.delete();
    }

}