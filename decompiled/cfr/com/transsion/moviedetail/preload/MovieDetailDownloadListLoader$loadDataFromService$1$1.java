/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.preload;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetail.preload.MovieDetailDownloadListLoader;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import qy.a;
import qy.a$a;

final class MovieDetailDownloadListLoader$loadDataFromService$1$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MovieDetailDownloadListLoader this$0;

    MovieDetailDownloadListLoader$loadDataFromService$1$1(MovieDetailDownloadListLoader movieDetailDownloadListLoader, Continuation continuation) {
        this.this$0 = movieDetailDownloadListLoader;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MovieDetailDownloadListLoader movieDetailDownloadListLoader = this.this$0;
        MovieDetailDownloadListLoader$loadDataFromService$1$1 movieDetailDownloadListLoader$loadDataFromService$1$1 = new MovieDetailDownloadListLoader$loadDataFromService$1$1(movieDetailDownloadListLoader, continuation);
        movieDetailDownloadListLoader$loadDataFromService$1$1.L$0 = object;
        return movieDetailDownloadListLoader$loadDataFromService$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (MovieDetailDownloadListLoader$loadDataFromService$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MovieDetailDownloadListLoader$loadDataFromService$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            int n8;
            String string2;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            int n9;
            block9: {
                int n10;
                int n11;
                Object object6;
                MovieDetailDownloadListLoader$loadDataFromService$1$1 movieDetailDownloadListLoader$loadDataFromService$1$1;
                block6: {
                    block7: {
                        movieDetailDownloadListLoader$loadDataFromService$1$1 = this;
                        object6 = IntrinsicsKt.f();
                        n9 = this.label;
                        int n12 = 3;
                        n11 = 2;
                        n10 = 1;
                        if (n9 == 0) break block6;
                        if (n9 == n10) break block7;
                        if (n9 != n11 && n9 != n12) {
                            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw illegalStateException;
                        }
                        ResultKt.b(object);
                        MovieDetailDownloadListLoader$loadDataFromService$1$1 movieDetailDownloadListLoader$loadDataFromService$1$12 = movieDetailDownloadListLoader$loadDataFromService$1$1;
                        break block8;
                    }
                    object5 = (c)this.L$0;
                    ResultKt.b(object);
                    object4 = object5;
                    object3 = object6;
                    object5 = object;
                    break block9;
                }
                ResultKt.b(object);
                Object object7 = object5 = this.L$0;
                object7 = (c)object5;
                object5 = MovieDetailDownloadListLoader.l(this.this$0);
                object4 = vg.a.a.a();
                object2 = this.this$0.n();
                Integer n13 = Boxing.d(0);
                this.L$0 = object7;
                this.label = n10;
                string2 = "1";
                int n14 = 3824;
                object3 = object4;
                object4 = object2;
                object2 = string2;
                n8 = 10;
                Object object8 = object7;
                object7 = null;
                n11 = 0;
                movieDetailDownloadListLoader$loadDataFromService$1$1 = null;
                object5 = a$a.c((a)object5, (String)object3, (String)object4, string2, n8, 0, 0, 0, 0, n13, 0, 0, 0, this, n14, null);
                object3 = object6;
                if (object5 == object6) {
                    return object6;
                }
                object4 = object8;
            }
            object5 = (BaseDto)object5;
            object2 = ((BaseDto)object5).getCode();
            boolean bl = Intrinsics.c(object2, "0");
            n8 = 0;
            string2 = null;
            if (!bl) {
                object2 = this;
                this.L$0 = null;
                this.label = n9 = 2;
                object5 = object4.emit(null, this);
                if (object5 == object3) {
                    return object3;
                }
            } else {
                object2 = this;
                object5 = ((BaseDto)object5).getData();
                this.L$0 = null;
                this.label = n8 = 3;
                if ((object5 = object4.emit(object5, this)) == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

