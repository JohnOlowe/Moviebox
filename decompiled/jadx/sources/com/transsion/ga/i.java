package com.transsion.ga;

import android.content.Context;
import android.database.sqlite.SQLiteFullException;
import android.os.Process;
import android.util.Log;
import com.transsion.athena.data.TrackData;
import com.transsion.athena.data.athena;
import com.transsion.athena.taaneh.aethna;

/* compiled from: source */
public class i {

    /* renamed from: b  reason: collision with root package name */
    private static volatile i f53334b;

    /* renamed from: a  reason: collision with root package name */
    private final Context f53335a;

    private i(Context context) {
        this.f53335a = context;
    }

    public static i a() {
        return f53334b;
    }

    public static void b(Context context) {
        if (f53334b == null) {
            synchronized (i.class) {
                try {
                    if (f53334b == null) {
                        f53334b = new i(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void c(anateh anateh) {
        String str;
        long j11;
        int b11 = athena.b();
        if (b11 == 0 || anateh == null) {
            aethna.a("trackException tid not configure or e is null");
            return;
        }
        String a11 = anateh.a();
        if (!a11.contains("addJSON") && !a11.contains("updateEvents") && !a11.contains("cleanupEvents")) {
            TrackData add = new TrackData().add("count", 1, 1).add("eid", a11).add("pid", Process.myPid(), 2).add("extra", anateh.b(), 2);
            Throwable cause = anateh.getCause();
            if (cause == null) {
                str = null;
            } else if (cause instanceof SQLiteFullException) {
                str = cause.getClass().getName();
            } else {
                if (cause.getCause() != null) {
                    str = Log.getStackTraceString(cause.getCause());
                } else {
                    str = Log.getStackTraceString(cause);
                }
                if (str.length() > 2048) {
                    str = str.substring(0, 2048);
                }
            }
            TrackData add2 = add.add("stackTrace", str);
            if (a11.contains("sql")) {
                try {
                    j11 = this.f53335a.getFilesDir().getUsableSpace();
                } catch (Exception e11) {
                    e11.printStackTrace();
                    j11 = 0;
                }
                add2.add("usableSpace", j11);
            }
            AthenaAnalytics.K(b11).g0("ev_athena", add2, b11);
        }
    }
}
