/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.bottom;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.home.fragment.bottom.BottomOpFragment;
import gl.j;
import jl.c;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class BottomOpFragment$b
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ BottomOpFragment a;

    BottomOpFragment$b(BottomOpFragment bottomOpFragment) {
        this.a = bottomOpFragment;
    }

    public static /* synthetic */ void a(BottomOpFragment bottomOpFragment, int n8) {
        BottomOpFragment$b.b(bottomOpFragment, n8);
    }

    private static final void b(BottomOpFragment object, int n8) {
        if ((object = (j)((BaseFragment)object).getMViewBinding()) != null && (object = ((j)object).h) != null) {
            ((MagicIndicator)object).onPageSelected(n8);
        }
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        Object object = (j)this.a.getMViewBinding();
        if (object != null && (object = ((j)object).h) != null) {
            ((MagicIndicator)object).onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        Object object = (j)this.a.getMViewBinding();
        if (object != null && (object = ((j)object).h) != null) {
            ((MagicIndicator)object).onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        Object object = (j)this.a.getMViewBinding();
        if (object != null && (object = ((j)object).h) != null) {
            BottomOpFragment bottomOpFragment = this.a;
            c c9 = new c(bottomOpFragment, n8);
            ((View)object).post(c9);
        }
        if (n8 == 0) {
            Object object2 = (j)this.a.getMViewBinding();
            if (object2 != null && (object2 = ((j)object2).j) != null) {
                int n9 = 8;
                ((View)object2).setVisibility(n9);
            }
        } else {
            Object object3 = (j)this.a.getMViewBinding();
            if (object3 != null && (object3 = ((j)object3).j) != null) {
                boolean bl = false;
                object = null;
                ((View)object3).setVisibility(0);
            }
        }
    }
}

