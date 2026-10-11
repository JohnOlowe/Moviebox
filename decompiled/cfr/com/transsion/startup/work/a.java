/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.work;

import ak.a0;
import android.content.Context;
import android.os.Build;
import androidx.profileinstaller.b;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.WorkManager;
import androidx.work.WorkManager$a;
import androidx.work.b0;
import androidx.work.b0$a;
import androidx.work.d;
import androidx.work.d$a;
import androidx.work.i0$a;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.startup.work.NetworkDataSourceWorker;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import sm.f;

public final class a {
    public static final a a;

    static {
        a a9;
        a = a9 = new a();
    }

    private a() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(Context object) {
        String string2;
        Object object2;
        Object object3;
        Object object4;
        block9: {
            Throwable throwable2;
            block8: {
                Object object5;
                block7: {
                    int n8;
                    object4 = "NetworkDataSourceWorker";
                    Intrinsics.h(object, "context");
                    object3 = f.c.a();
                    int n9 = 2;
                    int n10 = 0;
                    object2 = null;
                    object5 = "key_report_request_off";
                    object3 = f.d((f)object3, (String)object5, false, n9, null);
                    if (object3 != null && (object3 = ((ConfigBean)object3).getValue()) != null && (object3 = StringsKt.m1((String)object3)) != null) {
                        n8 = ((Boolean)object3).booleanValue();
                    } else {
                        n8 = 0;
                        object3 = null;
                    }
                    if (n8 != 0) {
                        return;
                    }
                    object3 = a0.a;
                    n8 = ((a0)object3).a((Context)object);
                    string2 = "NetworkDataSourceManager";
                    if (n8 == 0) {
                        lg.a.a.x(string2, "Skip network data source work because storage or WorkManager is unavailable", false);
                        return;
                    }
                    try {
                        object3 = Result.Companion;
                        n8 = Build.VERSION.SDK_INT;
                        n10 = 24;
                        if (n8 < n10) break block7;
                        object = b.a((Context)object);
                    }
                    catch (Throwable throwable2) {
                        break block8;
                    }
                }
                object3 = new d$a();
                object2 = NetworkType.CONNECTED;
                object3 = ((d$a)object3).b((NetworkType)((Object)object2));
                object3 = ((d$a)object3).a();
                object2 = TimeUnit.HOURS;
                Class<NetworkDataSourceWorker> clazz = NetworkDataSourceWorker.class;
                long l8 = 1L;
                object5 = new b0$a(clazz, l8, (TimeUnit)((Object)object2));
                object3 = ((i0$a)object5).i((d)object3);
                object3 = (b0$a)object3;
                object3 = ((i0$a)object3).a((String)object4);
                object3 = (b0$a)object3;
                object3 = ((i0$a)object3).k(l8, (TimeUnit)((Object)object2));
                object3 = (b0$a)object3;
                object3 = ((i0$a)object3).b();
                object3 = (b0)object3;
                object2 = WorkManager.a;
                Intrinsics.e(object);
                object = ((WorkManager$a)object2).a((Context)object);
                object2 = ExistingPeriodicWorkPolicy.REPLACE;
                object = ((WorkManager)object).e((String)object4, (ExistingPeriodicWorkPolicy)((Object)object2), (b0)object3);
                object = Result.constructor-impl(object);
                break block9;
            }
            object4 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            a0.a.g((Throwable)object);
            object4 = lg.a.a;
            object = ((Throwable)object).getMessage();
            object3 = new StringBuilder();
            object2 = "Failed to schedule network data source work: ";
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append((String)object);
            object = ((StringBuilder)object3).toString();
            ((a$a)object4).x(string2, (String)object, false);
        }
    }
}

