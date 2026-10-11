/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import bh.b;
import bh.b$a;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.bean.ImmVideoRequestEntity;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import lg.a$a;
import okhttp3.RequestBody;
import vg.a;

final class ShortTvViewModel$getShortTVTrending$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ImmVideoRequestEntity $requestEntity;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$getShortTVTrending$1$1(ImmVideoRequestEntity immVideoRequestEntity, ShortTvViewModel shortTvViewModel, Continuation continuation) {
        this.$requestEntity = immVideoRequestEntity;
        this.this$0 = shortTvViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ImmVideoRequestEntity immVideoRequestEntity = this.$requestEntity;
        ShortTvViewModel shortTvViewModel = this.this$0;
        ShortTvViewModel$getShortTVTrending$1$1 shortTvViewModel$getShortTVTrending$1$1 = new ShortTvViewModel$getShortTVTrending$1$1(immVideoRequestEntity, shortTvViewModel, continuation);
        shortTvViewModel$getShortTVTrending$1$1.L$0 = object;
        return shortTvViewModel$getShortTVTrending$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (ShortTvViewModel$getShortTVTrending$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$getShortTVTrending$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 2;
        int n10 = 1;
        if (n8 != 0) {
            if (n8 != n10) {
                if (n8 == n9) {
                    ResultKt.b(object);
                    return Unit.a;
                }
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            object2 = (c)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object2 = object = this.L$0;
            object2 = (c)object;
            object = b.a;
            Object object4 = o.j(this.$requestEntity);
            Object object5 = "toJson(...)";
            Intrinsics.g(object4, (String)object5);
            object = ((b$a)object).a(object4);
            if (object == null) return Unit.a;
            object4 = this.this$0;
            object5 = lg.a.a;
            vg.a$a a$a = a.a;
            String string2 = a$a.a();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Trending  host:");
            stringBuilder.append(string2);
            stringBuilder.append("/wefeed-mobile-bff/shorts/most-trending");
            String string3 = stringBuilder.toString();
            int n11 = 4;
            string2 = "ShortTvViewModel";
            a$a.f((a$a)object5, string2, string3, false, n11, null);
            object4 = ShortTvViewModel.t((ShortTvViewModel)object4);
            object5 = a$a.a();
            this.L$0 = object2;
            this.label = n10;
            object = object4.h((String)object5, (RequestBody)object, this);
            if (object == object3) {
                return object3;
            }
        }
        object = ((BaseDto)object).getData();
        n10 = 0;
        this.L$0 = null;
        this.label = n9;
        object = object2.emit(object, this);
        if (object != object3) return Unit.a;
        return object3;
    }
}

