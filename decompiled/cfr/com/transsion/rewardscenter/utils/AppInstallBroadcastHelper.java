/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import com.transsion.rewardscenter.utils.AppInstallBroadcastHelper$registerAppInstallReceiver$2$receiver$1;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class AppInstallBroadcastHelper {
    public static final AppInstallBroadcastHelper a;
    private static BroadcastReceiver b;
    public static final int c;

    static {
        AppInstallBroadcastHelper appInstallBroadcastHelper;
        a = appInstallBroadcastHelper = new AppInstallBroadcastHelper();
        c = 8;
    }

    private AppInstallBroadcastHelper() {
    }

    public final void a(Context object, Function1 object2) {
        Object object3;
        Intrinsics.h(object, "context");
        Intrinsics.h(object2, "callback");
        Object object4 = ((Context)object).getApplicationContext();
        if (object4 != null) {
            object = object4;
        }
        object4 = b;
        if (object4 != null) {
            object3 = Result.Companion;
            ((Context)object).unregisterReceiver((BroadcastReceiver)object4);
            object4 = Unit.a;
            try {
                object4 = Result.constructor-impl(object4);
            }
            catch (Throwable throwable) {
                object3 = Result.Companion;
                object4 = Result.constructor-impl(ResultKt.a(throwable));
            }
            Result.box-impl(object4);
        }
        object4 = null;
        b = null;
        object4 = Result.Companion;
        object4 = new AppInstallBroadcastHelper$registerAppInstallReceiver$2$receiver$1((Function1)object2);
        object2 = new IntentFilter();
        object3 = "android.intent.action.PACKAGE_ADDED";
        ((IntentFilter)object2).addAction((String)object3);
        object3 = "android.intent.action.PACKAGE_REPLACED";
        ((IntentFilter)object2).addAction((String)object3);
        object3 = "package";
        ((IntentFilter)object2).addDataScheme((String)object3);
        ((Context)object).registerReceiver((BroadcastReceiver)object4, (IntentFilter)object2);
        b = object4;
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object5 = ResultKt.a(throwable);
            Result.constructor-impl(object5);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final void b(Context object) {
        Intrinsics.h(object, "context");
        Object object2 = ((Context)object).getApplicationContext();
        if (object2 != null) {
            object = object2;
        }
        object2 = b;
        if (object2 == null) return;
        // empty try
        try {
            ((Context)object).unregisterReceiver((BroadcastReceiver)object2);
            object = Unit.a;
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = ResultKt.a(throwable);
            Result.constructor-impl(object);
        }
        object = null;
        b = null;
    }
}

