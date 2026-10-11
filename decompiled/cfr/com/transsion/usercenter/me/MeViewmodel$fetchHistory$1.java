/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me;

import ak.o;
import com.transsion.usercenter.me.MeViewmodel;
import com.transsion.usercenter.me.MeViewmodel$fetchHistory$1$invokeSuspend$$inlined$sortedByDescending$1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MeViewmodel$fetchHistory$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ MeViewmodel this$0;

    MeViewmodel$fetchHistory$1(MeViewmodel meViewmodel, Continuation continuation) {
        this.this$0 = meViewmodel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MeViewmodel meViewmodel = this.this$0;
        object = new MeViewmodel$fetchHistory$1(meViewmodel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MeViewmodel$fetchHistory$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MeViewmodel$fetchHistory$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block12: {
            block13: {
                block8: {
                    block9: {
                        block10: {
                            block11: {
                                var2_2 = IntrinsicsKt.f();
                                var3_3 = this.label;
                                var4_4 = 3;
                                var5_5 = 2;
                                var6_6 = 1;
                                if (var3_3 == 0) break block8;
                                if (var3_3 == var6_6) break block9;
                                if (var3_3 == var5_5) break block10;
                                if (var3_3 != var4_4) break block11;
                                var2_2 = (List)this.L$0;
                                ResultKt.b(var1_1);
                                break block12;
                            }
                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var1_1;
                        }
                        var7_7 = (List)this.L$0;
                        ResultKt.b(var1_1);
                        ** GOTO lbl55
                    }
                    ResultKt.b(var1_1);
                    break block13;
                }
                ResultKt.b(var1_1);
                var1_1 = o.a;
                var8_8 = var1_1.i();
                if (var8_8) {
                    var1_1 = CollectionsKt.l();
lbl29:
                    // 3 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var1_1 = MeViewmodel.s(this.this$0);
                var7_7 = this.this$0;
                var3_3 = MeViewmodel.k((MeViewmodel)var7_7);
                this.label = var6_6;
                if ((var1_1 = var1_1.d(0, var3_3, this)) == var2_2) {
                    return var2_2;
                }
            }
            if ((var1_1 = (List)var1_1) != null) ** GOTO lbl29
            var1_1 = CollectionsKt.l();
            ** while (true)
            var7_7 = var1_1;
            var1_1 = o.a;
            var8_8 = var1_1.i();
            if (var8_8) {
                CollectionsKt.l();
            } else {
                var1_1 = MeViewmodel.q(this.this$0);
                var9_9 = this.this$0;
                var6_6 = MeViewmodel.k(var9_9);
                this.L$0 = var7_7;
                this.label = var5_5;
                if ((var1_1 = var1_1.d(0, var6_6, this)) == var2_2) {
                    return var2_2;
                }
lbl55:
                // 3 sources

                var1_1 = (List)var1_1;
            }
            var1_1 = MeViewmodel.r(this.this$0);
            var10_10 = this.this$0;
            var5_5 = MeViewmodel.k(var10_10);
            this.L$0 = var7_7;
            this.label = var4_4;
            var1_1 = var1_1.d(0, var5_5, this);
            if (var1_1 == var2_2) {
                return var2_2;
            }
            var2_2 = var7_7;
        }
        var1_1 = (List)var1_1;
        if (var1_1 == null) {
            var1_1 = CollectionsKt.l();
        }
        var7_7 = new ArrayList<E>();
        var2_2 = (Collection)var2_2;
        var7_7.addAll(var2_2);
        var1_1 = (Collection)var1_1;
        var7_7.addAll(var1_1);
        var1_1 = new MeViewmodel$fetchHistory$1$invokeSuspend$$inlined$sortedByDescending$1();
        var1_1 = CollectionsKt.I0(var7_7, (Comparator)var1_1);
        var2_2 = this.this$0;
        var1_1 = (Iterable)var1_1;
        var3_3 = MeViewmodel.k((MeViewmodel)var2_2);
        var1_1 = CollectionsKt.U0(CollectionsKt.K0((Iterable)var1_1, var3_3));
        MeViewmodel.w((MeViewmodel)var2_2, (List)var1_1);
        MeViewmodel.v(this.this$0);
        var1_1 = this.this$0.C();
        var2_2 = CollectionsKt.U0(MeViewmodel.l(this.this$0));
        var1_1.n(var2_2);
        return Unit.a;
    }
}

