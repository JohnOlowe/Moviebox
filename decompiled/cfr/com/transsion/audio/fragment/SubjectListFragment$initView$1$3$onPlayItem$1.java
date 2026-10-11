/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import com.therouter.TheRouter;
import com.transsion.audio.fragment.SubjectListFragment;
import com.transsion.audio.player.AudioPlayer;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.room.api.IAudioApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubjectListFragment$initView$1$3$onPlayItem$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadItem $download;
    int label;
    final /* synthetic */ SubjectListFragment this$0;

    SubjectListFragment$initView$1$3$onPlayItem$1(DownloadItem downloadItem, SubjectListFragment subjectListFragment, Continuation continuation) {
        this.$download = downloadItem;
        this.this$0 = subjectListFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadItem downloadItem = this.$download;
        SubjectListFragment subjectListFragment = this.this$0;
        object = new SubjectListFragment$initView$1$3$onPlayItem$1(downloadItem, subjectListFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubjectListFragment$initView$1$3$onPlayItem$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubjectListFragment$initView$1$3$onPlayItem$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block18: {
            block17: {
                block15: {
                    block16: {
                        var2_2 = this;
                        var3_3 = IntrinsicsKt.f();
                        var4_4 = this.label;
                        var5_5 = true;
                        if (!var4_4) break block15;
                        if (var4_4 != var5_5) break block16;
                        ResultKt.b(var1_1);
                        var6_6 = var1_1;
                        break block17;
                    }
                    var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var3_3;
                }
                ResultKt.b(var1_1);
                var6_6 = this.$download.getUrl();
                var7_7 = null;
                if (var6_6 != null && (var8_8 = SubjectListFragment.i0(this.this$0)) != null) {
                    this.label = var5_5;
                    if ((var6_6 = var8_8.c((String)var6_6, this)) == var3_3) {
                        return var3_3;
                    } else {
                        ** GOTO lbl22
                    }
                }
                break block18;
            }
            var7_7 = var6_6;
            var7_7 = (AudioBean)var6_6;
        }
        var9_9 = 0L;
        var8_8 = IAudioApi.class;
        var11_10 = 3;
        if (var7_7 != null) {
            var12_11 = AudioPlayer.i.a();
            var13_13 = var12_11.y((AudioBean)var7_7);
            if (var13_13 != 0) {
                var14_14 = var7_7.getStatus();
                if (var14_14 == var11_10) {
                    SubjectListFragment.l0(var2_2.this$0).set(var5_5);
                    var14_14 = 4;
                    var7_7.setStatus(var14_14);
                    var6_6 = var2_2.$download;
                    var3_3 = Boxing.d(var14_14);
                    var6_6.setStatus((Integer)var3_3);
                    var3_3 = new Object[]{};
                    var3_3 = (IAudioApi)TheRouter.d((Class)var8_8, (Object[])var3_3);
                    if (var3_3 != null) {
                        var3_3.stop();
                    }
                } else {
                    SubjectListFragment.l0(var2_2.this$0).set(false);
                    var7_7.setStatus(var11_10);
                    var3_3 = var2_2.$download;
                    var6_6 = Boxing.d(var11_10);
                    var3_3.setStatus((Integer)var6_6);
                    var3_3 = new Object[]{};
                    var3_3 = (IAudioApi)TheRouter.d((Class)var8_8, (Object[])var3_3);
                    if (var3_3 != null) {
                        var3_3.prepare();
                    }
                }
            } else {
                var12_11 = var7_7.getReadProcess();
                var15_15 = var12_11 != null ? var12_11.longValue() : var9_9;
                cfr_temp_0 = var15_15 - (var18_18 = (var17_16 = var7_7.getDuration()) != null ? var17_16 : -500L);
                var13_13 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                if (var13_13 < 0) {
                    var5_5 = false;
                    var20_19 = null;
                }
                var13_13 = var7_7.getStatus();
                var21_21 = 6;
                if (var13_13 == var21_21 || var5_5) {
                    var3_3 = Boxing.e(var9_9);
                    var7_7.setReadProcess((Long)var3_3);
                }
                SubjectListFragment.l0(var2_2.this$0).set(false);
                var7_7.setStatus(var11_10);
                var3_3 = var2_2.$download;
                var6_6 = Boxing.d(var11_10);
                var3_3.setStatus((Integer)var6_6);
                var3_3 = new Object[]{};
                var3_3 = (IAudioApi)TheRouter.d((Class)var8_8, (Object[])var3_3);
                if (var3_3 != null) {
                    var3_3.d((AudioBean)var7_7, false);
                }
            }
        } else {
            var20_20 = var2_2.$download.getUrl();
            if (var20_20 == null) {
                var20_20 = "";
            }
            var22_22 = var20_20;
            var20_20 = var2_2.this$0;
            var17_17 = SubjectListFragment.n0((SubjectListFragment)var20_20);
            var23_23 = Boxing.e(var9_9);
            var24_24 = var2_2.$download.getSize();
            var25_25 = var2_2.$download.getUrl();
            var26_26 = var2_2.$download.getName();
            var27_27 = Boxing.d(0);
            var28_28 = var2_2.$download.getResourceId();
            var29_29 = var2_2.$download.getPostId();
            var30_30 = SubjectListFragment.o0(var2_2.this$0);
            var31_31 = SubjectListFragment.j0(var2_2.this$0);
            var32_32 = SubjectListFragment.p0(var2_2.this$0);
            var33_33 = var2_2.$download.getSe();
            var34_34 = var2_2.$download.getEp();
            var35_35 = 67328;
            var36_36 = "";
            var37_37 = "";
            var12_12 = var7_7;
            var7_7 = new AudioBean(var22_22, var17_17, var23_23, var24_24, var25_25, var26_26, var36_36, var27_27, null, null, null, var37_37, var28_28, var29_29, var30_30, var31_31, 0, var32_32, var33_33, var34_34, var35_35, null);
            var3_3 = var2_2.$download;
            var6_6 = Boxing.d(var11_10);
            var3_3.setStatus((Integer)var6_6);
            var3_3 = new Object[]{};
            var3_3 = (IAudioApi)TheRouter.d((Class)var8_8, (Object[])var3_3);
            if (var3_3 != null) {
                var3_3.d((AudioBean)var7_7, false);
            }
        }
        var3_3 = var2_2.this$0;
        var6_6 = var2_2.$download;
        SubjectListFragment.r0((SubjectListFragment)var3_3, (DownloadItem)var6_6, (AudioBean)var7_7);
        return Unit.a;
    }
}

