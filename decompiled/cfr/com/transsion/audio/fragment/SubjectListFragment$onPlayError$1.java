/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import com.transsion.audio.fragment.SubjectListFragment;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.moviedetailapi.DownloadItem;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubjectListFragment$onPlayError$1
extends SuspendLambda
implements Function2 {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SubjectListFragment this$0;

    SubjectListFragment$onPlayError$1(SubjectListFragment subjectListFragment, Continuation continuation) {
        this.this$0 = subjectListFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubjectListFragment subjectListFragment = this.this$0;
        object = new SubjectListFragment$onPlayError$1(subjectListFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubjectListFragment$onPlayError$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubjectListFragment$onPlayError$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block7: {
            block5: {
                block6: {
                    var2_2 = IntrinsicsKt.f();
                    var3_3 = this.label;
                    var4_4 = null;
                    var5_5 = 1;
                    if (var3_3 == 0) break block5;
                    if (var3_3 != var5_5) break block6;
                    var3_3 = this.I$1;
                    var6_6 = this.I$0;
                    var7_7 = (DownloadItem)this.L$2;
                    var8_8 = (Iterator<T>)this.L$1;
                    var9_9 = (SubjectListFragment)this.L$0;
                    ResultKt.b(var1_1);
                    ** GOTO lbl46
                }
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            ResultKt.b(var1_1);
            var1_1 = SubjectListFragment.k0(this.this$0);
            if (var1_1 == null || (var1_1 = var1_1.getData()) == null) break block7;
            var1_1 = (Iterable)var1_1;
            var10_10 = this.this$0;
            var1_1 = var1_1.iterator();
            var6_6 = 0;
            var8_8 = var1_1;
            var9_9 = var10_10;
            while (true) {
                block9: {
                    block8: {
                        var3_3 = var6_6++;
                        var11_11 = var8_8.hasNext();
                        if (!var11_11) break;
                        var1_1 = var8_8.next();
                        if (var3_3 < 0) {
                            CollectionsKt.u();
                        }
                        var7_7 = var1_1;
                        var7_7 = (DownloadItem)var1_1;
                        if ((var1_1 = var7_7.getUrl()) != null && (var12_12 = SubjectListFragment.i0(var9_9)) != null) {
                            this.L$0 = var9_9;
                            this.L$1 = var8_8;
                            this.L$2 = var7_7;
                            this.I$0 = var6_6;
                            this.I$1 = var3_3;
                            this.label = var5_5;
                            if ((var1_1 = var12_12.c((String)var1_1, this)) == var2_2) {
                                return var2_2;
                            } else {
                                ** GOTO lbl46
                            }
                        }
                        break block8;
lbl46:
                        // 3 sources

                        var1_1 = (AudioBean)var1_1;
                        break block9;
                    }
                    var11_11 = false;
                    var1_1 = null;
                }
                if (var1_1 == null || (var13_13 = var1_1.getStatus()) != (var14_14 = 3)) continue;
                if (var1_1 != null) {
                    var13_13 = 7;
                    var1_1.setStatus(var13_13);
                }
                if ((var1_1 = SubjectListFragment.k0(var9_9)) == null) continue;
                var1_1.notifyItemChanged(var3_3, var7_7);
            }
            var4_4 = Unit.a;
        }
        return var4_4;
    }
}

