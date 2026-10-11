/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import com.transsion.member.dialog.MemberProDialog;
import com.transsion.memberapi.MemberPriceData;
import kotlin.jvm.functions.Function1;

public final class o
implements Function1 {
    public final /* synthetic */ MemberProDialog a;

    public /* synthetic */ o(MemberProDialog memberProDialog) {
        this.a = memberProDialog;
    }

    public final Object invoke(Object object) {
        MemberProDialog memberProDialog = this.a;
        object = (MemberPriceData)object;
        return MemberProDialog.p0(memberProDialog, (MemberPriceData)object);
    }
}

