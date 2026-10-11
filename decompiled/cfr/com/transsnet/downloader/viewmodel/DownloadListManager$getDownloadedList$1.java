/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadListManager$getDownloadedList$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ DownloadListManager this$0;

    DownloadListManager$getDownloadedList$1(DownloadListManager downloadListManager, Continuation continuation) {
        this.this$0 = downloadListManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadListManager downloadListManager = this.this$0;
        object = new DownloadListManager$getDownloadedList$1(downloadListManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadListManager$getDownloadedList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadListManager$getDownloadedList$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2;
        block5: {
            b0 b02;
            int n8;
            block6: {
                int n9;
                int n10;
                block2: {
                    block3: {
                        block4: {
                            object2 = IntrinsicsKt.f();
                            n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n9) break block3;
                            if (n10 != n8) break block4;
                            object2 = (b0)this.L$0;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object = DownloadEsHelper.m.a();
                this.label = n9;
                n10 = 0;
                b02 = null;
                object = DownloadEsHelper.B((DownloadEsHelper)object, false, this, n9, null);
                if (object == object2) {
                    return object2;
                }
            }
            object = (List)object;
            b02 = this.this$0.F();
            DownloadListManager downloadListManager = this.this$0;
            this.L$0 = b02;
            this.label = n8;
            object = DownloadListManager.j(downloadListManager, (List)object, this);
            if (object == object2) {
                return object2;
            }
            object2 = b02;
        }
        ((b0)object2).n(object);
        return Unit.a;
    }
}

