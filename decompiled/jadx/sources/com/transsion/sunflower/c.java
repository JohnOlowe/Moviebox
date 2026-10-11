package com.transsion.sunflower;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.util.g0;
import com.cloud.tmc.integration.params.TmcStartParams;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.f;

/* compiled from: source */
public final class c {

    /* renamed from: d  reason: collision with root package name */
    public static final a f67196d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f67197a;

    /* renamed from: b  reason: collision with root package name */
    private final String f67198b;

    /* renamed from: c  reason: collision with root package name */
    private NotificationChannel f67199c;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context, int i11) {
            Intrinsics.h(context, "context");
            Object systemService = context.getSystemService("notification");
            Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            try {
                ((NotificationManager) systemService).cancel(i11);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        private a() {
        }
    }

    public c(Context context, String str, String str2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, TmcStartParams.KEY_CHANNEL_ID);
        Intrinsics.h(str2, "channelName");
        this.f67197a = str;
        this.f67198b = str2;
        if (Build.VERSION.SDK_INT >= 26) {
            g0.a();
            NotificationChannel a11 = f.a(str, str2, 4);
            this.f67199c = a11;
            a11.setSound((Uri) null, (AudioAttributes) null);
            NotificationChannel notificationChannel = this.f67199c;
            if (notificationChannel != null) {
                notificationChannel.enableVibration(false);
            }
            NotificationChannel notificationChannel2 = this.f67199c;
            if (notificationChannel2 != null) {
                notificationChannel2.setLockscreenVisibility(-1);
            }
            Object systemService = context.getSystemService("notification");
            Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationChannel notificationChannel3 = this.f67199c;
            Intrinsics.e(notificationChannel3);
            ((NotificationManager) systemService).createNotificationChannel(notificationChannel3);
        }
    }

    public final void a(Context context, NotificationCompat.m mVar, PendingIntent pendingIntent, int i11) {
        Intrinsics.h(context, "context");
        Intrinsics.h(mVar, "builder");
        mVar.x(pendingIntent, true);
        try {
            Object systemService = context.getSystemService("notification");
            Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            notificationManager.cancel(i11);
            notificationManager.notify(i11, mVar.c());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
