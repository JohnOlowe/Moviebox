/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.util;

import com.transsion.videodetail.util.StreamFloatManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import px.a;

final class StreamFloatManager$saveHistoryInner$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $floatBean;
    private /* synthetic */ Object L$0;
    int label;

    StreamFloatManager$saveHistoryInner$2(a a9, Continuation continuation) {
        this.$floatBean = a9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$floatBean;
        StreamFloatManager$saveHistoryInner$2 streamFloatManager$saveHistoryInner$2 = new StreamFloatManager$saveHistoryInner$2(a9, continuation);
        streamFloatManager$saveHistoryInner$2.L$0 = object;
        return streamFloatManager$saveHistoryInner$2;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (StreamFloatManager$saveHistoryInner$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((StreamFloatManager$saveHistoryInner$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        int n8;
        String string2;
        StringBuilder stringBuilder;
        int n9;
        int n10;
        Object object2;
        Object object3;
        Object object4;
        block6: {
            object4 = IntrinsicsKt.f();
            int n11 = this.label;
            int n12 = 1;
            if (n11 != 0) {
                if (n11 != n12) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                break block6;
            }
            ResultKt.b(object);
            object = (n0)this.L$0;
            object = this.$floatBean;
            if (object == null) return Unit.a;
            long l8 = System.currentTimeMillis();
            object3 = lg.a.a;
            object2 = ((a)object).r();
            n10 = ((a)object).q();
            n9 = ((a)object).c();
            long l9 = ((a)object).n();
            stringBuilder = new StringBuilder();
            Object object5 = "stream-----saveHistory, subjectId:";
            stringBuilder.append((String)object5);
            stringBuilder.append((String)object2);
            stringBuilder.append(" time:");
            stringBuilder.append(l8);
            stringBuilder.append(",se:");
            stringBuilder.append(n10);
            stringBuilder.append(" ep:");
            stringBuilder.append(n9);
            stringBuilder.append(", progress:");
            stringBuilder.append(l9);
            object2 = stringBuilder.toString();
            string2 = "VideoFloat";
            ((a$a)object3).c(string2, (String)object2, n12 != 0);
            try {
                object3 = Result.Companion;
                object3 = StreamFloatManager.b;
                object2 = StreamFloatManager.f((StreamFloatManager)object3);
                string2 = ((a)object).r();
                n9 = ((a)object).q();
                n8 = ((a)object).c();
                l9 = ((a)object).n();
                this.label = n12;
                object5 = this;
                object = object2.f(string2, n9, n8, l8, l9, this);
                if (object != object4) break block6;
                return object4;
            }
            catch (Throwable throwable2) {}
        }
        object3 = lg.a.a;
        String string3 = "VideoFloat";
        object2 = "saveHistory--end";
        n9 = 4;
        n8 = 0;
        stringBuilder = null;
        n10 = 0;
        string2 = null;
        a$a.f((a$a)object3, string3, (String)object2, false, n9, null);
        object = Unit.a;
        Result.constructor-impl(object);
        return Unit.a;
        object4 = Result.Companion;
        Object object6 = ResultKt.a(throwable2);
        Result.constructor-impl(object6);
        return Unit.a;
    }
}

