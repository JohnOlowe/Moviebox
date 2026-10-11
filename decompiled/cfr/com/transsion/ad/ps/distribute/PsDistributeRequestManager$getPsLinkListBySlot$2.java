/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import bh.b;
import com.transsion.ad.ps.PSReportUtil;
import com.transsion.ad.ps.PSReportUtil$PSRequestState;
import com.transsion.ad.ps.PSReportUtil$PsDistributeSceneEnum;
import com.transsion.ad.ps.distribute.PsDistributeRequestManager;
import com.transsion.ad.ps.model.PsLinkDto;
import hi.f;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import oi.a;
import okhttp3.RequestBody;

final class PsDistributeRequestManager$getPsLinkListBySlot$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $nonId;
    final /* synthetic */ int $pageIndex;
    final /* synthetic */ int $pageSize;
    final /* synthetic */ Integer $psScene;
    int label;

    PsDistributeRequestManager$getPsLinkListBySlot$2(int n8, int n9, Integer n10, String string2, Continuation continuation) {
        this.$pageIndex = n8;
        this.$pageSize = n9;
        this.$psScene = n10;
        this.$nonId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$pageIndex;
        int n9 = this.$pageSize;
        Integer n10 = this.$psScene;
        String string2 = this.$nonId;
        object = new PsDistributeRequestManager$getPsLinkListBySlot$2(n8, n9, n10, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PsDistributeRequestManager$getPsLinkListBySlot$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PsDistributeRequestManager$getPsLinkListBySlot$2)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block13: {
            block12: {
                block14: {
                    var2_4 = IntrinsicsKt.f();
                    var3_5 = this.label;
                    var4_6 = 2;
                    var5_7 = 1;
                    if (var3_5 == 0) break block14;
                    if (var3_5 == var5_7) ** GOTO lbl-1000
                    if (var3_5 != var4_6) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    try {
                        ResultKt.b(var1_1);
                        break block12;
                    }
                    catch (Throwable var1_2) {
                        break block13;
                    }
                    catch (Exception var1_3) {
                        ** GOTO lbl-1000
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
                    var1_1 = PsDistributeRequestManager.a;
                    var3_5 = this.$pageIndex;
                    var6_9 = this.$pageSize;
                    var7_10 = this.$psScene;
                    var8_8 = PsDistributeRequestManager.d((PsDistributeRequestManager)var1_1, var3_5, var6_9, (Integer)var7_10);
                    var9_17 = f.a;
                    var10_11 = var9_17.e();
                    var7_10 = var10_11 != false ? "https://feature-api.palmplaystore.com" : "https://test-feature-api.palmplaystore.com";
                    var6_9 = (int)var9_17.b();
                    if (var6_9 != 0) {
                        var11_12 = a.a;
                        var9_17 = PsDistributeRequestManager.c((PsDistributeRequestManager)var1_1);
                        var12_13 /* !! */  = this.$psScene;
                        var13_14 = new StringBuilder();
                        var13_14.append((String)var9_17);
                        var9_17 = " --> getPsLinkListBySlot() --> psScene = ";
                        var13_14.append((String)var9_17);
                        var13_14.append(var12_13 /* !! */ );
                        var9_17 = " --> url = ";
                        var13_14.append((String)var9_17);
                        var13_14.append((String)var7_10);
                        var9_17 = " --> jsonObject = ";
                        var13_14.append((String)var9_17);
                        var13_14.append(var8_8);
                        var12_13 /* !! */  = var13_14.toString();
                        var14_18 = 6;
                        var15_15 = null;
                        var13_14 = null;
                        var16_16 = null;
                        a.k((a)var11_12, (String)var12_13 /* !! */ , 0, false, var14_18, null);
                    }
                    var1_1 = PsDistributeRequestManager.g((PsDistributeRequestManager)var1_1);
                    var9_17 = b.a;
                    var8_8 = var8_8.toString();
                    var11_12 = "toString(...)";
                    Intrinsics.g(var8_8, (String)var11_12);
                    var8_8 = var9_17.a(var8_8);
                    this.label = var5_7;
                    var1_1 = var1_1.b((RequestBody)var8_8, (String)var7_10, this);
                    if (var1_1 != var2_4) ** GOTO lbl-1000
                    return var2_4;
                }
lbl-1000:
                // 2 sources

                {
                    var1_1 = (PsLinkDto)var1_1;
                    var17_19 = PSReportUtil.a;
                    var9_17 = PSReportUtil$PSRequestState.REQUEST_SUCCESS;
                    if (var1_1 != null && (var8_8 = var1_1.getData()) != null) {
                        var3_5 = var8_8.size();
                        var8_8 = Boxing.d(var3_5);
                    } else {
                        var3_5 = 0;
                        var8_8 = null;
                    }
                    var7_10 = var8_8;
                    var11_12 = "";
                    var8_8 = this.$psScene;
                    var12_13 /* !! */  = String.valueOf(var8_8);
                    var8_8 = PSReportUtil$PsDistributeSceneEnum.PS_DISTRIBUTE_SCENE_AD_PLAN;
                    var13_14 = var8_8.getValue();
                    var17_19.d((PSReportUtil$PSRequestState)var9_17, (Integer)var7_10, (String)var11_12, (String)var12_13 /* !! */ , (String)var13_14);
                    var8_8 = PsDistributeRequestManager.a;
                    var17_19 = this.$psScene;
                    var17_19 = String.valueOf(var17_19);
                    var9_17 = this.$nonId;
                    this.label = var4_6;
                    var1_1 = PsDistributeRequestManager.b((PsDistributeRequestManager)var8_8, (String)var17_19, (String)var9_17, (PsLinkDto)var1_1, this);
                    if (var1_1 == var2_4) {
                        return var2_4;
                    }
                    break block12;
                }
lbl-1000:
                // 1 sources

                {
                    var2_4 = a.a;
                    var8_8 = PsDistributeRequestManager.a;
                    var8_8 = PsDistributeRequestManager.c((PsDistributeRequestManager)var8_8);
                    var18_21 = this.$psScene;
                    var17_20 = new StringBuilder();
                    var17_20.append((String)var8_8);
                    var8_8 = " --> getPsLinkList() --> psScene = ";
                    var17_20.append((String)var8_8);
                    var17_20.append(var18_21);
                    var8_8 = " --> it = ";
                    var17_20.append((String)var8_8);
                    var17_20.append(var1_3);
                    var8_8 = var17_20.toString();
                    var6_9 = 4;
                    var10_11 = false;
                    var7_10 = null;
                    var4_6 = 6;
                    var5_7 = 0;
                    var17_20 = null;
                    a.k((a)var2_4, (String)var8_8, var4_6, false, var6_9, null);
                    var11_12 = PSReportUtil.a;
                    var12_13 /* !! */  = PSReportUtil$PSRequestState.REQUEST_FAIL;
                    var1_1 = var1_3.getMessage();
                    var16_16 = String.valueOf(var1_1);
                    var1_1 = this.$psScene;
                    var15_15 = String.valueOf(var1_1);
                    var1_1 = PSReportUtil$PsDistributeSceneEnum.PS_DISTRIBUTE_SCENE_AD_PLAN;
                    var19_22 = var1_1.getValue();
                    var13_14 = null;
                    var11_12.d((PSReportUtil$PSRequestState)var12_13 /* !! */ , null, var16_16, var19_22, var15_15);
                }
            }
            var1_1 = PsDistributeRequestManager.f();
            var2_4 = this.$psScene;
            var1_1.remove(var2_4);
            return Unit.a;
        }
        var2_4 = PsDistributeRequestManager.f();
        var8_8 = this.$psScene;
        var2_4.remove(var8_8);
        throw var1_2;
    }
}

