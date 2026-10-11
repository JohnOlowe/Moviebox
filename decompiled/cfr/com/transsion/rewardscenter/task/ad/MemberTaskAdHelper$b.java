/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper;
import com.transsion.rewardscenter.task.ad.v$a;
import di.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTaskAdHelper$b
extends a {
    final /* synthetic */ MemberTaskAdHelper d;

    MemberTaskAdHelper$b(MemberTaskAdHelper memberTaskAdHelper) {
        this.d = memberTaskAdHelper;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        object = MemberTaskAdHelper.I(this.d);
        if (object != null) {
            List list2 = CollectionsKt.l();
            object.invoke(list2);
        }
    }

    public void k(List object) {
        super.k((List)object);
        if (object != null) {
            Object object2;
            MemberTaskAdHelper memberTaskAdHelper = this.d;
            Object object3 = Boolean.FALSE;
            Object object4 = "MemberTaskRegularNativeScene";
            object = MemberTaskAdHelper.D(memberTaskAdHelper, (String)object4, (List)object, (Boolean)object3);
            int n8 = CollectionsKt.v((Iterable)object, 10);
            object3 = new ArrayList(n8);
            object = object.iterator();
            while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object4 = (BiddingIntermediateMaterialBean)object.next();
                object4 = this.x((BiddingIntermediateMaterialBean)object4);
                object3.add(object4);
            }
            int n9 = memberTaskAdHelper.u();
            n8 = 0;
            object4 = null;
            int n10 = 1;
            if (n9 <= 0) {
                n9 = n10;
            } else {
                n9 = 0;
                object = null;
            }
            int n11 = memberTaskAdHelper.t();
            if (n11 <= 0) {
                n8 = n10;
            }
            if (n9 != 0) {
                object = new ArrayList();
                object3 = object3.iterator();
                while ((n10 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                    Object object5 = object2 = object3.next();
                    object5 = (v$a)object2;
                    n11 = ((v$a)object5).k() ? 1 : 0;
                    if (n11 != 0) continue;
                    object.add(object2);
                }
                object3 = object;
            }
            if (n8 != 0) {
                object = new ArrayList();
                object3 = object3.iterator();
                while ((n8 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                    object2 = object4 = object3.next();
                    object2 = (v$a)object4;
                    n10 = ((v$a)object2).k() ? 1 : 0;
                    if (n10 == 0) continue;
                    object.add(object4);
                }
                object3 = object;
            }
            if ((n9 = (int)(object3.isEmpty() ? 1 : 0)) == 0 && (object = MemberTaskAdHelper.I(memberTaskAdHelper)) != null) {
                object.invoke(object3);
            }
        }
    }

    public final v$a x(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Intrinsics.h(biddingIntermediateMaterialBean, "bean");
        String string2 = this.d.g(biddingIntermediateMaterialBean);
        boolean bl = this.d.i(biddingIntermediateMaterialBean);
        v$a v$a = new v$a(biddingIntermediateMaterialBean, null, null, null, null, string2, bl, false, 0L, 414, null);
        return v$a;
    }
}

