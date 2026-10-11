/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$onDownload$3$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class DownloadReDetectorShortTVFragment$onDownload$3
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadReDetectorShortTVFragment this$0;

    DownloadReDetectorShortTVFragment$onDownload$3(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Continuation continuation) {
        this.this$0 = downloadReDetectorShortTVFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this.this$0;
        object = new DownloadReDetectorShortTVFragment$onDownload$3(downloadReDetectorShortTVFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorShortTVFragment$onDownload$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorShortTVFragment$onDownload$3)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = DownloadReDetectorShortTVFragment.f1(this.this$0);
            Object object3 = DownloadPageType.SERIES.getPageName();
            boolean bl = Intrinsics.c(object, object3);
            if (!bl) return Unit.a;
            object = y0.c();
            DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this.this$0;
            object3 = new DownloadReDetectorShortTVFragment$onDownload$3$1(downloadReDetectorShortTVFragment, null);
            this.label = n9;
            if ((object = i.g((CoroutineContext)object, (Function2)object3, this)) != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

