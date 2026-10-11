/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.text.TextUtils;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.adapter.DownloadExpandAdapter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import n6.a;

final class DownloadExpandAdapter$upDateAudioName$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $item;
    int label;
    final /* synthetic */ DownloadExpandAdapter this$0;

    DownloadExpandAdapter$upDateAudioName$1(a a9, DownloadExpandAdapter downloadExpandAdapter, Continuation continuation) {
        this.$item = a9;
        this.this$0 = downloadExpandAdapter;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$item;
        DownloadExpandAdapter downloadExpandAdapter = this.this$0;
        object = new DownloadExpandAdapter$upDateAudioName$1(a9, downloadExpandAdapter, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadExpandAdapter$upDateAudioName$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadExpandAdapter$upDateAudioName$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block8: {
            block11: {
                block10: {
                    block9: {
                        block5: {
                            block6: {
                                block7: {
                                    var2_2 = this;
                                    var3_3 = IntrinsicsKt.f();
                                    var4_4 = this.label;
                                    var5_5 = 2;
                                    var6_6 = 1;
                                    if (var4_4 == 0) break block5;
                                    if (var4_4 == var6_6) break block6;
                                    if (var4_4 != var5_5) break block7;
                                    ResultKt.b(var1_1);
                                    break block8;
                                }
                                var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var3_3;
                            }
                            ResultKt.b(var1_1);
                            var7_7 = var1_1;
                            break block9;
                        }
                        ResultKt.b(var1_1);
                        var7_7 = ((DownloadBean)this.$item).getUrl();
                        var8_8 = TextUtils.isEmpty((CharSequence)var7_7);
                        if (var8_8) break block8;
                        var9_9 = DownloadExpandAdapter.G1(this.this$0);
                        if (var9_9 != null) {
                            this.label = var6_6;
                            if ((var7_7 = var9_9.c((String)var7_7, this)) == var3_3) {
                                return var3_3;
                            } else {
                                ** GOTO lbl29
                            }
                        }
                        break block10;
                    }
                    var7_7 = (AudioBean)var7_7;
                    break block11;
                }
                var4_4 = 0;
                var7_7 = null;
            }
            if (var7_7 == null) {
                var10_10 = var7_7;
                var9_9 = ((DownloadBean)var2_2.$item).getUrl();
                var11_11 = ((DownloadBean)var2_2.$item).getCover();
                var12_12 = 0L;
                var14_13 = Boxing.e(var12_12);
                var15_14 = ((DownloadBean)var2_2.$item).getSize();
                var16_15 = ((DownloadBean)var2_2.$item).getPath();
                var17_16 = ((DownloadBean)var2_2.$item).getName();
                var18_17 = 1048512;
                var7_7 = new AudioBean((String)var9_9, var11_11, var14_13, var15_14, var16_15, var17_16, null, null, null, null, null, null, null, null, null, null, 0, null, 0, 0, var18_17, null);
                var10_10 = ((DownloadBean)var2_2.$item).getPostId();
                var7_7.setPostId((String)var10_10);
                var10_10 = ((DownloadBean)var2_2.$item).getResourceId();
                var7_7.setResourceId((String)var10_10);
                var10_10 = ((DownloadBean)var2_2.$item).getSubjectId();
                var7_7.setSubjectId((String)var10_10);
                var10_10 = ((DownloadBean)var2_2.$item).getGroupId();
                var7_7.setGroupId((String)var10_10);
            }
            var10_10 = ((DownloadBean)var2_2.$item).getName();
            var7_7.setTitle((String)var10_10);
            var10_10 = DownloadExpandAdapter.G1(var2_2.this$0);
            if (var10_10 != null) {
                var2_2.label = var5_5;
                if ((var7_7 = var10_10.f((AudioBean)var7_7, var2_2)) == var3_3) {
                    return var3_3;
                }
            }
        }
        return Unit.a;
    }
}

