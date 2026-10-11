/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import com.transsion.member.dialog.MemberTaskCheckInDialog;
import com.transsion.memberapi.MemberTaskSubmitCheckInRes;
import kotlin.jvm.functions.Function1;

public final class a0
implements Function1 {
    public final /* synthetic */ MemberTaskCheckInDialog a;

    public /* synthetic */ a0(MemberTaskCheckInDialog memberTaskCheckInDialog) {
        this.a = memberTaskCheckInDialog;
    }

    public final Object invoke(Object object) {
        MemberTaskCheckInDialog memberTaskCheckInDialog = this.a;
        object = (MemberTaskSubmitCheckInRes)object;
        return MemberTaskCheckInDialog.p0(memberTaskCheckInDialog, (MemberTaskSubmitCheckInRes)object);
    }
}

