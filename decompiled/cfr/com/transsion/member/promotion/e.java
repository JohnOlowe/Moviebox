/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import android.view.View;
import com.transsion.member.promotion.MemberPromotionDialog;

public final class e
implements Runnable {
    public final /* synthetic */ MemberPromotionDialog a;
    public final /* synthetic */ View b;

    public /* synthetic */ e(MemberPromotionDialog memberPromotionDialog, View view) {
        this.a = memberPromotionDialog;
        this.b = view;
    }

    public final void run() {
        MemberPromotionDialog memberPromotionDialog = this.a;
        View view = this.b;
        MemberPromotionDialog.q0(memberPromotionDialog, view);
    }
}

