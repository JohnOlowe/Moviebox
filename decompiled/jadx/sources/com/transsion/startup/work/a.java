package com.transsion.startup.work;

import ak.a0;
import android.content.Context;
import android.os.Build;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.WorkManager;
import androidx.work.b0;
import androidx.work.d;
import com.transsion.mb.config.manager.ConfigBean;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sm.f;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f66739a = new a();

    private a() {
    }

    public final void a(Context context) {
        boolean z10;
        Object obj;
        String value;
        Boolean m12;
        Intrinsics.h(context, "context");
        ConfigBean d11 = f.d(f.f2508c.a(), "key_report_request_off", false, 2, (Object) null);
        if (d11 == null || (value = d11.getValue()) == null || (m12 = StringsKt.m1(value)) == null) {
            z10 = false;
        } else {
            z10 = m12.booleanValue();
        }
        if (!z10) {
            if (!a0.f50085a.a(context)) {
                lg.a.f27369a.x("NetworkDataSourceManager", "Skip network data source work because storage or WorkManager is unavailable", false);
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                if (Build.VERSION.SDK_INT >= 24) {
                    context = context.createDeviceProtectedStorageContext();
                }
                d a11 = new d.a().b(NetworkType.CONNECTED).a();
                TimeUnit timeUnit = TimeUnit.HOURS;
                WorkManager.a aVar = WorkManager.f954a;
                Intrinsics.e(context);
                obj = Result.m1constructorimpl(aVar.a(context).e("NetworkDataSourceWorker", ExistingPeriodicWorkPolicy.REPLACE, (b0) ((b0.a) ((b0.a) ((b0.a) new b0.a(NetworkDataSourceWorker.class, 1, timeUnit).i(a11)).a("NetworkDataSourceWorker")).k(1, timeUnit)).b()));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Throwable r102 = Result.m4exceptionOrNullimpl(obj);
            if (r102 != null) {
                a0.f50085a.g(r102);
                lg.a.f27369a.x("NetworkDataSourceManager", "Failed to schedule network data source work: " + r102.getMessage(), false);
            }
        }
    }
}
