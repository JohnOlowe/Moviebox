/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import com.transsion.usercenter.setting.bean.UserSettingType;

public abstract class SettingActivity$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        UserSettingType userSettingType;
        int n10 = UserSettingType.values().length;
        int[] nArray = new int[n10];
        try {
            userSettingType = UserSettingType.UPDATE;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.ABOUT_US;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.PRIVACY_POLICY;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.USER_AGREEMENT;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.LOGOUT;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.LANGUAGE;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.INVITATION;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.DEBUG;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.NOTIFICATION;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.FAMILY_MODE;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.DOWNLOAD_SWITCH;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.PIP_SWITCH;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.AUTOPLAY;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.WATCH_OPTION;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            userSettingType = UserSettingType.PRIVACY_DATA_SETTING;
            n9 = userSettingType.ordinal();
            nArray[n9] = n8 = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

