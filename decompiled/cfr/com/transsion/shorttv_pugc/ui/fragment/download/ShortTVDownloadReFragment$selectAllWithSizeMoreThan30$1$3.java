/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment.download;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment;
import ct.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import ms.d;

final class ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$3
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ ShortTVDownloadReFragment this$0;

    ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$3(ShortTVDownloadReFragment shortTVDownloadReFragment, Continuation continuation) {
        this.this$0 = shortTVDownloadReFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this.this$0;
        object = new ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$3(shortTVDownloadReFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$3)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            boolean bl = ((Fragment)object).isAdded();
            if (bl && !(bl = ((Fragment)(object = this.this$0)).isDetached()) && !(bl = ((Fragment)(object = this.this$0)).isRemoving())) {
                object = (d)this.this$0.getMViewBinding();
                if (object != null && (object = ((d)object).g) != null) {
                    b.b((View)object);
                }
                return Unit.a;
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

