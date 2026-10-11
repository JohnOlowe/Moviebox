/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.ui.fragment.RoomPostBaseFragment$saveBuiltInVideo$1$1;
import com.transsnet.downloader.manager.DownloadEsHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class RoomPostBaseFragment$saveBuiltInVideo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $download;
    int label;

    RoomPostBaseFragment$saveBuiltInVideo$1(DownloadBean downloadBean, Continuation continuation) {
        this.$download = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$download;
        object = new RoomPostBaseFragment$saveBuiltInVideo$1(downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostBaseFragment$saveBuiltInVideo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostBaseFragment$saveBuiltInVideo$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block6: {
                int n10;
                block2: {
                    block3: {
                        block4: {
                            object3 = IntrinsicsKt.f();
                            n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n8) break block3;
                            if (n10 != n9) break block4;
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
                object = this.$download;
                object2 = ((DownloadBean)object).getUrl();
                ((DownloadBean)object).setPath((String)object2);
                object = this.$download;
                n10 = 5;
                ((DownloadBean)object).setStatus(n10);
                object = DownloadEsHelper.m.a();
                object2 = this.$download;
                this.label = n8;
                object = ((DownloadEsHelper)object).T((DownloadBean)object2, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = y0.c();
            n8 = 0;
            object2 = new RoomPostBaseFragment$saveBuiltInVideo$1$1(null);
            this.label = n9;
            object = i.g((CoroutineContext)object, (Function2)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

