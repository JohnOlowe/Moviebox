/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.view.View;
import com.transsion.member.view.MemberBasicView;
import kotlin.jvm.functions.Function1;

public final class g
implements Function1 {
    public final /* synthetic */ MemberBasicView a;

    public /* synthetic */ g(MemberBasicView memberBasicView) {
        this.a = memberBasicView;
    }

    public final Object invoke(Object object) {
        MemberBasicView memberBasicView = this.a;
        object = (View)object;
        return MemberBasicView.a(memberBasicView, (View)object);
    }
}

