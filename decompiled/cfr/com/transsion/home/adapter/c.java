/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.home.adapter.b;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.videodetail.music.ui.MusicTabLikedFragment;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends FragmentStateAdapter {
    private final ViewPager2 a;
    private final int b;
    private final String c;

    public c(ViewPager2 viewPager2, int n8, String string2, Fragment fragment) {
        Intrinsics.h(fragment, "fragment");
        super(fragment);
        this.a = viewPager2;
        this.b = n8;
        this.c = string2;
    }

    public static /* synthetic */ Unit g(c c9) {
        return com.transsion.home.adapter.c.h(c9);
    }

    private static final Unit h(c object) {
        object = ((c)object).a;
        if (object != null) {
            ((ViewPager2)object).setCurrentItem(0);
        }
        return Unit.a;
    }

    public Fragment createFragment(int n8) {
        Object object;
        if (n8 != 0) {
            int n9 = 1;
            if (n8 != n9) {
                object = new MusicTabLikedFragment();
            } else {
                object = new MusicTabLikedFragment();
                b b9 = new b(this);
                ((MusicTabLikedFragment)object).m1(b9);
            }
        } else {
            object = SubTabFragment.u;
            int n10 = this.b;
            String string2 = this.c;
            object = ((SubTabFragment$a)object).b(n10, string2);
        }
        return object;
    }

    public int getItemCount() {
        return 2;
    }
}

