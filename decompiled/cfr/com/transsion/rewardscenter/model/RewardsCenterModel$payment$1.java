/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import androidx.lifecycle.u0;
import com.transsion.payment.lib.b;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.model.RewardsCenterModel$payment$1$success$1;
import com.transsion.rewardscenter.utils.p;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

public final class RewardsCenterModel$payment$1
implements b {
    final /* synthetic */ RewardsCenterModel a;

    RewardsCenterModel$payment$1(RewardsCenterModel rewardsCenterModel) {
        this.a = rewardsCenterModel;
    }

    public void a(Integer n8, String string2, boolean bl, String string3) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Payment failed ");
        stringBuilder.append(string2);
        string3 = ", ";
        stringBuilder.append(string3);
        stringBuilder.append(n8);
        String string4 = stringBuilder.toString();
        int n9 = 4;
        String string5 = "RewardsCenter";
        a$a.f(a$a, string5, string4, false, n9, null);
        if (string2 == null) {
            string2 = "top-up failed, Please try again.";
        }
        p.a(false, string2);
    }

    public void b(boolean bl) {
        a$a.f(lg.a.a, "RewardsCenter", "onPendingTransition()", false, 4, null);
    }

    public void c(int n8, String string2, String string3) {
        Intrinsics.h(string2, "balance");
        RewardsCenterModel.h(this.a, string3, false, 2, null);
        n0 n02 = u0.a(this.a);
        RewardsCenterModel rewardsCenterModel = this.a;
        RewardsCenterModel$payment$1$success$1 rewardsCenterModel$payment$1$success$1 = new RewardsCenterModel$payment$1$success$1(rewardsCenterModel, null);
        i.d(n02, null, null, rewardsCenterModel$payment$1$success$1, 3, null);
    }
}

