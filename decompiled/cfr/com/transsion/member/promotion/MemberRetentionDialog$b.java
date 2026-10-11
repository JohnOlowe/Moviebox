/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import android.os.CountDownTimer;
import com.transsion.member.promotion.MemberRetentionDialog;

public final class MemberRetentionDialog$b
extends CountDownTimer {
    final /* synthetic */ MemberRetentionDialog a;

    MemberRetentionDialog$b(long l8, MemberRetentionDialog memberRetentionDialog) {
        this.a = memberRetentionDialog;
        super(l8, 1000L);
    }

    public void onFinish() {
        MemberRetentionDialog.q0(this.a, null);
        MemberRetentionDialog.r0(this.a, 0L);
        MemberRetentionDialog.p0(this.a);
    }

    public void onTick(long l8) {
        MemberRetentionDialog.r0(this.a, l8);
    }
}

