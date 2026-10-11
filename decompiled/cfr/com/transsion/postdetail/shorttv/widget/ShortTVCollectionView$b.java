/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.shorttv.j;
import com.transsion.postdetail.shorttv.widget.ShortTVCollectionView;
import sj.a;

public final class ShortTVCollectionView$b
implements a {
    final /* synthetic */ ShortTVCollectionView a;

    ShortTVCollectionView$b(ShortTVCollectionView shortTVCollectionView) {
        this.a = shortTVCollectionView;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a(int n8, long l8, View object) {
        int n9;
        object = ShortTVCollectionView.access$getHeaderAdapter$p(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        if (n9 <= n8) {
            return;
        }
        object = ShortTVCollectionView.access$getHeaderAdapter$p(this.a);
        if (object == null) return;
        if ((object = ((BaseQuickAdapter)object).getData()) == null) return;
        object = (Subject)object.get(n8);
        Object object2 = object;
        if (object == null) return;
        j j8 = ShortTVCollectionView.access$getRecReport$p(this.a);
        object = this.a;
        String string2 = ShortTVCollectionView.access$getItemOptType((ShortTVCollectionView)object);
        String string3 = "minitv_explore";
        j8.a(string3, (Subject)object2, n8, l8, string2);
    }
}

