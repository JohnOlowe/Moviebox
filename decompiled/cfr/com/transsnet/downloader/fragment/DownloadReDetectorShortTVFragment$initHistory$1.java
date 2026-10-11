/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.video.ShortTVPlayBean;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$initHistory$1$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class DownloadReDetectorShortTVFragment$initHistory$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ DownloadReDetectorShortTVFragment this$0;

    DownloadReDetectorShortTVFragment$initHistory$1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Continuation continuation) {
        this.this$0 = downloadReDetectorShortTVFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this.this$0;
        object = new DownloadReDetectorShortTVFragment$initHistory$1(downloadReDetectorShortTVFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorShortTVFragment$initHistory$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorShortTVFragment$initHistory$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 2;
        int n10 = 1;
        if (n8 != 0) {
            if (n8 != n10) {
                if (n8 == n9) {
                    ResultKt.b(object);
                    return Unit.a;
                }
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            downloadReDetectorShortTVFragment = (DownloadReDetectorShortTVFragment)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = DownloadReDetectorShortTVFragment.j1(this.this$0);
            if (object == null) return Unit.a;
            downloadReDetectorShortTVFragment = this.this$0;
            object2 = DownloadReDetectorShortTVFragment.h1(downloadReDetectorShortTVFragment);
            this.L$0 = downloadReDetectorShortTVFragment;
            this.label = n10;
            if ((object = object2.e((String)object, this)) == object3) {
                return object3;
            }
        }
        object = (ShortTVPlayBean)object;
        a2 a22 = y0.c();
        object2 = new DownloadReDetectorShortTVFragment$initHistory$1$1$1(downloadReDetectorShortTVFragment, (ShortTVPlayBean)object, null);
        this.L$0 = null;
        this.label = n9;
        object = i.g(a22, (Function2)object2, this);
        if (object != object3) return Unit.a;
        return object3;
    }
}

