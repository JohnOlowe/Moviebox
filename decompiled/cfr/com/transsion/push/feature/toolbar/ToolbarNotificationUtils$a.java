/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.toolbar;

import com.transsion.push.feature.toolbar.NoticeIntentType;

public abstract class ToolbarNotificationUtils$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        NoticeIntentType noticeIntentType;
        int n10 = NoticeIntentType.values().length;
        int[] nArray = new int[n10];
        try {
            noticeIntentType = NoticeIntentType.SEARCH;
            n9 = noticeIntentType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            noticeIntentType = NoticeIntentType.TOP_10;
            n9 = noticeIntentType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            noticeIntentType = NoticeIntentType.SETTING;
            n9 = noticeIntentType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            noticeIntentType = NoticeIntentType.CONTENT;
            n9 = noticeIntentType.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

