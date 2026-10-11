/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.view.View;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import di.a;
import java.util.List;
import jg.c;
import kotlin.collections.CollectionsKt;
import lg.a$a;

public final class NativeCardPageAdHelper$c
extends a {
    final /* synthetic */ NativeCardPageAdHelper d;

    NativeCardPageAdHelper$c(NativeCardPageAdHelper nativeCardPageAdHelper) {
        this.d = nativeCardPageAdHelper;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        Object object2 = NativeCardPageAdHelper.i(this.d);
        if (object2 != null) {
            c.g((View)object2);
        }
        a$a a$a = lg.a.a;
        object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onBiddingError() --> p0 = ");
        ((StringBuilder)object2).append((String)object);
        String string2 = ((StringBuilder)object2).toString();
        a$a.f(a$a, "NativeCardPage", string2, false, 4, null);
    }

    public void j(BiddingIntermediateMaterialBean list2) {
        super.j((BiddingIntermediateMaterialBean)((Object)list2));
        NativeCardPageAdHelper nativeCardPageAdHelper = this.d;
        list2 = list2 != null ? CollectionsKt.e(list2) : null;
        nativeCardPageAdHelper.v(list2);
    }

    public void k(List list2) {
        super.k(list2);
        this.d.v(list2);
    }

    public void p(BiddingIntermediateMaterialBean object) {
        super.p((BiddingIntermediateMaterialBean)object);
        object = NativeCardPageAdHelper.i(this.d);
        if (object != null) {
            c.g((View)object);
        }
        a$a.f(lg.a.a, "NativeCardPage", "onBiddingWrapperAdShowError()", false, 4, null);
    }
}

