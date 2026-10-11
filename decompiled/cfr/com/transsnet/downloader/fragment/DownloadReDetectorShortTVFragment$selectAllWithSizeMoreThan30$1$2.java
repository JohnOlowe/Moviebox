/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.n0;

final class DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Ref$IntRef $positionStart;
    int label;
    final /* synthetic */ DownloadReDetectorShortTVFragment this$0;

    DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$2(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Ref$IntRef ref$IntRef, Continuation continuation) {
        this.this$0 = downloadReDetectorShortTVFragment;
        this.$positionStart = ref$IntRef;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this.this$0;
        Ref$IntRef ref$IntRef = this.$positionStart;
        object = new DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$2(downloadReDetectorShortTVFragment, ref$IntRef, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = DownloadReDetectorShortTVFragment.g1(this.this$0);
            if (object != null) {
                Ref$IntRef ref$IntRef = this.$positionStart;
                n8 = ref$IntRef.element;
                DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this.this$0;
                int n9 = DownloadReDetectorShortTVFragment.e1(downloadReDetectorShortTVFragment);
                Ref$IntRef ref$IntRef2 = this.$positionStart;
                int n10 = ref$IntRef2.element;
                ((RecyclerView$Adapter)object).notifyItemRangeChanged(n8, n9 -= n10);
                object = Unit.a;
            } else {
                object = null;
            }
            return object;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

