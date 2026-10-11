/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ga;

import android.content.Context;
import android.os.Handler;
import com.transsion.athena.config.data.model.anehat;
import com.transsion.athena.data.athena;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.ga.AthenaAnalytics$athena;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

class AthenaAnalytics$anehat
implements Runnable {
    private final Handler a;
    private SimpleDateFormat b;
    private String c = "";

    private AthenaAnalytics$anehat(Handler handler) {
        this.a = handler;
    }

    /* synthetic */ AthenaAnalytics$anehat(Handler handler, AthenaAnalytics$athena athenaAnalytics$athena) {
        this(handler);
    }

    public void run() {
        long l8;
        long l9 = AthenaAnalytics.t();
        long l10 = l9 - (l8 = 0L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            Object object = AthenaAnalytics.g();
            l11 = (long)anehat.c((Context)object);
            if (l11 != false) {
                Object object2;
                Iterator iterator;
                object = this.b;
                if (object == null) {
                    iterator = Locale.ENGLISH;
                    object2 = "yyyy/MM/dd";
                    this.b = object = new SimpleDateFormat((String)object2, (Locale)((Object)iterator));
                }
                object = this.b;
                iterator = new Iterator();
                boolean bl = ((String)(object = ((DateFormat)object).format((Date)((Object)iterator)))).equals(iterator = this.c);
                if (!bl) {
                    int n8;
                    iterator = athena.a().iterator();
                    while ((n8 = iterator.hasNext()) != 0) {
                        int n9;
                        object2 = (Integer)iterator.next();
                        int n10 = (Integer)object2;
                        if (n10 == (n9 = 9999)) continue;
                        n10 = (Integer)object2;
                        AthenaAnalytics athenaAnalytics = AthenaAnalytics.K(n10);
                        n8 = (Integer)object2;
                        String string2 = "app_heartbeat";
                        athenaAnalytics.g0(string2, null, n8);
                    }
                    this.c = object;
                }
            }
            object = this.a;
            long l12 = 3600000L;
            ((Handler)object).postDelayed(this, l12);
        }
    }
}

