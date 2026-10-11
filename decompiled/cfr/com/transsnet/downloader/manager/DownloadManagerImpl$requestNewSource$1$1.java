/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.manager.DownloadManagerImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import lg.a$a;
import qy.a;

final class DownloadManagerImpl$requestNewSource$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $bean;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    DownloadManagerImpl$requestNewSource$1$1(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean, Continuation continuation) {
        this.this$0 = downloadManagerImpl;
        this.$bean = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadManagerImpl downloadManagerImpl = this.this$0;
        DownloadBean downloadBean = this.$bean;
        DownloadManagerImpl$requestNewSource$1$1 downloadManagerImpl$requestNewSource$1$1 = new DownloadManagerImpl$requestNewSource$1$1(downloadManagerImpl, downloadBean, continuation);
        downloadManagerImpl$requestNewSource$1$1.L$0 = object;
        return downloadManagerImpl$requestNewSource$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (DownloadManagerImpl$requestNewSource$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerImpl$requestNewSource$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block14: {
            CharSequence charSequence;
            int n8;
            Object object2;
            Object object3;
            Object object4;
            int n9;
            int n10;
            int n11;
            Object object5;
            DownloadManagerImpl$requestNewSource$1$1 downloadManagerImpl$requestNewSource$1$1;
            block15: {
                String string2;
                int n12;
                block11: {
                    block12: {
                        block13: {
                            downloadManagerImpl$requestNewSource$1$1 = this;
                            object5 = IntrinsicsKt.f();
                            n12 = this.label;
                            n11 = 3;
                            n10 = 2;
                            n9 = 1;
                            if (n12 == 0) break block11;
                            if (n12 == n9) break block12;
                            if (n12 != n10 && n12 != n11) break block13;
                            ResultKt.b(object);
                            break block14;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw illegalStateException;
                    }
                    object4 = (c)this.L$0;
                    ResultKt.b(object);
                    object3 = object4;
                    object4 = object;
                    break block15;
                }
                ResultKt.b(object);
                Object object6 = object4 = this.L$0;
                object6 = (c)object4;
                object4 = lg.a.a;
                object3 = DownloadManagerImpl.c0(this.this$0);
                object2 = this.$bean.getException();
                if (object2 != null) {
                    n8 = ((DownloadException)object2).getResponseCode();
                    object2 = Boxing.d(n8);
                } else {
                    n8 = 0;
                    object2 = null;
                }
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append("download, resource error~ request new resource\uff0c responseCode = ");
                ((StringBuilder)charSequence).append(object2);
                object2 = ((StringBuilder)charSequence).toString();
                ((a$a)object4).c((String)object3, (String)object2, n9 != 0);
                String string3 = downloadManagerImpl$requestNewSource$1$1.$bean.getUrl();
                object4 = downloadManagerImpl$requestNewSource$1$1.$bean.getException();
                if (object4 != null) {
                    n12 = ((DownloadException)object4).getResponseCode();
                    object4 = Boxing.d(n12);
                } else {
                    n12 = 0;
                    object4 = null;
                }
                String string4 = String.valueOf(object4);
                object4 = DownloadManagerImpl.b0(downloadManagerImpl$requestNewSource$1$1.this$0);
                object3 = vg.a.a.a();
                object2 = downloadManagerImpl$requestNewSource$1$1.$bean.getSubjectId();
                charSequence = "";
                if (object2 == null) {
                    object2 = charSequence;
                }
                if ((string2 = downloadManagerImpl$requestNewSource$1$1.$bean.getResourceId()) != null) {
                    charSequence = string2;
                }
                downloadManagerImpl$requestNewSource$1$1.L$0 = object6;
                downloadManagerImpl$requestNewSource$1$1.label = n9;
                string2 = null;
                int n13 = 32;
                Object object7 = object6;
                object6 = null;
                object4 = qy.a$a.d((a)object4, (String)object3, (String)object2, (String)charSequence, string3, string4, 0, this, n13, null);
                if (object4 == object5) {
                    return object5;
                }
                object3 = object7;
            }
            object4 = (BaseDto)object4;
            object2 = ((BaseDto)object4).getCode();
            charSequence = "0";
            n8 = Intrinsics.c(object2, charSequence) ? 1 : 0;
            if (n8 != 0 && ((object2 = (DownloadListBean)((BaseDto)object4).getData()) == null || (object2 = ((DownloadListBean)object2).getItems()) == null || (n8 = (int)(object2.isEmpty() ? 1 : 0)) != n9)) {
                object4 = ((BaseDto)object4).getData();
                downloadManagerImpl$requestNewSource$1$1.L$0 = null;
                downloadManagerImpl$requestNewSource$1$1.label = n11;
                if ((object4 = object3.emit(object4, downloadManagerImpl$requestNewSource$1$1)) == object5) {
                    return object5;
                }
            } else {
                downloadManagerImpl$requestNewSource$1$1.L$0 = null;
                downloadManagerImpl$requestNewSource$1$1.label = n10;
                object4 = object3.emit(null, downloadManagerImpl$requestNewSource$1$1);
                if (object4 == object5) {
                    return object5;
                }
            }
        }
        return Unit.a;
    }
}

