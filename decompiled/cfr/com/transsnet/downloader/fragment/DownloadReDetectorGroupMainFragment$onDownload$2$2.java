/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class DownloadReDetectorGroupMainFragment$onDownload$2$2
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadReDetectorGroupMainFragment this$0;

    DownloadReDetectorGroupMainFragment$onDownload$2$2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, Continuation continuation) {
        this.this$0 = downloadReDetectorGroupMainFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = this.this$0;
        object = new DownloadReDetectorGroupMainFragment$onDownload$2$2(downloadReDetectorGroupMainFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorGroupMainFragment$onDownload$2$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorGroupMainFragment$onDownload$2$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object2 = DownloadReDetectorGroupMainFragment.d1(this.this$0);
            Object object3 = DownloadReDetectorGroupMainFragment.h1(this.this$0);
            object3 = object3 != null && (object3 = ((Subject)object3).getResourceDetector()) != null ? ((ResourceDetectors)object3).getResourceId() : null;
            Subject subject = DownloadReDetectorGroupMainFragment.h1(this.this$0);
            boolean bl = true;
            boolean bl2 = subject != null ? subject.isSeries() : bl;
            object = new DownloadRefreshEvent((String)object2, (String)object3, bl, bl2);
            object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object3 = DownloadRefreshEvent.class.getName();
            Intrinsics.g(object3, "getName(...)");
            ((FlowEventBus)object2).postEvent((String)object3, object, 0L);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

