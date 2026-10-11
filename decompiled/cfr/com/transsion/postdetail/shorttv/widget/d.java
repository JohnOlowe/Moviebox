/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.view.View;
import com.transsion.postdetail.shorttv.widget.ShortTVCollectionView;

public final class d
implements View.OnClickListener {
    public final /* synthetic */ ShortTVCollectionView a;

    public /* synthetic */ d(ShortTVCollectionView shortTVCollectionView) {
        this.a = shortTVCollectionView;
    }

    public final void onClick(View view) {
        ShortTVCollectionView.b(this.a, view);
    }
}

