/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.baselib.db.audio.AudioBean;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class HistoryListManager$addToList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AudioBean $audioBean;
    int label;
    final /* synthetic */ HistoryListManager this$0;

    HistoryListManager$addToList$1$1(AudioBean audioBean, HistoryListManager historyListManager, Continuation continuation) {
        this.$audioBean = audioBean;
        this.this$0 = historyListManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AudioBean audioBean = this.$audioBean;
        HistoryListManager historyListManager = this.this$0;
        object = new HistoryListManager$addToList$1$1(audioBean, historyListManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HistoryListManager$addToList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoryListManager$addToList$1$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block10: {
            block14: {
                block13: {
                    block11: {
                        block12: {
                            block6: {
                                block7: {
                                    block8: {
                                        block9: {
                                            var2_2 = IntrinsicsKt.f();
                                            var3_3 = this.label;
                                            var4_4 = 3;
                                            var5_5 = 2;
                                            var6_6 = 1;
                                            if (var3_3 == 0) break block6;
                                            if (var3_3 == var6_6) break block7;
                                            if (var3_3 == var5_5) break block8;
                                            if (var3_3 != var4_4) break block9;
                                            ResultKt.b(var1_1);
                                            break block10;
                                        }
                                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var1_1;
                                    }
                                    ResultKt.b(var1_1);
                                    break block11;
                                }
                                ResultKt.b(var1_1);
                                break block12;
                            }
                            ResultKt.b(var1_1);
                            var1_1 = this.$audioBean;
                            var7_7 = System.currentTimeMillis();
                            var9_8 = Boxing.e(var7_7);
                            var1_1.setUpdateTimeStamp((Long)var9_8);
                            var1_1 = HistoryListManager.f(this.this$0);
                            if (var1_1 != null) {
                                var9_8 = this.$audioBean;
                                this.label = var6_6;
                                if ((var1_1 = var1_1.h((AudioBean)var9_8, this)) == var2_2) {
                                    return var2_2;
                                }
                            }
                        }
                        var1_1 = HistoryListManager.f(this.this$0);
                        if (var1_1 != null) {
                            this.label = var5_5;
                            if ((var1_1 = var1_1.e(this)) == var2_2) {
                                return var2_2;
                            } else {
                                ** GOTO lbl40
                            }
                        }
                        break block13;
                    }
                    var1_1 = (List)var1_1;
                    break block14;
                }
                var1_1 = null;
            }
            if (var1_1 != null && (var3_3 = var1_1.size()) > (var5_5 = 30) && (var9_8 = HistoryListManager.f(this.this$0)) != null) {
                var5_5 = var1_1.size() - var6_6;
                var1_1 = (AudioBean)var1_1.get(var5_5);
                this.label = var4_4;
                if ((var1_1 = var9_8.b((AudioBean)var1_1, this)) == var2_2) {
                    return var2_2;
                }
            }
        }
        return Unit.a;
    }
}

