/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.view.View;
import com.transsion.member.dialog.MemberBasicDialog;
import kotlin.jvm.functions.Function1;

public final class h
implements Function1 {
    public final /* synthetic */ MemberBasicDialog a;

    public /* synthetic */ h(MemberBasicDialog memberBasicDialog) {
        this.a = memberBasicDialog;
    }

    public final Object invoke(Object object) {
        MemberBasicDialog memberBasicDialog = this.a;
        object = (View)object;
        return MemberBasicDialog.p0(memberBasicDialog, (View)object);
    }
}

