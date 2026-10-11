/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import com.transsion.member.view.MemberLayoutView;
import com.transsion.memberapi.MemberDetail;
import kotlin.jvm.functions.Function1;

public final class s
implements Function1 {
    public final /* synthetic */ MemberLayoutView a;

    public /* synthetic */ s(MemberLayoutView memberLayoutView) {
        this.a = memberLayoutView;
    }

    public final Object invoke(Object object) {
        MemberLayoutView memberLayoutView = this.a;
        object = (MemberDetail)object;
        return MemberLayoutView.c(memberLayoutView, (MemberDetail)object);
    }
}

