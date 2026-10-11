/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.util.DownloadUtil;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import lj.n0;

final class DownloadUtil$initSetDownloadInfoAndRanges$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $bean;
    Object L$0;
    int label;

    DownloadUtil$initSetDownloadInfoAndRanges$1(DownloadBean downloadBean, Continuation continuation) {
        this.$bean = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$bean;
        object = new DownloadUtil$initSetDownloadInfoAndRanges$1(downloadBean, continuation);
        return object;
    }

    public final Object invoke(kotlinx.coroutines.n0 object, Continuation object2) {
        object = (DownloadUtil$initSetDownloadInfoAndRanges$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadUtil$initSetDownloadInfoAndRanges$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block9: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block8: {
                block6: {
                    block7: {
                        object3 = IntrinsicsKt.f();
                        n9 = this.label;
                        n8 = 1;
                        if (n9 == 0) break block6;
                        if (n9 != n8) break block7;
                        object3 = (DownloadBean)this.L$0;
                        ResultKt.b(object);
                        break block8;
                    }
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = this.$bean.getResourceId();
                if (object == null) break block9;
                object2 = this.$bean;
                n0 n02 = DownloadUtil.g(DownloadUtil.a);
                this.L$0 = object2;
                this.label = n8;
                if ((object = n02.c((String)object, this)) == object3) {
                    return object3;
                }
                object3 = object2;
            }
            object = (List)object;
            if (object != null) {
                object2 = object;
                object2 = (Collection)object;
                n9 = object2.isEmpty() ^ n8;
                if (n9 == n8) {
                    object3 = ((DownloadBean)object3).getDownloadRanges();
                    object = (Collection)object;
                    object3.addAll(object);
                }
            }
        }
        return Unit.a;
    }
}

