/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.preload;

import com.transsion.moviedetail.preload.MovieDetailDownloadListLoader;
import com.transsion.moviedetail.preload.MovieDetailDownloadListLoader$loadDataFromService$1$1;
import com.transsion.moviedetail.preload.MovieDetailDownloadListLoader$loadDataFromService$1$2;
import com.transsion.moviedetail.preload.MovieDetailDownloadListLoader$loadDataFromService$1$a;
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

final class MovieDetailDownloadListLoader$loadDataFromService$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MovieDetailDownloadListLoader this$0;

    MovieDetailDownloadListLoader$loadDataFromService$1(MovieDetailDownloadListLoader movieDetailDownloadListLoader, Continuation continuation) {
        this.this$0 = movieDetailDownloadListLoader;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MovieDetailDownloadListLoader movieDetailDownloadListLoader = this.this$0;
        object = new MovieDetailDownloadListLoader$loadDataFromService$1(movieDetailDownloadListLoader, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MovieDetailDownloadListLoader$loadDataFromService$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MovieDetailDownloadListLoader$loadDataFromService$1)object).invokeSuspend(object2);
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
            object = new MovieDetailDownloadListLoader$loadDataFromService$1$1((MovieDetailDownloadListLoader)object3, null);
            object = d.s((Function2)object);
            object3 = new MovieDetailDownloadListLoader$loadDataFromService$1$2(null);
            object = d.f((b)object, (Function3)object3);
            MovieDetailDownloadListLoader movieDetailDownloadListLoader = this.this$0;
            object3 = new MovieDetailDownloadListLoader$loadDataFromService$1$a(movieDetailDownloadListLoader);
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

