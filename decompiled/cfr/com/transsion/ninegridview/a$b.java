/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.aliyun.player.bean.ErrorCode;
import com.transsion.ninegridview.a;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;

public final class a$b
implements n {
    final /* synthetic */ a a;

    a$b(a a9) {
        this.a = a9;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        Object object3 = "network";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "networkCapabilities");
        object = com.transsion.ninegridview.a.b(this.a);
        if (object != null) {
            int n8 = ((pn.a)object).a();
            object2 = this.a;
            int n9 = com.transsion.ninegridview.a.c((a)object2);
            if (n9 != 0 && n8 == (n9 = ((ErrorCode)((Object)(object3 = ErrorCode.ERROR_LOADING_TIMEOUT))).getValue())) {
                object = ((a)object2).g();
                if (object != null) {
                    ((qn.a)object).w();
                }
                n8 = 0;
                object = null;
                com.transsion.ninegridview.a.e((a)object2, false);
            }
        }
    }

    public void onDisconnected() {
        com.transsion.ninegridview.a.e(this.a, true);
    }
}

