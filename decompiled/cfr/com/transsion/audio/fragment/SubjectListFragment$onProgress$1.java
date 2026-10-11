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
import lg.a;
import lg.a$a;

final class SubjectListFragment$onProgress$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ e $mediaSource;
    final /* synthetic */ long $progress;
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SubjectListFragment this$0;

    SubjectListFragment$onProgress$1(e e9, SubjectListFragment subjectListFragment, long l8, Continuation continuation) {
        this.$mediaSource = e9;
        this.this$0 = subjectListFragment;
        this.$progress = l8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        e e9 = this.$mediaSource;
        SubjectListFragment subjectListFragment = this.this$0;
        long l8 = this.$progress;
        object = new SubjectListFragment$onProgress$1(e9, subjectListFragment, l8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubjectListFragment$onProgress$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubjectListFragment$onProgress$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block24: {
            block22: {
                block23: {
                    var2_2 = this;
                    var3_3 = IntrinsicsKt.f();
                    var4_4 = this.label;
                    var5_5 = 1;
                    var6_6 = null;
                    if (var4_4 == 0) break block22;
                    if (var4_4 != var5_5) break block23;
                    var4_4 = this.I$1;
                    var7_7 = this.I$0;
                    var8_8 = this.J$0;
                    var10_9 = (DownloadItem)this.L$3;
                    var11_10 = (Iterator<T>)this.L$2;
                    var12_11 = (SubjectListFragment)this.L$1;
                    var13_12 = (String)this.L$0;
                    ResultKt.b(var1_1);
                    var14_13 = var1_1;
                    ** GOTO lbl59
                }
                var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var3_3;
            }
            ResultKt.b(var1_1);
            var15_14 = this.$mediaSource;
            if (var15_14 != null) {
                var15_14 = var15_14.k();
            } else {
                var4_4 = 0;
                var15_14 = null;
            }
            var16_15 = SubjectListFragment.k0(var2_2.this$0);
            if (var16_15 == null || (var16_15 = var16_15.getData()) == null) break block24;
            var16_15 = (Iterable)var16_15;
            var17_16 = var2_2.this$0;
            var18_17 = var2_2.$progress;
            var16_15 = var16_15.iterator();
            var13_12 = var15_14;
            var11_10 = var16_15;
            var12_11 = var17_16;
            var8_8 = var18_17;
            var4_4 = 0;
            var15_14 = null;
            while ((var7_7 = (int)var11_10.hasNext()) != 0) {
                var16_15 = var11_10.next();
                var20_18 = var4_4 + 1;
                if (var4_4 < 0) {
                    CollectionsKt.u();
                }
                if ((var14_13 = (var16_15 = (DownloadItem)var16_15).getUrl()) != null && (var21_19 = SubjectListFragment.i0(var12_11)) != null) {
                    var2_2.L$0 = var13_12;
                    var2_2.L$1 = var12_11;
                    var2_2.L$2 = var11_10;
                    var2_2.L$3 = var16_15;
                    var2_2.J$0 = var8_8;
                    var2_2.I$0 = var20_18;
                    var2_2.I$1 = var4_4;
                    var2_2.label = var5_5;
                    if ((var14_13 = var21_19.c((String)var14_13, var2_2)) == var3_3) {
                        return var3_3;
                    }
                    var10_9 = var16_15;
                    var7_7 = var20_18;
lbl59:
                    // 2 sources

                    var14_13 = (AudioBean)var14_13;
                    var20_18 = var7_7;
                    var16_15 = var10_9;
                } else {
                    var14_13 = null;
                }
                var21_19 = SubjectListFragment.m0(var12_11);
                var22_20 = TextUtils.isEmpty((CharSequence)var21_19);
                if (var22_20 != 0) {
                    SubjectListFragment.s0(var12_11, (String)var13_12);
                }
                if ((var22_20 = TextUtils.equals((CharSequence)(var21_19 = SubjectListFragment.m0(var12_11)), (CharSequence)var13_12)) == 0 && (var22_20 = TextUtils.equals((CharSequence)(var21_19 = SubjectListFragment.m0(var12_11)), (CharSequence)(var23_21 = var14_13 != null ? var14_13.getAudioUrl() : null))) != 0) {
                    var22_20 = var5_5;
                } else {
                    var22_20 = 0;
                    var21_19 = null;
                }
                var23_21 = a.a;
                var24_22 = SubjectListFragment.q.a();
                var25_23 = new StringBuilder();
                var25_23.append("STATUS_PAUSED  index ");
                var25_23.append(var4_4);
                var26_24 = " needPause ";
                var25_23.append(var26_24);
                var25_23.append((boolean)var22_20);
                var27_25 = var25_23.toString();
                var28_26 = 4;
                a$a.f((a$a)var23_21, var24_22, var27_25, false, var28_26, null);
                if (var22_20 != 0) {
                    var29_27 = 4;
                    if (var14_13 != null) {
                        var14_13.setStatus(var29_27);
                    }
                    var25_23 = Boxing.d(var29_27);
                    var16_15.setStatus((Integer)var25_23);
                    var25_23 = SubjectListFragment.k0(var12_11);
                    if (var25_23 != null) {
                        var25_23.notifyItemChanged(var4_4, var16_15);
                    }
                    SubjectListFragment.s0(var12_11, (String)var13_12);
                }
                if (var14_13 != null) {
                    var25_23 = var14_13.getAudioUrl();
                } else {
                    var29_27 = 0;
                    var25_23 = null;
                }
                var29_27 = (int)TextUtils.equals((CharSequence)var13_12, (CharSequence)var25_23);
                if (var29_27 != 0 && (var29_27 = (int)(var25_23 = SubjectListFragment.l0(var12_11)).get()) == 0) {
                    if (var14_13 != null) {
                        var25_23 = Boxing.e(var8_8);
                        var14_13.setReadProcess((Long)var25_23);
                    }
                    var29_27 = 3;
                    if (var14_13 != null) {
                        var14_13.setStatus(var29_27);
                    }
                    var25_23 = Boxing.d(var29_27);
                    var16_15.setStatus((Integer)var25_23);
                    var25_23 = SubjectListFragment.k0(var12_11);
                    if (var25_23 != null) {
                        var25_23.notifyItemChanged(var4_4, var16_15);
                    }
                }
                var4_4 = var20_18;
                var5_5 = 1;
            }
            var6_6 = Unit.a;
        }
        return var6_6;
    }
}

