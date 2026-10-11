/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import com.transsion.member.dialog.MemberTaskCheckInDialog;
import com.transsion.member.view.CheckInView;
import kotlin.jvm.functions.Function2;

public final class w
implements Function2 {
    public final /* synthetic */ CheckInView a;
    public final /* synthetic */ MemberTaskCheckInDialog b;

    public /* synthetic */ w(CheckInView checkInView, MemberTaskCheckInDialog memberTaskCheckInDialog) {
        this.a = checkInView;
        this.b = memberTaskCheckInDialog;
    }

    public final Object invoke(Object object, Object object2) {
        CheckInView checkInView = this.a;
        MemberTaskCheckInDialog memberTaskCheckInDialog = this.b;
        int n8 = (Integer)object;
        int n9 = (Integer)object2;
        return MemberTaskCheckInDialog.n0(checkInView, memberTaskCheckInDialog, n8, n9);
    }
}

