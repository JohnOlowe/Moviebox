/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import android.os.Build;
import android.view.View;
import com.transsion.transfer.impl.TransferStatusActivity;
import com.transsion.transfer.impl.g;
import com.transsion.transfer.impl.t0;
import gv.b;
import kotlin.jvm.internal.Intrinsics;

public final class TransferStatusActivity$g
implements g {
    final /* synthetic */ TransferStatusActivity a;

    TransferStatusActivity$g(TransferStatusActivity transferStatusActivity) {
        this.a = transferStatusActivity;
    }

    public static /* synthetic */ void c(TransferStatusActivity transferStatusActivity, String string2) {
        TransferStatusActivity$g.d(transferStatusActivity, string2);
    }

    private static final void d(TransferStatusActivity transferStatusActivity, String string2) {
        TransferStatusActivity.l.a();
        TransferStatusActivity.y0(transferStatusActivity, true, string2);
    }

    public void a(String object, String string2) {
        Intrinsics.h(object, "clientIp");
        Intrinsics.h(string2, "clientDeviceName");
        object = ((b)this.a.getMViewBinding()).b();
        TransferStatusActivity transferStatusActivity = this.a;
        t0 t02 = new t0(transferStatusActivity, string2);
        ((View)object).post(t02);
    }

    public String b() {
        String string2 = Build.MODEL;
        Intrinsics.g(string2, "MODEL");
        return string2;
    }
}

