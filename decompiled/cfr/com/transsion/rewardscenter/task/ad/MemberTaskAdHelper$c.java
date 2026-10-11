/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper;
import com.transsion.rewardscenter.task.ad.v$c;
import di.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskAdHelper$c
extends a {
    final /* synthetic */ MemberTaskAdHelper d;

    MemberTaskAdHelper$c(MemberTaskAdHelper memberTaskAdHelper) {
        this.d = memberTaskAdHelper;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        object = MemberTaskAdHelper.N(this.d);
        if (object != null) {
            List list2 = CollectionsKt.l();
            object.invoke(list2);
        }
    }

    public void k(List object) {
        super.k((List)object);
        if (object != null) {
            Object object2 = this.d;
            Serializable serializable = Boolean.TRUE;
            Object object3 = "MemberTaskStageNativeScene";
            object = MemberTaskAdHelper.D((MemberTaskAdHelper)object2, (String)object3, (List)object, (Boolean)serializable);
            if ((object2 = MemberTaskAdHelper.N((MemberTaskAdHelper)object2)) != null) {
                object = (Iterable)object;
                int n8 = CollectionsKt.v((Iterable)object, 10);
                serializable = new ArrayList(n8);
                object = object.iterator();
                while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                    object3 = (BiddingIntermediateMaterialBean)object.next();
                    object3 = this.x((BiddingIntermediateMaterialBean)object3);
                    serializable.add(object3);
                }
                object2.invoke(serializable);
            }
        }
    }

    public final v$c x(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Intrinsics.h(biddingIntermediateMaterialBean, "bean");
        String string2 = this.d.g(biddingIntermediateMaterialBean);
        v$c v$c = new v$c(biddingIntermediateMaterialBean, null, null, null, null, string2, false, 0L, 0L, 478, null);
        return v$c;
    }
}

