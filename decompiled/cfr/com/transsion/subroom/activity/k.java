/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.view.View;
import com.transsion.subroom.activity.MainActivity;

public final class k
implements View.OnClickListener {
    public final /* synthetic */ MainActivity a;
    public final /* synthetic */ int b;

    public /* synthetic */ k(MainActivity mainActivity, int n8) {
        this.a = mainActivity;
        this.b = n8;
    }

    public final void onClick(View view) {
        MainActivity mainActivity = this.a;
        int n8 = this.b;
        MainActivity.w0(mainActivity, n8, view);
    }
}

