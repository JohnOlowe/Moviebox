package com.transsion.member;

import android.content.Context;
import com.tn.lib.widget.toast.core.h;
import com.transsion.payment.lib.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class MemberFragment$startPay$1$1 implements b {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ MemberFragment f55248a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ String f55249b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ Ref.BooleanRef f55250c;

    MemberFragment$startPay$1$1(MemberFragment memberFragment, String str, Ref.BooleanRef booleanRef) {
        this.f55248a = memberFragment;
        this.f55249b = str;
        this.f55250c = booleanRef;
    }

    public void a(Integer num, String str, boolean z10, String str2) {
        a.C0299a aVar = a.f27369a;
        String str3 = null;
        a.C0299a.m(aVar, "Payment failed " + str + ", " + num, false, 2, (Object) null);
        if (num != null && num.intValue() == -30) {
            Ref.BooleanRef booleanRef = this.f55250c;
            if (!booleanRef.element) {
                booleanRef.element = true;
                h hVar = h.f33286a;
                Context context = this.f55248a.getContext();
                if (context != null) {
                    str3 = context.getString(R$string.member_pay_pending);
                }
                hVar.l(str3);
            }
        } else if (num != null && num.intValue() == 1003) {
            this.f55248a.j1(this.f55249b, num, str);
            h hVar2 = h.f33286a;
            Context context2 = this.f55248a.getContext();
            if (context2 != null) {
                str3 = context2.getString(R$string.member_pay_processing);
            }
            hVar2.l(str3);
            if (this.f55248a.getContext() != null) {
                this.f55248a.L0();
            }
        } else {
            this.f55248a.j1(this.f55249b, num, str);
            if (this.f55248a.getContext() != null) {
                this.f55248a.L0();
            }
            t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new MemberFragment$startPay$1$1$error$3(this.f55248a, (Continuation<? super MemberFragment$startPay$1$1$error$3>) null), 3, (Object) null);
        }
    }

    public void b(boolean z10) {
        if (z10) {
            this.f55248a.showLoading();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00a2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(int r10, java.lang.String r11, java.lang.String r12) {
        /*
            r9 = this;
            java.lang.String r10 = "balance"
            kotlin.jvm.internal.Intrinsics.h(r11, r10)
            lg.a$a r10 = lg.a.f27369a
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "Payment succeed "
            r11.append(r0)
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r0 = 0
            r1 = 2
            r2 = 0
            lg.a.C0299a.g(r10, r11, r0, r1, r2)
            com.transsion.member.MemberFragment r11 = r9.f55248a
            com.transsion.memberapi.MemberDetail r11 = r11.f1948g
            if (r11 == 0) goto L_0x0031
            com.transsion.memberapi.MemberInfo r11 = r11.getMemberInfo()
            if (r11 == 0) goto L_0x0031
            boolean r11 = r11.isActive()
            goto L_0x0032
        L_0x0031:
            r11 = r0
        L_0x0032:
            r3 = 1
            if (r11 == 0) goto L_0x0050
            com.transsion.member.MemberFragment r11 = r9.f55248a
            com.transsion.memberapi.MemberDetail r11 = r11.f1948g
            if (r11 == 0) goto L_0x004b
            com.transsion.memberapi.MemberInfo r11 = r11.getMemberInfo()
            if (r11 == 0) goto L_0x004b
            int r11 = r11.getMemberType()
            if (r11 != r1) goto L_0x004b
            r11 = r3
            goto L_0x004c
        L_0x004b:
            r11 = r0
        L_0x004c:
            if (r11 == 0) goto L_0x0050
            r11 = r3
            goto L_0x0051
        L_0x0050:
            r11 = r0
        L_0x0051:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "after pay isPremium:  "
            r4.append(r5)
            r4.append(r11)
            java.lang.String r11 = r4.toString()
            lg.a.C0299a.g(r10, r11, r0, r1, r2)
            com.transsion.member.MemberFragment r11 = r9.f55248a
            r11.f1960s = r3
            java.lang.String r11 = "Should refresh purchased info"
            lg.a.C0299a.g(r10, r11, r0, r1, r2)
            com.transsion.member.MemberFragment r10 = r9.f55248a
            java.lang.String r11 = r9.f55249b
            r10.k1(r11)
            kotlinx.coroutines.a2 r10 = kotlinx.coroutines.y0.c()
            kotlinx.coroutines.n0 r3 = kotlinx.coroutines.o0.a(r10)
            com.transsion.member.MemberFragment$startPay$1$1$success$1 r6 = new com.transsion.member.MemberFragment$startPay$1$1$success$1
            com.transsion.member.MemberFragment r10 = r9.f55248a
            r6.<init>(r10, r2)
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r3, r4, r5, r6, r7, r8)
            com.transsion.member.MemberFragment r10 = r9.f55248a
            androidx.lifecycle.LifecycleCoroutineScope r3 = androidx.lifecycle.v.a(r10)
            com.transsion.member.MemberFragment$startPay$1$1$success$2 r6 = new com.transsion.member.MemberFragment$startPay$1$1$success$2
            r6.<init>(r12, r2)
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r3, r4, r5, r6, r7, r8)
            com.transsion.member.MemberFragment r10 = r9.f55248a
            android.content.Context r10 = r10.getContext()
            if (r10 == 0) goto L_0x00a7
            com.transsion.member.MemberFragment r10 = r9.f55248a
            r10.L0()
        L_0x00a7:
            kotlinx.coroutines.a2 r10 = kotlinx.coroutines.y0.c()
            kotlinx.coroutines.n0 r3 = kotlinx.coroutines.o0.a(r10)
            com.transsion.member.MemberFragment$startPay$1$1$success$4 r6 = new com.transsion.member.MemberFragment$startPay$1$1$success$4
            com.transsion.member.MemberFragment r10 = r9.f55248a
            r6.<init>(r10, r2)
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberFragment$startPay$1$1.c(int, java.lang.String, java.lang.String):void");
    }
}
