/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.shorttv_pugc.base.util.DeviceKeyMonitor;
import kotlin.jvm.internal.Intrinsics;

public final class DeviceKeyMonitor$1
extends BroadcastReceiver {
    final /* synthetic */ DeviceKeyMonitor a;

    DeviceKeyMonitor$1(DeviceKeyMonitor deviceKeyMonitor) {
        this.a = deviceKeyMonitor;
    }

    public void onReceive(Context object, Intent object2) {
        block9: {
            block10: {
                boolean bl;
                block7: {
                    block8: {
                        int n8;
                        int n9;
                        Intrinsics.h(object, "context");
                        Intrinsics.h(object2, "intent");
                        object = ((Intent)object2).getAction();
                        String string2 = "android.intent.action.CLOSE_SYSTEM_DIALOGS";
                        bl = Intrinsics.c(object, string2);
                        if (!bl) {
                            return;
                        }
                        object = ((Intent)object2).getStringExtra("reason");
                        if (object == null) {
                            object = "";
                        }
                        if ((n9 = ((String)object).hashCode()) == (n8 = -1408204183)) break block7;
                        n8 = 350448461;
                        if (n9 == n8) break block8;
                        n8 = 1092716832;
                        if (n9 == n8 && (bl = ((String)object).equals(object2 = "homekey"))) {
                            object = DeviceKeyMonitor.a(this.a);
                            object.onHomeClick();
                        }
                        break block9;
                    }
                    object2 = "recentapps";
                    bl = ((String)object).equals(object2);
                    if (bl) break block10;
                    break block9;
                }
                object2 = "assist";
                bl = ((String)object).equals(object2);
                if (!bl) break block9;
            }
            object = DeviceKeyMonitor.a(this.a);
            object.onRecentClick();
        }
    }
}

