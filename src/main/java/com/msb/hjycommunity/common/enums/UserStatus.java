package com.msb.hjycommunity.common.enums;

/**
 * @author flylight
 * @version 1.0
 * @Date 2026/4/19 - 04 - 19 - 下午4:54
 * @Description com.msb.hjycommunity.common.enums
 */
public enum UserStatus {
    OK("0","正常"),DISABLE("1","停用"),DELETED("2","删除");
    private final String code;
    private final String info;
    UserStatus(String code, String info) {
        this.code = code;
        this.info = info;
    }
    public String getCode() {
        return code;
    }
    public String getInfo() {
        return info;
    }
}
