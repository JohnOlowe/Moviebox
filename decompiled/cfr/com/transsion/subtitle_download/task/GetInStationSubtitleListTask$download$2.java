/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.task.p;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class GetInStationSubtitleListTask$download$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ SubtitleDownloadTable $dbBean;
    int label;

    GetInStationSubtitleListTask$download$2(SubtitleDownloadTable subtitleDownloadTable, Continuation continuation) {
        this.$dbBean = subtitleDownloadTable;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubtitleDownloadTable subtitleDownloadTable = this.$dbBean;
        object = new GetInStationSubtitleListTask$download$2(subtitleDownloadTable, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (GetInStationSubtitleListTask$download$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((GetInStationSubtitleListTask$download$2)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block6: {
            block5: {
                block4: {
                    block2: {
                        block3: {
                            var2_2 = IntrinsicsKt.f();
                            var3_3 = this.label;
                            var4_4 = 1;
                            if (var3_3 == 0) break block2;
                            if (var3_3 != var4_4) break block3;
                            ResultKt.b(var1_1);
                            break block4;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    ResultKt.b(var1_1);
                    var1_1 = SubtitleDownloadDatabase.p;
                    var5_5 = Utils.a();
                    var6_6 = "getApp(...)";
                    Intrinsics.g(var5_5, var6_6);
                    var5_5 = var1_1.b((Context)var5_5).l0();
                    var7_7 = this.$dbBean.getId();
                    var8_8 = this.$dbBean;
                    var9_9 = var8_8.getResourceStreamType();
                    var5_5 = var5_5.c(var7_7, var9_9);
                    if (var5_5 == null) {
                        var5_5 = Utils.a();
                        Intrinsics.g(var5_5, var6_6);
                        var1_1 = var1_1.b((Context)var5_5).l0();
                        var5_5 = this.$dbBean;
                        this.label = var4_4;
                        var1_1 = var1_1.e((SubtitleDownloadTable)var5_5, this);
                        if (var1_1 == var2_2) {
                            return var2_2;
                        } else {
                            ** GOTO lbl32
                        }
                    }
                    break block5;
                }
                var5_5 = this.$dbBean;
                break block6;
            }
            var1_1 = this.$dbBean;
            var10_10 = var1_1.isSetImmediately();
            var5_5.setSetImmediately(var10_10);
        }
        p.a.d((SubtitleDownloadTable)var5_5, (boolean)var4_4);
        return Unit.a;
    }
}

