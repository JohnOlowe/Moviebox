/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.content.Context;
import androidx.lifecycle.v;
import com.tn.lib.widget.toast.core.h;
import com.transsion.member.MemberFragment;
import com.transsion.member.MemberFragment$startPay$1$1$error$3;
import com.transsion.member.MemberFragment$startPay$1$1$success$1;
import com.transsion.member.MemberFragment$startPay$1$1$success$2;
import com.transsion.member.MemberFragment$startPay$1$1$success$4;
import com.transsion.member.R$string;
import com.transsion.payment.lib.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

public final class MemberFragment$startPay$1$1
implements b {
    final /* synthetic */ MemberFragment a;
    final /* synthetic */ String b;
    final /* synthetic */ Ref$BooleanRef c;

    MemberFragment$startPay$1$1(MemberFragment memberFragment, String string2, Ref$BooleanRef ref$BooleanRef) {
        this.a = memberFragment;
        this.b = string2;
        this.c = ref$BooleanRef;
    }

    public void a(Integer object, String object2, boolean n8, String charSequence) {
        int n9;
        Object object3 = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("Payment failed ");
        ((StringBuilder)charSequence).append((String)object2);
        ((StringBuilder)charSequence).append(", ");
        ((StringBuilder)charSequence).append(object);
        charSequence = ((StringBuilder)charSequence).toString();
        int n10 = 2;
        String string2 = null;
        a$a.m((a$a)object3, (String)charSequence, false, n10, null);
        if (object != null && (n8 = ((Integer)object).intValue()) == (n9 = -30)) {
            object = this.c;
            boolean bl = ((Ref$BooleanRef)object).element;
            if (!bl) {
                ((Ref$BooleanRef)object).element = bl = true;
                object = h.a;
                object2 = this.a.getContext();
                if (object2 != null) {
                    n8 = R$string.member_pay_pending;
                    string2 = ((Context)object2).getString(n8);
                }
                ((h)object).l(string2);
            }
        } else if (object != null && (n8 = ((Integer)object).intValue()) == (n9 = 1003)) {
            object3 = this.a;
            charSequence = this.b;
            MemberFragment.E0((MemberFragment)object3, (String)charSequence, (Integer)object, (String)object2);
            object = h.a;
            object2 = this.a.getContext();
            if (object2 != null) {
                n8 = R$string.member_pay_processing;
                string2 = ((Context)object2).getString(n8);
            }
            ((h)object).l(string2);
            object = this.a.getContext();
            if (object != null) {
                object = this.a;
                ((MemberFragment)object).L0();
            }
        } else {
            object3 = this.a;
            charSequence = this.b;
            MemberFragment.E0((MemberFragment)object3, (String)charSequence, (Integer)object, (String)object2);
            object = this.a.getContext();
            if (object != null) {
                object = this.a;
                ((MemberFragment)object).L0();
            }
            n0 n02 = o0.a(y0.c());
            object = this.a;
            MemberFragment$startPay$1$1$error$3 memberFragment$startPay$1$1$error$3 = new MemberFragment$startPay$1$1$error$3((MemberFragment)object, null);
            int n11 = 3;
            i.d(n02, null, null, memberFragment$startPay$1$1$error$3, n11, null);
        }
    }

    public void b(boolean bl) {
        if (bl) {
            MemberFragment memberFragment = this.a;
            memberFragment.showLoading();
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void c(int var1_1, String var2_2, String var3_3) {
        Intrinsics.h(var2_2, "balance");
        var4_4 = lg.a.a;
        var2_2 = new StringBuilder();
        var2_2.append("Payment succeed ");
        var2_2.append(var3_3);
        var2_2 = var2_2.toString();
        var5_5 = 2;
        a$a.g((a$a)var4_4, (String)var2_2, false, var5_5, null);
        var2_2 = MemberFragment.A0(this.a);
        if (var2_2 != null && (var2_2 = var2_2.getMemberInfo()) != null) {
            var6_6 = var2_2.isActive();
        } else {
            var6_6 = 0;
            var2_2 = null;
        }
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl-1000
        var2_2 = MemberFragment.A0(this.a);
        if (var2_2 != null && (var2_2 = var2_2.getMemberInfo()) != null && (var6_6 = var2_2.getMemberType()) == var5_5) {
            var6_6 = var7_7;
        } else {
            var6_6 = 0;
            var2_2 = null;
        }
        if (var6_6 != 0) {
            var6_6 = var7_7;
        } else lbl-1000:
        // 2 sources

        {
            var6_6 = 0;
            var2_2 = null;
        }
        var8_8 = new StringBuilder();
        var8_8.append("after pay isPremium:  ");
        var8_8.append((boolean)var6_6);
        var2_2 = var8_8.toString();
        a$a.g((a$a)var4_4, (String)var2_2, false, var5_5, null);
        MemberFragment.G0(this.a, (boolean)var7_7);
        a$a.g((a$a)var4_4, "Should refresh purchased info", false, var5_5, null);
        var4_4 = this.a;
        var2_2 = this.b;
        MemberFragment.F0((MemberFragment)var4_4, (String)var2_2);
        var9_9 = o0.a(y0.c());
        var4_4 = this.a;
        var10_10 /* !! */  = new MemberFragment$startPay$1$1$success$1((MemberFragment)var4_4, null);
        var11_11 = 3;
        var8_8 = null;
        i.d(var9_9, null, null, var10_10 /* !! */ , var11_11, null);
        var9_9 = v.a(this.a);
        var10_10 /* !! */  = new MemberFragment$startPay$1$1$success$2(var3_3, null);
        i.d(var9_9, null, null, var10_10 /* !! */ , var11_11, null);
        var4_4 = this.a.getContext();
        if (var4_4 != null) {
            var4_4 = this.a;
            var4_4.L0();
        }
        var9_9 = o0.a(y0.c());
        var4_4 = this.a;
        var10_10 /* !! */  = new MemberFragment$startPay$1$1$success$4((MemberFragment)var4_4, null);
        i.d(var9_9, null, null, var10_10 /* !! */ , 3, null);
    }
}

