/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import com.transsion.member.dialog.MemberBasicDialog;
import com.transsion.memberapi.AllMemberRightsData;
import kotlin.jvm.functions.Function1;
import wm.f;

public final class g
implements Function1 {
    public final /* synthetic */ f a;

    public /* synthetic */ g(f f9) {
        this.a = f9;
    }

    public final Object invoke(Object object) {
        f f9 = this.a;
        object = (AllMemberRightsData)object;
        return MemberBasicDialog.q0(f9, (AllMemberRightsData)object);
    }
}

