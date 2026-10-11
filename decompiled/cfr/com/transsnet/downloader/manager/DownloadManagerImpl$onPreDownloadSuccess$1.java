/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadManagerImpl;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadManagerImpl$onPreDownloadSuccess$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $downloadInfo;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    DownloadManagerImpl$onPreDownloadSuccess$1(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean, Continuation continuation) {
        this.this$0 = downloadManagerImpl;
        this.$downloadInfo = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadManagerImpl downloadManagerImpl = this.this$0;
        DownloadBean downloadBean = this.$downloadInfo;
        object = new DownloadManagerImpl$onPreDownloadSuccess$1(downloadManagerImpl, downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerImpl$onPreDownloadSuccess$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerImpl$onPreDownloadSuccess$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = a.a;
            Object object2 = DownloadManagerImpl.c0(this.this$0);
            String string2 = this.$downloadInfo.getTotalTitleName();
            DownloadBean downloadBean = this.$downloadInfo;
            long l8 = downloadBean.getProgress();
            DownloadBean downloadBean2 = this.$downloadInfo;
            int n9 = downloadBean2.getStatus();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "preDownload success, change to wait, name = ";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            stringBuilder.append("\uff0c progress = ");
            stringBuilder.append(l8);
            stringBuilder.append(" ,status:");
            stringBuilder.append(n9);
            string2 = stringBuilder.toString();
            boolean bl = true;
            ((a$a)object).u((String)object2, string2, bl);
            object2 = this.$downloadInfo;
            n8 = ((DownloadBean)object2).getStatus();
            int n10 = 4;
            if (n8 == n10) {
                object2 = DownloadManagerImpl.c0(this.this$0);
                ((a$a)object).x((String)object2, "preDownload success, but pause~\uff0c break-----", bl);
                return Unit.a;
            }
            this.$downloadInfo.setStatus(3);
            object = this.$downloadInfo;
            n8 = 0;
            object2 = null;
            ((DownloadBean)object).setPreDownload(false);
            object = DownloadManagerImpl.U(this.this$0);
            if (object != null) {
                object2 = this.$downloadInfo;
                object.a((DownloadBean)object2);
            }
            object = DownloadManagerImpl.T(this.this$0);
            object2 = this.$downloadInfo.getResourceId();
            if (object2 == null) {
                object2 = this.$downloadInfo.getUrl();
            }
            ((ConcurrentHashMap)object).remove(object2);
            object = DownloadManagerImpl.Y(this.this$0);
            object2 = this.$downloadInfo.getResourceId();
            if (object2 == null) {
                object2 = this.$downloadInfo.getUrl();
            }
            ((ConcurrentHashMap)object).remove(object2);
            DownloadManagerImpl.d0(this.this$0);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

