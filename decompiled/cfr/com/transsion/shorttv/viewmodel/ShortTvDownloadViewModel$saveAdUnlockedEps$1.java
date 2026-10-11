/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.db.e;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class ShortTvDownloadViewModel$saveAdUnlockedEps$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Set $eps;
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvDownloadViewModel this$0;

    ShortTvDownloadViewModel$saveAdUnlockedEps$1(String string2, Set set, ShortTvDownloadViewModel shortTvDownloadViewModel, Continuation continuation) {
        this.$subjectId = string2;
        this.$eps = set;
        this.this$0 = shortTvDownloadViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subjectId;
        Set set = this.$eps;
        ShortTvDownloadViewModel shortTvDownloadViewModel = this.this$0;
        ShortTvDownloadViewModel$saveAdUnlockedEps$1 shortTvDownloadViewModel$saveAdUnlockedEps$1 = new ShortTvDownloadViewModel$saveAdUnlockedEps$1(string2, set, shortTvDownloadViewModel, continuation);
        shortTvDownloadViewModel$saveAdUnlockedEps$1.L$0 = object;
        return shortTvDownloadViewModel$saveAdUnlockedEps$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvDownloadViewModel$saveAdUnlockedEps$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvDownloadViewModel$saveAdUnlockedEps$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Iterable iterable;
        ShortTvDownloadViewModel shortTvDownloadViewModel;
        Object object2;
        Object object3;
        block9: {
            block10: {
                block8: {
                    Object object4;
                    object3 = IntrinsicsKt.f();
                    int n8 = this.label;
                    int n9 = 1;
                    if (n8 != 0) {
                        if (n8 != n9) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        try {
                            ResultKt.b(object);
                            break block8;
                        }
                        finally {
                            break block9;
                        }
                    }
                    ResultKt.b(object);
                    object = (n0)this.L$0;
                    object = this.$subjectId;
                    object2 = this.$eps;
                    shortTvDownloadViewModel = this.this$0;
                    try {
                        object4 = Result.Companion;
                        iterable = object2;
                        iterable = (Iterable)object2;
                        String string2 = ",";
                        int n10 = 62;
                        object2 = CollectionsKt.s0(iterable, string2, null, null, 0, null, null, n10, null);
                        object4 = new e((String)object, (String)object2);
                        object = ShortTvDownloadViewModel.d(shortTvDownloadViewModel);
                        if (object == null) break block10;
                    }
                    catch (Throwable throwable2) {}
                    this.label = n9;
                    if ((object = object.b((e)object4, this)) == object3) {
                        return object3;
                    }
                }
                object = Unit.a;
                return Result.constructor-impl(object);
            }
            object = null;
            return Result.constructor-impl(object);
        }
        object3 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object = Result.exceptionOrNull-impl(object);
        if (object == null) return Unit.a;
        object3 = a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("saveAdUnlockedEps error: ");
        ((StringBuilder)object2).append(object);
        String string3 = ((StringBuilder)object2).toString();
        int n11 = 4;
        iterable = null;
        object2 = "ShortTvDownload";
        shortTvDownloadViewModel = null;
        a$a.l((a$a)object3, (String)object2, string3, false, n11, null);
        return Unit.a;
    }
}

