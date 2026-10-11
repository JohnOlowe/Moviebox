/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class MainActivity$routerToDownloadsFragment$1$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;

    MainActivity$routerToDownloadsFragment$1$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MainActivity$routerToDownloadsFragment$1$1 mainActivity$routerToDownloadsFragment$1$1 = new MainActivity$routerToDownloadsFragment$1$1(continuation);
        mainActivity$routerToDownloadsFragment$1$1.L$0 = object;
        return mainActivity$routerToDownloadsFragment$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (MainActivity$routerToDownloadsFragment$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MainActivity$routerToDownloadsFragment$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block6: {
            Object object2;
            int n8;
            Object object3;
            block7: {
                int n9;
                block3: {
                    block4: {
                        block5: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block3;
                            if (n10 == n9) break block4;
                            if (n10 != n8) break block5;
                            object3 = (DownloadBean)this.L$0;
                            ResultKt.b(object);
                            break block6;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block7;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                object = DownloadEsHelper.m.a();
                this.L$0 = object2;
                this.label = n9;
                object = ((DownloadEsHelper)object).D(this);
                if (object == object3) {
                    return object3;
                }
            }
            object = (DownloadBean)object;
            if (object != null) {
                this.L$0 = object;
                this.label = n8;
                if ((object = object2.emit(object, this)) == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

