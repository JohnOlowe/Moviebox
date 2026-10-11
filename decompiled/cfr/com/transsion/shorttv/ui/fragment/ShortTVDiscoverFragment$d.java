/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;
import xr.a;

public final class ShortTVDiscoverFragment$d
implements a {
    final /* synthetic */ ShortTVDiscoverFragment a;

    ShortTVDiscoverFragment$d(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        this.a = shortTVDiscoverFragment;
    }

    public void a(int n8, long l8, View object) {
        Subject subject;
        int n9;
        int n10;
        int n11;
        object = this.a.S0();
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n11 = object.size();
        } else {
            n11 = 0;
            object = null;
        }
        if (n11 <= n8) {
            return;
        }
        object = this.a.S0();
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            object = (xs.a)object.get(n8);
        } else {
            n11 = 0;
            object = null;
        }
        if (object != null && (n10 = ((xs.a)object).d()) == (n9 = 1) && (subject = ((xs.a)object).b()) != null) {
            object = this.a;
            ss.a a9 = ShortTVDiscoverFragment.A0((ShortTVDiscoverFragment)object);
            String string2 = ((ShortTVDiscoverFragment)object).getPageName();
            Long l9 = l8;
            String string3 = ((ShortTVDiscoverFragment)object).R0();
            a9.a(string2, subject, n8, l9, string3);
        }
    }
}

