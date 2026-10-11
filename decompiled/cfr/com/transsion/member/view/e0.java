/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import com.transsion.member.view.MemberProView;
import kotlin.jvm.functions.Function1;

public final class e0
implements Function1 {
    public final /* synthetic */ MemberProView a;
    public final /* synthetic */ String b;

    public /* synthetic */ e0(MemberProView memberProView, String string2) {
        this.a = memberProView;
        this.b = string2;
    }

    public final Object invoke(Object object) {
        MemberProView memberProView = this.a;
        String string2 = this.b;
        object = (String)object;
        return MemberProView.c(memberProView, string2, (String)object);
    }
}

