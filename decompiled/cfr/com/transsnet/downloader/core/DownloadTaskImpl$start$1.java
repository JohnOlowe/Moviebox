/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsnet.downloader.core.DownloadTaskImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadTaskImpl$start$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ DownloadTaskImpl this$0;

    DownloadTaskImpl$start$1(DownloadTaskImpl downloadTaskImpl, Continuation continuation) {
        this.this$0 = downloadTaskImpl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadTaskImpl downloadTaskImpl = this.this$0;
        object = new DownloadTaskImpl$start$1(downloadTaskImpl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadTaskImpl$start$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadTaskImpl$start$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block10: {
            Object object2;
            Object object3;
            ArrayList arrayList;
            int n8;
            Object object4;
            block9: {
                block7: {
                    block8: {
                        object4 = IntrinsicsKt.f();
                        int n9 = this.label;
                        n8 = 1;
                        if (n9 == 0) break block7;
                        if (n9 != n8) break block8;
                        object4 = (DownloadTaskImpl)this.L$0;
                        ResultKt.b(object);
                        break block9;
                    }
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = DownloadTaskImpl.i(this.this$0).getResourceId();
                if (object == null) break block10;
                arrayList = this.this$0;
                object3 = DownloadTaskImpl.j((DownloadTaskImpl)((Object)arrayList));
                this.L$0 = arrayList;
                this.label = n8;
                if ((object = object3.c((String)object, this)) == object4) {
                    return object4;
                }
                object4 = arrayList;
            }
            object = (List)object;
            arrayList = a.a;
            if (object != null) {
                n8 = object.size();
                object2 = Boxing.d(n8);
            } else {
                n8 = 0;
                object2 = null;
            }
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("ranges size = ");
            ((StringBuilder)object3).append(object2);
            object3 = ((StringBuilder)object3).toString();
            int n10 = 4;
            object2 = "Download_VideoCache";
            a$a.f((a$a)((Object)arrayList), (String)object2, (String)object3, false, n10, null);
            if (object != null) {
                DownloadTaskImpl.i((DownloadTaskImpl)object4).getDownloadRanges().clear();
                arrayList = new ArrayList();
                object = (Collection)object;
                arrayList.addAll(object);
                DownloadTaskImpl.h((DownloadTaskImpl)object4, arrayList);
                object = DownloadTaskImpl.i((DownloadTaskImpl)object4).getDownloadRanges();
                boolean bl = object.addAll(arrayList);
                Boxing.a(bl);
            }
        }
        DownloadTaskImpl.q(this.this$0);
        return Unit.a;
    }
}

