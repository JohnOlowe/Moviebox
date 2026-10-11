/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import com.transsion.member.view.MemberBasicView;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ MemberBasicView a;
    public final /* synthetic */ String b;

    public /* synthetic */ m(MemberBasicView memberBasicView, String string2) {
        this.a = memberBasicView;
        this.b = string2;
    }

    public final Object invoke(Object object) {
        MemberBasicView memberBasicView = this.a;
        String string2 = this.b;
        object = (String)object;
        return MemberBasicView.c(memberBasicView, string2, (String)object);
    }
}

