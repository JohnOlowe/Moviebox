/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVBannerAdapter$onBindViewHolder$1$2$1;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVBannerAdapter$onBindViewHolder$1$2$2;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVBannerAdapter$onBindViewHolder$1$2$a;
import com.transsion.shorttv_pugc.ui.adapter.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class ShortTVBannerAdapter$onBindViewHolder$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ b $holder;
    final /* synthetic */ BannerData $item;
    int label;

    ShortTVBannerAdapter$onBindViewHolder$1$2(BannerData bannerData, b b9, Continuation continuation) {
        this.$item = bannerData;
        this.$holder = b9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BannerData bannerData = this.$item;
        b b9 = this.$holder;
        object = new ShortTVBannerAdapter$onBindViewHolder$1$2(bannerData, b9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVBannerAdapter$onBindViewHolder$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVBannerAdapter$onBindViewHolder$1$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object3 = this.$item;
            b b9 = this.$holder;
            object = new ShortTVBannerAdapter$onBindViewHolder$1$2$1((BannerData)object3, b9, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((kotlinx.coroutines.flow.b)object, (CoroutineContext)object3);
            object3 = new ShortTVBannerAdapter$onBindViewHolder$1$2$2(null);
            object = d.f((kotlinx.coroutines.flow.b)object, (Function3)object3);
            b9 = this.$holder;
            object3 = new ShortTVBannerAdapter$onBindViewHolder$1$2$a(b9);
            this.label = n9;
            object = object.a((c)object3, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

