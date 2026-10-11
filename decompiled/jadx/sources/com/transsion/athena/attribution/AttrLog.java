package com.transsion.athena.attribution;

import android.util.Log;

/* compiled from: source */
public class AttrLog {
    public static final String LOG_TAG = "AthenaAttr";

    public static void e(String str) {
        Log.e(LOG_TAG, str);
    }

    public static void printStackTrace(Exception exc) {
        Log.e(LOG_TAG, Log.getStackTraceString(exc));
    }

    public static void d(String str) {
    }
}
