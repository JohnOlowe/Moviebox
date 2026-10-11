/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.n0;

final class DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Ref$IntRef $positionStart;
    final /* synthetic */ int $size;
    int label;
    final /* synthetic */ DownloadReDetectorGroupFragment this$0;

    DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$1$2(DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, Ref$IntRef ref$IntRef, int n8, Continuation continuation) {
        this.this$0 = downloadReDetectorGroupFragment;
        this.$positionStart = ref$IntRef;
        this.$size = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorGroupFragment downloadReDetectorGroupFragment = this.this$0;
        Ref$IntRef ref$IntRef = this.$positionStart;
        int n8 = this.$size;
        object = new DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$1$2(downloadReDetectorGroupFragment, ref$IntRef, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$1$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = DownloadReDetectorGroupFragment.R0(this.this$0);
            if (object != null) {
                Ref$IntRef ref$IntRef = this.$positionStart;
                n8 = ref$IntRef.element;
                int n9 = this.$size - n8;
                ((RecyclerView$Adapter)object).notifyItemRangeChanged(n8, n9);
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

