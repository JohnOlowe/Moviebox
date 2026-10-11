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
import lg.a;
import lg.a$a;
import nh.m;
import yq.j;

final class SearchViewModel$searchWork$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ RequestSearchEntity $request;
    int label;
    final /* synthetic */ SearchViewModel this$0;

    SearchViewModel$searchWork$1(SearchViewModel searchViewModel, RequestSearchEntity requestSearchEntity, Continuation continuation) {
        this.this$0 = searchViewModel;
        this.$request = requestSearchEntity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SearchViewModel searchViewModel = this.this$0;
        RequestSearchEntity requestSearchEntity = this.$request;
        object = new SearchViewModel$searchWork$1(searchViewModel, requestSearchEntity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SearchViewModel$searchWork$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SearchViewModel$searchWork$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Throwable throwable2;
        Object object3;
        Object object4;
        int n8;
        int n9;
        Object object5;
        block11: {
            block10: {
                object5 = IntrinsicsKt.f();
                n9 = this.label;
                n8 = 1;
                if (n9 != 0) {
                    if (n9 != n8) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    try {
                        ResultKt.b(object);
                        break block10;
                    }
                    finally {
                        break block11;
                    }
                }
                ResultKt.b(object);
                object = this.this$0;
                object4 = this.$request;
                try {
                    object3 = Result.Companion;
                    object = SearchViewModel.i((SearchViewModel)object);
                    this.label = n8;
                    object = ((j)object).i((RequestSearchEntity)object4, this);
                    if (object != object5) break block10;
                    return object5;
                }
                catch (Throwable throwable2) {}
            }
            object = (BaseDto)object;
            return Result.constructor-impl(object);
        }
        object5 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object5 = this.this$0;
        n9 = Result.isSuccess-impl(object) ? 1 : 0;
        if (n9 != 0) {
            object4 = object;
            object4 = (BaseDto)object;
            object2 = SearchViewModel.g((SearchViewModel)object5);
            object4 = ((BaseDto)object4).getData();
            ((b0)object2).n(object4);
        }
        if ((object = Result.exceptionOrNull-impl(object)) == null) return Unit.a;
        object4 = a.a;
        object3 = String.valueOf(((Throwable)object).getMessage());
        int n10 = 4;
        object2 = "liup";
        a$a.z((a$a)object4, (String)object2, (String)object3, false, n10, null);
        object = m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            object = h.a;
            object4 = Utils.a();
            n8 = R$string.no_error_content;
            object4 = ((Context)object4).getString(n8);
            ((h)object).l((CharSequence)object4);
        } else {
            object = h.a;
            object4 = Utils.a();
            n8 = R$string.no_network_toast;
            object4 = ((Context)object4).getString(n8);
            ((h)object).l((CharSequence)object4);
        }
        object = SearchViewModel.g((SearchViewModel)object5);
        object5 = null;
        ((b0)object).n(null);
        return Unit.a;
    }
}

