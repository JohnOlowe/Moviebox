/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.view.View;
import com.transsion.shorttv_pugc.base.widget.DefaultView;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ View.OnClickListener a;

    public /* synthetic */ c(View.OnClickListener onClickListener) {
        this.a = onClickListener;
    }

    public final void onClick(View view) {
        DefaultView.f(this.a, view);
    }
}

