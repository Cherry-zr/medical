package com.inspur.ssm.util;

public class StringUtil {
    
    public static boolean isEmptyString(String str) {
        return str == null || str.trim().length() == 0;
    }
    
    public static boolean isNotEmptyString(String str) {
        return !isEmptyString(str);
    }
    
    public static String trim(String str) {
        return str == null ? null : str.trim();
    }
}