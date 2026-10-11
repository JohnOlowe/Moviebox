/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.fragment.TransferReceivedListFragment;
import com.transsnet.downloader.fragment.TransferReceivedListFragment$deleteItem$1$1;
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
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;

final class TransferReceivedListFragment$deleteItem$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ HistoricalPlayRecordMultipleEntity $entity;
    int label;
    final /* synthetic */ TransferReceivedListFragment this$0;

    TransferReceivedListFragment$deleteItem$1(HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, TransferReceivedListFragment transferReceivedListFragment, Continuation continuation) {
        this.$entity = historicalPlayRecordMultipleEntity;
        this.this$0 = transferReceivedListFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity = this.$entity;
        TransferReceivedListFragment transferReceivedListFragment = this.this$0;
        object = new TransferReceivedListFragment$deleteItem$1(historicalPlayRecordMultipleEntity, transferReceivedListFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TransferReceivedListFragment$deleteItem$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TransferReceivedListFragment$deleteItem$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block9: {
            Object object2;
            int n8;
            Object object3;
            block10: {
                int n9;
                block11: {
                    int n10;
                    int n11;
                    block5: {
                        block6: {
                            block7: {
                                block8: {
                                    object3 = IntrinsicsKt.f();
                                    n11 = this.label;
                                    n8 = 3;
                                    n9 = 2;
                                    n10 = 1;
                                    if (n11 == 0) break block5;
                                    if (n11 == n10) break block6;
                                    if (n11 == n9) break block7;
                                    if (n11 != n8) break block8;
                                    ResultKt.b(object);
                                    break block9;
                                }
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            ResultKt.b(object);
                            break block10;
                        }
                        ResultKt.b(object);
                        break block11;
                    }
                    ResultKt.b(object);
                    object = DownloadEsHelper.m.a();
                    object2 = this.$entity;
                    if (object2 != null && (object2 = ((HistoricalPlayRecordMultipleEntity)object2).getHistorical()) != null) {
                        object2 = ((HistoricalPlayRecordBean)object2).getVideo();
                    } else {
                        n11 = 0;
                        object2 = null;
                    }
                    this.label = n10;
                    object = ((DownloadEsHelper)object).m((DownloadBean)object2, this);
                    if (object == object3) {
                        return object3;
                    }
                }
                this.label = n9;
                long l8 = 300L;
                object = u0.a(l8, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = y0.c();
            object2 = new TransferReceivedListFragment$deleteItem$1$1(null);
            this.label = n8;
            object = i.g((CoroutineContext)object, (Function2)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        this.this$0.G0().N();
        return Unit.a;
    }
}

