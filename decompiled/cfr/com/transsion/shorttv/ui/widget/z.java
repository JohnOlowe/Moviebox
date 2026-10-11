/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.view.View;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;

public final class z
implements View.OnClickListener {
    public final /* synthetic */ ShortTvVideoItemView a;

    public /* synthetic */ z(ShortTvVideoItemView shortTvVideoItemView) {
        this.a = shortTvVideoItemView;
    }

    public final void onClick(View view) {
        ShortTvVideoItemView.j(this.a, view);
    }
}

