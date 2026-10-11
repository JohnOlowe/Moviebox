/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.preload;

import android.app.Activity;
import android.view.LayoutInflater;
import com.transsion.home.R$layout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MainXMLPreloadControlImp$1$opMovieRankResult$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Activity $activity;
    int label;

    MainXMLPreloadControlImp$1$opMovieRankResult$1(Activity activity, Continuation continuation) {
        this.$activity = activity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Activity activity = this.$activity;
        object = new MainXMLPreloadControlImp$1$opMovieRankResult$1(activity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MainXMLPreloadControlImp$1$opMovieRankResult$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MainXMLPreloadControlImp$1$opMovieRankResult$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = LayoutInflater.from(this.$activity);
            n8 = R$layout.post_list_item_op_movie_rank;
            return ((LayoutInflater)object).inflate(n8, null);
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

