/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.postdetail.shorttv.ShortTVHomeFragment;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class ShortTVHomeFragment$d
extends FragmentStateAdapter {
    final /* synthetic */ ShortTVHomeFragment a;

    ShortTVHomeFragment$d(ShortTVHomeFragment shortTVHomeFragment) {
        this.a = shortTVHomeFragment;
        super(shortTVHomeFragment);
    }

    public Fragment createFragment(int n8) {
        a$a a$a = lg.a.a;
        String string2 = ShortTVHomeFragment.f0(this.a);
        Intrinsics.g(string2, "access$getTAG$p(...)");
        CharSequence charSequence = new StringBuilder();
        charSequence.append("createFragment, position:");
        charSequence.append(n8);
        charSequence = charSequence.toString();
        a$a.f(a$a, string2, (String)charSequence, false, 4, null);
        return ShortTVHomeFragment.d0(this.a);
    }

    public int getItemCount() {
        return ShortTVHomeFragment.h0(this.a).length;
    }
}

