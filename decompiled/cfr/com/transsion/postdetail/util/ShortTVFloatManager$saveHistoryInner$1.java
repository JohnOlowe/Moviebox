/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.postdetail.util.ShortTVFloatManager;
import com.transsion.postdetail.util.ShortTVFloatManager$saveHistoryInner$1$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import px.a;

final class ShortTVFloatManager$saveHistoryInner$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $callback;
    final /* synthetic */ a $floatBean;
    Object L$0;
    int label;

    ShortTVFloatManager$saveHistoryInner$1(a a9, Function0 function0, Continuation continuation) {
        this.$floatBean = a9;
        this.$callback = function0;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$floatBean;
        Function0 function0 = this.$callback;
        object = new ShortTVFloatManager$saveHistoryInner$1(a9, function0, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVFloatManager$saveHistoryInner$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVFloatManager$saveHistoryInner$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Function0 function0;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 2;
        int n10 = 1;
        if (n8 != 0) {
            if (n8 != n10) {
                if (n8 == n9) {
                    ResultKt.b(object);
                    return Unit.a;
                }
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            function0 = (Function0)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.$floatBean;
            if (object == null) return Unit.a;
            function0 = this.$callback;
            object2 = lg.a.a;
            int n11 = ((a)object).c();
            long l8 = ((a)object).n();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("shorttv-----saveHistory, ep:");
            stringBuilder.append(n11);
            stringBuilder.append(", progress:");
            stringBuilder.append(l8);
            String string2 = stringBuilder.toString();
            int n12 = 4;
            a$a.f((a$a)object2, "VideoFloat", string2, false, n12, null);
            object2 = ShortTVFloatManager.b;
            ShortTVPlayDao shortTVPlayDao = ShortTVFloatManager.g((ShortTVFloatManager)object2);
            string2 = ((a)object).r();
            int n13 = ((a)object).c();
            long l9 = ((a)object).n();
            this.L$0 = function0;
            this.label = n10;
            object = shortTVPlayDao.h(string2, n13, l9, this);
            if (object == object3) {
                return object3;
            }
        }
        object = y0.c();
        object2 = null;
        ShortTVFloatManager$saveHistoryInner$1$1$1 shortTVFloatManager$saveHistoryInner$1$1$1 = new ShortTVFloatManager$saveHistoryInner$1$1$1(function0, null);
        this.L$0 = null;
        this.label = n9;
        object = i.g((CoroutineContext)object, shortTVFloatManager$saveHistoryInner$1$1$1, this);
        if (object != object3) return Unit.a;
        return object3;
    }
}

