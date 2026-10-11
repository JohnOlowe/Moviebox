/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.text.TextUtils;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.adapter.DownloadedHolder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import n6.a;

final class DownloadedHolder$initData$7
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $item;
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ DownloadedHolder this$0;

    DownloadedHolder$initData$7(a a9, DownloadedHolder downloadedHolder, int n8, Continuation continuation) {
        this.$item = a9;
        this.this$0 = downloadedHolder;
        this.$position = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$item;
        DownloadedHolder downloadedHolder = this.this$0;
        int n8 = this.$position;
        object = new DownloadedHolder$initData$7(a9, downloadedHolder, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadedHolder$initData$7)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadedHolder$initData$7)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block8: {
            block10: {
                block9: {
                    block7: {
                        block5: {
                            block6: {
                                var2_2 = this;
                                var3_3 = IntrinsicsKt.f();
                                var4_4 = this.label;
                                var5_5 = 1;
                                if (var4_4 == 0) break block5;
                                if (var4_4 != var5_5) break block6;
                                ResultKt.b(var1_1);
                                var6_6 = var1_1;
                                break block7;
                            }
                            var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var3_3;
                        }
                        ResultKt.b(var1_1);
                        var6_6 = ((DownloadBean)this.$item).getUrl();
                        var7_7 = TextUtils.isEmpty((CharSequence)var6_6);
                        if (var7_7) break block8;
                        var8_8 = DownloadedHolder.s(this.this$0);
                        if (var8_8 != null) {
                            this.label = var5_5;
                            if ((var6_6 = var8_8.c((String)var6_6, this)) == var3_3) {
                                return var3_3;
                            } else {
                                ** GOTO lbl24
                            }
                        }
                        break block9;
                    }
                    var6_6 = (AudioBean)var6_6;
                    break block10;
                }
                var4_4 = 0;
                var6_6 = null;
            }
            if (var6_6 == null) {
                var8_8 = var6_6;
                var9_9 = ((DownloadBean)var2_2.$item).getUrl();
                var10_10 = ((DownloadBean)var2_2.$item).getCover();
                var11_11 = 0L;
                var13_12 = Boxing.e(var11_11);
                var14_13 = ((DownloadBean)var2_2.$item).getSize();
                var15_14 = ((DownloadBean)var2_2.$item).getPath();
                var16_15 = ((DownloadBean)var2_2.$item).getName();
                var17_16 = ((DownloadBean)var2_2.$item).getSubjectName();
                var18_17 = 917440;
                var6_6 = new AudioBean((String)var9_9, var10_10, var13_12, (Long)var14_13, var15_14, var16_15, null, null, null, null, null, null, null, null, null, null, 0, var17_16, 0, 0, var18_17, null);
                var3_3 = ((DownloadBean)var2_2.$item).getPostId();
                var6_6.setPostId((String)var3_3);
                var3_3 = ((DownloadBean)var2_2.$item).getResourceId();
                var6_6.setResourceId((String)var3_3);
                var3_3 = ((DownloadBean)var2_2.$item).getSubjectId();
                var6_6.setSubjectId((String)var3_3);
                var3_3 = ((DownloadBean)var2_2.$item).getGroupId();
                var6_6.setGroupId((String)var3_3);
            }
            var8_8 = lg.a.a;
            var19_18 = var2_2.$position;
            var9_9 = ((DownloadBean)var2_2.$item).getName();
            var20_19 = ((DownloadBean)var2_2.$item).getAudioStatus();
            var21_20 = var6_6.getStatus();
            var14_13 = new Comparable<StringBuilder>();
            var14_13.append("registerAudioListener,adapterPosition = ");
            var14_13.append(var19_18);
            var14_13.append(", name = ");
            var14_13.append((String)var9_9);
            var14_13.append(", audioStatus = ");
            var14_13.append(var20_19);
            var14_13.append(", status = ");
            var14_13.append(var21_20);
            var10_10 = var14_13.toString();
            var22_21 = 4;
            var15_14 = null;
            var9_9 = "audioPlay";
            var21_20 = 0;
            var13_12 = null;
            a$a.f((a$a)var8_8, (String)var9_9, var10_10, false, var22_21, null);
            var3_3 = DownloadedHolder.t(var2_2.this$0);
            if (var3_3 != null && (var19_18 = (int)var3_3.b((AudioBean)var6_6)) == var5_5 && (var3_3 = DownloadedHolder.t(var2_2.this$0)) != null && (var19_18 = (int)var3_3.f()) == var5_5) {
                var19_18 = 3;
                var6_6.setStatus(var19_18);
                var8_8 = (DownloadBean)var2_2.$item;
                var8_8.setAudioStatus(var19_18);
            } else {
                var19_18 = 4;
                var6_6.setStatus(var19_18);
                var8_8 = (DownloadBean)var2_2.$item;
                var8_8.setAudioStatus(var19_18);
            }
            var3_3 = var2_2.this$0;
            var8_8 = (DownloadBean)var2_2.$item;
            DownloadedHolder.w((DownloadedHolder)var3_3, (DownloadBean)var8_8, (AudioBean)var6_6);
            var3_3 = var2_2.this$0;
            var8_8 = var6_6.getReadProcess();
            var9_9 = var6_6.getDuration();
            var4_4 = var6_6.getStatus();
            DownloadedHolder.v((DownloadedHolder)var3_3, (Long)var8_8, (Long)var9_9, var4_4, var5_5);
        }
        return Unit.a;
    }
}

