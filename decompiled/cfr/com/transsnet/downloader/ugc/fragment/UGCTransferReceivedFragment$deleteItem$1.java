/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment;
import com.transsnet.downloader.ugc.fragment.UGCTransferReceivedFragment$deleteItem$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;

final class UGCTransferReceivedFragment$deleteItem$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $entity;
    int label;
    final /* synthetic */ UGCTransferReceivedFragment this$0;

    UGCTransferReceivedFragment$deleteItem$1(DownloadBean downloadBean, UGCTransferReceivedFragment uGCTransferReceivedFragment, Continuation continuation) {
        this.$entity = downloadBean;
        this.this$0 = uGCTransferReceivedFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$entity;
        UGCTransferReceivedFragment uGCTransferReceivedFragment = this.this$0;
        object = new UGCTransferReceivedFragment$deleteItem$1(downloadBean, uGCTransferReceivedFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCTransferReceivedFragment$deleteItem$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCTransferReceivedFragment$deleteItem$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block8: {
                block9: {
                    int n10;
                    block3: {
                        block4: {
                            block5: {
                                block6: {
                                    object3 = IntrinsicsKt.f();
                                    int n11 = this.label;
                                    n9 = 3;
                                    n8 = 2;
                                    n10 = 1;
                                    if (n11 == 0) break block3;
                                    if (n11 == n10) break block4;
                                    if (n11 == n8) break block5;
                                    if (n11 != n9) break block6;
                                    ResultKt.b(object);
                                    break block7;
                                }
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            ResultKt.b(object);
                            break block8;
                        }
                        ResultKt.b(object);
                        break block9;
                    }
                    ResultKt.b(object);
                    object = DownloadEsHelper.m.a();
                    object2 = this.$entity;
                    this.label = n10;
                    object = ((DownloadEsHelper)object).m((DownloadBean)object2, this);
                    if (object == object3) {
                        return object3;
                    }
                }
                this.label = n8;
                long l8 = 300L;
                object = u0.a(l8, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = y0.c();
            n8 = 0;
            object2 = new UGCTransferReceivedFragment$deleteItem$1$1(null);
            this.label = n9;
            object = i.g((CoroutineContext)object, (Function2)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        UGCTransferReceivedFragment.o1(this.this$0);
        return Unit.a;
    }
}

