/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sunflower;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat$m;
import androidx.media3.common.util.g0;
import com.transsion.mpush.core.renderer.d;
import com.transsion.mpush.core.renderer.f;
import com.transsion.player.mediasession.g;
import com.transsion.sunflower.c$a;
import kotlin.jvm.internal.Intrinsics;

public final class c {
    public static final c$a d;
    private final String a;
    private final String b;
    private NotificationChannel c;

    static {
        c$a c$a;
        d = c$a = new c$a(null);
    }

    public c(Context object, String object2, String string2) {
        Intrinsics.h(object, "context");
        Intrinsics.h(object2, "channelId");
        String string3 = "channelName";
        Intrinsics.h(string2, string3);
        this.a = object2;
        this.b = string2;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (n8 >= n9) {
            g0.a();
            n8 = 4;
            this.c = object2 = m.f.a((String)object2, string2, n8);
            int n10 = 0;
            string2 = null;
            g.a((NotificationChannel)object2, null, null);
            object2 = this.c;
            if (object2 != null) {
                n10 = 0;
                string2 = null;
                com.transsion.mpush.core.renderer.d.a((NotificationChannel)object2, false);
            }
            if ((object2 = this.c) != null) {
                n10 = -1;
                f.a((NotificationChannel)object2, n10);
            }
            object = ((Context)object).getSystemService("notification");
            Intrinsics.f(object, "null cannot be cast to non-null type android.app.NotificationManager");
            object = (NotificationManager)object;
            object2 = this.c;
            Intrinsics.e(object2);
            m.c.a((NotificationManager)object, (NotificationChannel)object2);
        }
    }

    public final void a(Context object, NotificationCompat$m object2, PendingIntent object3, int n8) {
        Intrinsics.h(object, "context");
        String string2 = "builder";
        Intrinsics.h(object2, string2);
        boolean bl = true;
        ((NotificationCompat$m)object2).x((PendingIntent)object3, bl);
        object3 = "notification";
        object = ((Context)object).getSystemService((String)object3);
        object3 = "null cannot be cast to non-null type android.app.NotificationManager";
        Intrinsics.f(object, (String)object3);
        object = (NotificationManager)object;
        ((NotificationManager)object).cancel(n8);
        object2 = ((NotificationCompat$m)object2).c();
        try {
            ((NotificationManager)object).notify(n8, (Notification)object2);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}

