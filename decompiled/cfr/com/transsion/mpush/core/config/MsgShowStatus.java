/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.config;

import kotlin.text.StringsKt;

public final class MsgShowStatus {
    public static final MsgShowStatus INSTANCE;
    public static final String STATUS_APP_ERROR = "402";
    public static final String STATUS_IMG_ERROR = "201";
    public static final String STATUS_MSG_EMPTY = "301";
    public static final String STATUS_NOTIFY_CLOSE = "401";
    public static final String STATUS_OK = "200";

    static {
        MsgShowStatus msgShowStatus;
        INSTANCE = msgShowStatus = new MsgShowStatus();
    }

    private MsgShowStatus() {
    }

    public final boolean isShowStatus(String object) {
        int n8;
        boolean bl = false;
        if (object != null && (object = StringsKt.v((String)object)) != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = 300;
        if (n8 < n9) {
            bl = true;
        }
        return bl;
    }
}

