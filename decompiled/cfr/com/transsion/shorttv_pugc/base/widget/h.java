/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.view.View;
import com.transsion.shorttv_pugc.base.widget.NoNetworkBigView;

public final class h
implements View.OnClickListener {
    public final /* synthetic */ Context a;

    public /* synthetic */ h(Context context) {
        this.a = context;
    }

    public final void onClick(View view) {
        NoNetworkBigView.i(this.a, view);
    }
}

