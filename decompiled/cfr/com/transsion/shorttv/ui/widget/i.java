/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.view.View;
import com.transsion.shorttv.ui.widget.ShortTVFavoriteView;

public final class i
implements View.OnClickListener {
    public final /* synthetic */ ShortTVFavoriteView a;

    public /* synthetic */ i(ShortTVFavoriteView shortTVFavoriteView) {
        this.a = shortTVFavoriteView;
    }

    public final void onClick(View view) {
        ShortTVFavoriteView.b(this.a, view);
    }
}

