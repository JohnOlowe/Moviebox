/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.util.DownloadUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lj.b;
import lj.b$a;

final class DownloadManagerImpl$transferFile$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $downloadInfo;
    int label;

    DownloadManagerImpl$transferFile$1(DownloadBean downloadBean, Continuation continuation) {
        this.$downloadInfo = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$downloadInfo;
        object = new DownloadManagerImpl$transferFile$1(downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerImpl$transferFile$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerImpl$transferFile$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        DownloadManagerImpl$transferFile$1 downloadManagerImpl$transferFile$1 = this;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw illegalStateException;
        }
        ResultKt.b(object);
        Object object3 = DownloadUtil.a;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        DownloadBean downloadBean = this.$downloadInfo;
        Object object4 = b.a;
        String string2 = ((b$a)object4).e();
        Object object5 = this.$downloadInfo.getRootPath();
        if (object5 == null) {
            object5 = object4 = ((b$a)object4).e();
        }
        int n10 = downloadManagerImpl$transferFile$1.$downloadInfo.getRootPathType();
        downloadManagerImpl$transferFile$1.label = n9;
        boolean bl = true;
        boolean bl2 = true;
        int n11 = 384;
        object4 = string2;
        int n12 = 1;
        if ((object3 = DownloadUtil.K((DownloadUtil)object3, application, bl, downloadBean, string2, n12, (String)object5, n10, null, null, bl2, this, n11, null)) != object2) return Unit.a;
        return object2;
    }
}

