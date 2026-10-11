package com.transsion.ad.bidding.icon;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.ps.distribute.PSDistributionRequestManager;
import com.transsion.ad.ps.model.RecommendInfo;
import di.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import qi.b;

/* compiled from: source */
public final class f extends a {

    /* renamed from: d  reason: collision with root package name */
    private a f51316d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f51317e;

    public static /* synthetic */ Object A(f fVar, int i11, String str, String str2, Continuation continuation, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            str2 = "";
        }
        return fVar.z(i11, str, str2, continuation);
    }

    private final int y(String str) {
        return com.transsion.ad.scene.a.f51559a.o(str, 10);
    }

    public final void B(boolean z10) {
        this.f51317e = z10;
    }

    public final void C(a aVar) {
        this.f51316d = aVar;
    }

    public void e(TAdErrorCode tAdErrorCode, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.e(tAdErrorCode, biddingIntermediateMaterialBean);
        a aVar = this.f51316d;
        if (aVar != null) {
            aVar.e(tAdErrorCode, biddingIntermediateMaterialBean);
        }
    }

    public void v(List list) {
        super.v(list);
        if (this.f51317e) {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    RecommendInfo recommendInfo = (RecommendInfo) it.next();
                    if (!b.f62987a.c(recommendInfo.getPackageName())) {
                        arrayList.add(recommendInfo);
                    }
                }
            }
            list = arrayList;
        }
        a aVar = this.f51316d;
        if (aVar != null) {
            aVar.v(list);
        }
    }

    public final void x() {
        this.f51316d = null;
    }

    public final Object z(int i11, String str, String str2, Continuation continuation) {
        Object d11 = PSDistributionRequestManager.f51543a.d(i11, y(str), str, str2, this, continuation);
        if (d11 == IntrinsicsKt.f()) {
            return d11;
        }
        return Unit.f74408a;
    }
}
