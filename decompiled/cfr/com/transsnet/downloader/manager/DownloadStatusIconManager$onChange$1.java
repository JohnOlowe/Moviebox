/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsnet.downloader.callback.DownloadTaskStat;
import com.transsnet.downloader.manager.DownloadStatusIconManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import nh.m;

final class DownloadStatusIconManager$onChange$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadTaskStat $downloadTaskStat;
    int label;
    final /* synthetic */ DownloadStatusIconManager this$0;

    DownloadStatusIconManager$onChange$1(DownloadStatusIconManager downloadStatusIconManager, DownloadTaskStat downloadTaskStat, Continuation continuation) {
        this.this$0 = downloadStatusIconManager;
        this.$downloadTaskStat = downloadTaskStat;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadStatusIconManager downloadStatusIconManager = this.this$0;
        DownloadTaskStat downloadTaskStat = this.$downloadTaskStat;
        object = new DownloadStatusIconManager$onChange$1(downloadStatusIconManager, downloadTaskStat, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadStatusIconManager$onChange$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadStatusIconManager$onChange$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            n8 = this.$downloadTaskStat.getLoadingCount();
            DownloadStatusIconManager.m((DownloadStatusIconManager)object, n8);
            object = this.this$0;
            n8 = this.$downloadTaskStat.getErrorCount();
            DownloadStatusIconManager.l((DownloadStatusIconManager)object, n8);
            object = this.this$0;
            n8 = this.$downloadTaskStat.getDoneCount();
            DownloadStatusIconManager.k((DownloadStatusIconManager)object, n8);
            object = this.this$0;
            n8 = this.$downloadTaskStat.getWaitCount();
            DownloadStatusIconManager.n((DownloadStatusIconManager)object, n8);
            object = this.this$0;
            int n9 = DownloadStatusIconManager.i((DownloadStatusIconManager)object);
            n8 = 0;
            DownloadStatusIconManager downloadStatusIconManager = null;
            if (n9 != 0) {
                object = this.this$0;
                DownloadStatusIconManager.k((DownloadStatusIconManager)object, 0);
            }
            object = this.this$0;
            n9 = DownloadStatusIconManager.g((DownloadStatusIconManager)object);
            int n10 = DownloadStatusIconManager.h(this.this$0);
            n9 += n10;
            a$a a$a = a.a;
            n10 = DownloadStatusIconManager.e(this.this$0);
            int n11 = DownloadStatusIconManager.d(this.this$0);
            int n12 = DownloadStatusIconManager.g(this.this$0);
            int n13 = this.$downloadTaskStat.getWaitCount();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("on download change, errorCount = ");
            stringBuilder.append(n10);
            stringBuilder.append(", doneCount = ");
            stringBuilder.append(n11);
            stringBuilder.append(", loadingCount = ");
            stringBuilder.append(n12);
            stringBuilder.append(",  waitCount = ");
            stringBuilder.append(n13);
            String string2 = stringBuilder.toString();
            int n14 = 4;
            String string3 = "DownloadStatus";
            Object object2 = a$a;
            a$a.f(a$a, string3, string2, false, n14, null);
            object2 = m.a;
            n10 = ((m)object2).e() ? 1 : 0;
            n11 = 4;
            n12 = 0;
            string2 = null;
            n13 = 2;
            if (n10 == 0) {
                object2 = this.this$0;
                n10 = DownloadStatusIconManager.h((DownloadStatusIconManager)object2);
                if (n10 > 0 && (n10 = DownloadStatusIconManager.e((DownloadStatusIconManager)(object2 = this.this$0))) == 0) {
                    downloadStatusIconManager = this.this$0;
                    DownloadStatusIconManager.j(downloadStatusIconManager, n11, n9);
                } else {
                    object = this.this$0;
                    n10 = DownloadStatusIconManager.e((DownloadStatusIconManager)object);
                    if (n10 == 0 && (n10 = DownloadStatusIconManager.d((DownloadStatusIconManager)(object2 = this.this$0))) == 0 && (n10 = DownloadStatusIconManager.g((DownloadStatusIconManager)(object2 = this.this$0))) == 0) {
                        n10 = 0;
                        object2 = null;
                    } else {
                        n10 = n13;
                    }
                    DownloadStatusIconManager.u((DownloadStatusIconManager)object, n10, 0, n13, null);
                }
                object2 = a$a;
                a$a.f(a$a, "DownloadStatus", "no net, show error~", false, 4, null);
                return Unit.a;
            }
            object2 = this.this$0;
            n10 = DownloadStatusIconManager.e((DownloadStatusIconManager)object2);
            if (n10 > 0) {
                object = this.this$0;
                n10 = DownloadStatusIconManager.g((DownloadStatusIconManager)object);
                n10 = n10 > 0 ? 3 : n13;
                DownloadStatusIconManager.u((DownloadStatusIconManager)object, n10, 0, n13, null);
            } else if (n9 > 0) {
                downloadStatusIconManager = this.this$0;
                n10 = DownloadStatusIconManager.g(downloadStatusIconManager);
                if (n10 > 0) {
                    n11 = 5;
                }
                DownloadStatusIconManager.j(downloadStatusIconManager, n11, n9);
            } else {
                object = this.this$0;
                n9 = DownloadStatusIconManager.d((DownloadStatusIconManager)object);
                if (n9 > 0) {
                    object = this.this$0;
                    n10 = 1;
                    DownloadStatusIconManager.u((DownloadStatusIconManager)object, n10, 0, n13, null);
                } else {
                    object = this.this$0;
                    n9 = DownloadStatusIconManager.e((DownloadStatusIconManager)object);
                    if (n9 == 0 && (n9 = DownloadStatusIconManager.d((DownloadStatusIconManager)(object = this.this$0))) == 0 && (n9 = DownloadStatusIconManager.g((DownloadStatusIconManager)(object = this.this$0))) == 0) {
                        object = this.this$0;
                        DownloadStatusIconManager.u((DownloadStatusIconManager)object, 0, 0, n13, null);
                    }
                }
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

