/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadManagerImpl;
import com.transsnet.downloader.manager.DownloadManagerImpl$requestNewSource$1$1;
import com.transsnet.downloader.manager.DownloadManagerImpl$requestNewSource$1$2;
import com.transsnet.downloader.manager.DownloadManagerImpl$requestNewSource$1$3;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;

final class DownloadManagerImpl$requestNewSource$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $bean;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    DownloadManagerImpl$requestNewSource$1(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean, Continuation continuation) {
        this.this$0 = downloadManagerImpl;
        this.$bean = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadManagerImpl downloadManagerImpl = this.this$0;
        DownloadBean downloadBean = this.$bean;
        object = new DownloadManagerImpl$requestNewSource$1(downloadManagerImpl, downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerImpl$requestNewSource$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerImpl$requestNewSource$1)object).invokeSuspend(object2);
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
            Object object3 = this.this$0;
            Object object4 = this.$bean;
            object = new DownloadManagerImpl$requestNewSource$1$1((DownloadManagerImpl)object3, (DownloadBean)object4, null);
            object = d.s((Function2)object);
            object3 = new DownloadManagerImpl$requestNewSource$1$2(null);
            object = d.f((b)object, (Function3)object3);
            object4 = this.this$0;
            DownloadBean downloadBean = this.$bean;
            object3 = new DownloadManagerImpl$requestNewSource$1$3((DownloadManagerImpl)object4, downloadBean);
            this.label = n9;
            object = object.a((c)object3, this);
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

