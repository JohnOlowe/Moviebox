/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.DownloadManagerImpl;
import com.transsnet.downloader.manager.DownloadManagerImpl$requestNewSource$1$3$emit$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import lg.a;

final class DownloadManagerImpl$requestNewSource$1$3
implements c {
    final /* synthetic */ DownloadManagerImpl a;
    final /* synthetic */ DownloadBean b;

    DownloadManagerImpl$requestNewSource$1$3(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean) {
        this.a = downloadManagerImpl;
        this.b = downloadBean;
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(DownloadListBean var1_1, Continuation var2_2) {
        block17: {
            block16: {
                block14: {
                    block15: {
                        block11: {
                            block12: {
                                block13: {
                                    var3_3 = var2_2 instanceof DownloadManagerImpl$requestNewSource$1$3$emit$1;
                                    if (!var3_3) ** GOTO lbl-1000
                                    var4_4 = var2_2;
                                    var4_4 = (DownloadManagerImpl$requestNewSource$1$3$emit$1)var2_2;
                                    var5_5 = var4_4.label;
                                    var6_6 = -1 << -1;
                                    var7_7 = var5_5 & var6_6;
                                    if (var7_7 != 0) {
                                        var4_4.label = var5_5 -= var6_6;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var4_4 = new DownloadManagerImpl$requestNewSource$1$3$emit$1(this, (Continuation)var2_2);
                                    }
                                    var2_2 = var4_4.result;
                                    var8_8 = IntrinsicsKt.f();
                                    var6_6 = var4_4.label;
                                    var7_7 = 2;
                                    var9_9 = 1;
                                    if (var6_6 == 0) break block11;
                                    if (var6_6 == var9_9) break block12;
                                    if (var6_6 != var7_7) break block13;
                                    ResultKt.b(var2_2);
                                    break block14;
                                }
                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var1_1;
                            }
                            ResultKt.b(var2_2);
                            break block15;
                        }
                        ResultKt.b(var2_2);
                        var2_2 = "download";
                        if (var1_1 != null && ((var10_10 = var1_1.getItems()) == null || (var6_6 = (int)var10_10.isEmpty()) != var9_9)) {
                            var1_1 = var1_1.getItems();
                            var6_6 = 0;
                            var10_10 = null;
                            if (var1_1 != null) {
                                var11_11 = null;
                                var1_1 = (DownloadItem)var1_1.get(0);
                            } else {
                                var1_1 = null;
                            }
                            var11_11 = this.b.getUrl();
                            if (var1_1 != null) {
                                var10_10 = var1_1.getUrl();
                            }
                            if ((var6_6 = Intrinsics.c(var11_11, var10_10)) != 0) {
                                lg.a.a.x((String)var2_2, "get new resource success, but url is same, download next task~~", (boolean)var9_9);
                                var1_1 = this.a;
                                var2_2 = this.b;
                                DownloadManagerImpl.f0((DownloadManagerImpl)var1_1, (DownloadBean)var2_2);
                                return Unit.a;
                            }
                            var10_10 = this.b;
                            if (var1_1 == null || (var1_1 = var1_1.getUrl()) == null) {
                                var1_1 = var11_11;
                            }
                            var10_10.setUrl((String)var1_1);
                            var1_1 = this.b;
                            var12_12 = System.currentTimeMillis();
                            var1_1.setUrlCreateAt(var12_12);
                            var1_1 = this.b;
                            var6_6 = var1_1.getRequestNewSourceCount() + var9_9;
                            var1_1.setRequestNewSourceCount(var6_6);
                            var1_1 = lg.a.a;
                            var10_10 = this.b.getUrl();
                            var14_13 = new StringBuilder();
                            var14_13.append("get new resource success!!!, update url, lastUrl = ");
                            var14_13.append(var11_11);
                            var15_14 = ", newUrl = ";
                            var14_13.append(var15_14);
                            var14_13.append((String)var10_10);
                            var10_10 = var14_13.toString();
                            var1_1.u((String)var2_2, (String)var10_10, (boolean)var9_9);
                            var1_1 = DownloadEsHelper.m.a();
                            var2_2 = this.b.getResourceId();
                            if (var2_2 == null) {
                                var2_2 = var11_11;
                            }
                            var4_4.label = var9_9;
                            if ((var1_1 = var1_1.k(var11_11, (String)var2_2, (Continuation)var4_4)) == var8_8) {
                                return var8_8;
                            } else {
                                ** GOTO lbl81
                            }
                        }
                        break block16;
                    }
                    var1_1 = DownloadEsHelper.m.a();
                    var2_2 = this.b;
                    var4_4.label = var7_7;
                    var1_1 = var1_1.T((DownloadBean)var2_2, (Continuation)var4_4);
                    if (var1_1 == var8_8) {
                        return var8_8;
                    }
                }
                var1_1 = this.a;
                var2_2 = this.b;
                DownloadManagerImpl.g0((DownloadManagerImpl)var1_1, (DownloadBean)var2_2);
                break block17;
            }
            var1_1 = lg.a.a;
            var4_4 = "get new resource failed~~";
            var1_1.x((String)var2_2, (String)var4_4, (boolean)var9_9);
            var1_1 = this.a;
            var2_2 = this.b;
            DownloadManagerImpl.f0((DownloadManagerImpl)var1_1, (DownloadBean)var2_2);
        }
        return Unit.a;
    }
}

