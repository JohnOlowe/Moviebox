/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.content.Context;
import com.transsion.member.view.MemberBasicView;
import kotlin.jvm.functions.Function0;

public final class h
implements Function0 {
    public final /* synthetic */ MemberBasicView a;
    public final /* synthetic */ Context b;

    public /* synthetic */ h(MemberBasicView memberBasicView, Context context) {
        this.a = memberBasicView;
        this.b = context;
    }

    public final Object invoke() {
        MemberBasicView memberBasicView = this.a;
        Context context = this.b;
        return MemberBasicView.e(memberBasicView, context);
    }
}

