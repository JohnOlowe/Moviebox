/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.util.DownloadTransferUtils;
import com.transsnet.downloader.util.DownloadTransferUtils$getTransferDataList$2$1$2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class DownloadTransferUtils$getTransferDataList$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ int $coverWidth;
    final /* synthetic */ Map $pathMap;
    final /* synthetic */ List $selectedList;
    int label;

    DownloadTransferUtils$getTransferDataList$2$1(List list2, Map map2, int n8, Function1 function1, Continuation continuation) {
        this.$selectedList = list2;
        this.$pathMap = map2;
        this.$coverWidth = n8;
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$selectedList;
        Map map2 = this.$pathMap;
        int n8 = this.$coverWidth;
        Function1 function1 = this.$callback;
        object = new DownloadTransferUtils$getTransferDataList$2$1(list2, map2, n8, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadTransferUtils$getTransferDataList$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadTransferUtils$getTransferDataList$2$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        boolean bl;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = new ArrayList();
        Object object4 = this.$selectedList;
        Object object5 = this.$pathMap;
        int n10 = this.$coverWidth;
        object4 = object4.iterator();
        while (bl = object4.hasNext()) {
            Object object6;
            Object object7;
            object2 = (DownloadBean)object4.next();
            int n11 = ((DownloadBean)object2).isSeriesCollection();
            if (n11 == n9) {
                boolean bl2;
                object7 = ((Iterable)((DownloadBean)object2).getSeriesList()).iterator();
                while (bl2 = object7.hasNext()) {
                    object6 = (DownloadBean)object7.next();
                    boolean bl3 = ((DownloadBean)object6).isCheck();
                    if (!bl3) continue;
                    DownloadTransferUtils downloadTransferUtils = DownloadTransferUtils.a;
                    String string2 = DownloadTransferUtils.b(downloadTransferUtils, (Map)object5, n10, (DownloadBean)object2);
                    object6 = DownloadTransferUtils.c(downloadTransferUtils, string2, (DownloadBean)object6);
                    object.add(object6);
                }
                continue;
            }
            object7 = DownloadTransferUtils.a;
            object6 = DownloadTransferUtils.b((DownloadTransferUtils)object7, (Map)object5, n10, (DownloadBean)object2);
            object2 = DownloadTransferUtils.c((DownloadTransferUtils)object7, (String)object6, (DownloadBean)object2);
            bl = object.add(object2);
            Boxing.a(bl);
        }
        object4 = y0.c();
        Function1 function1 = this.$callback;
        bl = false;
        object2 = null;
        object5 = new DownloadTransferUtils$getTransferDataList$2$1$2(function1, (List)object, null);
        this.label = n9;
        object = i.g((CoroutineContext)object4, (Function2)object5, this);
        if (object != object3) return Unit.a;
        return object3;
    }
}

