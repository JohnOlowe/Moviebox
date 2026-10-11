/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.bean;

public final class BUTTON_TYPE {
    public static final BUTTON_TYPE INSTANCE;
    public static final int TYPE_BACK_DISMISS = 4;
    public static final int TYPE_BACK_EXIT = 5;
    public static final int TYPE_CANCEL_EXIT = 2;
    public static final int TYPE_CANCEL_LATER = 3;
    public static final int TYPE_UPDATE = 1;

    static {
        BUTTON_TYPE bUTTON_TYPE;
        INSTANCE = bUTTON_TYPE = new BUTTON_TYPE();
    }

    private BUTTON_TYPE() {
    }
}

