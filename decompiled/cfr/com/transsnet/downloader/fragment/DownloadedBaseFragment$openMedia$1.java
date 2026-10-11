/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.app.Activity;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IAudioApi$a;
import com.transsnet.downloader.fragment.DownloadedBaseFragment;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.n0;

final class DownloadedBaseFragment$openMedia$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $item;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DownloadedBaseFragment this$0;

    DownloadedBaseFragment$openMedia$1(DownloadedBaseFragment downloadedBaseFragment, DownloadBean downloadBean, Continuation continuation) {
        this.this$0 = downloadedBaseFragment;
        this.$item = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadedBaseFragment downloadedBaseFragment = this.this$0;
        DownloadBean downloadBean = this.$item;
        object = new DownloadedBaseFragment$openMedia$1(downloadedBaseFragment, downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadedBaseFragment$openMedia$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadedBaseFragment$openMedia$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block30: {
            block29: {
                block28: {
                    block27: {
                        block26: {
                            block25: {
                                block24: {
                                    block22: {
                                        block23: {
                                            var2_2 = this;
                                            var3_3 = IntrinsicsKt.f();
                                            var4_5 = this.label;
                                            var5_6 = 1;
                                            var6_7 = null;
                                            var7_8 = 2;
                                            if (var4_5 == 0) break block22;
                                            if (var4_5 == var5_6) break block23;
                                            if (var4_5 != var7_8) {
                                                var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                throw var3_3;
                                            }
                                            var3_3 = (Ref$ObjectRef)this.L$1;
                                            var8_9 = (Ref$ObjectRef)this.L$0;
                                            ResultKt.b(var1_1);
                                            var9_10 = var1_1;
                                            ** GOTO lbl54
                                        }
                                        var8_9 = (Ref$ObjectRef)this.L$1;
                                        var9_10 = (Ref$ObjectRef)this.L$0;
                                        ResultKt.b(var1_1);
                                        var10_11 = var9_10;
                                        var9_10 = var1_1;
                                        break block24;
                                    }
                                    ResultKt.b(var1_1);
                                    var8_9 = new Ref$ObjectRef();
                                    var9_10 = DownloadedBaseFragment.M0(this.this$0);
                                    if (var9_10 == null) break block25;
                                    var10_11 = this.$item.getResourceId();
                                    if (var10_11 == null) {
                                        var10_11 = this.$item.getUrl();
                                    }
                                    var2_2.L$0 = var8_9;
                                    var2_2.L$1 = var8_9;
                                    var2_2.label = var5_6;
                                    if ((var9_10 = var9_10.d((String)var10_11, var2_2)) == var3_3) {
                                        return var3_3;
                                    }
                                    var10_11 = var8_9;
                                }
                                var9_10 = (AudioBean)var9_10;
                                if (var9_10 == null) break block26;
                                break block27;
                            }
                            var10_11 = var8_9;
                        }
                        if ((var9_10 = DownloadedBaseFragment.M0(var2_2.this$0)) != null) {
                            var11_12 = var2_2.$item.getUrl();
                            var2_2.L$0 = var10_11;
                            var2_2.L$1 = var8_9;
                            var2_2.label = var7_8;
                            if ((var9_10 = var9_10.c((String)var11_12, var2_2)) == var3_3) {
                                return var3_3;
                            }
                            var3_3 = var8_9;
                            var8_9 = var10_11;
lbl54:
                            // 2 sources

                            var9_10 = (AudioBean)var9_10;
                            var10_11 = var8_9;
                            var8_9 = var3_3;
                        } else {
                            var12_13 = 0;
                            var9_10 = null;
                        }
                    }
                    var8_9.element = var9_10;
                    var3_3 = var10_11.element;
                    if (var3_3 == null) {
                        block21: {
                            block20: {
                                block19: {
                                    var13_14 = var2_2.$item.getUrl();
                                    var14_15 = var2_2.$item.getCover();
                                    var15_16 = var2_2.$item.getSize();
                                    var16_17 = var2_2.$item.getPath();
                                    var17_18 = var2_2.$item.getName();
                                    var18_19 = var2_2.$item.getSubjectId();
                                    var19_20 = var2_2.$item.getPostId();
                                    var20_21 = var2_2.$item.getSe();
                                    var21_22 = var2_2.$item.getEp();
                                    var22_23 = var2_2.$item.getSubjectName();
                                    var11_12 = var3_3;
                                    var23_24 = 0L;
                                    var25_25 = Boxing.e(var23_24);
                                    var26_26 = 106432;
                                    var10_11.element = var3_3 = new AudioBean(var13_14, var14_15, var25_25, var15_16, var16_17, var17_18, null, null, null, null, null, null, null, var19_20, var18_19, null, 0, var22_23, var20_21, var21_22, var26_26, null);
                                    var8_9 = var2_2.$item.getPostId();
                                    var3_3.setPostId((String)var8_9);
                                    var3_3 = (AudioBean)var10_11.element;
                                    var8_9 = var2_2.$item.getResourceId();
                                    var3_3.setResourceId((String)var8_9);
                                    var3_3 = (AudioBean)var10_11.element;
                                    var8_9 = var2_2.$item.getSubjectId();
                                    var3_3.setSubjectId((String)var8_9);
                                    var3_3 = (AudioBean)var10_11.element;
                                    var8_9 = var2_2.$item.getGroupId();
                                    var3_3.setGroupId((String)var8_9);
                                    var3_3 = var2_2.$item;
                                    try {
                                        var8_9 = Result.Companion;
                                        var4_5 = var3_3.getEpse();
                                        var12_13 = 100;
                                        if (var4_5 <= var12_13) break block19;
                                        var4_5 = var3_3.getEpse();
                                        var27_27 = var3_3.getEpse();
                                        var27_27 %= var12_13;
                                        var9_10 = var10_11.element;
                                        var9_10 = (AudioBean)var9_10;
                                        var9_10.setSe(var4_5 /= var12_13);
                                        var8_9 = var10_11.element;
                                        var8_9 = (AudioBean)var8_9;
                                        var8_9.setEp(var27_27);
                                        break block20;
                                    }
                                    catch (Throwable var3_4) {
                                        break block21;
                                    }
                                }
                                var8_9 = var10_11.element;
                                var8_9 = (AudioBean)var8_9;
                                var27_27 = var3_3.getEpse();
                                var8_9.setEp(var27_27);
                            }
                            var3_3 = Unit.a;
                            Result.constructor-impl(var3_3);
                            break block28;
                        }
                        var8_9 = Result.Companion;
                        var3_3 = ResultKt.a(var3_4);
                        Result.constructor-impl(var3_3);
                    }
                }
                if ((var27_27 = Intrinsics.c(var3_3 = ((AudioBean)var10_11.element).getUrl(), var8_9 = var2_2.$item.getPath())) == 0) {
                    var3_3 = (AudioBean)var10_11.element;
                    var8_9 = var2_2.$item.getPath();
                    var3_3.setUrl((String)var8_9);
                }
                var3_3 = DownloadedBaseFragment.N0(var2_2.this$0);
                var4_5 = 0;
                var8_9 = null;
                if (var3_3 == null || (var27_27 = var3_3.f()) != var5_6) break block29;
                var3_3 = DownloadedBaseFragment.N0(var2_2.this$0);
                if (var3_3 != null) {
                    var28_28 = (AudioBean)var10_11.element;
                    var27_27 = (int)var3_3.b((AudioBean)var28_28);
                } else {
                    var27_27 = 0;
                    var3_3 = null;
                }
                if (var27_27 != 0) {
                    var3_3 = DownloadedBaseFragment.N0(var2_2.this$0);
                    if (var3_3 != null) {
                        var3_3.pause();
                    }
                    break block30;
                } else {
                    var3_3 = DownloadedBaseFragment.N0(var2_2.this$0);
                    if (var3_3 != null) {
                        var28_28 = (AudioBean)var10_11.element;
                        IAudioApi$a.a((IAudioApi)var3_3, (AudioBean)var28_28, false, var7_8, null);
                    }
                }
                break block30;
            }
            var3_3 = DownloadedBaseFragment.N0(var2_2.this$0);
            if (var3_3 != null) {
                var28_28 = (AudioBean)var10_11.element;
                IAudioApi$a.a((IAudioApi)var3_3, (AudioBean)var28_28, false, var7_8, null);
            }
        }
        if ((var3_3 = DownloadedBaseFragment.O0(var2_2.this$0)) != null) {
            var28_28 = var2_2.this$0.getView();
            if (var28_28 != null) {
                var6_7 = var28_28.getContext();
            }
            var6_7 = (Activity)var6_7;
            var8_9 = new WeakReference(var6_7);
            var28_28 = (AudioBean)var10_11.element;
            var3_3.a((WeakReference)var8_9, (AudioBean)var28_28);
        }
        return Unit.a;
    }
}

