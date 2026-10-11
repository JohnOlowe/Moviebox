/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadManagerImpl;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadManagerImpl$registerNetwork$1$netConnected$3
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    DownloadManagerImpl$registerNetwork$1$netConnected$3(DownloadManagerImpl downloadManagerImpl, Continuation continuation) {
        this.this$0 = downloadManagerImpl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadManagerImpl downloadManagerImpl = this.this$0;
        object = new DownloadManagerImpl$registerNetwork$1$netConnected$3(downloadManagerImpl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerImpl$registerNetwork$1$netConnected$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerImpl$registerNetwork$1$netConnected$3)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object iterator) {
        Object object = IntrinsicsKt.f();
        boolean bl = this.label;
        boolean bl2 = true;
        if (bl) {
            if (bl != bl2) {
                iterator = new Iterator("call to 'resume' before 'invoke' with coroutine");
                throw iterator;
            }
            ResultKt.b(iterator);
        } else {
            ResultKt.b(iterator);
            iterator = this.this$0;
            this.label = bl2;
            iterator = ((DownloadManagerImpl)((Object)iterator)).o0(this);
            if (iterator == object) {
                return object;
            }
        }
        iterator = (List)((Object)iterator);
        if (iterator != null) {
            boolean bl3;
            iterator = (Iterable)((Object)iterator);
            object = this.this$0;
            iterator = iterator.iterator();
            while (bl3 = iterator.hasNext()) {
                DownloadBean downloadBean = (DownloadBean)iterator.next();
                Object object2 = DownloadManagerImpl.W((DownloadManagerImpl)object);
                boolean bl4 = object2.contains(downloadBean);
                if (bl4) continue;
                a$a a$a = a.a;
                String string2 = DownloadManagerImpl.c0((DownloadManagerImpl)object);
                object2 = downloadBean.getName();
                int n8 = downloadBean.getEpse();
                int n9 = downloadBean.getStatus();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onConnected, db, name = ");
                stringBuilder.append((String)object2);
                stringBuilder.append(", epse = ");
                stringBuilder.append(n8);
                object2 = ",  cur status = ";
                stringBuilder.append((String)object2);
                stringBuilder.append(n9);
                String string3 = stringBuilder.toString();
                int n10 = 4;
                n9 = 0;
                a$a.f(a$a, string2, string3, false, n10, null);
                ((DownloadManagerImpl)object).t(downloadBean, bl2);
            }
        }
        return Unit.a;
    }
}

