package com.transsion.rewardscenter.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class AppInstallBroadcastHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final AppInstallBroadcastHelper f60143a = new AppInstallBroadcastHelper();

    /* renamed from: b  reason: collision with root package name */
    private static BroadcastReceiver f60144b;

    /* renamed from: c  reason: collision with root package name */
    public static final int f60145c = 8;

    private AppInstallBroadcastHelper() {
    }

    public final void a(Context context, Function1 function1) {
        Object obj;
        Intrinsics.h(context, "context");
        Intrinsics.h(function1, "callback");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        BroadcastReceiver broadcastReceiver = f60144b;
        if (broadcastReceiver != null) {
            try {
                Result.Companion companion = Result.Companion;
                context.unregisterReceiver(broadcastReceiver);
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m0boximpl(obj);
        }
        f60144b = null;
        try {
            Result.Companion companion3 = Result.Companion;
            AppInstallBroadcastHelper$registerAppInstallReceiver$2$receiver$1 appInstallBroadcastHelper$registerAppInstallReceiver$2$receiver$1 = new AppInstallBroadcastHelper$registerAppInstallReceiver$2$receiver$1(function1);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
            intentFilter.addDataScheme("package");
            context.registerReceiver(appInstallBroadcastHelper$registerAppInstallReceiver$2$receiver$1, intentFilter);
            f60144b = appInstallBroadcastHelper$registerAppInstallReceiver$2$receiver$1;
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th3));
        }
    }

    public final void b(Context context) {
        Intrinsics.h(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        BroadcastReceiver broadcastReceiver = f60144b;
        if (broadcastReceiver != null) {
            try {
                Result.Companion companion = Result.Companion;
                context.unregisterReceiver(broadcastReceiver);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
            f60144b = null;
        }
    }
}
