package com.smu.mscda;

import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;

public class StringProcessor {

    /**
     * Capitalizes the input string.
     * @param input the string to capitalize
     * @return the capitalized string
     */
    public static String capitalizeString(String input) {
        return StringUtils.capitalize(input);
    }

    /**
     * Generates the MD5 hex of the input string.
     * @param input the string to hash
     * @return the MD5 hex string
     */
    public static String generateMd5Hex(String input) {
        return DigestUtils.md5Hex(input);
    }
}
