/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import com.transsion.shorttv_pugc.ui.widget.ShortTVFavoriteView;

public final class f
implements View.OnClickListener {
    public final /* synthetic */ ShortTVFavoriteView a;

    public /* synthetic */ f(ShortTVFavoriteView shortTVFavoriteView) {
        this.a = shortTVFavoriteView;
    }

    public final void onClick(View view) {
        ShortTVFavoriteView.b(this.a, view);
    }
}

