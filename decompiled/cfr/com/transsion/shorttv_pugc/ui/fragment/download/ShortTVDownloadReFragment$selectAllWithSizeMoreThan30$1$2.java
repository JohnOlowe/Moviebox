/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment.download;

import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.n0;

final class ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Ref$IntRef $positionStart;
    int label;
    final /* synthetic */ ShortTVDownloadReFragment this$0;

    ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$2(ShortTVDownloadReFragment shortTVDownloadReFragment, Ref$IntRef ref$IntRef, Continuation continuation) {
        this.this$0 = shortTVDownloadReFragment;
        this.$positionStart = ref$IntRef;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this.this$0;
        Ref$IntRef ref$IntRef = this.$positionStart;
        object = new ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$2(shortTVDownloadReFragment, ref$IntRef, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = ShortTVDownloadReFragment.E0(this.this$0);
            if (object != null) {
                Ref$IntRef ref$IntRef = this.$positionStart;
                n8 = ref$IntRef.element;
                ShortTVDownloadReFragment shortTVDownloadReFragment = this.this$0;
                int n9 = ShortTVDownloadReFragment.D0(shortTVDownloadReFragment);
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

