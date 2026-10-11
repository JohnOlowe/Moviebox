/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.widget.ShortTVFavoriteView;
import xr.a;

public final class ShortTVFavoriteView$b
implements a {
    final /* synthetic */ ShortTVFavoriteView a;

    ShortTVFavoriteView$b(ShortTVFavoriteView shortTVFavoriteView) {
        this.a = shortTVFavoriteView;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a(int n8, long l8, View object) {
        int n9;
        object = ShortTVFavoriteView.access$getHeaderAdapter$p(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        if (n9 <= n8) {
            return;
        }
        object = ShortTVFavoriteView.access$getHeaderAdapter$p(this.a);
        if (object == null) return;
        if ((object = ((BaseQuickAdapter)object).getData()) == null) return;
        object = (Subject)object.get(n8);
        Object object2 = object;
        if (object == null) return;
        object = this.a;
        ss.a a9 = ShortTVFavoriteView.access$getRecReport$p((ShortTVFavoriteView)object);
        Long l9 = l8;
        ShortTVFavoriteView shortTVFavoriteView = this.a;
        String string2 = ShortTVFavoriteView.access$getItemOptType(shortTVFavoriteView);
        String string3 = "minitv_explore";
        a9.a(string3, (Subject)object2, n8, l9, string2);
    }
}

