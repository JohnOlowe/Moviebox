/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.viewmodel;

import com.transsion.baselib.db.download.SubtitleLanguageMapBean;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubtitleDownloadViewModel$getLanguageAllList$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SubtitleDownloadViewModel this$0;

    SubtitleDownloadViewModel$getLanguageAllList$1(SubtitleDownloadViewModel subtitleDownloadViewModel, Continuation continuation) {
        this.this$0 = subtitleDownloadViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubtitleDownloadViewModel subtitleDownloadViewModel = this.this$0;
        object = new SubtitleDownloadViewModel$getLanguageAllList$1(subtitleDownloadViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubtitleDownloadViewModel$getLanguageAllList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubtitleDownloadViewModel$getLanguageAllList$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block8: {
            block7: {
                block6: {
                    block4: {
                        block5: {
                            var2_2 = IntrinsicsKt.f();
                            var3_3 = this.label;
                            var4_4 = true;
                            if (!var3_3) break block4;
                            if (var3_3 != var4_4) break block5;
                            ResultKt.b(var1_1);
                            break block6;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    ResultKt.b(var1_1);
                    var1_1 = SubtitleDownloadViewModel.d(this.this$0);
                    if (var1_1 != null) {
                        this.label = var4_4;
                        if ((var1_1 = var1_1.a(this)) == var2_2) {
                            return var2_2;
                        } else {
                            ** GOTO lbl19
                        }
                    }
                    break block7;
                }
                var1_1 = (List)var1_1;
                break block8;
            }
            var1_1 = null;
        }
        var2_2 = new ArrayList<Object>();
        var1_1 = (Collection)var1_1;
        if (var1_1 != null && !(var3_3 = (boolean)var1_1.isEmpty())) {
            var2_2.addAll((Collection<Object>)var1_1);
        } else {
            var5_5 = "eng";
            var6_6 = "English";
            var7_7 = "en";
            var1_1 = new SubtitleLanguageMapBean(var7_7, var5_5, var6_6, var4_4);
            var2_2.add(var1_1);
        }
        this.this$0.j().n(var2_2);
        return Unit.a;
    }
}

