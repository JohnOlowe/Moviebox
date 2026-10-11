/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.trigger;

import android.content.Context;
import android.os.Build;
import androidx.profileinstaller.b;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.WorkManager;
import androidx.work.b0;
import androidx.work.b0$a;
import androidx.work.d;
import androidx.work.d$a;
import androidx.work.i0$a;
import com.transsion.mpush.core.trigger.PushWorker;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.Random$Default;

public final class PushWorker$a {
    private PushWorker$a() {
    }

    public /* synthetic */ PushWorker$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(Context object) {
        Throwable throwable2;
        Object object2;
        block3: {
            Object object3;
            block2: {
                Intrinsics.h(object, "context");
                object2 = new d$a();
                object3 = NetworkType.CONNECTED;
                object2 = ((d$a)object2).b((NetworkType)((Object)object3)).a();
                object3 = Random.Default;
                long l8 = 15;
                long l9 = 30;
                long l10 = ((Random$Default)object3).nextLong(l8, l9);
                TimeUnit timeUnit = TimeUnit.MINUTES;
                Class<PushWorker> clazz = PushWorker.class;
                b0$a b0$a = new b0$a(clazz, l10, timeUnit);
                object2 = (b0$a)b0$a.i((d)object2);
                object3 = "pull";
                object2 = (b0)((b0$a)((i0$a)object2).a((String)object3)).b();
                try {
                    object3 = Result.Companion;
                    int n8 = Build.VERSION.SDK_INT;
                    int n9 = 24;
                    if (n8 < n9) break block2;
                    object = b.a((Context)object);
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object = WorkManager.f((Context)object);
            object3 = "new_sdk_push_pull_worker";
            ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.KEEP;
            object = ((WorkManager)object).e((String)object3, existingPeriodicWorkPolicy, (b0)object2);
            Result.constructor-impl(object);
            return;
        }
        object2 = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
    }
}

