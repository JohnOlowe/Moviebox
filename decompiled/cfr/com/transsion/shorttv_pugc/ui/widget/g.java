/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import com.transsion.shorttv_pugc.bean.ShortTVItem;
import com.transsion.shorttv_pugc.ui.widget.ShortTvAdView;

public final class g
implements View.OnClickListener {
    public final /* synthetic */ ShortTVItem a;

    public /* synthetic */ g(ShortTVItem shortTVItem) {
        this.a = shortTVItem;
    }

    public final void onClick(View view) {
        ShortTvAdView.a(this.a, view);
    }
}

