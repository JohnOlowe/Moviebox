/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.content.Context;
import com.blankj.utilcode.util.o;
import com.google.gson.reflect.TypeToken;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.db.mcc.LocalMcc;
import com.transsion.ad.strategy.NationalInformationManager;
import com.transsion.ad.strategy.NationalInformationManager$initLocalMcc$2$1$listType$1;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import oi.a;
import ti.f;

final class NationalInformationManager$initLocalMcc$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    Object L$0;
    int label;

    NationalInformationManager$initLocalMcc$2(Context context, Continuation continuation) {
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$context;
        object = new NationalInformationManager$initLocalMcc$2(context, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (NationalInformationManager$initLocalMcc$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((NationalInformationManager$initLocalMcc$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        int n9;
        CharSequence charSequence;
        Object object2;
        Throwable throwable2;
        Object object3;
        int n10;
        int n11;
        Object object4;
        block13: {
            block12: {
                block15: {
                    block14: {
                        object4 = IntrinsicsKt.f();
                        int n12 = this.label;
                        n11 = 2;
                        n10 = 1;
                        if (n12 != 0) {
                            if (n12 != n10) {
                                if (n12 != n11) {
                                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw object;
                                }
                                try {
                                    ResultKt.b(object);
                                    break block12;
                                }
                                finally {
                                    break block13;
                                }
                            }
                            object3 = (Context)this.L$0;
                            ResultKt.b(object);
                            break block14;
                        }
                        ResultKt.b(object);
                        object3 = this.$context;
                        try {
                            object = Result.Companion;
                            object = MbAdDatabase.p;
                            object = ((MbAdDatabase$n)object).b((Context)object3);
                            object = ((MbAdDatabase)object).y0();
                            this.L$0 = object3;
                            this.label = n10;
                            object = object.d(this);
                            if (object != object4) break block14;
                            return object4;
                        }
                        catch (Throwable throwable2) {}
                    }
                    object = (LocalMcc)object;
                    if (object == null) break block15;
                    a a9 = a.a;
                    object = NationalInformationManager.a;
                    object = NationalInformationManager.a((NationalInformationManager)object);
                    object4 = new StringBuilder();
                    ((StringBuilder)object4).append((String)object);
                    object = " --> initLocalMcc() --> \u6570\u636e\u5e93\u5df2\u5b58\u5728 --> success";
                    ((StringBuilder)object4).append((String)object);
                    String string2 = ((StringBuilder)object4).toString();
                    int n13 = 6;
                    boolean bl = false;
                    a.c(a9, string2, 0, false, n13, null);
                    return Unit.a;
                }
                object = f.a;
                object2 = "local_mcc.json";
                object = ((f)object).b((String)object2);
                object2 = new NationalInformationManager$initLocalMcc$2$1$listType$1();
                object2 = ((TypeToken)object2).getType();
                object = o.e((String)object, (Type)object2);
                object = (List)object;
                object2 = MbAdDatabase.p;
                object3 = ((MbAdDatabase$n)object2).b((Context)object3);
                object3 = ((MbAdDatabase)object3).y0();
                Intrinsics.e(object);
                n10 = 0;
                object2 = null;
                this.L$0 = null;
                this.label = n11;
                object = object3.a((List)object, this);
                if (object == object4) {
                    return object4;
                }
            }
            object3 = a.a;
            object = NationalInformationManager.a;
            object = NationalInformationManager.a((NationalInformationManager)object);
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object);
            object = " --> initLocalMcc() --> assets\u6570\u636e -- \u4fdd\u5b58\u6570\u636e\u5e93\u6210\u529f -- success";
            ((StringBuilder)object4).append((String)object);
            charSequence = ((StringBuilder)object4).toString();
            n9 = 6;
            n10 = 0;
            object2 = null;
            n8 = 0;
            Object var8_11 = null;
            a.c((a)object3, (String)charSequence, 0, false, n9, null);
            object = Unit.a;
            return Result.constructor-impl(object);
        }
        object4 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return Unit.a;
        }
        object4 = a.a;
        object3 = NationalInformationManager.a(NationalInformationManager.a);
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object3);
        ((StringBuilder)charSequence).append(" --> initLocalMcc() --> assets\u6570\u636e -- \u4fdd\u5b58\u6570\u636e\u5e93\u5931\u8d25 -- error -- it = ");
        ((StringBuilder)charSequence).append(object);
        object3 = ((StringBuilder)charSequence).toString();
        n8 = 4;
        n9 = 0;
        n11 = 6;
        n10 = 0;
        object2 = null;
        a.c((a)object4, (String)object3, n11, false, n8, null);
        return Unit.a;
    }
}

