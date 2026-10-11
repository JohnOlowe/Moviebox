/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class UserSettingType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UserSettingType[] $VALUES;
    public static final /* enum */ UserSettingType ABOUT_US;
    public static final /* enum */ UserSettingType AUTOPLAY;
    public static final /* enum */ UserSettingType DEBUG;
    public static final /* enum */ UserSettingType DOWNLOAD_SWITCH;
    public static final /* enum */ UserSettingType FAMILY_MODE;
    public static final /* enum */ UserSettingType FEEDBACK;
    public static final /* enum */ UserSettingType INVITATION;
    public static final /* enum */ UserSettingType LANGUAGE;
    public static final /* enum */ UserSettingType LOGOUT;
    public static final /* enum */ UserSettingType NOTIFICATION;
    public static final /* enum */ UserSettingType PIP_SWITCH;
    public static final /* enum */ UserSettingType PRIVACY_DATA_SETTING;
    public static final /* enum */ UserSettingType PRIVACY_POLICY;
    public static final /* enum */ UserSettingType UPDATE;
    public static final /* enum */ UserSettingType USER_AGREEMENT;
    public static final /* enum */ UserSettingType WATCH_OPTION;

    private static final /* synthetic */ UserSettingType[] $values() {
        UserSettingType userSettingType = UPDATE;
        userSettingType = WATCH_OPTION;
        userSettingType = FEEDBACK;
        userSettingType = ABOUT_US;
        userSettingType = LANGUAGE;
        userSettingType = PRIVACY_POLICY;
        userSettingType = USER_AGREEMENT;
        userSettingType = LOGOUT;
        userSettingType = INVITATION;
        userSettingType = DEBUG;
        userSettingType = NOTIFICATION;
        userSettingType = DOWNLOAD_SWITCH;
        userSettingType = PIP_SWITCH;
        userSettingType = FAMILY_MODE;
        userSettingType = AUTOPLAY;
        userSettingType = PRIVACY_DATA_SETTING;
        UserSettingType[] userSettingTypeArray = new UserSettingType[]{userSettingType, userSettingType, userSettingType, userSettingType, userSettingType, userSettingType, userSettingType, userSettingType, userSettingType, userSettingType, userSettingType, userSettingType, userSettingType, userSettingType, userSettingType, userSettingType};
        return userSettingTypeArray;
    }

    static {
        Enum[] enumArray = new UserSettingType("UPDATE", 0);
        UPDATE = enumArray;
        enumArray = new UserSettingType("WATCH_OPTION", 1);
        WATCH_OPTION = enumArray;
        enumArray = new UserSettingType("FEEDBACK", 2);
        FEEDBACK = enumArray;
        enumArray = new UserSettingType("ABOUT_US", 3);
        ABOUT_US = enumArray;
        enumArray = new UserSettingType("LANGUAGE", 4);
        LANGUAGE = enumArray;
        enumArray = new UserSettingType("PRIVACY_POLICY", 5);
        PRIVACY_POLICY = enumArray;
        enumArray = new UserSettingType("USER_AGREEMENT", 6);
        USER_AGREEMENT = enumArray;
        enumArray = new UserSettingType("LOGOUT", 7);
        LOGOUT = enumArray;
        enumArray = new UserSettingType("INVITATION", 8);
        INVITATION = enumArray;
        enumArray = new UserSettingType("DEBUG", 9);
        DEBUG = enumArray;
        enumArray = new UserSettingType("NOTIFICATION", 10);
        NOTIFICATION = enumArray;
        enumArray = new UserSettingType("DOWNLOAD_SWITCH", 11);
        DOWNLOAD_SWITCH = enumArray;
        enumArray = new UserSettingType("PIP_SWITCH", 12);
        PIP_SWITCH = enumArray;
        enumArray = new UserSettingType("FAMILY_MODE", 13);
        FAMILY_MODE = enumArray;
        enumArray = new UserSettingType("AUTOPLAY", 14);
        AUTOPLAY = enumArray;
        enumArray = new UserSettingType("PRIVACY_DATA_SETTING", 15);
        PRIVACY_DATA_SETTING = enumArray;
        enumArray = UserSettingType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private UserSettingType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static UserSettingType valueOf(String string2) {
        return Enum.valueOf(UserSettingType.class, string2);
    }

    public static UserSettingType[] values() {
        return (UserSettingType[])$VALUES.clone();
    }
}

