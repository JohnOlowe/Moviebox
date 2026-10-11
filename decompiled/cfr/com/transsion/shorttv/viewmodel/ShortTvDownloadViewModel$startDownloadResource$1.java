/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$startDownloadResource$1$1;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$startDownloadResource$1$2;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$startDownloadResource$1$a;
import java.util.List;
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

final class ShortTvDownloadViewModel$startDownloadResource$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $beanList;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ ShortTvDownloadViewModel this$0;

    ShortTvDownloadViewModel$startDownloadResource$1(List list2, ShortTvDownloadViewModel shortTvDownloadViewModel, String string2, Continuation continuation) {
        this.$beanList = list2;
        this.this$0 = shortTvDownloadViewModel;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$beanList;
        ShortTvDownloadViewModel shortTvDownloadViewModel = this.this$0;
        String string2 = this.$subjectId;
        object = new ShortTvDownloadViewModel$startDownloadResource$1(list2, shortTvDownloadViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvDownloadViewModel$startDownloadResource$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvDownloadViewModel$startDownloadResource$1)object).invokeSuspend(object2);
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
            Object object3 = this.$beanList;
            ShortTvDownloadViewModel shortTvDownloadViewModel = this.this$0;
            String string2 = this.$subjectId;
            object = new ShortTvDownloadViewModel$startDownloadResource$1$1((List)object3, shortTvDownloadViewModel, string2, null);
            object = d.s((Function2)object);
            object3 = new ShortTvDownloadViewModel$startDownloadResource$1$2(null);
            object = d.f((b)object, (Function3)object3);
            object3 = ShortTvDownloadViewModel$startDownloadResource$1$a.a;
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

