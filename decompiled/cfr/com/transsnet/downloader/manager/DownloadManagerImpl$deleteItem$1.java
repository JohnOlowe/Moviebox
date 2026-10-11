/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.DownloadManagerImpl;
import com.transsnet.downloader.manager.DownloadManagerImpl$deleteItem$1$2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import lj.s0;

final class DownloadManagerImpl$deleteItem$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ DownloadBean $downloadInfo;
    Object L$0;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    DownloadManagerImpl$deleteItem$1(DownloadBean downloadBean, DownloadManagerImpl downloadManagerImpl, Function1 function1, Continuation continuation) {
        this.$downloadInfo = downloadBean;
        this.this$0 = downloadManagerImpl;
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$downloadInfo;
        DownloadManagerImpl downloadManagerImpl = this.this$0;
        Function1 function1 = this.$callback;
        object = new DownloadManagerImpl$deleteItem$1(downloadBean, downloadManagerImpl, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerImpl$deleteItem$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerImpl$deleteItem$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block17: {
            block18: {
                block19: {
                    block20: {
                        block21: {
                            block11: {
                                block12: {
                                    block13: {
                                        block14: {
                                            block15: {
                                                block16: {
                                                    var2_2 = IntrinsicsKt.f();
                                                    var3_3 = this.label;
                                                    var4_4 = 5;
                                                    var5_5 = 4;
                                                    var6_6 = 3;
                                                    var7_7 = 2;
                                                    var8_8 = 1;
                                                    if (var3_3 == 0) break block11;
                                                    if (var3_3 == var8_8) break block12;
                                                    if (var3_3 == var7_7) break block13;
                                                    if (var3_3 == var6_6) break block14;
                                                    if (var3_3 == var5_5) break block15;
                                                    if (var3_3 != var4_4) break block16;
                                                    ResultKt.b(var1_1);
                                                    break block17;
                                                }
                                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                throw var1_1;
                                            }
                                            ResultKt.b(var1_1);
                                            break block18;
                                        }
                                        ResultKt.b(var1_1);
                                        break block19;
                                    }
                                    var9_9 = (Unit)this.L$0;
                                    ResultKt.b(var1_1);
                                    break block20;
                                }
                                ResultKt.b(var1_1);
                                break block21;
                            }
                            ResultKt.b(var1_1);
                            var1_1 = this.$downloadInfo;
                            var3_3 = var1_1.getStatus();
                            var1_1.setPreStatus(var3_3);
                            var1_1 = this.$downloadInfo;
                            var3_3 = 7;
                            var1_1.setStatus(var3_3);
                            var1_1 = DownloadManagerImpl.V(this.this$0);
                            var9_9 = this.$downloadInfo;
                            var1_1 = var1_1.iterator();
                            while (var10_10 = var1_1.hasNext()) {
                                var11_11 = (s0)var1_1.next();
                                var12_12 = var9_9.getSubtitleResId();
                                var11_11.a(var12_12);
                            }
                            var1_1 = DownloadEsHelper.m.a();
                            var9_9 = this.$downloadInfo.getResourceId();
                            if (var9_9 == null) {
                                var9_9 = this.$downloadInfo.getUrl();
                            }
                            var11_11 = this.$downloadInfo.getUgcVideoId();
                            var12_12 = this.$downloadInfo.getPostId();
                            this.label = var8_8;
                            if ((var1_1 = var1_1.l((String)var9_9, (String)var11_11, var12_12, this)) == var2_2) {
                                return var2_2;
                            }
                        }
                        var9_9 = Unit.a;
                        var1_1 = DownloadManagerImpl.a0(this.this$0);
                        var11_11 = this.$downloadInfo.getResourceId();
                        if (var11_11 == null) {
                            var11_11 = this.$downloadInfo.getUrl();
                        }
                        this.L$0 = var9_9;
                        this.label = var7_7;
                        if ((var1_1 = var1_1.b((String)var11_11, this)) == var2_2) {
                            return var2_2;
                        }
                    }
                    var1_1 = a.a;
                    var11_11 = new StringBuilder();
                    var11_11.append("get deleteItem success ");
                    var11_11.append(var9_9);
                    var9_9 = var11_11.toString();
                    var10_10 = false;
                    var11_11 = null;
                    var12_12 = null;
                    a$a.g(var1_1, (String)var9_9, false, var7_7, null);
                    var1_1 = y0.c();
                    var13_13 = this.$callback;
                    var9_9 = new DownloadManagerImpl$deleteItem$1$2(var13_13, null);
                    this.L$0 = null;
                    this.label = var6_6;
                    var1_1 = i.g((CoroutineContext)var1_1, (Function2)var9_9, this);
                    if (var1_1 == var2_2) {
                        return var2_2;
                    }
                }
                var1_1 = this.$downloadInfo;
                var14_14 = var1_1.getType();
                if (var14_14 == var8_8 && (var1_1 = DownloadManagerImpl.R(this.this$0)) != null) {
                    var9_9 = this.$downloadInfo.getUrl();
                    this.label = var5_5;
                    if ((var1_1 = var1_1.c((String)var9_9, this)) == var2_2) {
                        return var2_2;
                    } else {
                        ** GOTO lbl96
                    }
                }
                break block17;
            }
            var1_1 = (AudioBean)var1_1;
            if (var1_1 != null) {
                var9_9 = this.this$0;
                var15_15 = 0L;
                var17_16 = Boxing.e(var15_15);
                var1_1.setReadProcess(var17_16);
                var9_9 = DownloadManagerImpl.R((DownloadManagerImpl)var9_9);
                if (var9_9 != null) {
                    this.label = var4_4;
                    if ((var1_1 = var9_9.b((AudioBean)var1_1, this)) == var2_2) {
                        return var2_2;
                    }
                }
            }
        }
        var2_2 = DownloadManagerApi.j.a();
        var9_9 = this.$downloadInfo.getSubjectId();
        var18_17 = this.$downloadInfo.getResourceId();
        var5_5 = (int)this.$downloadInfo.isSeries();
        var7_7 = (int)this.$downloadInfo.isMultiresolution();
        DownloadManagerApi.B0((DownloadManagerApi)var2_2, (String)var9_9, var18_17, (boolean)var5_5, false, (boolean)var7_7, 8, null);
        return Unit.a;
    }
}

