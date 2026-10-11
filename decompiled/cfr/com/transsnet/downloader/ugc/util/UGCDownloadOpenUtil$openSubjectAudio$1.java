/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.util;

import androidx.appcompat.app.AppCompatActivity;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IAudioApi$a;
import com.transsnet.downloader.ugc.util.UGCDownloadOpenUtil;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class UGCDownloadOpenUtil$openSubjectAudio$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ DownloadBean $item;
    int label;

    UGCDownloadOpenUtil$openSubjectAudio$1(DownloadBean downloadBean, AppCompatActivity appCompatActivity, Continuation continuation) {
        this.$item = downloadBean;
        this.$activity = appCompatActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$item;
        AppCompatActivity appCompatActivity = this.$activity;
        object = new UGCDownloadOpenUtil$openSubjectAudio$1(downloadBean, appCompatActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCDownloadOpenUtil$openSubjectAudio$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCDownloadOpenUtil$openSubjectAudio$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block20: {
            block18: {
                block19: {
                    block15: {
                        block16: {
                            block17: {
                                var2_2 = this;
                                var3_3 = IntrinsicsKt.f();
                                var4_4 = this.label;
                                var5_5 = 1;
                                var6_6 = 2;
                                if (var4_4 == 0) break block15;
                                if (var4_4 == var5_5) break block16;
                                if (var4_4 != var6_6) break block17;
                                ResultKt.b(var1_1);
                                var7_7 = var1_1;
                                break block18;
                            }
                            var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var3_3;
                        }
                        ResultKt.b(var1_1);
                        var7_7 = var1_1;
                        break block19;
                    }
                    ResultKt.b(var1_1);
                    var7_7 = UGCDownloadOpenUtil.a;
                    var8_8 = UGCDownloadOpenUtil.f((UGCDownloadOpenUtil)var7_7);
                    var9_9 = this.$item;
                    var8_8.k((DownloadBean)var9_9);
                    var7_7 = UGCDownloadOpenUtil.e((UGCDownloadOpenUtil)var7_7);
                    var8_8 = this.$item.getResourceId();
                    if (var8_8 == null) {
                        var8_8 = this.$item.getUrl();
                    }
                    var2_2.label = var5_5;
                    if ((var7_7 = var7_7.d((String)var8_8, var2_2)) == var3_3) {
                        return var3_3;
                    }
                }
                var7_7 = (AudioBean)var7_7;
                if (var7_7 == null) {
                    var7_7 = UGCDownloadOpenUtil.e(UGCDownloadOpenUtil.a);
                    var8_8 = var2_2.$item.getUrl();
                    var2_2.label = var6_6;
                    if ((var7_7 = var7_7.c((String)var8_8, var2_2)) == var3_3) {
                        return var3_3;
                    } else {
                        ** GOTO lbl41
                    }
                }
                break block20;
            }
            var7_7 = (AudioBean)var7_7;
        }
        if (var7_7 == null) {
            var9_9 = var2_2.$item.getUrl();
            var10_10 = var2_2.$item.getCover();
            var11_11 = var2_2.$item.getSize();
            var12_12 = var2_2.$item.getUrl();
            var13_13 = var2_2.$item.getName();
            var14_14 = var2_2.$item.getSubjectId();
            var15_15 = var2_2.$item.getPostId();
            var16_16 = var2_2.$item.getSe();
            var17_17 = var2_2.$item.getEp();
            var18_18 = var2_2.$item.getSubjectName();
            var8_8 = var7_7;
            var19_19 = 0L;
            var21_20 = Boxing.e(var19_19);
            var22_21 = 106432;
            var7_7 = new AudioBean((String)var9_9, var10_10, var21_20, var11_11, var12_12, var13_13, null, null, null, null, null, null, null, var15_15, var14_14, null, 0, var18_18, var16_16, var17_17, var22_21, null);
            var3_3 = var2_2.$item.getPostId();
            var7_7.setPostId((String)var3_3);
            var3_3 = var2_2.$item.getResourceId();
            var7_7.setResourceId((String)var3_3);
            var3_3 = var2_2.$item.getSubjectId();
            var7_7.setSubjectId((String)var3_3);
            var3_3 = var2_2.$item.getGroupId();
            var7_7.setGroupId((String)var3_3);
        }
        var3_3 = UGCDownloadOpenUtil.a;
        var8_8 = UGCDownloadOpenUtil.g((UGCDownloadOpenUtil)var3_3);
        var9_9 = null;
        var10_10 = null;
        if (var8_8 != null && (var23_22 = var8_8.f()) == var5_5) {
            var24_23 = UGCDownloadOpenUtil.g((UGCDownloadOpenUtil)var3_3);
            if (var24_23 != null) {
                var5_5 = (int)var24_23.b((AudioBean)var7_7);
            } else {
                var5_5 = 0;
                var24_23 = null;
            }
            if (var5_5 != 0) {
                var24_23 = UGCDownloadOpenUtil.g((UGCDownloadOpenUtil)var3_3);
                if (var24_23 != null) {
                    var24_23.pause();
                }
            } else {
                var24_23 = UGCDownloadOpenUtil.g((UGCDownloadOpenUtil)var3_3);
                if (var24_23 != null) {
                    IAudioApi$a.a((IAudioApi)var24_23, (AudioBean)var7_7, false, var6_6, null);
                }
            }
        } else {
            var24_23 = UGCDownloadOpenUtil.g((UGCDownloadOpenUtil)var3_3);
            if (var24_23 != null) {
                IAudioApi$a.a((IAudioApi)var24_23, (AudioBean)var7_7, false, var6_6, null);
            }
        }
        if ((var3_3 = UGCDownloadOpenUtil.h((UGCDownloadOpenUtil)var3_3)) != null) {
            var25_24 = var2_2.$activity;
            var24_23 = new WeakReference(var25_24);
            var3_3.a((WeakReference)var24_23, (AudioBean)var7_7);
        }
        return Unit.a;
    }
}

