/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.transsion.member.MemberPremiumFragment;

public final class l0
implements Runnable {
    public final /* synthetic */ AppCompatTextView a;
    public final /* synthetic */ View b;

    public /* synthetic */ l0(AppCompatTextView appCompatTextView, View view) {
        this.a = appCompatTextView;
        this.b = view;
    }

    public final void run() {
        AppCompatTextView appCompatTextView = this.a;
        View view = this.b;
        MemberPremiumFragment.n0(appCompatTextView, view);
    }
}

