/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view.native_ad;

import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.i;
import com.transsion.ad.bidding.base.w;
import com.transsion.ad.ps.model.ItemDetail;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.view.native_ad.BiddingIconView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BiddingIconView$bindIconView$4
extends SuspendLambda
implements Function2 {
    final /* synthetic */ w $adProviderBean;
    int label;
    final /* synthetic */ BiddingIconView this$0;

    BiddingIconView$bindIconView$4(w w8, BiddingIconView biddingIconView, Continuation continuation) {
        this.$adProviderBean = w8;
        this.this$0 = biddingIconView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        w w8 = this.$adProviderBean;
        BiddingIconView biddingIconView = this.this$0;
        object = new BiddingIconView$bindIconView$4(w8, biddingIconView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BiddingIconView$bindIconView$4)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BiddingIconView$bindIconView$4)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$adProviderBean.d();
            n8 = 0;
            Object object2 = null;
            if (object != null) {
                Object object3 = this.$adProviderBean;
                BiddingIconView biddingIconView = this.this$0;
                int n9 = ((Number)object).intValue();
                object = (TextView)((View)(object3 = ((w)object3).i())).findViewById(n9);
                if (object != null) {
                    object2 = biddingIconView.getRecommendInfo();
                    long l8 = object2 != null && (object2 = ((RecommendInfo)object2).getDetail()) != null && (object2 = ((ItemDetail)object2).getSourceSize()) != null ? Long.parseLong((String)object2) : 0L;
                    int n10 = 1;
                    object2 = i.b(l8, n10);
                    ((TextView)object).setText((CharSequence)object2);
                    object2 = object;
                }
            }
            return object2;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

