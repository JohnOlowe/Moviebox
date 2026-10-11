/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.viewmodel.MovieViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import vg.a;
import vg.a$a;

final class MovieViewModel$getFilterItems$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Integer $tabId;
    final /* synthetic */ String $version;
    int label;
    final /* synthetic */ MovieViewModel this$0;

    MovieViewModel$getFilterItems$1(MovieViewModel movieViewModel, Integer n8, String string2, Continuation continuation) {
        this.this$0 = movieViewModel;
        this.$tabId = n8;
        this.$version = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MovieViewModel movieViewModel = this.this$0;
        Integer n8 = this.$tabId;
        String string2 = this.$version;
        object = new MovieViewModel$getFilterItems$1(movieViewModel, n8, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MovieViewModel$getFilterItems$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MovieViewModel$getFilterItems$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        Object object2;
        block8: {
            object2 = IntrinsicsKt.f();
            int n8 = this.label;
            int n9 = 1;
            if (n8 != 0) {
                if (n8 != n9) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                break block8;
            }
            ResultKt.b(object);
            try {
                int n10;
                object = this.this$0;
                object = MovieViewModel.f((MovieViewModel)object);
                Object object3 = a.a;
                object3 = ((a$a)object3).a();
                Integer n11 = this.$tabId;
                if (n11 != null) {
                    n10 = n11;
                } else {
                    n10 = 0;
                    n11 = null;
                }
                String string2 = this.$version;
                this.label = n9;
                object = object.b((String)object3, n10, string2, this);
                if (object != object2) break block8;
                return object2;
            }
            catch (Exception exception2) {}
        }
        object = (BaseDto)object;
        object2 = this.this$0;
        object2 = ((MovieViewModel)object2).j();
        ((b0)object2).n(object);
        return Unit.a;
        exception2.printStackTrace();
        b0 b02 = this.this$0.j();
        object2 = new BaseDto();
        b02.n(object2);
        return Unit.a;
    }
}

