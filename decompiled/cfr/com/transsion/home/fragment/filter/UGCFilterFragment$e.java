/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsion.home.fragment.filter.UGCFilterFragment;
import com.transsion.home.fragment.filter.UGCFilterFragment$TabType;
import hl.b;

public final class UGCFilterFragment$e
implements TabLayout$OnTabSelectedListener {
    final /* synthetic */ UGCFilterFragment a;

    UGCFilterFragment$e(UGCFilterFragment uGCFilterFragment) {
        this.a = uGCFilterFragment;
    }

    public void onTabReselected(TabLayout$Tab tabLayout$Tab) {
    }

    /*
     * WARNING - void declaration
     */
    public void onTabSelected(TabLayout$Tab object) {
        void var3_5;
        UGCFilterFragment$TabType uGCFilterFragment$TabType;
        UGCFilterFragment uGCFilterFragment = this.a;
        if (object != null) {
            int bl = ((TabLayout$Tab)object).getPosition();
        } else {
            boolean bl = false;
            uGCFilterFragment$TabType = null;
        }
        boolean bl = true;
        uGCFilterFragment$TabType = var3_5 != false ? (var3_5 != bl ? UGCFilterFragment$TabType.HOTTEST : UGCFilterFragment$TabType.LATEST) : UGCFilterFragment$TabType.FOR_U;
        UGCFilterFragment.U0(uGCFilterFragment, uGCFilterFragment$TabType);
        if (object != null) {
            uGCFilterFragment = this.a;
            UGCFilterFragment.F0(uGCFilterFragment, (TabLayout$Tab)object, bl);
        }
        if ((object = UGCFilterFragment.K0(this.a)) != null) {
            ((b)object).e();
        }
        UGCFilterFragment.V0(this.a, bl ? 1 : 0);
        UGCFilterFragment.T0(this.a, bl);
    }

    public void onTabUnselected(TabLayout$Tab tabLayout$Tab) {
        if (tabLayout$Tab != null) {
            UGCFilterFragment uGCFilterFragment = this.a;
            UGCFilterFragment.F0(uGCFilterFragment, tabLayout$Tab, false);
        }
    }
}

