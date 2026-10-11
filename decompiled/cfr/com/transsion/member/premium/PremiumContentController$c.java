/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import android.view.ViewTreeObserver;
import com.transsion.member.premium.PremiumContentController;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import java.io.Serializable;

public final class PremiumContentController$c
implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ PremiumContentController a;
    final /* synthetic */ MemberDetail b;

    PremiumContentController$c(PremiumContentController premiumContentController, MemberDetail memberDetail) {
        this.a = premiumContentController;
        this.b = memberDetail;
    }

    public void onGlobalLayout() {
        int n8;
        PremiumContentController.k(this.a).getViewTreeObserver().removeOnGlobalLayoutListener(this);
        PremiumContentController premiumContentController = this.a;
        MemberInfo memberInfo = this.b.getMemberInfo();
        int n9 = 0;
        if (memberInfo != null) {
            n8 = memberInfo.getVipLevel();
        } else {
            n8 = 0;
            memberInfo = null;
        }
        Serializable serializable = this.b.getMemberInfo();
        if (serializable != null && (serializable = ((MemberInfo)serializable).getDaysLeft()) != null) {
            n9 = (Integer)serializable;
        }
        PremiumContentController.j(premiumContentController, n8, n9);
    }
}

