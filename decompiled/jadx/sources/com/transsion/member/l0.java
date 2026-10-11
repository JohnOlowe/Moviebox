package com.transsion.member;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;

/* compiled from: source */
public final /* synthetic */ class l0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppCompatTextView f55504a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f55505b;

    public /* synthetic */ l0(AppCompatTextView appCompatTextView, View view) {
        this.f55504a = appCompatTextView;
        this.f55505b = view;
    }

    public final void run() {
        MemberPremiumFragment.P0(this.f55504a, this.f55505b);
    }
}
