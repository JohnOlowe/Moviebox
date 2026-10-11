/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.view.View;
import com.transsion.member.view.MemberLayoutView;

public final class v
implements View.OnScrollChangeListener {
    public final /* synthetic */ MemberLayoutView a;

    public /* synthetic */ v(MemberLayoutView memberLayoutView) {
        this.a = memberLayoutView;
    }

    public final void onScrollChange(View view, int n8, int n9, int n10, int n11) {
        MemberLayoutView.d(this.a, view, n8, n9, n10, n11);
    }
}

