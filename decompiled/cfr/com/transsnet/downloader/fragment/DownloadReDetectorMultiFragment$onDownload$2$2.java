/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import java.io.Serializable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class DownloadReDetectorMultiFragment$onDownload$2$2
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadReDetectorMultiFragment this$0;

    DownloadReDetectorMultiFragment$onDownload$2$2(DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, Continuation continuation) {
        this.this$0 = downloadReDetectorMultiFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorMultiFragment downloadReDetectorMultiFragment = this.this$0;
        object = new DownloadReDetectorMultiFragment$onDownload$2$2(downloadReDetectorMultiFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorMultiFragment$onDownload$2$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorMultiFragment$onDownload$2$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object2 = DownloadReDetectorMultiFragment.S0(this.this$0);
            String string2 = null;
            if (object2 != null) {
                object2 = ((Subject)object2).getSubjectId();
            } else {
                n8 = 0;
                object2 = null;
            }
            Serializable serializable = DownloadReDetectorMultiFragment.S0(this.this$0);
            if (serializable != null && (serializable = ((Subject)serializable).getResourceDetector()) != null) {
                string2 = ((ResourceDetectors)serializable).getResourceId();
            }
            serializable = DownloadReDetectorMultiFragment.S0(this.this$0);
            boolean bl = true;
            boolean bl2 = serializable != null ? ((Subject)serializable).isSeries() : bl;
            object = new DownloadRefreshEvent((String)object2, string2, bl, bl2);
            object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            string2 = DownloadRefreshEvent.class.getName();
            Intrinsics.g(string2, "getName(...)");
            ((FlowEventBus)object2).postEvent(string2, object, 0L);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

