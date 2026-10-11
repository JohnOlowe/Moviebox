/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import android.text.TextUtils;
import ao.e;
import com.transsion.audio.fragment.SubjectListFragment;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.moviedetailapi.DownloadItem;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubjectListFragment$onCompletion$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ e $mediaSource;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SubjectListFragment this$0;

    SubjectListFragment$onCompletion$1(e e9, SubjectListFragment subjectListFragment, Continuation continuation) {
        this.$mediaSource = e9;
        this.this$0 = subjectListFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        e e9 = this.$mediaSource;
        SubjectListFragment subjectListFragment = this.this$0;
        object = new SubjectListFragment$onCompletion$1(e9, subjectListFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubjectListFragment$onCompletion$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubjectListFragment$onCompletion$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block13: {
            block11: {
                block12: {
                    var2_2 = IntrinsicsKt.f();
                    var3_3 = this.label;
                    var4_4 = 1;
                    var5_5 = null;
                    if (var3_3 == 0) break block11;
                    if (var3_3 != var4_4) break block12;
                    var3_3 = this.I$1;
                    var6_6 = this.I$0;
                    var7_7 = (DownloadItem)this.L$3;
                    var8_8 = (Iterator<T>)this.L$2;
                    var9_9 = (SubjectListFragment)this.L$1;
                    var10_10 = (String)this.L$0;
                    ResultKt.b(var1_1);
                    ** GOTO lbl55
                }
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            ResultKt.b(var1_1);
            var1_1 = this.$mediaSource;
            if (var1_1 != null) {
                var1_1 = var1_1.k();
            } else {
                var11_11 = false;
                var1_1 = null;
            }
            var12_12 = SubjectListFragment.k0(this.this$0);
            if (var12_12 == null || (var12_12 = var12_12.getData()) == null) break block13;
            var12_12 = (Iterable)var12_12;
            var13_13 = this.this$0;
            var12_12 = var12_12.iterator();
            var7_7 = null;
            var10_10 = var1_1;
            var8_8 = var12_12;
            var9_9 = var13_13;
            var3_3 = 0;
            var12_12 = null;
            while (var11_11 = var8_8.hasNext()) {
                block15: {
                    block14: {
                        var1_1 = var8_8.next();
                        var6_6 = var3_3 + 1;
                        if (var3_3 < 0) {
                            CollectionsKt.u();
                        }
                        var7_7 = var1_1;
                        var7_7 = (DownloadItem)var1_1;
                        if ((var1_1 = var7_7.getUrl()) != null && (var14_14 = SubjectListFragment.i0(var9_9)) != null) {
                            this.L$0 = var10_10;
                            this.L$1 = var9_9;
                            this.L$2 = var8_8;
                            this.L$3 = var7_7;
                            this.I$0 = var6_6;
                            this.I$1 = var3_3;
                            this.label = var4_4;
                            if ((var1_1 = var14_14.c((String)var1_1, this)) == var2_2) {
                                return var2_2;
                            } else {
                                ** GOTO lbl55
                            }
                        }
                        break block14;
lbl55:
                        // 3 sources

                        var1_1 = (AudioBean)var1_1;
                        break block15;
                    }
                    var11_11 = false;
                    var1_1 = null;
                }
                if (var1_1 != null) {
                    var14_14 = var1_1.getAudioUrl();
                } else {
                    var15_15 = 0;
                    var14_14 = null;
                }
                var15_15 = TextUtils.equals((CharSequence)var10_10, (CharSequence)var14_14);
                if (var15_15 != 0) {
                    var15_15 = 6;
                    if (var1_1 != null) {
                        var1_1.setStatus(var15_15);
                    }
                    var1_1 = Boxing.d(var15_15);
                    var7_7.setStatus((Integer)var1_1);
                    var1_1 = SubjectListFragment.k0(var9_9);
                    if (var1_1 != null) {
                        var1_1.notifyItemChanged(var3_3, var7_7);
                    }
                    SubjectListFragment.s0(var9_9, (String)var10_10);
                }
                var3_3 = var6_6;
            }
            var5_5 = Unit.a;
        }
        return var5_5;
    }
}

