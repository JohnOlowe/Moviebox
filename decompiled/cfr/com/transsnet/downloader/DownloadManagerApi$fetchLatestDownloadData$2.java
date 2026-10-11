/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import com.transsnet.downloader.viewmodel.DownloadListManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadManagerApi$fetchLatestDownloadData$2
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;

    DownloadManagerApi$fetchLatestDownloadData$2(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new DownloadManagerApi$fetchLatestDownloadData$2(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerApi$fetchLatestDownloadData$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerApi$fetchLatestDownloadData$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        Object object2;
        ArrayList arrayList;
        block8: {
            int n9;
            block9: {
                int n10;
                int n11;
                block5: {
                    block6: {
                        block7: {
                            arrayList = IntrinsicsKt.f();
                            n11 = this.label;
                            n9 = 2;
                            n10 = 1;
                            if (n11 == 0) break block5;
                            if (n11 == n10) break block6;
                            if (n11 != n9) break block7;
                            arrayList = (List)this.L$0;
                            ResultKt.b(object);
                            break block8;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object = DownloadListManager.m.a();
                this.label = n10;
                n11 = 3;
                object = ((DownloadListManager)object).J(n11, this);
                if (object == arrayList) {
                    return arrayList;
                }
            }
            object = (List)object;
            object2 = DownloadListManager.m.a();
            this.L$0 = object;
            this.label = n9;
            object2 = ((DownloadListManager)object2).O(this);
            if (object2 == arrayList) {
                return arrayList;
            }
            arrayList = object;
            object = object2;
        }
        object = (List)object;
        if (object != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        object = Boxing.d(n8);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        object2 = new Pair(object, arrayList);
        return object2;
    }
}

