/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.view.View;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.ui.widget.ShortTvAdView;

public final class j
implements View.OnClickListener {
    public final /* synthetic */ ShortTVItem a;

    public /* synthetic */ j(ShortTVItem shortTVItem) {
        this.a = shortTVItem;
    }

    public final void onClick(View view) {
        ShortTvAdView.a(this.a, view);
    }
}

