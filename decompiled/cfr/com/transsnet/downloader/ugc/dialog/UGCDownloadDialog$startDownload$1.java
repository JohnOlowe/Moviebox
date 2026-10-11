/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.dialog;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class UGCDownloadDialog$startDownload$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $downloadList;
    int label;

    UGCDownloadDialog$startDownload$1(List list2, Continuation continuation) {
        this.$downloadList = list2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$downloadList;
        object = new UGCDownloadDialog$startDownload$1(list2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCDownloadDialog$startDownload$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCDownloadDialog$startDownload$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object iterator) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(iterator);
            iterator = ((Iterable)this.$downloadList).iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                DownloadBean downloadBean = (DownloadBean)iterator.next();
                DownloadManagerApi$a downloadManagerApi$a = DownloadManagerApi.j;
                DownloadManagerApi downloadManagerApi = downloadManagerApi$a.a();
                String string2 = downloadBean.getSubjectId();
                String string3 = downloadBean.getResourceId();
                boolean bl = downloadBean.isSeries();
                int n9 = downloadBean.getTotalEpisode();
                boolean bl2 = downloadBean.isMultiresolution();
                boolean bl3 = downloadBean.isMultiresolution();
                downloadManagerApi.T(string2, string3, bl, n9, bl2, bl3);
            }
            return Unit.a;
        }
        iterator = new Iterator("call to 'resume' before 'invoke' with coroutine");
        throw iterator;
    }
}

