/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.baseui.util.f;
import com.transsion.postdetail.shorttv.ShortTVHomeFragment;
import so.t;

public final class ShortTVHomeFragment$b$a
extends f {
    final /* synthetic */ ShortTVHomeFragment e;
    final /* synthetic */ int f;

    ShortTVHomeFragment$b$a(ShortTVHomeFragment shortTVHomeFragment, int n8) {
        this.e = shortTVHomeFragment;
        this.f = n8;
    }

    public void c(View view) {
    }

    public void d(View object) {
        int n8;
        object = (t)this.e.getMViewBinding();
        if (object != null && (object = ((t)object).c) != null) {
            int n9 = this.f;
            ((ViewPager2)object).setCurrentItem(n9, false);
        }
        if ((n8 = this.f) == 0) {
            object = this.e;
            ShortTVHomeFragment.j0((ShortTVHomeFragment)object, 0);
        }
    }
}

