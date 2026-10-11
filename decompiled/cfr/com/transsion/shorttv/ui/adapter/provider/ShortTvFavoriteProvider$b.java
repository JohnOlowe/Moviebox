/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.provider.ShortTvFavoriteProvider;
import xr.a;

public final class ShortTvFavoriteProvider$b
implements a {
    final /* synthetic */ ShortTvFavoriteProvider a;

    ShortTvFavoriteProvider$b(ShortTvFavoriteProvider shortTvFavoriteProvider) {
        this.a = shortTvFavoriteProvider;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a(int n8, long l8, View object) {
        int n9;
        object = ShortTvFavoriteProvider.D(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        if (n9 <= n8) {
            return;
        }
        object = ShortTvFavoriteProvider.D(this.a);
        if (object == null) return;
        if ((object = ((BaseQuickAdapter)object).getData()) == null) return;
        object = (Subject)object.get(n8);
        Object object2 = object;
        if (object == null) return;
        object = this.a;
        ss.a a9 = ShortTvFavoriteProvider.F((ShortTvFavoriteProvider)object);
        Long l9 = l8;
        ShortTvFavoriteProvider shortTvFavoriteProvider = this.a;
        String string2 = ShortTvFavoriteProvider.E(shortTvFavoriteProvider);
        String string3 = "minitv_explore";
        a9.a(string3, (Subject)object2, n8, l9, string2);
    }
}

