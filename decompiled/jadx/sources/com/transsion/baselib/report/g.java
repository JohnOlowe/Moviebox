package com.transsion.baselib.report;

import android.os.SystemClock;
import hj.b;
import hj.i;

/* compiled from: source */
public interface g {

    /* compiled from: source */
    public static final class a {
        public static b a(g gVar) {
            return null;
        }

        public static void b(g gVar) {
            b logViewConfig = gVar.getLogViewConfig();
            if (logViewConfig != null && logViewConfig.d()) {
                i.f61672a.B(logViewConfig);
            }
        }

        public static void c(g gVar) {
            b logViewConfig = gVar.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.o(SystemClock.elapsedRealtime());
                if (logViewConfig.c()) {
                    i.f61672a.C(logViewConfig);
                }
            }
        }
    }

    b getLogViewConfig();
}
