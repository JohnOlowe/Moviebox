package com.transsion.member.promotion;

import android.view.View;

/* compiled from: source */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MemberPromotionDialog f55593a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f55594b;

    public /* synthetic */ e(MemberPromotionDialog memberPromotionDialog, View view) {
        this.f55593a = memberPromotionDialog;
        this.f55594b = view;
    }

    public final void run() {
        MemberPromotionDialog.B0(this.f55593a, this.f55594b);
    }
}
