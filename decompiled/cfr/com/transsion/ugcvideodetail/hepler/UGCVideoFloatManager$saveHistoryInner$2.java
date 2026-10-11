/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.hepler.UGCVideoFloatManager;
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

final class UGCVideoFloatManager$saveHistoryInner$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $floatBean;
    private /* synthetic */ Object L$0;
    int label;

    UGCVideoFloatManager$saveHistoryInner$2(a a9, Continuation continuation) {
        this.$floatBean = a9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$floatBean;
        UGCVideoFloatManager$saveHistoryInner$2 uGCVideoFloatManager$saveHistoryInner$2 = new UGCVideoFloatManager$saveHistoryInner$2(a9, continuation);
        uGCVideoFloatManager$saveHistoryInner$2.L$0 = object;
        return uGCVideoFloatManager$saveHistoryInner$2;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCVideoFloatManager$saveHistoryInner$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCVideoFloatManager$saveHistoryInner$2)object).invokeSuspend(object2);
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
        block7: {
            object4 = IntrinsicsKt.f();
            int n10 = this.label;
            int n11 = 1;
            if (n10 != 0) {
                if (n10 != n11) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                break block7;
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
            String string3 = "stream-----saveHistory, subjectId:";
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
            Object object5 = "VideoFloat";
            ((a$a)object3).c((String)object5, (String)object2, n11 != 0);
            try {
                object3 = Result.Companion;
                object3 = ((a)object).v();
                if (object3 == null || (object3 = ((UGCVideo)object3).getBelongToCollection()) == null || (object3 = ((UGCVideoBelongToCollection)object3).getCollectionId()) == null) {
                    object3 = ((a)object).r();
                }
                object5 = object3;
                object3 = ((a)object).v();
                if (object3 == null || (string2 = ((UGCVideo)object3).getUgcVideoId()) == null) break block7;
                object3 = UGCVideoFloatManager.b;
                object2 = UGCVideoFloatManager.f((UGCVideoFloatManager)object3);
                l9 = ((a)object).n();
                this.label = n11;
                serializable = this;
                object = object2.k((String)object5, string2, l8, l9, this);
                if (object != object4) break block7;
                return object4;
            }
            catch (Throwable throwable2) {}
        }
        object4 = lg.a.a;
        object3 = "VideoFloat";
        String string4 = "saveHistory--end";
        n9 = 4;
        n8 = 0;
        string2 = null;
        object2 = null;
        a$a.f((a$a)object4, (String)object3, string4, false, n9, null);
        object = Unit.a;
        Result.constructor-impl(object);
        return Unit.a;
        object4 = Result.Companion;
        Object object6 = ResultKt.a(throwable2);
        Result.constructor-impl(object6);
        return Unit.a;
    }
}

