/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment$onDownload$2$2;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class DownloadReDetectorMultiFragment$onDownload$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $downList;
    int label;
    final /* synthetic */ DownloadReDetectorMultiFragment this$0;

    DownloadReDetectorMultiFragment$onDownload$2(List list2, DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, Continuation continuation) {
        this.$downList = list2;
        this.this$0 = downloadReDetectorMultiFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$downList;
        DownloadReDetectorMultiFragment downloadReDetectorMultiFragment = this.this$0;
        object = new DownloadReDetectorMultiFragment$onDownload$2(list2, downloadReDetectorMultiFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorMultiFragment$onDownload$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorMultiFragment$onDownload$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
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
        object = ((Iterable)this.$downList).iterator();
        n8 = 0;
        Object object3 = null;
        while (true) {
            int n10;
            Object object4;
            boolean bl;
            if (!(bl = object.hasNext())) {
                object = DownloadReDetectorMultiFragment.R0(this.this$0);
                boolean bl2 = Intrinsics.c(object, object3 = DownloadPageType.SERIES.getPageName());
                if (!bl2) return Unit.a;
                object = y0.c();
                object4 = this.this$0;
                n10 = 0;
                object3 = new DownloadReDetectorMultiFragment$onDownload$2$2((DownloadReDetectorMultiFragment)object4, null);
                this.label = n9;
                if ((object = i.g((CoroutineContext)object, (Function2)object3, this)) != object2) return Unit.a;
                return object2;
            }
            object4 = object.next();
            n10 = n8 + 1;
            if (n8 < 0) {
                CollectionsKt.u();
            }
            object4 = (DownloadBean)object4;
            boolean bl3 = ((DownloadBean)object4).isMultiresolution();
            object3 = DownloadManagerApi.j;
            DownloadManagerApi downloadManagerApi = ((DownloadManagerApi$a)object3).a();
            String string2 = ((DownloadBean)object4).getSubjectId();
            String string3 = ((DownloadBean)object4).getResourceId();
            boolean bl4 = ((DownloadBean)object4).isSeries();
            int n11 = ((DownloadBean)object4).getTotalEpisode();
            boolean bl5 = ((DownloadBean)object4).isMultiresolution();
            downloadManagerApi.T(string2, string3, bl4, n11, bl3, bl5);
            n8 = n10;
        }
    }
}

