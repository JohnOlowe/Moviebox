/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.DownloadManagerImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.n0;

final class DownloadManagerImpl$getDownloadByResId$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ Ref$ObjectRef $downloadInfo;
    final /* synthetic */ String $resourceId;
    Object L$0;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    DownloadManagerImpl$getDownloadByResId$2(Ref$ObjectRef ref$ObjectRef, String string2, Function1 function1, DownloadManagerImpl downloadManagerImpl, Continuation continuation) {
        this.$downloadInfo = ref$ObjectRef;
        this.$resourceId = string2;
        this.$callback = function1;
        this.this$0 = downloadManagerImpl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = this.$downloadInfo;
        String string2 = this.$resourceId;
        Function1 function1 = this.$callback;
        DownloadManagerImpl downloadManagerImpl = this.this$0;
        object = new DownloadManagerImpl$getDownloadByResId$2(ref$ObjectRef, string2, function1, downloadManagerImpl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerImpl$getDownloadByResId$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerImpl$getDownloadByResId$2)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block9: {
            block7: {
                block8: {
                    var2_2 = IntrinsicsKt.f();
                    var3_3 = this.label;
                    var4_4 = 1;
                    if (var3_3 == 0) break block7;
                    if (var3_3 != var4_4) break block8;
                    var2_2 = (Ref$ObjectRef)this.L$0;
                    ResultKt.b(var1_1);
                    ** GOTO lbl26
                }
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            ResultKt.b(var1_1);
            var1_1 = this.$downloadInfo;
            var5_5 = var1_1.element;
            if (var5_5 != null) break block9;
            var5_5 = this.$resourceId;
            if (var5_5 != null) {
                var6_6 = DownloadEsHelper.m.a();
                this.L$0 = var1_1;
                this.label = var4_4;
                if ((var5_5 = var6_6.p((String)var5_5, this)) == var2_2) {
                    return var2_2;
                }
                var2_2 = var1_1;
                var1_1 = var5_5;
lbl26:
                // 2 sources

                var1_1 = (DownloadBean)var1_1;
                var7_7 = var2_2;
                var2_2 = var1_1;
                var1_1 = var7_7;
            } else {
                var2_2 = null;
            }
            var1_1.element = var2_2;
            var1_1 = (DownloadBean)this.$downloadInfo.element;
            if (var1_1 != null && (var3_3 = (int)(var5_5 = DownloadManagerImpl.W((DownloadManagerImpl)(var2_2 = this.this$0))).contains(var1_1)) == 0) {
                var2_2 = DownloadManagerImpl.W((DownloadManagerImpl)var2_2);
                var2_2.add(var1_1);
            }
        }
        var1_1 = this.$callback;
        var2_2 = this.$downloadInfo.element;
        var1_1.invoke(var2_2);
        return Unit.a;
    }
}

