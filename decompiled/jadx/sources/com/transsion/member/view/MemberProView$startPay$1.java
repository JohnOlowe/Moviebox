package com.transsion.member.view;

import com.transsion.payment.lib.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class MemberProView$startPay$1 implements b {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ MemberProView f55753a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ String f55754b;

    MemberProView$startPay$1(MemberProView memberProView, String str) {
        this.f55753a = memberProView;
        this.f55754b = str;
    }

    public void a(Integer num, String str, boolean z10, String str2) {
        a.C0299a aVar = a.f27369a;
        a.C0299a.m(aVar, "MemberProView payment failed " + str + ", " + num, false, 2, (Object) null);
        this.f55753a.r(this.f55754b, num, str);
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new MemberProView$startPay$1$error$1(this.f55753a, num, str, (Continuation<? super MemberProView$startPay$1$error$1>) null), 3, (Object) null);
    }

    public void c(int i11, String str, String str2) {
        Intrinsics.h(str, "balance");
        a.C0299a aVar = a.f27369a;
        a.C0299a.g(aVar, "MemberProView payment succeed " + str2, false, 2, (Object) null);
        this.f55753a.f55738n = true;
        this.f55753a.s(this.f55754b);
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new MemberProView$startPay$1$success$1(this.f55753a, (Continuation<? super MemberProView$startPay$1$success$1>) null), 3, (Object) null);
    }

    public void b(boolean z10) {
    }
}
