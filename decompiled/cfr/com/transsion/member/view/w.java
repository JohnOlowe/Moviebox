/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.view.View;
import com.transsion.member.view.MemberLayoutView;
import kotlin.jvm.functions.Function1;

public final class w
implements Function1 {
    public final /* synthetic */ MemberLayoutView a;

    public /* synthetic */ w(MemberLayoutView memberLayoutView) {
        this.a = memberLayoutView;
    }

    public final Object invoke(Object object) {
        MemberLayoutView memberLayoutView = this.a;
        object = (View)object;
        return MemberLayoutView.a(memberLayoutView, (View)object);
    }
}

