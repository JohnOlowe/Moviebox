/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.bytedance.sdk.openadsdk.core.settings.a;
import com.transsion.shorttv_pugc.base.util.DeviceKeyMonitor$1;
import com.transsion.shorttv_pugc.base.util.DeviceKeyMonitor$a;
import com.transsion.shorttv_pugc.base.util.DeviceKeyMonitor$b;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class DeviceKeyMonitor {
    public static final DeviceKeyMonitor$a e;
    private final Context a;
    private final DeviceKeyMonitor$b b;
    private final String c;
    private BroadcastReceiver d;

    static {
        DeviceKeyMonitor$a deviceKeyMonitor$a;
        e = deviceKeyMonitor$a = new DeviceKeyMonitor$a(null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public DeviceKeyMonitor(Context object, DeviceKeyMonitor$b object2) {
        Throwable throwable2;
        block4: {
            block3: {
                String string2;
                Object object3;
                block2: {
                    Intrinsics.h(object, "context");
                    object3 = "listener";
                    Intrinsics.h(object2, (String)object3);
                    this.a = object;
                    this.b = object2;
                    this.c = "DeviceKeyMonitor";
                    this.d = object2 = new DeviceKeyMonitor$1(this);
                    try {
                        object3 = Result.Companion;
                        int n8 = Build.VERSION.SDK_INT;
                        int n9 = 33;
                        string2 = "android.intent.action.CLOSE_SYSTEM_DIALOGS";
                        if (n8 < n9) break block2;
                        object3 = new IntentFilter(string2);
                        n9 = 2;
                        object = com.bytedance.sdk.openadsdk.core.settings.a.a((Context)object, (BroadcastReceiver)object2, (IntentFilter)object3, n9);
                        break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                object3 = new IntentFilter(string2);
                object = ((Context)object).registerReceiver((BroadcastReceiver)object2, (IntentFilter)object3);
            }
            Result.constructor-impl(object);
            return;
        }
        object2 = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
    }

    public static final /* synthetic */ DeviceKeyMonitor$b a(DeviceKeyMonitor deviceKeyMonitor) {
        return deviceKeyMonitor.b;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b() {
        Throwable throwable2;
        block3: {
            Object object;
            block2: {
                try {
                    object = Result.Companion;
                    object = this.d;
                    if (object == null) break block2;
                    Context context = this.a;
                    context.unregisterReceiver((BroadcastReceiver)object);
                    object = null;
                    this.d = null;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }
}

