/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.config;

public final class PushMsgSource {
    public static final PushMsgSource INSTANCE;
    public static final String SOURCE_FCM_PUSH = "fcm_push";
    public static final String SOURCE_PUSH = "push";

    static {
        PushMsgSource pushMsgSource;
        INSTANCE = pushMsgSource = new PushMsgSource();
    }

    private PushMsgSource() {
    }
}

