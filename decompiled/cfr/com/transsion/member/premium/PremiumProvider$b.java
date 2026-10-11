/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.member.c0;
import com.transsion.member.premium.PremiumProvider;
import com.transsion.memberapi.EntitlementsBean;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import hi.b;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import sg.a;
import yg.b$a;
import zm.j;

public final class PremiumProvider$b
extends a {
    final /* synthetic */ j d;
    final /* synthetic */ PremiumProvider e;

    PremiumProvider$b(j j8, PremiumProvider premiumProvider) {
        this.d = j8;
        this.e = premiumProvider;
    }

    public void a(String string2, String string3) {
        Object object = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("Fetch member detail failed ");
        charSequence.append(string2);
        charSequence.append(", ");
        charSequence.append(string3);
        String string4 = charSequence.toString();
        int n8 = 4;
        charSequence = "premium_api";
        a$a.l((a$a)object, (String)charSequence, string4, false, n8, null);
        object = this.d;
        if (object != null) {
            object.a(string2, string3);
        }
    }

    public void e(MemberDetail memberDetail) {
        Object object;
        super.c(memberDetail);
        if (memberDetail != null) {
            boolean bl;
            String string2;
            int n8;
            PremiumProvider.D(this.e, memberDetail);
            object = c0.a.b();
            Object object2 = o.j(PremiumProvider.C(this.e));
            Object object3 = "a81j4vNmh4ta13ST";
            ((MMKV)object).putString((String)object3, (String)object2);
            object = memberDetail.getMemberInfo();
            if (object != null) {
                object2 = yg.b.a;
                n8 = ((MemberInfo)object).getVipLevel();
                object3 = String.valueOf(n8);
                string2 = "X-PM-Level";
                ((b$a)object2).b(string2, (String)object3);
                bl = ((MemberInfo)object).isActive();
                object = String.valueOf(bl);
                object3 = "X-PM-Active";
                ((b$a)object2).b((String)object3, (String)object);
            }
            object = memberDetail.getEntitlements();
            int n9 = 0;
            object2 = null;
            if (object != null) {
                object = ((Iterable)object).iterator();
                while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                    object3 = ((EntitlementsBean)object.next()).getEntitlementKey();
                    n8 = Intrinsics.c(object3, string2 = "subject_ad_free") ? 1 : 0;
                    if (n8 == 0) continue;
                    n9 = 1;
                }
            }
            hi.b.a.c(n9 != 0);
            object3 = lg.a.a;
            bl = this.e.c();
            object2 = this.e;
            n9 = ((PremiumProvider)object2).f();
            int n10 = this.e.i();
            int n11 = this.e.t();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "Fetch member detail succeed --> isActive = ";
            stringBuilder.append(string3);
            stringBuilder.append(bl);
            stringBuilder.append(" --> FreeDownloadTimes = ");
            stringBuilder.append(n9);
            stringBuilder.append(" --> OnceDownloadLimit = ");
            stringBuilder.append(n10);
            object = " --> VipResolutionRatio = ";
            stringBuilder.append((String)object);
            stringBuilder.append(n11);
            String string4 = stringBuilder.toString();
            int n12 = 4;
            string2 = "premium_api";
            stringBuilder = null;
            a$a.f((a$a)object3, string2, string4, false, n12, null);
        } else {
            a$a a$a = lg.a.a;
            int n13 = 4;
            String string5 = "premium_api";
            String string6 = "Fetch member detail failed";
            a$a.l(a$a, string5, string6, false, n13, null);
        }
        object = this.d;
        if (object != null) {
            object.b(memberDetail);
        }
    }
}

