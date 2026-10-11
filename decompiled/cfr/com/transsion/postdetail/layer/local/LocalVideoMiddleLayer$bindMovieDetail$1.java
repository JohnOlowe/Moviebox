/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.layer.local.LocalVideoMiddleLayer;
import com.transsnet.downloader.manager.DownloadEsHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LocalVideoMiddleLayer$bindMovieDetail$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Subject $subject;
    int label;
    final /* synthetic */ LocalVideoMiddleLayer this$0;

    LocalVideoMiddleLayer$bindMovieDetail$1(LocalVideoMiddleLayer localVideoMiddleLayer, Subject subject, Continuation continuation) {
        this.this$0 = localVideoMiddleLayer;
        this.$subject = subject;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocalVideoMiddleLayer localVideoMiddleLayer = this.this$0;
        Subject subject = this.$subject;
        object = new LocalVideoMiddleLayer$bindMovieDetail$1(localVideoMiddleLayer, subject, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoMiddleLayer$bindMovieDetail$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoMiddleLayer$bindMovieDetail$1)object).invokeSuspend(object2);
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
            object = this.this$0.S0();
            if (object == null) return Unit.a;
            if ((object = ((DownloadBean)object).getResourceId()) == null) return Unit.a;
            Subject subject = this.$subject;
            DownloadEsHelper downloadEsHelper = DownloadEsHelper.m.a();
            this.label = n9;
            if ((object = downloadEsHelper.g0((String)object, subject, this)) != object2) return Unit.a;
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

