/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.Context;
import android.os.Build;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import com.transsnet.downloader.y;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import lg.a;
import lg.a$a;
import lj.b;

final class LocalVideoNotExistUtil$download$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isSeries;
    final /* synthetic */ String $path;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ int $seriesPosition;
    Object L$0;
    int label;

    LocalVideoNotExistUtil$download$1(String string2, String string3, boolean bl, int n8, Continuation continuation) {
        this.$resourceId = string2;
        this.$path = string3;
        this.$isSeries = bl;
        this.$seriesPosition = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$resourceId;
        String string3 = this.$path;
        boolean bl = this.$isSeries;
        int n8 = this.$seriesPosition;
        object = new LocalVideoNotExistUtil$download$1(string2, string3, bl, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoNotExistUtil$download$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoNotExistUtil$download$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block21: {
            block24: {
                block22: {
                    block23: {
                        block17: {
                            block18: {
                                block19: {
                                    block20: {
                                        var2_2 = IntrinsicsKt.f();
                                        var3_3 = this.label;
                                        var4_4 = null;
                                        var5_5 = 3;
                                        var6_6 = 1;
                                        var7_7 = 2;
                                        if (var3_3 == 0) break block17;
                                        if (var3_3 == var6_6) break block18;
                                        if (var3_3 == var7_7) break block19;
                                        if (var3_3 != var5_5) break block20;
                                        ResultKt.b(var1_1);
                                        break block21;
                                    }
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                var8_8 = (DownloadBean)this.L$0;
                                ResultKt.b(var1_1);
                                break block22;
                            }
                            ResultKt.b(var1_1);
                            break block23;
                        }
                        ResultKt.b(var1_1);
                        var9_9 = a.a;
                        var1_1 = this.$resourceId;
                        var8_8 = new StringBuilder();
                        var8_8.append("2 download, resourceId = ");
                        var8_8.append((String)var1_1);
                        var10_10 = var8_8.toString();
                        var11_11 = 4;
                        var12_12 = "LocalVideoNotExistUtil";
                        var13_13 = 0;
                        var14_14 = null;
                        a$a.f((a$a)var9_9, (String)var12_12, var10_10, false, var11_11, null);
                        var1_1 = DownloadEsHelper.m.a();
                        var8_8 = this.$resourceId;
                        this.label = var6_6;
                        var1_1 = var1_1.p((String)var8_8, this);
                        if (var1_1 == var2_2) {
                            return var2_2;
                        }
                    }
                    var8_8 = var1_1;
                    var8_8 = (DownloadBean)var1_1;
                    if (var8_8 != null) {
                        var1_1 = this.$path;
                        var9_9 = this.$resourceId;
                        if (var1_1 != null) {
                            var15_15 = var8_8.getRootPathType();
                            var10_10 = "getApp(...)";
                            var13_13 = 29;
                            if (var15_15 != var7_7) {
                                if (var15_15 == var5_5 && (var15_15 = Build.VERSION.SDK_INT) >= var13_13) {
                                    var12_12 = y.a;
                                    var14_14 = Utils.a();
                                    Intrinsics.g(var14_14, var10_10);
                                    var12_12.d(var14_14, (String)var1_1);
                                }
                            } else {
                                var15_15 = Build.VERSION.SDK_INT;
                                if (var15_15 >= var13_13) {
                                    var12_12 = y.a;
                                    var14_14 = Utils.a();
                                    Intrinsics.g(var14_14, var10_10);
                                    var12_12.e(var14_14, (String)var1_1);
                                }
                            }
                        }
                        var16_16 = 0;
                        var8_8.setStatus(0);
                        DownloadUtil.a.H((DownloadBean)var8_8);
                        var1_1 = LocalVideoNotExistUtil.h(LocalVideoNotExistUtil.a);
                        this.L$0 = var8_8;
                        this.label = var7_7;
                        var1_1 = var1_1.b((String)var9_9, this);
                        if (var1_1 == var2_2) {
                            return var2_2;
                        } else {
                            ** GOTO lbl79
                        }
                    }
                    break block24;
                }
                var9_9 = a.a;
                var11_11 = 4;
                var12_12 = "LocalVideoNotExistUtil";
                var10_10 = "2 download, \u52a0\u5165\u4e0b\u8f7d\u961f\u5217";
                var13_13 = 0;
                var14_14 = null;
                a$a.f((a$a)var9_9, (String)var12_12, var10_10, false, var11_11, null);
                var16_16 = var8_8.getRootPathType();
                if (var16_16 != var6_6) {
                    var16_16 = Build.VERSION.SDK_INT;
                    var6_6 = 28;
                    if (var16_16 <= var6_6 && (var16_16 = var8_8.getRootPathType()) == var7_7) {
                        var1_1 = DownloadUtil.a.s((DownloadBean)var8_8);
                        var8_8.setPath((String)var1_1);
                    } else {
                        var17_17 = var8_8.getPath();
                        if (var17_17 != null) {
                            var1_1 = var8_8.getRootPath();
                            if (var1_1 == null) {
                                var1_1 = b.a.e();
                            }
                            var18_18 = var1_1;
                            var9_9 = b.a.e();
                            var19_19 = 4;
                            var13_13 = 0;
                            var14_14 = null;
                            var15_15 = 0;
                            var12_12 = null;
                            var1_1 = StringsKt.Q((String)var17_17, (String)var18_18, (String)var9_9, false, var19_19, null);
                        } else {
                            var16_16 = 0;
                            var1_1 = null;
                        }
                        var8_8.setPath((String)var1_1);
                    }
                }
                var1_1 = p.a;
                var17_17 = Utils.a();
                var1_1 = var1_1.a((Context)var17_17);
                var1_1.p((DownloadBean)var8_8);
            }
            if ((var1_1 = this.$path) != null && (var16_16 = (var8_8 = new File((String)var1_1)).exists()) != 0) {
                var8_8.delete();
            }
            this.L$0 = null;
            this.label = var5_5;
            var20_20 = 200L;
            var1_1 = u0.a(var20_20, this);
            if (var1_1 == var2_2) {
                return var2_2;
            }
        }
        var8_8 = a.a;
        var7_7 = 4;
        var9_9 = null;
        var4_4 = "LocalVideoNotExistUtil";
        var22_21 = "2 download, \u5237\u65b0\u5217\u8868";
        var6_6 = 0;
        var17_17 = null;
        a$a.f((a$a)var8_8, var4_4, var22_21, false, var7_7, null);
        var16_16 = (int)this.$isSeries;
        if (var16_16 != 0) {
            var1_1 = LocalVideoNotExistUtil.a;
            var23_22 = this.$seriesPosition;
            LocalVideoNotExistUtil.j((LocalVideoNotExistUtil)var1_1, var23_22);
        }
        var8_8 = var1_1;
        var1_1 = new DownloadRefreshEvent("", "", false, false, 12, null);
        var2_2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        var8_8 = DownloadRefreshEvent.class.getName();
        Intrinsics.g(var8_8, "getName(...)");
        var2_2.postEvent((String)var8_8, var1_1, 0L);
        return Unit.a;
    }
}

