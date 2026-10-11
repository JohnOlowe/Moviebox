/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import com.transsion.postdetail.util.LocalFloatManager$saveHistoryInner$1$1$2;
import com.transsnet.downloader.manager.DownloadEsHelper;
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
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;
import lg.a$a;
import px.a;

final class LocalFloatManager$saveHistoryInner$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $callback;
    final /* synthetic */ a $floatBean;
    Object L$0;
    int label;

    LocalFloatManager$saveHistoryInner$1(a a9, Function0 function0, Continuation continuation) {
        this.$floatBean = a9;
        this.$callback = function0;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$floatBean;
        Function0 function0 = this.$callback;
        object = new LocalFloatManager$saveHistoryInner$1(a9, function0, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalFloatManager$saveHistoryInner$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalFloatManager$saveHistoryInner$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object object) {
        Function0 function0;
        int n8;
        int n9;
        Object object2;
        block7: {
            int n10;
            block8: {
                block5: {
                    block6: {
                        object2 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n9 = 3;
                        n10 = 2;
                        n8 = 1;
                        if (n11 == 0) break block5;
                        if (n11 == n8) break block6;
                        if (n11 != n10) {
                            if (n11 == n9) {
                                ResultKt.b(object);
                                return Unit.a;
                            }
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        function0 = (Function0)this.L$0;
                        ResultKt.b(object);
                        break block7;
                    }
                    function0 = (Function0)this.L$0;
                    ResultKt.b(object);
                    break block8;
                }
                ResultKt.b(object);
                object = this.$floatBean;
                if (object == null) return Unit.a;
                function0 = this.$callback;
                String string2 = ((a)object).p();
                if (string2 != null) {
                    Object object3 = lg.a.a;
                    int n12 = ((a)object).c();
                    long l8 = ((a)object).n();
                    StringBuilder stringBuilder = new StringBuilder();
                    String string3 = "local-----saveHistory, ep:";
                    stringBuilder.append(string3);
                    stringBuilder.append(n12);
                    stringBuilder.append(", progress:");
                    stringBuilder.append(l8);
                    String string4 = stringBuilder.toString();
                    String string5 = "VideoFloat";
                    ((a$a)object3).c(string5, string4, n8 != 0);
                    object3 = DownloadEsHelper.m.a();
                    long l9 = ((a)object).n();
                    this.L$0 = function0;
                    this.label = n8;
                    object = ((DownloadEsHelper)object3).e0(string2, l9, this);
                    if (object == object2) {
                        return object2;
                    }
                }
            }
            this.L$0 = function0;
            this.label = n10;
            long l10 = 200L;
            object = u0.a(l10, this);
            if (object == object2) {
                return object2;
            }
        }
        object = y0.c();
        n8 = 0;
        LocalFloatManager$saveHistoryInner$1$1$2 localFloatManager$saveHistoryInner$1$1$2 = new LocalFloatManager$saveHistoryInner$1$1$2(function0, null);
        this.L$0 = null;
        this.label = n9;
        object = i.g((CoroutineContext)object, localFloatManager$saveHistoryInner$1$1$2, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

