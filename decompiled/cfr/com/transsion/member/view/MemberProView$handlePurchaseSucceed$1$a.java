/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import com.transsion.member.view.MemberProView;
import kotlin.jvm.functions.Function0;
import zm.k;

public final class MemberProView$handlePurchaseSucceed$1$a
implements k {
    final /* synthetic */ MemberProView a;

    MemberProView$handlePurchaseSucceed$1$a(MemberProView memberProView) {
        this.a = memberProView;
    }

    public void b() {
        Function0 function0 = MemberProView.access$getOnPurchaseSucceed$p(this.a);
        if (function0 != null) {
            function0.invoke();
        }
    }
}

