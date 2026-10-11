/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.attribution;

import android.util.Log;

public class AttrLog {
    public static final String LOG_TAG = "AthenaAttr";

    public static void d(String string2) {
    }

    public static void e(String string2) {
        Log.e(LOG_TAG, string2);
    }

    public static void printStackTrace(Exception object) {
        object = Log.getStackTraceString((Throwable)object);
        Log.e(LOG_TAG, (String)object);
    }
}

