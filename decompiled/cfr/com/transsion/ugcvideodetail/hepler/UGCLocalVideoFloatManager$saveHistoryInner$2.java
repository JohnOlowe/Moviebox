/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.hepler.UGCLocalVideoFloatManager;
import java.io.Serializable;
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

final class UGCLocalVideoFloatManager$saveHistoryInner$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $floatBean;
    private /* synthetic */ Object L$0;
    int label;

    UGCLocalVideoFloatManager$saveHistoryInner$2(a a9, Continuation continuation) {
        this.$floatBean = a9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$floatBean;
        UGCLocalVideoFloatManager$saveHistoryInner$2 uGCLocalVideoFloatManager$saveHistoryInner$2 = new UGCLocalVideoFloatManager$saveHistoryInner$2(a9, continuation);
        uGCLocalVideoFloatManager$saveHistoryInner$2.L$0 = object;
        return uGCLocalVideoFloatManager$saveHistoryInner$2;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCLocalVideoFloatManager$saveHistoryInner$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCLocalVideoFloatManager$saveHistoryInner$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        String string2;
        int n8;
        int n9;
        Object object2;
        Object object3;
        Object object4;
        block6: {
            object4 = IntrinsicsKt.f();
            int n10 = this.label;
            int n11 = 1;
            if (n10 != 0) {
                if (n10 != n11) {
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
            n9 = ((a)object).q();
            n8 = ((a)object).c();
            long l9 = ((a)object).n();
            Serializable serializable = new StringBuilder();
            String string3 = "local-----saveHistory, subjectId:";
            serializable.append(string3);
            serializable.append((String)object2);
            serializable.append(" time:");
            serializable.append(l8);
            serializable.append(",se:");
            serializable.append(n9);
            serializable.append(" ep:");
            serializable.append(n8);
            serializable.append(", progress:");
            serializable.append(l9);
            object2 = serializable.toString();
            String string4 = "VideoFloat";
            ((a$a)object3).c(string4, (String)object2, n11 != 0);
            try {
                object3 = Result.Companion;
                object3 = ((a)object).b();
                if (object3 == null || (string2 = ((DownloadBean)object3).getUgcVideoId()) == null) break block6;
                object3 = UGCLocalVideoFloatManager.b;
                object2 = UGCLocalVideoFloatManager.c((UGCLocalVideoFloatManager)object3);
                string4 = ((a)object).r();
                l9 = ((a)object).n();
                this.label = n11;
                serializable = this;
                object = object2.k(string4, string2, l8, l9, this);
                if (object != object4) break block6;
                return object4;
            }
            catch (Throwable throwable2) {}
        }
        object4 = lg.a.a;
        object3 = "VideoFloat";
        String string5 = "saveHistory--end";
        n9 = 4;
        n8 = 0;
        string2 = null;
        object2 = null;
        a$a.f((a$a)object4, (String)object3, string5, false, n9, null);
        object = Unit.a;
        Result.constructor-impl(object);
        return Unit.a;
        object4 = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
        return Unit.a;
    }
}

