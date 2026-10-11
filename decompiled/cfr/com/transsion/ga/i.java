/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ga;

import android.content.Context;
import android.database.sqlite.SQLiteFullException;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import com.transsion.athena.data.TrackData;
import com.transsion.athena.data.athena;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.ga.anateh;
import java.io.File;

public class i {
    private static volatile i b;
    private final Context a;

    private i(Context context) {
        this.a = context;
    }

    public static i a() {
        return b;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Context context) {
        Object object = b;
        if (object != null) return;
        object = i.class;
        synchronized (object) {
            try {
                i i8 = b;
                if (i8 != null) return;
                b = i8 = new i(context);
                return;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public void c(anateh object) {
        int n8 = athena.b();
        if (n8 != 0 && object != null) {
            Object object2;
            Object object3 = ((anateh)object).a();
            boolean bl = ((String)object3).contains((CharSequence)(object2 = "addJSON"));
            if (!(bl || (bl = ((String)object3).contains((CharSequence)(object2 = "updateEvents"))) || (bl = ((String)object3).contains((CharSequence)(object2 = "cleanupEvents"))))) {
                object2 = new TrackData();
                int n9 = 1;
                object2 = ((TrackData)object2).add("count", n9, n9).add("eid", (String)object3);
                int n10 = Process.myPid();
                int n11 = 2;
                object2 = ((TrackData)object2).add("pid", n10, n11);
                Object object4 = ((anateh)object).b();
                String string2 = "extra";
                object2 = ((TrackData)object2).add(string2, (Bundle)object4, n11);
                if ((object = ((Throwable)object).getCause()) != null) {
                    n10 = object instanceof SQLiteFullException;
                    if (n10 != 0) {
                        object = object.getClass().getName();
                    } else {
                        object4 = ((Throwable)object).getCause();
                        n10 = ((String)(object = object4 != null ? Log.getStackTraceString(((Throwable)object).getCause()) : Log.getStackTraceString((Throwable)object))).length();
                        if (n10 > (n9 = 2048)) {
                            n10 = 0;
                            object4 = null;
                            object = ((String)object).substring(0, n9);
                        }
                    }
                } else {
                    object = null;
                }
                object4 = "stackTrace";
                object = ((TrackData)object2).add((String)object4, (String)object);
                object2 = "sql";
                boolean bl2 = ((String)object3).contains((CharSequence)object2);
                if (bl2) {
                    long l8;
                    object3 = this.a;
                    object3 = ((Context)object3).getFilesDir();
                    try {
                        l8 = ((File)object3).getUsableSpace();
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                        l8 = 0L;
                    }
                    object4 = "usableSpace";
                    ((TrackData)object).add((String)object4, l8);
                }
                object3 = AthenaAnalytics.K(n8);
                object2 = "ev_athena";
                ((AthenaAnalytics)object3).g0((String)object2, (TrackData)object, n8);
            }
            return;
        }
        aethna.a("trackException tid not configure or e is null");
    }
}

