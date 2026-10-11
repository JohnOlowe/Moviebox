/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import android.text.TextUtils;
import com.transsion.audio.player.AudioPlayer;
import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.baselib.db.audio.AudioBean;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class HistoryListManager$getAudioList$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ HistoryListManager this$0;

    HistoryListManager$getAudioList$1(HistoryListManager historyListManager, Continuation continuation) {
        this.this$0 = historyListManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HistoryListManager historyListManager = this.this$0;
        object = new HistoryListManager$getAudioList$1(historyListManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HistoryListManager$getAudioList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoryListManager$getAudioList$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block18: {
            block14: {
                block17: {
                    block16: {
                        block15: {
                            block11: {
                                block12: {
                                    block13: {
                                        var2_2 = IntrinsicsKt.f();
                                        var3_3 = this.label;
                                        var4_4 = 1;
                                        var5_5 = 2;
                                        if (var3_3 == 0) break block11;
                                        if (var3_3 == var4_4) break block12;
                                        if (var3_3 != var5_5) break block13;
                                        var6_6 = (Iterator)this.L$2;
                                        var7_7 = (AudioBean)this.L$1;
                                        var8_8 = (List)this.L$0;
                                        ResultKt.b(var1_1);
                                        break block14;
                                    }
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                ResultKt.b(var1_1);
                                break block15;
                            }
                            ResultKt.b(var1_1);
                            var1_1 = HistoryListManager.f(this.this$0);
                            if (var1_1 != null) {
                                this.label = var4_4;
                                if ((var1_1 = var1_1.e(this)) == var2_2) {
                                    return var2_2;
                                } else {
                                    ** GOTO lbl27
                                }
                            }
                            break block16;
                        }
                        var1_1 = (List)var1_1;
                        break block17;
                    }
                    var9_9 = 0;
                    var1_1 = null;
                }
                if (var1_1 == null) break block18;
                var6_6 = var1_1;
                var6_6 = (Collection)var1_1;
                var3_3 = (int)var6_6.isEmpty();
                if (var3_3 != 0) break block18;
                var6_6 = AudioPlayer.i.a().t();
                var7_7 = var1_1.iterator();
                var8_8 = var1_1;
                var10_10 = var7_7;
                var7_7 = var6_6;
                var6_6 = var10_10;
            }
            while ((var9_9 = var6_6.hasNext()) != 0) {
                var1_1 = (AudioBean)var6_6.next();
                var11_11 = var1_1.getStatus();
                if (var11_11 != (var12_12 = 3)) continue;
                if (var7_7 != null) {
                    var13_13 = var7_7.getAudioUrl();
                } else {
                    var11_11 = 0;
                    var13_13 = null;
                }
                if ((var11_11 = (int)TextUtils.equals((CharSequence)var13_13, var14_14 = var1_1.getAudioUrl())) != 0) continue;
                var11_11 = 4;
                var1_1.setStatus(var11_11);
                var13_13 = HistoryListManager.f(this.this$0);
                if (var13_13 == null) continue;
                this.L$0 = var8_8;
                this.L$1 = var7_7;
                this.L$2 = var6_6;
                this.label = var5_5;
                if ((var1_1 = var13_13.h((AudioBean)var1_1, this)) != var2_2) continue;
                return var2_2;
            }
            var1_1 = var8_8;
        }
        this.this$0.p().q(var1_1);
        var2_2 = a.a;
        if (var1_1 != null) {
            var9_9 = var1_1.size();
            var1_1 = Boxing.d(var9_9);
        } else {
            var9_9 = 0;
            var1_1 = null;
        }
        var6_6 = new StringBuilder();
        var6_6.append("get getAudioList success");
        var6_6.append(var1_1);
        var1_1 = var6_6.toString();
        a$a.g((a$a)var2_2, (String)var1_1, false, var5_5, null);
        return Unit.a;
    }
}

