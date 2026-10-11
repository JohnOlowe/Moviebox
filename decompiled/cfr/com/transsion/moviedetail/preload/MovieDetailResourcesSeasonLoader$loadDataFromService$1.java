/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.preload;

import com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader;
import com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader$loadDataFromService$1$1;
import com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader$loadDataFromService$1$2;
import com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader$loadDataFromService$1$a;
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

final class MovieDetailResourcesSeasonLoader$loadDataFromService$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MovieDetailResourcesSeasonLoader this$0;

    MovieDetailResourcesSeasonLoader$loadDataFromService$1(MovieDetailResourcesSeasonLoader movieDetailResourcesSeasonLoader, Continuation continuation) {
        this.this$0 = movieDetailResourcesSeasonLoader;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MovieDetailResourcesSeasonLoader movieDetailResourcesSeasonLoader = this.this$0;
        object = new MovieDetailResourcesSeasonLoader$loadDataFromService$1(movieDetailResourcesSeasonLoader, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MovieDetailResourcesSeasonLoader$loadDataFromService$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MovieDetailResourcesSeasonLoader$loadDataFromService$1)object).invokeSuspend(object2);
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
            Object object3 = this.this$0;
            object = new MovieDetailResourcesSeasonLoader$loadDataFromService$1$1((MovieDetailResourcesSeasonLoader)object3, null);
            object = d.s((Function2)object);
            object3 = new MovieDetailResourcesSeasonLoader$loadDataFromService$1$2(null);
            object = d.f((b)object, (Function3)object3);
            MovieDetailResourcesSeasonLoader movieDetailResourcesSeasonLoader = this.this$0;
            object3 = new MovieDetailResourcesSeasonLoader$loadDataFromService$1$a(movieDetailResourcesSeasonLoader);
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

