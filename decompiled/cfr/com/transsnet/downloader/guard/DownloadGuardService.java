/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.guard;

import android.app.Application;
import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat$m;
import androidx.core.app.t;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.widget.R$drawable;
import com.transsnet.downloader.guard.DownloadGuard;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadGuardService
extends Service {
    private final Binder a;

    public DownloadGuardService() {
        Binder binder;
        this.a = binder = new Binder();
    }

    private final Notification a() {
        Application application = Utils.a();
        String string2 = DownloadGuard.a.f();
        Object object = new NotificationCompat$m(application, string2);
        int bl = R$drawable.push_small_logo;
        object = ((NotificationCompat$m)object).J(bl);
        boolean bl2 = true;
        object = ((NotificationCompat$m)object).E(bl2).l(false).F(bl2).c();
        Intrinsics.g(object, "build(...)");
        return object;
    }

    public IBinder onBind(Intent intent) {
        return this.a;
    }

    public void onCreate() {
        super.onCreate();
    }

    public void onDestroy() {
        super.onDestroy();
        this.stopForeground(true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int onStartCommand(Intent object, int n8, int n9) {
        Throwable throwable2;
        block8: {
            int n10;
            Object object2;
            try {
                // empty try
            }
            catch (Throwable throwable2) {
                break block8;
            }
            n8 = 10086;
            if (object != null) {
                object2 = "id";
                n8 = ((Intent)object).getIntExtra((String)object2, n8);
            }
            if ((n10 = Build.VERSION.SDK_INT) >= (n9 = 29)) {
                object = Utils.a();
                object = t.d((Context)object);
                object2 = this.a();
                ((t)object).f(n8, (Notification)object2);
            } else {
                n9 = 26;
                if (n10 >= n9) {
                    object = this.a();
                    this.startForeground(n8, (Notification)object);
                } else {
                    object = Utils.a();
                    object = t.d((Context)object);
                    object2 = this.a();
                    ((t)object).f(n8, (Notification)object2);
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return 1;
        }
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
        return 1;
    }
}

