/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import com.transsion.member.view.MemberBasicView;
import com.transsion.member.view.MemberBasicView$startPay$1$error$1;
import com.transsion.member.view.MemberBasicView$startPay$1$success$1;
import com.transsion.payment.lib.b;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

public final class MemberBasicView$startPay$1
implements b {
    final /* synthetic */ MemberBasicView a;
    final /* synthetic */ String b;

    MemberBasicView$startPay$1(MemberBasicView memberBasicView, String string2) {
        this.a = memberBasicView;
        this.b = string2;
    }

    public void a(Integer n8, String string2, boolean bl, String charSequence) {
        Object object = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("MemberBasicView payment failed ");
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(", ");
        ((StringBuilder)charSequence).append(n8);
        charSequence = ((StringBuilder)charSequence).toString();
        a$a.m((a$a)object, (String)charSequence, false, 2, null);
        object = this.a;
        charSequence = this.b;
        MemberBasicView.access$reportPurchaseFailure((MemberBasicView)object, (String)charSequence, n8, string2);
        n0 n02 = o0.a(y0.c());
        object = this.a;
        MemberBasicView$startPay$1$error$1 memberBasicView$startPay$1$error$1 = new MemberBasicView$startPay$1$error$1((MemberBasicView)object, n8, string2, null);
        i.d(n02, null, null, memberBasicView$startPay$1$error$1, 3, null);
    }

    public void b(boolean bl) {
    }

    public void c(int n8, String charSequence, String string2) {
        Intrinsics.h(charSequence, "balance");
        Object object = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("MemberBasicView payment succeed ");
        ((StringBuilder)charSequence).append(string2);
        charSequence = ((StringBuilder)charSequence).toString();
        a$a.g((a$a)object, (String)charSequence, false, 2, null);
        MemberBasicView.access$setShouldRefreshPurchasedInfo$p(this.a, true);
        object = this.a;
        charSequence = this.b;
        MemberBasicView.access$reportPurchaseSuccess((MemberBasicView)object, (String)charSequence);
        n0 n02 = o0.a(y0.c());
        object = this.a;
        MemberBasicView$startPay$1$success$1 memberBasicView$startPay$1$success$1 = new MemberBasicView$startPay$1$success$1((MemberBasicView)object, null);
        i.d(n02, null, null, memberBasicView$startPay$1$success$1, 3, null);
    }
}

