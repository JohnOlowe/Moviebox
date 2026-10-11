/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.viewmodel.subscription;

import androidx.lifecycle.b0;
import bh.b;
import bh.b$a;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.room.sub.viewmodel.subscription.UgcTrendingHomeViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import okhttp3.RequestBody;
import vg.a;

final class UgcTrendingHomeViewModel$getUgcHomeTrendingData$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Integer $page;
    final /* synthetic */ String $sort;
    Object L$0;
    int label;
    final /* synthetic */ UgcTrendingHomeViewModel this$0;

    UgcTrendingHomeViewModel$getUgcHomeTrendingData$1(Integer n8, UgcTrendingHomeViewModel ugcTrendingHomeViewModel, String string2, Continuation continuation) {
        this.$page = n8;
        this.this$0 = ugcTrendingHomeViewModel;
        this.$sort = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Integer n8 = this.$page;
        UgcTrendingHomeViewModel ugcTrendingHomeViewModel = this.this$0;
        String string2 = this.$sort;
        object = new UgcTrendingHomeViewModel$getUgcHomeTrendingData$1(n8, ugcTrendingHomeViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UgcTrendingHomeViewModel$getUgcHomeTrendingData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UgcTrendingHomeViewModel$getUgcHomeTrendingData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4;
        Object object5 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            object5 = (UgcTrendingHomeViewModel)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = new JsonObject();
            object4 = "page";
            object3 = this.$page;
            ((JsonObject)object).addProperty((String)object4, (Number)object3);
            object4 = "perPage";
            object3 = this.this$0;
            object3 = UgcTrendingHomeViewModel.c((UgcTrendingHomeViewModel)object3);
            ((JsonObject)object).addProperty((String)object4, (Number)object3);
            object4 = "sort";
            object3 = this.$sort;
            ((JsonObject)object).addProperty((String)object4, (String)object3);
            object4 = b.a;
            object = ((JsonElement)object).toString();
            object3 = "toString(...)";
            Intrinsics.g(object, (String)object3);
            object = ((b$a)object4).a(object);
            if (object == null) return Unit.a;
            object4 = this.this$0;
            object3 = UgcTrendingHomeViewModel.d((UgcTrendingHomeViewModel)object4);
            object2 = a.a;
            object2 = ((vg.a$a)object2).a();
            this.L$0 = object4;
            this.label = n9;
            if ((object = object3.a((String)object2, (RequestBody)object, this)) == object5) {
                return object5;
            }
            object5 = object4;
        }
        try {
            object = (BaseDto)object;
            object3 = lg.a.a;
            object2 = "UgcTrendingHomeViewModel";
            object4 = new StringBuilder();
            String string2 = "Feed Home Trending: ";
            ((StringBuilder)object4).append(string2);
            ((StringBuilder)object4).append(object);
            string2 = ((StringBuilder)object4).toString();
            int n10 = 4;
            a$a.f((a$a)object3, (String)object2, string2, false, n10, null);
            object5 = ((UgcTrendingHomeViewModel)object5).f();
            object = ((BaseDto)object).getData();
            ((b0)object5).n(object);
            return Unit.a;
        }
        catch (Exception exception) {}
        exception.printStackTrace();
        object5 = lg.a.a;
        object4 = UgcTrendingHomeViewModel.class.getSimpleName();
        Intrinsics.g(object4, "getSimpleName(...)");
        String string3 = exception.getMessage();
        object3 = new StringBuilder();
        object2 = "exceptionHandler ";
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(string3);
        string3 = ((StringBuilder)object3).toString();
        ((a$a)object5).i((String)object4, string3, n9 != 0);
        return Unit.a;
    }
}

