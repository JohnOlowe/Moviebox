/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import com.transsion.shorttv_pugc.ui.widget.ShortTvCategoryView;

public final class i
implements View.OnClickListener {
    public final /* synthetic */ ShortTvCategoryView a;

    public /* synthetic */ i(ShortTvCategoryView shortTvCategoryView) {
        this.a = shortTvCategoryView;
    }

    public final void onClick(View view) {
        ShortTvCategoryView.e(this.a, view);
    }
}

