/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.baseui.util.f;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment;
import gl.p;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class UGCHashTagFragment$c$a
extends f {
    final /* synthetic */ UGCHashTagFragment e;
    final /* synthetic */ int f;

    UGCHashTagFragment$c$a(UGCHashTagFragment uGCHashTagFragment, int n8) {
        this.e = uGCHashTagFragment;
        this.f = n8;
    }

    public void c(View view) {
    }

    public void d(View object) {
        boolean bl;
        int n8;
        object = (p)this.e.getMViewBinding();
        if (object != null && (object = ((p)object).d) != null) {
            n8 = this.f;
            bl = true;
            ((ViewPager2)object).setCurrentItem(n8, bl);
        }
        if ((object = (p)this.e.getMViewBinding()) != null && (object = ((p)object).c) != null) {
            n8 = this.f;
            bl = false;
            ((MagicIndicator)object).onPageScrolled(n8, 0.0f, 0);
        }
    }
}

