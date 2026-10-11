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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadManagerImpl$transformDownloadPlayUrl$3
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $ep;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    DownloadManagerImpl$transformDownloadPlayUrl$3(String string2, int n8, String string3, DownloadManagerImpl downloadManagerImpl, Continuation continuation) {
        this.$subjectId = string2;
        this.$ep = n8;
        this.$url = string3;
        this.this$0 = downloadManagerImpl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subjectId;
        int n8 = this.$ep;
        String string3 = this.$url;
        DownloadManagerImpl downloadManagerImpl = this.this$0;
        object = new DownloadManagerImpl$transformDownloadPlayUrl$3(string2, n8, string3, downloadManagerImpl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerImpl$transformDownloadPlayUrl$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerImpl$transformDownloadPlayUrl$3)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block9: {
            block8: {
                block6: {
                    block7: {
                        var2_2 = IntrinsicsKt.f();
                        var3_3 = this.label;
                        var4_4 = 1;
                        if (var3_3 == 0) break block6;
                        if (var3_3 != var4_4) break block7;
                        ResultKt.b(var1_1);
                        break block8;
                    }
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                ResultKt.b(var1_1);
                var1_1 = DownloadEsHelper.m;
                var5_5 = var1_1.a();
                var6_6 = this.$subjectId;
                var7_7 = this.$ep;
                var5_5 = var5_5.x(var6_6, var7_7);
                if (var5_5 == null) {
                    var1_1 = var1_1.a();
                    var5_5 = this.$subjectId;
                    var8_8 = this.$ep;
                    this.label = var4_4;
                    if ((var1_1 = var1_1.w((String)var5_5, var8_8, this)) == var2_2) {
                        return var2_2;
                    } else {
                        ** GOTO lbl26
                    }
                }
                break block9;
            }
            var5_5 = var1_1;
            var5_5 = (DownloadBean)var1_1;
        }
        if (var5_5 == null) {
            var1_1 = this.$url;
        } else {
            var9_9 = var5_5.isCompleted();
            if (var9_9 != 0) {
                var1_1 = var5_5.getPath();
                var1_1 = var1_1 != null && (var9_9 = var1_1.length()) != 0 ? var5_5.getPath() : this.$url;
            } else {
                this.this$0.k((DownloadBean)var5_5);
                var1_1 = this.$url;
            }
        }
        return var1_1;
    }
}

