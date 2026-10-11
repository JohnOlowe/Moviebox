/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.viewmodel;

import android.content.Context;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.toast.core.h;
import com.transsion.search.net.RequestSearchEntity;
import com.transsion.search.viewmodel.SearchViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import nh.m;
import yq.j;

final class SearchViewModel$searchWorkV2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ RequestSearchEntity $request;
    int label;
    final /* synthetic */ SearchViewModel this$0;

    SearchViewModel$searchWorkV2$1(SearchViewModel searchViewModel, RequestSearchEntity requestSearchEntity, Continuation continuation) {
        this.this$0 = searchViewModel;
        this.$request = requestSearchEntity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SearchViewModel searchViewModel = this.this$0;
        RequestSearchEntity requestSearchEntity = this.$request;
        object = new SearchViewModel$searchWorkV2$1(searchViewModel, requestSearchEntity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SearchViewModel$searchWorkV2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SearchViewModel$searchWorkV2$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        int n8;
        int n9;
        Object object3;
        block12: {
            block11: {
                object3 = IntrinsicsKt.f();
                n9 = this.label;
                n8 = 1;
                if (n9 != 0) {
                    if (n9 != n8) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    try {
                        ResultKt.b(object);
                        break block11;
                    }
                    finally {
                        break block12;
                    }
                }
                ResultKt.b(object);
                object = this.this$0;
                object2 = this.$request;
                try {
                    // empty try
                }
                catch (Throwable throwable2) {}
                object = SearchViewModel.i((SearchViewModel)object);
                this.label = n8;
                object = ((j)object).i((RequestSearchEntity)object2, this);
                if (object != object3) break block11;
                return object3;
            }
            object = (BaseDto)object;
            return Result.constructor-impl(object);
        }
        object3 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object3 = this.this$0;
        n9 = Result.isSuccess-impl(object) ? 1 : 0;
        if (n9 != 0) {
            object2 = object;
            object2 = (BaseDto)object;
            b0 b02 = SearchViewModel.h((SearchViewModel)object3);
            object2 = ((BaseDto)object2).getData();
            b02.n(object2);
        }
        if ((object = Result.exceptionOrNull-impl(object)) == null) return Unit.a;
        object = m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            object = h.a;
            object2 = Utils.a();
            n8 = R$string.no_error_content;
            object2 = ((Context)object2).getString(n8);
            ((h)object).l((CharSequence)object2);
        } else {
            object = h.a;
            object2 = Utils.a();
            n8 = R$string.no_network_toast;
            object2 = ((Context)object2).getString(n8);
            ((h)object).l((CharSequence)object2);
        }
        object = SearchViewModel.h((SearchViewModel)object3);
        object3 = null;
        ((b0)object).n(null);
        return Unit.a;
    }
}

