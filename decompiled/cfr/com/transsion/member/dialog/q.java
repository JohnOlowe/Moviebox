/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.view.View;
import com.transsion.member.dialog.MemberProDialog;
import kotlin.jvm.functions.Function1;

public final class q
implements Function1 {
    public final /* synthetic */ MemberProDialog a;

    public /* synthetic */ q(MemberProDialog memberProDialog) {
        this.a = memberProDialog;
    }

    public final Object invoke(Object object) {
        MemberProDialog memberProDialog = this.a;
        object = (View)object;
        return MemberProDialog.q0(memberProDialog, (View)object);
    }
}

