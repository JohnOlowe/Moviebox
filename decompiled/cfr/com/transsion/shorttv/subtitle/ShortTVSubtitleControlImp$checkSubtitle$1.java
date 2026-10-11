/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle;

import com.transsion.shorttv.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$checkSubtitle$1$1;
import com.transsion.shorttv.subtitle.manager.b;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

final class ShortTVSubtitleControlImp$checkSubtitle$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ ShortTVSubtitleControlImp this$0;

    ShortTVSubtitleControlImp$checkSubtitle$1(ShortTVSubtitleControlImp shortTVSubtitleControlImp, Continuation continuation) {
        this.this$0 = shortTVSubtitleControlImp;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTVSubtitleControlImp shortTVSubtitleControlImp = this.this$0;
        object = new ShortTVSubtitleControlImp$checkSubtitle$1(shortTVSubtitleControlImp, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVSubtitleControlImp$checkSubtitle$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVSubtitleControlImp$checkSubtitle$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block11: {
            block12: {
                block15: {
                    block14: {
                        block13: {
                            block7: {
                                block8: {
                                    block9: {
                                        block10: {
                                            var2_2 = IntrinsicsKt.f();
                                            var3_3 = this.label;
                                            var4_4 = 3;
                                            var5_5 = 2;
                                            var6_6 = 1;
                                            if (var3_3 == 0) break block7;
                                            if (var3_3 == var6_6) break block8;
                                            if (var3_3 == var5_5) break block9;
                                            if (var3_3 != var4_4) break block10;
                                            ResultKt.b(var1_1);
                                            break block11;
                                        }
                                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var1_1;
                                    }
                                    var7_7 = (ShortTvInnerPlayBean)this.L$0;
                                    ResultKt.b(var1_1);
                                    break block12;
                                }
                                ResultKt.b(var1_1);
                                break block13;
                            }
                            ResultKt.b(var1_1);
                            var1_1 = ShortTVSubtitleControlImp.t(this.this$0);
                            if (var1_1 != null && (var1_1 = var1_1.A0()) != null) {
                                var7_7 = ShortTVSubtitleControlImp.q(this.this$0).e();
                                this.label = var6_6;
                                if ((var1_1 = var1_1.c((String)var7_7, this)) == var2_2) {
                                    return var2_2;
                                } else {
                                    ** GOTO lbl31
                                }
                            }
                            break block14;
                        }
                        var7_7 = var1_1 = (ShortTvInnerPlayBean)var1_1;
                        break block15;
                    }
                    var3_3 = 0;
                    var7_7 = null;
                }
                var1_1 = b.a.b();
                var8_8 = ShortTVSubtitleControlImp.q(this.this$0).f();
                this.L$0 = var7_7;
                this.label = var5_5;
                var1_1 = var1_1.a((String)var8_8, this);
                if (var1_1 == var2_2) {
                    return var2_2;
                }
            }
            var8_8 = var1_1 = (List)var1_1;
            var8_8 = (Collection)var1_1;
            if (var8_8 != null && !(var9_9 = var8_8.isEmpty()) && (var8_8 = ShortTVSubtitleControlImp.m(this.this$0)) != null) {
                var10_10 = Boxing.a((boolean)var6_6);
                var8_8.invoke(var10_10);
            }
            var10_10 = a.a;
            var8_8 = ShortTVSubtitleControlImp.q(this.this$0).f();
            var11_11 = ShortTVSubtitleControlImp.q(this.this$0).e();
            if (var1_1 != null) {
                var12_12 = var1_1.size();
                var13_14 = Boxing.d(var12_12);
            } else {
                var12_13 = false;
                var13_14 = null;
            }
            var14_15 = new StringBuilder();
            var15_16 = "checkSubtitle subtitleResId:";
            var14_15.append(var15_16);
            var14_15.append((String)var8_8);
            var14_15.append(", subjectId:");
            var14_15.append(var11_11);
            var14_15.append(", size:");
            var14_15.append(var13_14);
            var8_8 = var14_15.toString();
            var11_11 = null;
            a$a.g((a$a)var10_10, (String)var8_8, false, var5_5, null);
            var16_17 = y0.c();
            var8_8 = this.this$0;
            var10_10 = new ShortTVSubtitleControlImp$checkSubtitle$1$1((List)var1_1, (ShortTVSubtitleControlImp)var8_8, (ShortTvInnerPlayBean)var7_7, null);
            this.L$0 = null;
            this.label = var4_4;
            var1_1 = i.g(var16_17, (Function2)var10_10, this);
            if (var1_1 == var2_2) {
                return var2_2;
            }
        }
        return Unit.a;
    }
}

