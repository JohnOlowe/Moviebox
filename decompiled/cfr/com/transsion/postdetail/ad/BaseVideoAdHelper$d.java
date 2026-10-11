/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import android.os.CountDownTimer;
import android.widget.TextView;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.postdetail.ad.AdInterceptTimerView;
import com.transsion.postdetail.ad.BaseVideoAdHelper;
import kotlin.jvm.internal.Ref$LongRef;
import so.f;

public final class BaseVideoAdHelper$d
extends CountDownTimer {
    final /* synthetic */ BaseVideoAdHelper a;
    final /* synthetic */ Ref$LongRef b;

    BaseVideoAdHelper$d(long l8, BaseVideoAdHelper baseVideoAdHelper, Ref$LongRef ref$LongRef) {
        this.a = baseVideoAdHelper;
        this.b = ref$LongRef;
        super(l8, 1000L);
    }

    public void onFinish() {
        this.a.R();
        BaseVideoAdHelper baseVideoAdHelper = this.a;
        int n8 = baseVideoAdHelper.Q0();
        if (n8 == 0) {
            n8 = this.a.r0();
            Object object = this.a;
            ((BaseVideoAdHelper)object).n1(++n8);
            baseVideoAdHelper = this.a;
            object = baseVideoAdHelper.t0();
            object = object != null ? ((AbsAdBidding)object).n0() : null;
            String string2 = "VideoInterpolateBidScene";
            BaseVideoAdHelper.C(baseVideoAdHelper, string2, (BiddingIntermediateMaterialBean)object);
            baseVideoAdHelper = this.a;
            baseVideoAdHelper.F1(string2);
        }
    }

    public void onTick(long l8) {
        Object object = this.a.d0();
        if (object != null && (object = ((AdInterceptTimerView)object).getBind()) != null && (object = ((f)object).d) != null) {
            long l9;
            Object object2 = this.a;
            Ref$LongRef ref$LongRef = this.b;
            long l10 = ref$LongRef.element;
            ref$LongRef.element = l9 = (long)-1 + l10;
            object2 = BaseVideoAdHelper.w((BaseVideoAdHelper)object2, l10);
            ((TextView)object).setText((CharSequence)object2);
        }
    }
}

