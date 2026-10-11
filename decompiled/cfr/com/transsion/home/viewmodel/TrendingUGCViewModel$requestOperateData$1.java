/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.report.launch.b;
import com.transsion.home.bean.MainOperateData;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.viewmodel.TrendingUGCViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import ol.e;
import ol.e$a;

final class TrendingUGCViewModel$requestOperateData$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ TrendingUGCViewModel this$0;

    TrendingUGCViewModel$requestOperateData$1(TrendingUGCViewModel trendingUGCViewModel, Continuation continuation) {
        this.this$0 = trendingUGCViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TrendingUGCViewModel trendingUGCViewModel = this.this$0;
        object = new TrendingUGCViewModel$requestOperateData$1(trendingUGCViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TrendingUGCViewModel$requestOperateData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TrendingUGCViewModel$requestOperateData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Class<MainOperateData> clazz = IntrinsicsKt.f();
        int n8 = this.label;
        String string2 = "";
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            clazz = (String)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = b.a.b().getString("trending_operating_version", string2);
            object3 = TrendingUGCViewModel.l(this.this$0);
            int n10 = HomeTabId.UGC_Trending.getValue();
            this.L$0 = object;
            this.label = n9;
            int n11 = 1;
            object2 = e$a.e((e)object3, null, n10, (String)object, this, n11, null);
            if (object2 == clazz) {
                return clazz;
            }
            clazz = object;
            object = object2;
        }
        object = (BaseDto)object;
        object2 = ((BaseDto)object).getCode();
        object3 = "0";
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 != 0 && (object2 = ((BaseDto)object).getData()) != null) {
            int n12;
            object = (MainOperateData)((BaseDto)object).getData();
            if (clazz != null && (n12 = clazz.length()) != 0 && object != null && (clazz = ((MainOperateData)object).getItems()) != null && (n12 = (int)(clazz.isEmpty() ? 1 : 0)) == n9 && (clazz = ((MainOperateData)object).getVersion()) != null && (n12 = clazz.length()) > 0) {
                object = b.a.b().getString("trending_operating_data", string2);
                clazz = MainOperateData.class;
                object = (MainOperateData)o.d((String)object, clazz);
            } else {
                clazz = this.this$0;
                TrendingUGCViewModel.n((TrendingUGCViewModel)((Object)clazz), (MainOperateData)object);
            }
            TrendingUGCViewModel.m(this.this$0, (MainOperateData)object);
            clazz = this.this$0.z();
            ((b0)((Object)clazz)).n(object);
            return Unit.a;
        }
        object = this.this$0.z();
        boolean bl = false;
        clazz = null;
        ((b0)object).n(null);
        return Unit.a;
    }
}

