/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment.download;

import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$onDownload$3$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class ShortTVDownloadReFragment$onDownload$3
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ ShortTVDownloadReFragment this$0;

    ShortTVDownloadReFragment$onDownload$3(ShortTVDownloadReFragment shortTVDownloadReFragment, Continuation continuation) {
        this.this$0 = shortTVDownloadReFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this.this$0;
        object = new ShortTVDownloadReFragment$onDownload$3(shortTVDownloadReFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVDownloadReFragment$onDownload$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVDownloadReFragment$onDownload$3)object).invokeSuspend(object2);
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
            object = y0.c();
            ShortTVDownloadReFragment shortTVDownloadReFragment = this.this$0;
            ShortTVDownloadReFragment$onDownload$3$1 shortTVDownloadReFragment$onDownload$3$1 = new ShortTVDownloadReFragment$onDownload$3$1(shortTVDownloadReFragment, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, shortTVDownloadReFragment$onDownload$3$1, this);
            if (object != object2) return Unit.a;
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

