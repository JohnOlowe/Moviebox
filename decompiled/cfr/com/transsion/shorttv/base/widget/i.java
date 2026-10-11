/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.widget;

import android.content.Context;
import android.view.View;
import com.transsion.shorttv.base.widget.NoNetworkBigView;

public final class i
implements View.OnClickListener {
    public final /* synthetic */ Context a;

    public /* synthetic */ i(Context context) {
        this.a = context;
    }

    public final void onClick(View view) {
        NoNetworkBigView.h(this.a, view);
    }
}

