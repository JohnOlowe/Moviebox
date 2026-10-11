/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.widget;

import android.view.View;
import com.transsion.shorttv.base.widget.DefaultView;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ View.OnClickListener a;

    public /* synthetic */ b(View.OnClickListener onClickListener) {
        this.a = onClickListener;
    }

    public final void onClick(View view) {
        DefaultView.f(this.a, view);
    }
}

