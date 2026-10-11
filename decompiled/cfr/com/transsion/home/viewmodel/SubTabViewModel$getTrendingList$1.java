/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import bh.b;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.TrendingRequestEntity;
import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.viewmodel.SubTabViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import okhttp3.RequestBody;
import vg.a;

final class SubTabViewModel$getTrendingList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ TrendingRequestEntity $requestEntity;
    final /* synthetic */ String $tabCode;
    final /* synthetic */ int $tabId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SubTabViewModel this$0;

    SubTabViewModel$getTrendingList$1(TrendingRequestEntity trendingRequestEntity, SubTabViewModel subTabViewModel, String string2, int n8, Continuation continuation) {
        this.$requestEntity = trendingRequestEntity;
        this.this$0 = subTabViewModel;
        this.$tabCode = string2;
        this.$tabId = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TrendingRequestEntity trendingRequestEntity = this.$requestEntity;
        SubTabViewModel subTabViewModel = this.this$0;
        String string2 = this.$tabCode;
        int n8 = this.$tabId;
        SubTabViewModel$getTrendingList$1 subTabViewModel$getTrendingList$1 = new SubTabViewModel$getTrendingList$1(trendingRequestEntity, subTabViewModel, string2, n8, continuation);
        subTabViewModel$getTrendingList$1.L$0 = object;
        return subTabViewModel$getTrendingList$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubTabViewModel$getTrendingList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubTabViewModel$getTrendingList$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block20: {
            block21: {
                block22: {
                    var2_4 = IntrinsicsKt.f();
                    var3_5 = this.label;
                    var4_6 = 2;
                    var5_7 = 1;
                    if (var3_5 == 0) break block21;
                    if (var3_5 == var5_7) break block22;
                    if (var3_5 != var4_6) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var2_4 = (SubTabViewModel)this.L$1;
                    var6_8 = (n0)this.L$0;
                    try {
                        ResultKt.b(var1_1);
                        ** GOTO lbl-1000
                    }
                    catch (Exception var1_2) {
                        break block20;
                    }
                }
                var2_4 = (SubTabViewModel)this.L$1;
                var6_8 = (n0)this.L$0;
                {
                    ResultKt.b(var1_1);
                    ** GOTO lbl-1000
                }
            }
            ResultKt.b(var1_1);
            var6_8 = var1_1 = this.L$0;
            var6_8 = (n0)var1_1;
            {
                var1_1 = this.$requestEntity;
                var7_9 = this.this$0;
                var8_14 = SubTabViewModel.j((SubTabViewModel)var7_9);
                if (var8_14 != 0) {
                    var7_9 = this.$tabCode;
                    if (var7_9 == null) {
                        var7_9 = "";
                    }
                } else {
                    var8_14 = this.$tabId;
                    var7_9 = String.valueOf(var8_14);
                }
                var1_1.setTabId((String)var7_9);
                var1_1 = this.$requestEntity;
                var8_14 = 0;
                var7_9 = null;
                var7_9 = Boxing.a(false);
                var1_1.setDisablePlaylist((Boolean)var7_9);
                var1_1 = b.a;
                var7_9 = this.$requestEntity;
                var7_9 = o.j(var7_9);
                var9_10 = "toJson(...)";
                Intrinsics.g(var7_9, (String)var9_10);
                var1_1 = var1_1.a(var7_9);
                if (var1_1 == null) return Unit.a;
                var7_9 = this.this$0;
                var10_11 = SubTabViewModel.j((SubTabViewModel)var7_9);
                if (!var10_11) ** GOTO lbl63
                var11_12 = SubTabViewModel.g((SubTabViewModel)var7_9);
                var9_10 = a.a;
                var9_10 = var9_10.a();
                this.L$0 = var6_8;
                this.L$1 = var7_9;
                this.label = var5_7;
                if ((var1_1 = var11_12.d((String)var9_10, (RequestBody)var1_1, this)) == var2_4) {
                    return var2_4;
                }
                var2_4 = var7_9;
            }
lbl-1000:
            // 2 sources

            {
                var1_1 = (BaseDto)var1_1;
                ** GOTO lbl73
lbl63:
                // 1 sources

                var12_13 = SubTabViewModel.g((SubTabViewModel)var7_9);
                var9_10 = a.a;
                var9_10 = var9_10.a();
                this.L$0 = var6_8;
                this.L$1 = var7_9;
                this.label = var4_6;
                if ((var1_1 = var12_13.b((String)var9_10, (RequestBody)var1_1, this)) == var2_4) {
                    return var2_4;
                }
                var2_4 = var7_9;
            }
lbl-1000:
            // 2 sources

            {
                var1_1 = (BaseDto)var1_1;
lbl73:
                // 2 sources

                var11_12 = var1_1.getCode();
                var12_13 = "0";
                var4_6 = (int)Intrinsics.c(var11_12, var12_13);
                if (var4_6 == 0) {
                    var11_12 = lg.a.a;
                    var12_13 = "SubTabViewModel";
                    var2_4 = var1_1.getCode();
                    var1_1 = var1_1.getMsg();
                    var6_8 = new StringBuilder();
                    var7_9 = "code ";
                    var6_8.append((String)var7_9);
                    var6_8.append((String)var2_4);
                    var2_4 = " message ";
                    var6_8.append((String)var2_4);
                    var6_8.append((String)var1_1);
                    var7_9 = var6_8.toString();
                    var15_20 = 4;
                    var14_17 = false;
                    var10_11 = false;
                    var9_10 = null;
                    a$a.f((a$a)var11_12, (String)var12_13, (String)var7_9, false, var15_20, null);
                    return Unit.a;
                }
                var12_13 = lg.a.a;
                var7_9 = "SubTabViewModel";
                var11_12 = var1_1.getData();
                if ((var11_12 = (TrendingRespData)var11_12) != null && (var11_12 = var11_12.getItems()) != null) {
                    var4_6 = var11_12.size();
                    var11_12 = Boxing.d(var4_6);
                } else {
                    var4_6 = 0;
                    var11_12 = null;
                }
                var9_10 = new StringBuilder();
                var13_15 = "success ";
                var9_10.append(var13_15);
                var9_10.append(var11_12);
                var11_12 = " ";
                var9_10.append((String)var11_12);
                var9_10.append(var6_8);
                var6_8 = "@PostListViewModel";
                var9_10.append((String)var6_8);
                var9_10 = var9_10.toString();
                var14_16 = 4;
                var15_19 = false;
                var13_15 = null;
                a$a.f((a$a)var12_13, (String)var7_9, (String)var9_10, false, var14_16, null);
                var3_5 = (int)SubTabViewModel.j((SubTabViewModel)var2_4);
                if (var3_5 != 0) {
                    var6_8 = var1_1.getData();
                    if ((var6_8 = (TrendingRespData)var6_8) == null || (var6_8 = var6_8.getItems()) == null) {
                        var6_8 = CollectionsKt.l();
                    }
                    var6_8 = SubTabViewModel.e((SubTabViewModel)var2_4, (List)var6_8);
                } else {
                    var6_8 = var1_1.getData();
                    if ((var6_8 = (TrendingRespData)var6_8) == null || (var6_8 = var6_8.getItems()) == null) {
                        var6_8 = CollectionsKt.l();
                    }
                    var6_8 = SubTabViewModel.d((SubTabViewModel)var2_4, (List)var6_8);
                }
                var11_12 = var1_1.getData();
                var11_12 = (TrendingRespData)var11_12;
                if (var11_12 != null) {
                    var11_12.setTransferData((List)var6_8);
                }
                var2_4 = var2_4.s();
                var1_1 = var1_1.getData();
                var2_4.n(var1_1);
                return Unit.a;
            }
        }
        var11_12 = lg.a.a;
        var2_4 = var1_2.getMessage();
        var7_9 = String.valueOf(var2_4);
        var15_21 = 4;
        var14_18 = false;
        var12_13 = "SubTabViewModel";
        var10_11 = false;
        var9_10 = null;
        a$a.f((a$a)var11_12, (String)var12_13, (String)var7_9, false, var15_21, null);
        var1_2.printStackTrace();
        var1_3 = this.this$0.s();
        var1_3.n(null);
        return Unit.a;
    }
}

