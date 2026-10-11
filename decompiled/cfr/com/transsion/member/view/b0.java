/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.content.Context;
import com.transsion.member.view.MemberProView;
import kotlin.jvm.functions.Function0;

public final class b0
implements Function0 {
    public final /* synthetic */ MemberProView a;
    public final /* synthetic */ Context b;

    public /* synthetic */ b0(MemberProView memberProView, Context context) {
        this.a = memberProView;
        this.b = context;
    }

    public final Object invoke() {
        MemberProView memberProView = this.a;
        Context context = this.b;
        return MemberProView.f(memberProView, context);
    }
}

