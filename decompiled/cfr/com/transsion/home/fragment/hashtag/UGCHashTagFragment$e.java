/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment;
import com.transsion.home.hashtag.HashTagViewModel;
import com.transsion.home.hashtag.model.HashTagTab;
import gl.p;
import java.util.List;
import lg.a;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class UGCHashTagFragment$e
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ List a;
    final /* synthetic */ UGCHashTagFragment b;

    UGCHashTagFragment$e(List list2, UGCHashTagFragment uGCHashTagFragment) {
        this.a = list2;
        this.b = uGCHashTagFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        Object object = (p)this.b.getMViewBinding();
        if (object != null && (object = ((p)object).c) != null) {
            ((MagicIndicator)object).onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        Object object = (p)this.b.getMViewBinding();
        if (object != null && (object = ((p)object).c) != null) {
            ((MagicIndicator)object).onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        Object object = ((HashTagTab)this.a.get(n8)).getId();
        Object object2 = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onPageSelected: position=");
        charSequence.append(n8);
        charSequence.append(", filterId=");
        charSequence.append((String)object);
        String string2 = charSequence.toString();
        int n9 = 4;
        charSequence = "/home/hashtag";
        a$a.f((a$a)object2, (String)charSequence, string2, false, n9, null);
        object2 = UGCHashTagFragment.f0(this.b);
        ((HashTagViewModel)object2).w((String)object);
        object = (p)this.b.getMViewBinding();
        if (object != null && (object = ((p)object).c) != null) {
            ((MagicIndicator)object).onPageSelected(n8);
        }
    }
}

