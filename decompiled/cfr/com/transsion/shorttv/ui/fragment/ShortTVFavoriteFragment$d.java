/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.fragment.ShortTVFavoriteFragment;
import xr.a;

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
        object = this.a.R0();
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        if (n9 <= n8) {
            return;
        }
        object = this.a.R0();
        if (object == null) return;
        if ((object = ((BaseQuickAdapter)object).getData()) == null) return;
        object = (Subject)object.get(n8);
        Object object2 = object;
        if (object == null) return;
        ss.a a9 = ShortTVFavoriteFragment.K0(this.a);
        object = this.a;
        String string2 = ((ShortTVFavoriteFragment)object).getPageName();
        Long l9 = l8;
        ShortTVFavoriteFragment shortTVFavoriteFragment = this.a;
        String string3 = shortTVFavoriteFragment.Q0();
        a9.a(string2, (Subject)object2, n8, l9, string3);
    }
}

