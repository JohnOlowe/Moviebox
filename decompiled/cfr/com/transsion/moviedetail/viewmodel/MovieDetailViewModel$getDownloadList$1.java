/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel$getDownloadList$1$1;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel$getDownloadList$1$2;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel$getDownloadList$1$a;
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

final class MovieDetailViewModel$getDownloadList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $epFrom;
    final /* synthetic */ int $epTo;
    final /* synthetic */ int $resolution;
    final /* synthetic */ int $se;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ MovieDetailViewModel this$0;

    MovieDetailViewModel$getDownloadList$1(MovieDetailViewModel movieDetailViewModel, String string2, int n8, int n9, int n10, int n11, Continuation continuation) {
        this.this$0 = movieDetailViewModel;
        this.$subjectId = string2;
        this.$resolution = n8;
        this.$se = n9;
        this.$epFrom = n10;
        this.$epTo = n11;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MovieDetailViewModel movieDetailViewModel = this.this$0;
        String string2 = this.$subjectId;
        int n8 = this.$resolution;
        int n9 = this.$se;
        int n10 = this.$epFrom;
        int n11 = this.$epTo;
        object = new MovieDetailViewModel$getDownloadList$1(movieDetailViewModel, string2, n8, n9, n10, n11, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MovieDetailViewModel$getDownloadList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MovieDetailViewModel$getDownloadList$1)object).invokeSuspend(object2);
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
            MovieDetailViewModel movieDetailViewModel = this.this$0;
            String string2 = this.$subjectId;
            int n10 = this.$resolution;
            int n11 = this.$se;
            int n12 = this.$epFrom;
            int n13 = this.$epTo;
            Object object3 = object;
            object = new MovieDetailViewModel$getDownloadList$1$1(movieDetailViewModel, string2, n10, n11, n12, n13, null);
            object = d.s((Function2)object);
            Object object4 = new MovieDetailViewModel$getDownloadList$1$2(null);
            object = d.f((b)object, (Function3)object4);
            object3 = this.this$0;
            object4 = new MovieDetailViewModel$getDownloadList$1$a((MovieDetailViewModel)object3);
            this.label = n9;
            object = object.a((c)object4, this);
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

