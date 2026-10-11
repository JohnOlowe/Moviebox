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

final class SubjectListFragment$onPrepare$1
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

    SubjectListFragment$onPrepare$1(e e9, SubjectListFragment subjectListFragment, Continuation continuation) {
        this.$mediaSource = e9;
        this.this$0 = subjectListFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        e e9 = this.$mediaSource;
        SubjectListFragment subjectListFragment = this.this$0;
        object = new SubjectListFragment$onPrepare$1(e9, subjectListFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubjectListFragment$onPrepare$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubjectListFragment$onPrepare$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block16: {
            block17: {
                var2_2 = this;
                var3_3 = IntrinsicsKt.f();
                var4_4 = this.label;
                var5_5 = 1;
                if (var4_4 == 0) break block16;
                if (var4_4 != var5_5) break block17;
                var4_4 = this.I$1;
                var6_6 = this.I$0;
                var7_7 = (DownloadItem)this.L$3;
                var8_8 = (Iterator)this.L$2;
                var9_9 = (SubjectListFragment)this.L$1;
                var10_10 = (String)this.L$0;
                ResultKt.b(var1_1);
                var11_11 = var1_1;
                ** GOTO lbl54
            }
            var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var3_3;
        }
        ResultKt.b(var1_1);
        var12_12 = this.$mediaSource;
        if (var12_12 != null) {
            var12_12 = var12_12.k();
        } else {
            var4_4 = 0;
            var12_12 = null;
        }
        var13_13 = SubjectListFragment.k0(var2_2.this$0);
        if (var13_13 != null && (var13_13 = var13_13.getData()) != null) {
            var13_13 = (Iterable)var13_13;
            var7_7 = var2_2.this$0;
            var13_13 = var13_13.iterator();
            var10_10 = var12_12;
            var9_9 = var7_7;
            var4_4 = 0;
            var12_12 = null;
            var8_8 = var13_13;
            while ((var6_6 = (int)var8_8.hasNext()) != 0) {
                var13_13 = var8_8.next();
                var14_14 = var4_4 + 1;
                if (var4_4 < 0) {
                    CollectionsKt.u();
                }
                if ((var11_11 = (var13_13 = (DownloadItem)var13_13).getUrl()) != null && (var15_15 = SubjectListFragment.i0((SubjectListFragment)var9_9)) != null) {
                    var2_2.L$0 = var10_10;
                    var2_2.L$1 = var9_9;
                    var2_2.L$2 = var8_8;
                    var2_2.L$3 = var13_13;
                    var2_2.I$0 = var14_14;
                    var2_2.I$1 = var4_4;
                    var2_2.label = var5_5;
                    if ((var11_11 = var15_15.c((String)var11_11, var2_2)) == var3_3) {
                        return var3_3;
                    }
                    var7_7 = var13_13;
                    var6_6 = var14_14;
lbl54:
                    // 2 sources

                    var11_11 = (AudioBean)var11_11;
                    var14_14 = var6_6;
                    var13_13 = var7_7;
                } else {
                    var11_11 = null;
                }
                var15_15 = a.a;
                var16_16 = SubjectListFragment.q.a();
                var17_17 = SubjectListFragment.m0((SubjectListFragment)var9_9);
                var18_18 = var11_11 != null ? var11_11.getAudioUrl() : null;
                var19_19 = TextUtils.equals(var17_17, var18_18);
                var18_18 = SubjectListFragment.m0((SubjectListFragment)var9_9);
                if (var11_11 != null) {
                    var20_20 = var11_11.getAudioUrl();
                } else {
                    var21_21 = 0;
                    var20_20 = null;
                }
                var22_22 = new StringBuilder();
                var22_22.append("onPrepare forEachIndexed  ");
                var22_22.append(var19_19);
                var22_22.append("  previousUrl ");
                var22_22.append(var18_18);
                var23_23 = " url ";
                var22_22.append((String)var23_23);
                var22_22.append(var20_20);
                var17_17 = var22_22.toString();
                var21_21 = 4;
                var18_18 = null;
                a$a.f((a$a)var15_15, var16_16, var17_17, false, var21_21, null);
                if (var11_11 != null) {
                    var22_22 = var11_11.getAudioUrl();
                } else {
                    var5_5 = 0;
                    var22_22 = null;
                }
                var5_5 = (int)TextUtils.equals((CharSequence)var10_10, (CharSequence)var22_22);
                if (var5_5 == 0) {
                    var5_5 = 4;
                    if (var11_11 != null) {
                        var11_11.setStatus(var5_5);
                    }
                    var22_22 = Boxing.d(var5_5);
                    var13_13.setStatus((Integer)var22_22);
                    var22_22 = SubjectListFragment.k0((SubjectListFragment)var9_9);
                    if (var22_22 != null) {
                        var22_22.notifyItemChanged(var4_4, var13_13);
                    }
                    SubjectListFragment.s0((SubjectListFragment)var9_9, (String)var10_10);
                }
                var4_4 = var14_14;
                var5_5 = 1;
            }
            var23_23 = Unit.a;
        } else {
            var23_23 = null;
        }
        return var23_23;
    }
}

