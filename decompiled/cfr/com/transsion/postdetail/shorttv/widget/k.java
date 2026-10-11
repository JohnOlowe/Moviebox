/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.view.View;
import com.transsion.postdetail.shorttv.widget.ShortTvCategoryView;

public final class k
implements View.OnClickListener {
    public final /* synthetic */ ShortTvCategoryView a;

    public /* synthetic */ k(ShortTvCategoryView shortTvCategoryView) {
        this.a = shortTvCategoryView;
    }

    public final void onClick(View view) {
        ShortTvCategoryView.e(this.a, view);
    }
}

