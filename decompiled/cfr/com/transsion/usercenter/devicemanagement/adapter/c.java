/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.adapter;

import android.view.View;
import com.transsion.usercenter.devicemanagement.adapter.d;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ d a;
    public final /* synthetic */ String b;

    public /* synthetic */ c(d d9, String string2) {
        this.a = d9;
        this.b = string2;
    }

    public final void onClick(View view) {
        d d9 = this.a;
        String string2 = this.b;
        d.B1(d9, string2, view);
    }
}

