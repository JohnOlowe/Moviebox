/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.baseui.util.f;
import com.transsion.home.adapter.d;
import gl.j;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class d$a
extends f {
    final /* synthetic */ d e;
    final /* synthetic */ int f;

    d$a(d d9, int n8) {
        this.e = d9;
        this.f = n8;
    }

    public void c(View view) {
    }

    public void d(View object) {
        boolean bl;
        int n8;
        object = com.transsion.home.adapter.d.h(this.e);
        if (object != null && (object = ((j)object).k) != null) {
            n8 = this.f;
            bl = true;
            ((ViewPager2)object).setCurrentItem(n8, bl);
        }
        if ((object = com.transsion.home.adapter.d.h(this.e)) != null && (object = ((j)object).h) != null) {
            n8 = this.f;
            bl = false;
            ((MagicIndicator)object).onPageScrolled(n8, 0.0f, 0);
        }
    }
}

