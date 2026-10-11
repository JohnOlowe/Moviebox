/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import android.view.ViewTreeObserver;
import com.transsion.member.premium.PremiumContentController;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import java.io.Serializable;

public final class PremiumContentController$e
implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ PremiumContentController a;

    PremiumContentController$e(PremiumContentController premiumContentController) {
        this.a = premiumContentController;
    }

    public void onGlobalLayout() {
        int n8;
        PremiumContentController.k(this.a).getViewTreeObserver().removeOnGlobalLayoutListener(this);
        PremiumContentController premiumContentController = this.a;
        Serializable serializable = (MemberDetail)PremiumContentController.l(premiumContentController).D().f();
        int n9 = 0;
        if (serializable != null && (serializable = ((MemberDetail)serializable).getMemberInfo()) != null) {
            n8 = ((MemberInfo)serializable).getVipLevel();
        } else {
            n8 = 0;
            serializable = null;
        }
        Serializable serializable2 = (MemberDetail)PremiumContentController.l(this.a).D().f();
        if (serializable2 != null && (serializable2 = ((MemberDetail)serializable2).getMemberInfo()) != null && (serializable2 = ((MemberInfo)serializable2).getDaysLeft()) != null) {
            n9 = (Integer)serializable2;
        }
        PremiumContentController.j(premiumContentController, n8, n9);
    }
}

