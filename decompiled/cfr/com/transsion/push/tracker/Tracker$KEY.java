/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.tracker;

public final class Tracker$KEY
extends Enum {
    private static final /* synthetic */ Tracker$KEY[] $VALUES;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_CFG;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_CLICK;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_CONVERSION;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_IMG_DOWNLOAD;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_INIT;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_INSTALL;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_MSG;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_REPORT;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_SHOW;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_TARGET;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_TOKEN;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_TRACE;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_TRIG;
    public static final /* enum */ Tracker$KEY ATHENA_TID_FOR_APP_UNINSTALL;
    public static final /* enum */ Tracker$KEY INFOEYE_FOR_BROADCAST;
    public static final /* enum */ Tracker$KEY INFOEYE_FOR_BROADCAST_GCM;
    public static final /* enum */ Tracker$KEY INFOEYE_FOR_REACH_ERROR;
    public static final /* enum */ Tracker$KEY INFOEYE_FOR_SYNC_INIT;
    public static final /* enum */ Tracker$KEY INFOEYE_FOR_SYNC_PROCESS;
    public static final /* enum */ Tracker$KEY INFOEYE_FOR_TOKEN_INIT;
    public static final /* enum */ Tracker$KEY INFOEYE_FOR_TOKEN_PROCESS;
    public String event;
    public String infoeyeEvent;
    public int tid;

    private static /* synthetic */ Tracker$KEY[] $values() {
        Tracker$KEY tracker$KEY = INFOEYE_FOR_BROADCAST;
        tracker$KEY = INFOEYE_FOR_BROADCAST_GCM;
        tracker$KEY = INFOEYE_FOR_REACH_ERROR;
        tracker$KEY = INFOEYE_FOR_TOKEN_INIT;
        tracker$KEY = INFOEYE_FOR_TOKEN_PROCESS;
        tracker$KEY = INFOEYE_FOR_SYNC_INIT;
        tracker$KEY = INFOEYE_FOR_SYNC_PROCESS;
        tracker$KEY = ATHENA_TID_FOR_APP_INIT;
        tracker$KEY = ATHENA_TID_FOR_APP_TOKEN;
        tracker$KEY = ATHENA_TID_FOR_APP_TRIG;
        tracker$KEY = ATHENA_TID_FOR_APP_REPORT;
        tracker$KEY = ATHENA_TID_FOR_APP_CFG;
        tracker$KEY = ATHENA_TID_FOR_APP_MSG;
        tracker$KEY = ATHENA_TID_FOR_APP_TARGET;
        tracker$KEY = ATHENA_TID_FOR_APP_SHOW;
        tracker$KEY = ATHENA_TID_FOR_APP_CLICK;
        tracker$KEY = ATHENA_TID_FOR_APP_IMG_DOWNLOAD;
        tracker$KEY = ATHENA_TID_FOR_APP_TRACE;
        tracker$KEY = ATHENA_TID_FOR_APP_UNINSTALL;
        tracker$KEY = ATHENA_TID_FOR_APP_CONVERSION;
        tracker$KEY = ATHENA_TID_FOR_APP_INSTALL;
        Tracker$KEY[] tracker$KEYArray = new Tracker$KEY[]{tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY, tracker$KEY};
        return tracker$KEYArray;
    }

    static {
        Tracker$KEY tracker$KEY;
        Tracker$KEY tracker$KEY2 = tracker$KEY;
        INFOEYE_FOR_BROADCAST = tracker$KEY = new Tracker$KEY("INFOEYE_FOR_BROADCAST", 0, 0, "infoeye", "hipush_broadcast");
        INFOEYE_FOR_BROADCAST_GCM = tracker$KEY2 = new Tracker$KEY("INFOEYE_FOR_BROADCAST_GCM", 1, 0, "infoeye", "hipush_broadcast_gcm");
        INFOEYE_FOR_REACH_ERROR = tracker$KEY2 = new Tracker$KEY("INFOEYE_FOR_REACH_ERROR", 2, 0, "infoeye", "hipush_reach_error");
        INFOEYE_FOR_TOKEN_INIT = tracker$KEY2 = new Tracker$KEY("INFOEYE_FOR_TOKEN_INIT", 3, 0, "infoeye", "hipush_token_init");
        INFOEYE_FOR_TOKEN_PROCESS = tracker$KEY2 = new Tracker$KEY("INFOEYE_FOR_TOKEN_PROCESS", 4, 0, "infoeye", "hipush_token_process");
        INFOEYE_FOR_SYNC_INIT = tracker$KEY2 = new Tracker$KEY("INFOEYE_FOR_SYNC_INIT", 5, 0, "infoeye", "hipush_sync_init");
        INFOEYE_FOR_SYNC_PROCESS = tracker$KEY2 = new Tracker$KEY("INFOEYE_FOR_SYNC_PROCESS", 6, 0, "infoeye", "hipush_sync_process");
        ATHENA_TID_FOR_APP_INIT = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_INIT", 7, 10410001, "init");
        ATHENA_TID_FOR_APP_TOKEN = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_TOKEN", 8, 10410002, "token");
        ATHENA_TID_FOR_APP_TRIG = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_TRIG", 9, 10410003, "trig");
        ATHENA_TID_FOR_APP_REPORT = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_REPORT", 10, 10410004, "report");
        ATHENA_TID_FOR_APP_CFG = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_CFG", 11, 10410005, "cfg");
        ATHENA_TID_FOR_APP_MSG = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_MSG", 12, 10410006, "msg", "hipush_reach_init");
        ATHENA_TID_FOR_APP_TARGET = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_TARGET", 13, 10410007, "arrive", "hipush_reach_process");
        ATHENA_TID_FOR_APP_SHOW = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_SHOW", 14, 10410008, "show", "hipush_show");
        ATHENA_TID_FOR_APP_CLICK = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_CLICK", 15, 10410009, "click", "hipush_click");
        ATHENA_TID_FOR_APP_IMG_DOWNLOAD = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_IMG_DOWNLOAD", 16, 10410010, "img");
        ATHENA_TID_FOR_APP_TRACE = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_TRACE", 17, 10410011, "trace");
        ATHENA_TID_FOR_APP_UNINSTALL = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_UNINSTALL", 18, 10410012, "uninstall");
        ATHENA_TID_FOR_APP_CONVERSION = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_CONVERSION", 19, 10410013, "conversion");
        ATHENA_TID_FOR_APP_INSTALL = tracker$KEY2 = new Tracker$KEY("ATHENA_TID_FOR_APP_INSTALL", 20, 10410014, "install");
        $VALUES = Tracker$KEY.$values();
    }

    /*
     * WARNING - void declaration
     */
    private Tracker$KEY() {
        void var3_2;
        void var4_1;
        void var2_-1;
        void var1_-1;
        this.event = var4_1;
        this.tid = var3_2;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Tracker$KEY(String string2) {
        void var5_3;
        void var4_2;
        void var2_-1;
        void var1_-1;
        this.event = var4_2;
        this.tid = (int)string2;
        this.infoeyeEvent = var5_3;
    }

    public static Tracker$KEY valueOf(String string2) {
        return Enum.valueOf(Tracker$KEY.class, string2);
    }

    public static Tracker$KEY[] values() {
        return (Tracker$KEY[])$VALUES.clone();
    }
}

