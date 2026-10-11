/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment;
import jg.c;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import py.f0;

final class DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$3
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadReDetectorShortTVFragment this$0;

    DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$3(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Continuation continuation) {
        this.this$0 = downloadReDetectorShortTVFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this.this$0;
        object = new DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$3(downloadReDetectorShortTVFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$3)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            boolean bl = ((Fragment)object).isAdded();
            if (bl && !(bl = ((Fragment)(object = this.this$0)).isDetached()) && !(bl = ((Fragment)(object = this.this$0)).isRemoving())) {
                object = (f0)this.this$0.getMViewBinding();
                if (object != null && (object = ((f0)object).g) != null) {
                    c.g((View)object);
                }
                return Unit.a;
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

