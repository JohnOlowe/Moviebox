/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.content.Context;
import com.hisavana.common.bean.TAdErrorCode;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper$rewardAdListener$1$onBiddingLoad$1;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenter.task.ad.v$b;
import com.transsion.rewardscenter.utils.p;
import di.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class MemberTaskAdHelper$rewardAdListener$1
extends a {
    final /* synthetic */ MemberTaskAdHelper d;

    MemberTaskAdHelper$rewardAdListener$1(MemberTaskAdHelper memberTaskAdHelper) {
        this.d = memberTaskAdHelper;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        object = MemberTaskAdHelper.E(this.d);
        int n8 = R$string.common_failed;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        n8 = 0;
        Boolean bl = null;
        p.a(false, (String)object);
        object = MemberTaskAdHelper.L(this.d);
        if (object != null) {
            bl = Boolean.FALSE;
            object.invoke(bl);
        }
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        MemberTaskAdHelper memberTaskAdHelper = this.d;
        n0 n02 = MemberTaskAdHelper.F(memberTaskAdHelper);
        if (n02 != null) {
            memberTaskAdHelper = this.d;
            MemberTaskAdHelper$rewardAdListener$1$onBiddingLoad$1 memberTaskAdHelper$rewardAdListener$1$onBiddingLoad$1 = new MemberTaskAdHelper$rewardAdListener$1$onBiddingLoad$1(memberTaskAdHelper, biddingIntermediateMaterialBean, null);
            int n8 = 3;
            i.d(n02, null, null, memberTaskAdHelper$rewardAdListener$1$onBiddingLoad$1, n8, null);
        }
    }

    public void o(BiddingIntermediateMaterialBean object) {
        super.o((BiddingIntermediateMaterialBean)object);
        if (object != null) {
            object = this.d;
            Object object2 = new v$b(null, 1, null);
            int n8 = 2;
            BaseStageTaskAdHelper.A((BaseStageTaskAdHelper)object, (v)object2, null, n8, null);
            object = MemberTaskAdHelper.L((MemberTaskAdHelper)object);
            if (object != null) {
                object2 = Boolean.TRUE;
                object.invoke(object2);
            }
        }
    }
}

