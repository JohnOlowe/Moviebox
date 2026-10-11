/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import com.transsion.member.view.MemberProView;
import com.transsion.member.view.MemberProView$startPay$1$error$1;
import com.transsion.member.view.MemberProView$startPay$1$success$1;
import com.transsion.payment.lib.b;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

public final class MemberProView$startPay$1
implements b {
    final /* synthetic */ MemberProView a;
    final /* synthetic */ String b;

    MemberProView$startPay$1(MemberProView memberProView, String string2) {
        this.a = memberProView;
        this.b = string2;
    }

    public void a(Integer n8, String string2, boolean bl, String charSequence) {
        Object object = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("MemberProView payment failed ");
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(", ");
        ((StringBuilder)charSequence).append(n8);
        charSequence = ((StringBuilder)charSequence).toString();
        a$a.m((a$a)object, (String)charSequence, false, 2, null);
        object = this.a;
        charSequence = this.b;
        MemberProView.access$reportPurchaseFailure((MemberProView)object, (String)charSequence, n8, string2);
        n0 n02 = o0.a(y0.c());
        object = this.a;
        MemberProView$startPay$1$error$1 memberProView$startPay$1$error$1 = new MemberProView$startPay$1$error$1((MemberProView)object, n8, string2, null);
        i.d(n02, null, null, memberProView$startPay$1$error$1, 3, null);
    }

    public void b(boolean bl) {
    }

    public void c(int n8, String charSequence, String string2) {
        Intrinsics.h(charSequence, "balance");
        Object object = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("MemberProView payment succeed ");
        ((StringBuilder)charSequence).append(string2);
        charSequence = ((StringBuilder)charSequence).toString();
        a$a.g((a$a)object, (String)charSequence, false, 2, null);
        MemberProView.access$setShouldRefreshPurchasedInfo$p(this.a, true);
        object = this.a;
        charSequence = this.b;
        MemberProView.access$reportPurchaseSuccess((MemberProView)object, (String)charSequence);
        n0 n02 = o0.a(y0.c());
        object = this.a;
        MemberProView$startPay$1$success$1 memberProView$startPay$1$success$1 = new MemberProView$startPay$1$success$1((MemberProView)object, null);
        i.d(n02, null, null, memberProView$startPay$1$success$1, 3, null);
    }
}

