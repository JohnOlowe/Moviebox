/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel$postRequestResource$1$1;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel$postRequestResource$1$2;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel$postRequestResource$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;

final class MovieDetailViewModel$postRequestResource$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $before;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ MovieDetailViewModel this$0;

    MovieDetailViewModel$postRequestResource$1(String string2, boolean bl, MovieDetailViewModel movieDetailViewModel, Continuation continuation) {
        this.$subjectId = string2;
        this.$before = bl;
        this.this$0 = movieDetailViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subjectId;
        boolean bl = this.$before;
        MovieDetailViewModel movieDetailViewModel = this.this$0;
        object = new MovieDetailViewModel$postRequestResource$1(string2, bl, movieDetailViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MovieDetailViewModel$postRequestResource$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MovieDetailViewModel$postRequestResource$1)object).invokeSuspend(object2);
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
            Object object3 = this.$subjectId;
            boolean bl = this.$before;
            MovieDetailViewModel movieDetailViewModel = this.this$0;
            object = new MovieDetailViewModel$postRequestResource$1$1((String)object3, bl, movieDetailViewModel, null);
            object = d.s((Function2)object);
            object3 = new MovieDetailViewModel$postRequestResource$1$2(null);
            object = d.f((b)object, (Function3)object3);
            MovieDetailViewModel movieDetailViewModel2 = this.this$0;
            object3 = new MovieDetailViewModel$postRequestResource$1$a(movieDetailViewModel2);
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

