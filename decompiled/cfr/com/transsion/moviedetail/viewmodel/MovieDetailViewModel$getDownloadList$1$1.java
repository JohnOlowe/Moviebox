/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetail.viewmodel.MovieDetailViewModel;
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

final class MovieDetailViewModel$getDownloadList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $epFrom;
    final /* synthetic */ int $epTo;
    final /* synthetic */ int $resolution;
    final /* synthetic */ int $se;
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MovieDetailViewModel this$0;

    MovieDetailViewModel$getDownloadList$1$1(MovieDetailViewModel movieDetailViewModel, String string2, int n8, int n9, int n10, int n11, Continuation continuation) {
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
        MovieDetailViewModel$getDownloadList$1$1 movieDetailViewModel$getDownloadList$1$1 = new MovieDetailViewModel$getDownloadList$1$1(movieDetailViewModel, string2, n8, n9, n10, n11, continuation);
        movieDetailViewModel$getDownloadList$1$1.L$0 = object;
        return movieDetailViewModel$getDownloadList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (MovieDetailViewModel$getDownloadList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MovieDetailViewModel$getDownloadList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            int n8;
            boolean bl;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            int n9;
            block9: {
                int n10;
                int n11;
                Object object6;
                MovieDetailViewModel$getDownloadList$1$1 movieDetailViewModel$getDownloadList$1$1;
                block6: {
                    block7: {
                        movieDetailViewModel$getDownloadList$1$1 = this;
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
                        MovieDetailViewModel$getDownloadList$1$1 movieDetailViewModel$getDownloadList$1$12 = movieDetailViewModel$getDownloadList$1$1;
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
                object5 = MovieDetailViewModel.o(this.this$0);
                object4 = vg.a.a.a();
                object2 = this.$subjectId;
                Integer n13 = Boxing.d(this.$resolution);
                int n14 = this.$se;
                int n15 = this.$epFrom;
                int n16 = this.$epTo;
                this.L$0 = object7;
                this.label = n10;
                int n17 = 2;
                int n18 = 120;
                object3 = object4;
                object4 = object2;
                bl = false;
                object2 = null;
                n8 = 0;
                int n19 = n16;
                n16 = 0;
                int n20 = n15;
                n15 = n17;
                n11 = n19;
                movieDetailViewModel$getDownloadList$1$1 = null;
                object5 = a$a.c((a)object5, (String)object3, (String)object4, null, 0, 0, 0, 0, n17, n13, n14, n20, n19, this, n18, null);
                object3 = object6;
                if (object5 == object6) {
                    return object6;
                }
                object4 = object7;
            }
            object5 = (BaseDto)object5;
            object2 = ((BaseDto)object5).getCode();
            bl = Intrinsics.c(object2, "0");
            n8 = 0;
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

