/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.blankj.utilcode.util.a0;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.DownloadResponseImpl;
import com.transsnet.downloader.manager.DownloadEsHelper;
import ej.f;
import ej.f$a;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import nh.m;

final class DownloadResponseImpl$createOrUpdateDownloadInfo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $downloadInfo;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DownloadResponseImpl this$0;

    DownloadResponseImpl$createOrUpdateDownloadInfo$1(DownloadBean downloadBean, DownloadResponseImpl downloadResponseImpl, Continuation continuation) {
        this.$downloadInfo = downloadBean;
        this.this$0 = downloadResponseImpl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$downloadInfo;
        DownloadResponseImpl downloadResponseImpl = this.this$0;
        object = new DownloadResponseImpl$createOrUpdateDownloadInfo$1(downloadBean, downloadResponseImpl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadResponseImpl$createOrUpdateDownloadInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadResponseImpl$createOrUpdateDownloadInfo$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block24: {
            block21: {
                block16: {
                    block15: {
                        block22: {
                            block23: {
                                block17: {
                                    block18: {
                                        block19: {
                                            block20: {
                                                var2_3 = IntrinsicsKt.f();
                                                var3_4 = this.label;
                                                var4_5 = 5;
                                                var5_6 = 4;
                                                var6_7 = 3;
                                                var7_8 = 2;
                                                var8_9 = 1;
                                                if (var3_4 == 0) break block17;
                                                if (var3_4 == var8_9) break block18;
                                                if (var3_4 == var7_8) break block19;
                                                if (var3_4 == var6_7) break block20;
                                                if (var3_4 != var5_6) {
                                                    if (var3_4 == var4_5) {
                                                        ResultKt.b(var1_1);
                                                        return Unit.a;
                                                    }
                                                    var1_1 = new Iterator<T>("call to 'resume' before 'invoke' with coroutine");
                                                    throw var1_1;
                                                }
                                                ResultKt.b(var1_1);
                                                break block21;
                                            }
                                            var9_10 = (Iterator)this.L$1;
                                            var10_11 = (DownloadResponseImpl)this.L$0;
                                            try {
                                                ResultKt.b(var1_1);
                                                ** GOTO lbl101
                                            }
                                            catch (Throwable var1_2) {
                                                break block15;
                                            }
                                        }
                                        ResultKt.b(var1_1);
                                        break block22;
                                    }
                                    ResultKt.b(var1_1);
                                    break block23;
                                }
                                ResultKt.b(var1_1);
                                var1_1 = this.$downloadInfo;
                                var11_12 = var1_1.getStatus();
                                var3_4 = 7;
                                var12_13 = 9.8E-45f;
                                if (var11_12 == var3_4) {
                                    return Unit.a;
                                }
                                var1_1 = this.$downloadInfo;
                                var11_12 = var1_1.getStatus();
                                var3_4 = 6;
                                var12_13 = 8.4E-45f;
                                if (var11_12 == var3_4 && (var11_12 = (int)(var1_1 = m.a).e()) != 0) {
                                    var1_1 = this.$downloadInfo;
                                    var3_4 = var1_1.getDownloadErrorCount() + var8_9;
                                    var1_1.setDownloadErrorCount(var3_4);
                                    var13_14 = a.a;
                                    var1_1 = this.$downloadInfo;
                                    var11_12 = var1_1.getDownloadErrorCount();
                                    var9_10 = new Object();
                                    var9_10.append("download error , save error count = ");
                                    var9_10.append(var11_12);
                                    var14_15 = var9_10.toString();
                                    var15_16 = 4;
                                    var16_17 = "DownloadImp-ResponseImpl";
                                    a$a.f((a$a)var13_14, (String)var16_17, var14_15, false, var15_16, null);
                                }
                                var1_1 = DownloadEsHelper.m.a();
                                var9_10 = this.$downloadInfo;
                                this.label = var8_9;
                                if ((var1_1 = var1_1.T((DownloadBean)var9_10, this)) == var2_3) {
                                    return var2_3;
                                }
                            }
                            var1_1 = DownloadEsHelper.m.a();
                            var9_10 = this.$downloadInfo.getResourceId();
                            if (var9_10 == null) {
                                var9_10 = this.$downloadInfo.getUrl();
                            }
                            var13_14 = this.$downloadInfo;
                            var17_18 = var13_14.getStatus();
                            this.label = var7_8;
                            if ((var1_1 = var1_1.f0((String)var9_10, var17_18, this)) == var2_3) {
                                return var2_3;
                            }
                        }
                        var1_1 = this.$downloadInfo.getDownloadRanges();
                        var11_12 = (int)var1_1.isEmpty();
                        if (var11_12 != 0) break block16;
                        var13_14 = a.a;
                        var1_1 = this.$downloadInfo.getDownloadRanges();
                        var11_12 = var1_1.size();
                        var9_10 = new Object();
                        var10_11 = "Response, insert ranges, size = ";
                        var9_10.append((String)var10_11);
                        var9_10.append(var11_12);
                        var14_15 = var9_10.toString();
                        var15_16 = 4;
                        var16_17 = "DownloadImp-ResponseImpl";
                        a$a.f((a$a)var13_14, (String)var16_17, var14_15, false, var15_16, null);
                        {
                            var1_1 = this.$downloadInfo;
                            var1_1 = var1_1.getDownloadRanges();
                            var1_1 = (Iterable)var1_1;
                            var9_10 = this.this$0;
                            var1_1 = var1_1.iterator();
                            var10_11 = var9_10;
                            var9_10 = var1_1;
lbl101:
                            // 3 sources

                            while ((var11_12 = (int)var9_10.hasNext()) != 0) {
                                var1_1 = var9_10.next();
                                var1_1 = (DownloadRange)var1_1;
                                var13_14 = DownloadResponseImpl.e((DownloadResponseImpl)var10_11);
                                this.L$0 = var10_11;
                                this.L$1 = var9_10;
                                this.label = var6_7;
                                if ((var1_1 = var13_14.d((DownloadRange)var1_1, this)) != var2_3) continue;
                                return var2_3;
                            }
                            break block16;
                        }
                    }
                    var9_10 = a.a;
                    var18_19 /* !! */  = new StringBuilder();
                    var10_11 = "createOrUpdateDownloadInfo, insert ranges error:";
                    var18_19 /* !! */ .append((String)var10_11);
                    var18_19 /* !! */ .append(var1_2);
                    var1_1 = var18_19 /* !! */ .toString();
                    var18_19 /* !! */  = "DownloadImp-ResponseImpl";
                    var9_10.c((String)var18_19 /* !! */ , (String)var1_1, (boolean)var8_9);
                }
                if ((var11_12 = (int)(var1_1 = this.$downloadInfo).isCompleted()) != 0) {
                    var1_1 = DownloadResponseImpl.e(this.this$0);
                    var9_10 = this.$downloadInfo.getResourceId();
                    if (var9_10 == null) {
                        var9_10 = this.$downloadInfo.getUrl();
                    }
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = var5_6;
                    if ((var1_1 = var1_1.b((String)var9_10, this)) == var2_3) {
                        return var2_3;
                    } else {
                        ** GOTO lbl134
                    }
                }
                break block24;
            }
            var1_1 = this.$downloadInfo.getCover();
            if (var1_1 != null) {
                var12_13 = 120.0f;
                var3_4 = a0.a(var12_13);
                var19_20 = f.a;
                var14_15 = null;
                var13_14 = var1_1;
                var13_14 = f$a.e(var19_20, (String)var1_1, var3_4, false, true, 4, null);
                var15_16 = 8;
                var16_17 = var1_1;
                f$a.j(var19_20, (String)var13_14, (String)var1_1, var3_4, null, var15_16, null);
            }
        }
        var1_1 = this.this$0;
        var9_10 = this.$downloadInfo;
        this.L$0 = null;
        this.L$1 = null;
        this.label = var4_5;
        if ((var1_1 = DownloadResponseImpl.g((DownloadResponseImpl)var1_1, (DownloadBean)var9_10, this)) != var2_3) return Unit.a;
        return var2_3;
    }
}

