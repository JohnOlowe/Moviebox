/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.view.View;
import com.transsion.member.view.MemberProView;
import kotlin.jvm.functions.Function1;

public final class a0
implements Function1 {
    public final /* synthetic */ MemberProView a;

    public /* synthetic */ a0(MemberProView memberProView) {
        this.a = memberProView;
    }

    public final Object invoke(Object object) {
        MemberProView memberProView = this.a;
        object = (View)object;
        return MemberProView.b(memberProView, (View)object);
    }
}

