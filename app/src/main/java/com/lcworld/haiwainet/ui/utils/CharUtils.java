package com.lcworld.haiwainet.ui.utils;

import com.lcworld.haiwainet.framework.util.StringUtil;

public class CharUtils {
    public static String getName(String name){
        if(!StringUtil.isNotNull(name)){
            return "";
        }
        if (name.lastIndexOf("\n") >= 0 || name.indexOf("\n") == 0) {
            if (name.indexOf("\n") == 0) {
                name = name.substring(name.indexOf("\n"),name.length());
            } else if (name.length() - name.lastIndexOf("\n") == 1) {
                name = name.substring(0, name.lastIndexOf("\n"));
            }
        } else if (name.lastIndexOf("\t") > 0|| name.indexOf("\t") == 0) {
            if (name.indexOf("\t") == 0) {
                name = name.substring(name.indexOf("\t"),name.length());
            } else if (name.length() - name.lastIndexOf("\t") == 1) {
                name = name.substring(0, name.lastIndexOf("\t"));
            }
        } else if (name.lastIndexOf("\r") >= 0|| name.indexOf("\r") == 0) {
            if (name.indexOf("\r") == 0) {
                name = name.substring(name.indexOf("\r"),name.length());
            } else if (name.length() - name.lastIndexOf("\r") == 1) {
                name = name.substring(0, name.lastIndexOf("\r"));
            }
        }
        return name;
    }
}
