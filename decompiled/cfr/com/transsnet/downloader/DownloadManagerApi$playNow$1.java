/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import android.content.Context;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.DownloadManagerApi$playNow$1$invokeSuspend$$inlined$sortedBy$1;
import com.transsnet.downloader.t;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadManagerApi$playNow$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $pageFrom;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ DownloadManagerApi this$0;

    DownloadManagerApi$playNow$1(String string2, DownloadManagerApi downloadManagerApi, Context context, String string3, String string4, Continuation continuation) {
        this.$subjectId = string2;
        this.this$0 = downloadManagerApi;
        this.$context = context;
        this.$pageFrom = string3;
        this.$resourceId = string4;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(DownloadManagerApi downloadManagerApi, Context context, String string2, DownloadBean downloadBean) {
        return DownloadManagerApi$playNow$1.d(downloadManagerApi, context, string2, downloadBean);
    }

    private static final Unit d(DownloadManagerApi downloadManagerApi, Context context, String string2, DownloadBean downloadBean) {
        boolean bl;
        boolean bl2;
        DownloadManagerApi.F(downloadManagerApi, downloadBean);
        downloadBean = DownloadManagerApi.w(downloadManagerApi);
        if (downloadBean != null && (bl2 = downloadBean.isVideo()) == (bl = true)) {
            DownloadManagerApi.D(downloadManagerApi, context, string2);
        } else {
            DownloadManagerApi.E(downloadManagerApi, context);
        }
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subjectId;
        DownloadManagerApi downloadManagerApi = this.this$0;
        Context context = this.$context;
        String string3 = this.$pageFrom;
        String string4 = this.$resourceId;
        object = new DownloadManagerApi$playNow$1(string2, downloadManagerApi, context, string3, string4, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerApi$playNow$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerApi$playNow$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        String string2;
        Object object2 = IntrinsicsKt.f();
        int n9 = this.label;
        int n10 = 1;
        if (n9 != 0) {
            if (n9 != n10) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.$subjectId;
            if (object == null) {
                object = DownloadManagerApi.z(this.this$0);
                object2 = this.$resourceId;
                DownloadManagerApi downloadManagerApi = this.this$0;
                Context context = this.$context;
                String string3 = this.$pageFrom;
                t t8 = new t(downloadManagerApi, context, string3);
                object.s((String)object2, t8);
                return Unit.a;
            }
            object = DownloadManagerApi.z(this.this$0);
            string2 = this.$subjectId;
            this.label = n10;
            if ((object = object.f(string2, this)) == object2) {
                return object2;
            }
        }
        object = (List)object;
        if (object != null) {
            object = (Iterable)object;
            object2 = new DownloadManagerApi$playNow$1$invokeSuspend$$inlined$sortedBy$1();
            object = CollectionsKt.I0((Iterable)object, (Comparator)object2);
        } else {
            n8 = 0;
            object = null;
        }
        if (object == null) return Unit.a;
        object2 = object;
        object2 = (Collection)object;
        boolean bl = object2.isEmpty();
        if (bl) return Unit.a;
        object2 = this.this$0;
        n9 = 0;
        string2 = null;
        object = (DownloadBean)object.get(0);
        DownloadManagerApi.F((DownloadManagerApi)object2, (DownloadBean)object);
        object = DownloadManagerApi.w(this.this$0);
        if (object == null) {
            return Unit.a;
        }
        object = DownloadManagerApi.w(this.this$0);
        if (object != null && (n8 = ((DownloadBean)object).isVideo()) == n10) {
            object = this.this$0;
            object2 = this.$context;
            string2 = this.$pageFrom;
            DownloadManagerApi.D((DownloadManagerApi)object, (Context)object2, string2);
            return Unit.a;
        }
        object = this.this$0;
        object2 = this.$context;
        DownloadManagerApi.E((DownloadManagerApi)object, (Context)object2);
        return Unit.a;
    }
}

