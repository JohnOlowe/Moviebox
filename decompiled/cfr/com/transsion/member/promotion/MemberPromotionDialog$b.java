/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import android.os.CountDownTimer;
import com.transsion.member.promotion.MemberPromotionDialog;

public final class MemberPromotionDialog$b
extends CountDownTimer {
    final /* synthetic */ MemberPromotionDialog a;

    MemberPromotionDialog$b(long l8, MemberPromotionDialog memberPromotionDialog) {
        this.a = memberPromotionDialog;
        super(l8, 1000L);
    }

    public void onFinish() {
        MemberPromotionDialog.u0(this.a, null);
        MemberPromotionDialog.v0(this.a, 0L);
        MemberPromotionDialog.t0(this.a);
    }

    public void onTick(long l8) {
        MemberPromotionDialog.v0(this.a, l8);
    }
}

