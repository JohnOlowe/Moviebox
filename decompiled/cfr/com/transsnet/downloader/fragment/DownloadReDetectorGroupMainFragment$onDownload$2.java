/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$a;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment$onDownload$2$2;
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

final class DownloadReDetectorGroupMainFragment$onDownload$2
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadReDetectorGroupMainFragment this$0;

    DownloadReDetectorGroupMainFragment$onDownload$2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, Continuation continuation) {
        this.this$0 = downloadReDetectorGroupMainFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = this.this$0;
        object = new DownloadReDetectorGroupMainFragment$onDownload$2(downloadReDetectorGroupMainFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorGroupMainFragment$onDownload$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorGroupMainFragment$onDownload$2)object).invokeSuspend(object2);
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
        object = DownloadReDetectorGroupMainFragment.c1(this.this$0).iterator();
        n8 = 0;
        Object object3 = null;
        while (true) {
            int n10;
            Object object4;
            boolean bl;
            if (!(bl = object.hasNext())) {
                object = DownloadReDetectorGroupMainFragment.g1(this.this$0);
                boolean bl2 = Intrinsics.c(object, object3 = DownloadPageType.SERIES.getPageName());
                if (!bl2) return Unit.a;
                object = y0.c();
                object4 = this.this$0;
                n10 = 0;
                object3 = new DownloadReDetectorGroupMainFragment$onDownload$2$2((DownloadReDetectorGroupMainFragment)object4, null);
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

