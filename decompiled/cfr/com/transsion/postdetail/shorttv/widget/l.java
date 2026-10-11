/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.view.View;
import com.transsion.postdetail.shorttv.widget.ShortTvCategoryView;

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

