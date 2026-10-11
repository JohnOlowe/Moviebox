/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import zv.f;

public final class g
extends BroadcastReceiver {
    public final /* synthetic */ f a;

    public g(f f9) {
        this.a = f9;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void onReceive(Context context, Intent object) {
        Exception exception2;
        block5: {
            boolean bl;
            block4: {
                context = null;
                if (object != null) {
                    try {
                        object = ((Intent)object).getAction();
                        break block4;
                    }
                    catch (Exception exception2) {
                        break block5;
                    }
                }
                bl = false;
                object = null;
            }
            String string2 = "android.net.conn.CONNECTIVITY_CHANGE";
            bl = Intrinsics.c(object, string2);
            if (!bl) {
                return;
            }
            object = this.a;
            f.b((f)object);
            throw null;
        }
        exception2.printStackTrace();
    }
}

