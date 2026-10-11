/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.view.View;
import com.transsion.member.MemberPremiumFragment;
import wm.o;

public final class j0
implements View.OnScrollChangeListener {
    public final /* synthetic */ o a;
    public final /* synthetic */ MemberPremiumFragment b;

    public /* synthetic */ j0(o o8, MemberPremiumFragment memberPremiumFragment) {
        this.a = o8;
        this.b = memberPremiumFragment;
    }

    public final void onScrollChange(View view, int n8, int n9, int n10, int n11) {
        o o8 = this.a;
        MemberPremiumFragment memberPremiumFragment = this.b;
        MemberPremiumFragment.j0(o8, memberPremiumFragment, view, n8, n9, n10, n11);
    }
}

