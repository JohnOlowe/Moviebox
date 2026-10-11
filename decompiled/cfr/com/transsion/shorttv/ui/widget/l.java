/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.view.View;
import com.transsion.shorttv.ui.widget.ShortTvCategoryView;

public final class l
implements View.OnClickListener {
    public final /* synthetic */ ShortTvCategoryView a;

    public /* synthetic */ l(ShortTvCategoryView shortTvCategoryView) {
        this.a = shortTvCategoryView;
    }

    public final void onClick(View view) {
        ShortTvCategoryView.d(this.a, view);
    }
}

