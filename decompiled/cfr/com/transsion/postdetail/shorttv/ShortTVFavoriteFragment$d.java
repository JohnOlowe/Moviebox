/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.shorttv.ShortTVFavoriteFragment;
import com.transsion.postdetail.shorttv.j;
import sj.a;

public final class ShortTVFavoriteFragment$d
implements a {
    final /* synthetic */ ShortTVFavoriteFragment a;

    ShortTVFavoriteFragment$d(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        this.a = shortTVFavoriteFragment;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a(int n8, long l8, View object) {
        int n9;
        object = this.a.b1();
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        if (n9 <= n8) {
            return;
        }
        object = this.a.b1();
        if (object == null) return;
        if ((object = ((BaseQuickAdapter)object).getData()) == null) return;
        object = (Subject)object.get(n8);
        Object object2 = object;
        if (object == null) return;
        j j8 = ShortTVFavoriteFragment.U0(this.a);
        String string2 = this.a.getPageName();
        object = this.a;
        String string3 = ((ShortTVFavoriteFragment)object).a1();
        j8.a(string2, (Subject)object2, n8, l8, string3);
    }
}

