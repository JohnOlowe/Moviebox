/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import com.transsion.member.dialog.MemberProDialog;
import com.transsion.memberapi.AllMemberRightsData;
import kotlin.jvm.functions.Function1;
import wm.i;

public final class p
implements Function1 {
    public final /* synthetic */ i a;

    public /* synthetic */ p(i i8) {
        this.a = i8;
    }

    public final Object invoke(Object object) {
        i i8 = this.a;
        object = (AllMemberRightsData)object;
        return MemberProDialog.n0(i8, (AllMemberRightsData)object);
    }
}

