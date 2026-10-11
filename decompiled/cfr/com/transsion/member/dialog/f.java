/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import com.transsion.member.dialog.MemberBasicDialog;
import com.transsion.memberapi.MemberPriceData;
import kotlin.jvm.functions.Function1;

public final class f
implements Function1 {
    public final /* synthetic */ MemberBasicDialog a;

    public /* synthetic */ f(MemberBasicDialog memberBasicDialog) {
        this.a = memberBasicDialog;
    }

    public final Object invoke(Object object) {
        MemberBasicDialog memberBasicDialog = this.a;
        object = (MemberPriceData)object;
        return MemberBasicDialog.o0(memberBasicDialog, (MemberPriceData)object);
    }
}

