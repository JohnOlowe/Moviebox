/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import com.transsion.postdetail.util.UGCShortTVFloatManager;
import com.transsion.postdetail.util.UGCShortTVFloatManager$saveHistoryInner$1$1$2;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import kotlin.Result;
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

final class UGCShortTVFloatManager$saveHistoryInner$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $callback;
    final /* synthetic */ a $floatBean;
    private /* synthetic */ Object L$0;
    int label;

    UGCShortTVFloatManager$saveHistoryInner$1(a a9, Function0 function0, Continuation continuation) {
        this.$floatBean = a9;
        this.$callback = function0;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$floatBean;
        Function0 function0 = this.$callback;
        UGCShortTVFloatManager$saveHistoryInner$1 uGCShortTVFloatManager$saveHistoryInner$1 = new UGCShortTVFloatManager$saveHistoryInner$1(a9, function0, continuation);
        uGCShortTVFloatManager$saveHistoryInner$1.L$0 = object;
        return uGCShortTVFloatManager$saveHistoryInner$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCShortTVFloatManager$saveHistoryInner$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCShortTVFloatManager$saveHistoryInner$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Function0 function0;
        int n8;
        Object object4;
        block9: {
            Throwable throwable2;
            int n9;
            Object object5;
            int n10;
            Object object6;
            StringBuilder stringBuilder;
            block8: {
                object4 = IntrinsicsKt.f();
                int n11 = this.label;
                n8 = 2;
                int n12 = 1;
                if (n11 != 0) {
                    if (n11 != n12) {
                        if (n11 == n8) {
                            ResultKt.b(object);
                            return Unit.a;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    function0 = (Function0)this.L$0;
                    ResultKt.b(object);
                    break block8;
                }
                ResultKt.b(object);
                object = (n0)this.L$0;
                object = this.$floatBean;
                if (object == null) return Unit.a;
                function0 = this.$callback;
                object3 = lg.a.a;
                int n13 = ((a)object).c();
                long l8 = ((a)object).n();
                stringBuilder = new StringBuilder();
                stringBuilder.append("shorttv-----saveHistory, ep:");
                stringBuilder.append(n13);
                stringBuilder.append(", progress:");
                stringBuilder.append(l8);
                object6 = stringBuilder.toString();
                n10 = 4;
                object5 = "VideoFloat";
                n9 = 0;
                String string2 = null;
                a$a.f((a$a)object3, (String)object5, (String)object6, false, n10, null);
                try {
                    object3 = Result.Companion;
                    long l9 = System.currentTimeMillis();
                    object3 = ((a)object).v();
                    if (object3 == null || (object3 = ((UGCVideo)object3).getBelongToCollection()) == null || (object3 = ((UGCVideoBelongToCollection)object3).getCollectionId()) == null) {
                        object3 = ((a)object).r();
                    }
                    object6 = object3;
                    object3 = ((a)object).v();
                    if (object3 == null || (string2 = ((UGCVideo)object3).getUgcVideoId()) == null) break block8;
                    object3 = UGCShortTVFloatManager.b;
                    object5 = UGCShortTVFloatManager.f((UGCShortTVFloatManager)object3);
                    long l10 = ((a)object).n();
                    this.L$0 = function0;
                    this.label = n12;
                    object = object5.k((String)object6, string2, l9, l10, this);
                    if (object != object4) break block8;
                    return object4;
                }
                catch (Throwable throwable2) {}
            }
            object2 = lg.a.a;
            object3 = "VideoFloat";
            object5 = "shorttv--saveHistory--end";
            n9 = 4;
            n10 = 0;
            stringBuilder = null;
            object6 = null;
            a$a.f((a$a)object2, (String)object3, (String)object5, false, n9, null);
            object = Unit.a;
            Result.constructor-impl(object);
            break block9;
            object2 = Result.Companion;
            object = ResultKt.a(throwable2);
            Result.constructor-impl(object);
        }
        object = y0.c();
        object3 = null;
        object2 = new UGCShortTVFloatManager$saveHistoryInner$1$1$2(function0, null);
        this.L$0 = null;
        this.label = n8;
        object = i.g((CoroutineContext)object, (Function2)object2, this);
        if (object != object4) return Unit.a;
        return object4;
    }
}

