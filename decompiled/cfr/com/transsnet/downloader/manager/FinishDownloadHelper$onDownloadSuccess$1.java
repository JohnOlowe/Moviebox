/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import bh.b;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.bean.StartRequestBean;
import com.transsnet.downloader.bean.StartlDownloadBean;
import com.transsnet.downloader.manager.FinishDownloadHelper;
import com.transsnet.downloader.manager.UGCStartDownloadBean;
import com.transsnet.downloader.manager.UGCStartRequestBean;
import java.util.Collections;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import okhttp3.RequestBody;
import qy.a;

final class FinishDownloadHelper$onDownloadSuccess$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $bean;
    int label;
    final /* synthetic */ FinishDownloadHelper this$0;

    FinishDownloadHelper$onDownloadSuccess$1(DownloadBean downloadBean, FinishDownloadHelper finishDownloadHelper, Continuation continuation) {
        this.$bean = downloadBean;
        this.this$0 = finishDownloadHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$bean;
        FinishDownloadHelper finishDownloadHelper = this.this$0;
        object = new FinishDownloadHelper$onDownloadSuccess$1(downloadBean, finishDownloadHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FinishDownloadHelper$onDownloadSuccess$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FinishDownloadHelper$onDownloadSuccess$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block7: {
            block8: {
                var2_3 = IntrinsicsKt.f();
                var3_4 = this.label;
                var4_5 = 2;
                var5_6 = 1;
                if (var3_4 == 0) break block8;
                if (var3_4 == var5_6) ** GOTO lbl-1000
                if (var3_4 != var4_5) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var1_1);
                    ** GOTO lbl-1000
                }
                catch (Exception var1_2) {
                    break block7;
                }
lbl-1000:
                // 1 sources

                {
                    ResultKt.b(var1_1);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var1_1);
            {
                var1_1 = this.$bean;
                var6_17 = var1_1.isUGCVideo();
                var7_7 = "toJson(...)";
                var8_8 = ", resourceId = ";
                if (var6_17 == 0) ** GOTO lbl107
                var1_1 = this.$bean;
                if ((var1_1 = var1_1.getUgcVideoId()) == null || (var6_17 = var1_1.length()) == 0) ** GOTO lbl88
                var1_1 = this.$bean;
                if ((var1_1 = var1_1.getResourceId()) == null || (var6_17 = var1_1.length()) == 0) ** GOTO lbl88
                var9_9 = this.$bean;
                var9_9 = var9_9.getUgcVideoId();
                var10_18 = this.$bean;
                var10_18 = var10_18.getResourceId();
                var11_11 = this.$bean;
                var11_11 = var11_11.getSubtitleIdType();
                var1_1 = new UGCStartDownloadBean((String)var9_9, (String)var10_18, (String)var11_11);
                var1_1 = Collections.singletonList(var1_1);
                var10_18 = lg.a.a;
                var9_9 = this.this$0;
                var11_11 = FinishDownloadHelper.k((FinishDownloadHelper)var9_9);
                var9_9 = this.$bean;
                var9_9 = var9_9.getName();
                var12_21 = this.$bean;
                var12_21 = var12_21.getUgcVideoId();
                var13_23 = this.$bean;
                var13_23 = var13_23.getResourceId();
                var14_25 = this.$bean;
                var14_25 = var14_25.getSubtitleIdType();
                var15_27 = new StringBuilder();
                var16_29 = "onDownloadSuccess UGC, name = ";
                var15_27.append(var16_29);
                var15_27.append((String)var9_9);
                var9_9 = ", ugcVideoId = ";
                var15_27.append((String)var9_9);
                var15_27.append((String)var12_21);
                var15_27.append((String)var8_8);
                var15_27.append((String)var13_23);
                var9_9 = ", idType = ";
                var15_27.append((String)var9_9);
                var15_27.append((String)var14_25);
                var12_21 = var15_27.toString();
                var17_31 = 4;
                var15_27 = null;
                var18_33 = false;
                var13_23 = null;
                a$a.f((a$a)var10_18, (String)var11_11, (String)var12_21, false, var17_31, null);
                var9_9 = this.this$0;
                var9_9 = FinishDownloadHelper.j((FinishDownloadHelper)var9_9);
                var8_8 = vg.a.a;
                var8_8 = var8_8.a();
                var10_18 = b.a;
                var11_11 = new UGCStartRequestBean((List)var1_1);
                var1_1 = o.j(var11_11);
                Intrinsics.g(var1_1, var7_7);
                var1_1 = var10_18.a(var1_1);
                this.label = var5_6;
                var1_1 = var9_9.j((String)var8_8, (RequestBody)var1_1, this);
                if (var1_1 != var2_3) ** GOTO lbl-1000
                return var2_3;
            }
lbl-1000:
            // 2 sources

            {
                var1_1 = (BaseDto)var1_1;
                return Unit.a;
lbl88:
                // 2 sources

                var2_3 = lg.a.a;
                var1_1 = this.this$0;
                var7_7 = FinishDownloadHelper.k((FinishDownloadHelper)var1_1);
                var1_1 = this.$bean;
                var1_1 = var1_1.getName();
                var9_10 /* !! */  = new StringBuilder();
                var19_13 = "onDownloadSuccess UGC fail, has no ugcVideoId or resourceId, name = ";
                var9_10 /* !! */ .append(var19_13);
                var9_10 /* !! */ .append((String)var1_1);
                var9_10 /* !! */  = var9_10 /* !! */ .toString();
                var20_35 = 4;
                var21_15 = false;
                var10_19 = null;
                var5_6 = 0;
                var19_13 = null;
                a$a.f((a$a)var2_3, var7_7, (String)var9_10 /* !! */ , false, var20_35, null);
                return Unit.a;
lbl107:
                // 1 sources

                var19_12 = this.$bean;
                var19_12 = var19_12.getSubjectId();
                var10_20 = this.$bean;
                var10_20 = var10_20.getResourceId();
                var11_11 = this.$bean;
                var22_16 = var11_11.getEpse();
                var11_11 = Boxing.d(var22_16);
                var1_1 = new StartlDownloadBean((String)var19_12, (String)var10_20, (Integer)var11_11);
                var1_1 = Collections.singletonList(var1_1);
                var10_20 = lg.a.a;
                var19_12 = this.this$0;
                var11_11 = FinishDownloadHelper.k((FinishDownloadHelper)var19_12);
                var19_12 = this.$bean;
                var19_12 = var19_12.getName();
                var12_22 = this.$bean;
                var12_22 = var12_22.getSubjectId();
                var13_24 = this.$bean;
                var13_24 = var13_24.getResourceId();
                var14_26 = this.$bean;
                var17_32 = var14_26.getEpse();
                var15_28 = new StringBuilder();
                var16_30 = "onDownloadSuccess, name = ";
                var15_28.append(var16_30);
                var15_28.append((String)var19_12);
                var19_12 = ", subjectId = ";
                var15_28.append((String)var19_12);
                var15_28.append((String)var12_22);
                var15_28.append((String)var8_8);
                var15_28.append((String)var13_24);
                var19_12 = ", episode = ";
                var15_28.append((String)var19_12);
                var15_28.append(var17_32);
                var12_22 = var15_28.toString();
                var17_32 = 4;
                var15_28 = null;
                var18_34 = 0;
                var13_24 = null;
                a$a.f((a$a)var10_20, (String)var11_11, (String)var12_22, false, var17_32, null);
                var19_12 = this.this$0;
                var8_8 = FinishDownloadHelper.j((FinishDownloadHelper)var19_12);
                var19_12 = b.a;
                var10_20 = new StartRequestBean((List)var1_1);
                var1_1 = o.j(var10_20);
                Intrinsics.g(var1_1, var7_7);
                var11_11 = var19_12.a(var1_1);
                this.label = var4_5;
                var21_14 = 0;
                var10_20 = null;
                var18_34 = 1;
                var17_32 = 0;
                var14_26 = null;
                var12_22 = this;
                var1_1 = qy.a$a.b((a)var8_8, null, (RequestBody)var11_11, this, var18_34, null);
                if (var1_1 != var2_3) ** GOTO lbl-1000
                return var2_3;
            }
lbl-1000:
            // 2 sources

            {
                var1_1 = (BaseDto)var1_1;
                return Unit.a;
            }
        }
        var2_3 = lg.a.a;
        var7_7 = FinishDownloadHelper.k(this.this$0);
        var21_14 = 8;
        var22_16 = 0;
        var11_11 = null;
        var9_9 = "onDownloadSuccess error";
        var20_36 = false;
        var8_8 = null;
        var19_12 = var1_2;
        a$a.k((a$a)var2_3, var7_7, (String)var9_9, var1_2, false, var21_14, null);
        var1_2.printStackTrace();
        return Unit.a;
    }
}

