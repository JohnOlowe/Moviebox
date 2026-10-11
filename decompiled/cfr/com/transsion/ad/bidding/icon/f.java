/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.ps.distribute.PSDistributionRequestManager;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.scene.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import qi.b;

public final class f
extends di.a {
    private di.a d;
    private boolean e;

    public static /* synthetic */ Object A(f f9, int n8, String string2, String string3, Continuation continuation, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = 0;
        }
        if ((n9 &= 4) != 0) {
            string3 = "";
        }
        return f9.z(n8, string2, string3, continuation);
    }

    private final int y(String string2) {
        return a.a.o(string2, 10);
    }

    public final void B(boolean bl) {
        this.e = bl;
    }

    public final void C(di.a a9) {
        this.d = a9;
    }

    public void e(TAdErrorCode tAdErrorCode, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.e(tAdErrorCode, biddingIntermediateMaterialBean);
        di.a a9 = this.d;
        if (a9 != null) {
            a9.e(tAdErrorCode, biddingIntermediateMaterialBean);
        }
    }

    public void v(List iterator) {
        Object object;
        super.v((List)((Object)iterator));
        boolean bl = this.e;
        if (bl) {
            object = new ArrayList();
            if (iterator != null) {
                boolean bl2;
                iterator = ((Iterable)((Object)iterator)).iterator();
                while (bl2 = iterator.hasNext()) {
                    b b9 = b.a;
                    RecommendInfo recommendInfo = (RecommendInfo)iterator.next();
                    String string2 = recommendInfo.getPackageName();
                    boolean bl3 = b9.c(string2);
                    if (bl3) continue;
                    object.add(recommendInfo);
                }
            }
            iterator = object;
        }
        if ((object = this.d) != null) {
            ((di.a)object).v((List)((Object)iterator));
        }
    }

    public final void x() {
        this.d = null;
    }

    public final Object z(int n8, String object, String string2, Continuation continuation) {
        PSDistributionRequestManager pSDistributionRequestManager = PSDistributionRequestManager.a;
        int n9 = this.y((String)object);
        Object object2 = pSDistributionRequestManager.d(n8, n9, (String)object, string2, this, continuation);
        if (object2 == (object = IntrinsicsKt.f())) {
            return object2;
        }
        return Unit.a;
    }
}

