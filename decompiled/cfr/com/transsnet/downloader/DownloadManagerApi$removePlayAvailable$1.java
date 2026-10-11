/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class DownloadManagerApi$removePlayAvailable$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isSeries;
    final /* synthetic */ boolean $needNotify;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ String $subjectId;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    int label;
    final /* synthetic */ DownloadManagerApi this$0;

    DownloadManagerApi$removePlayAvailable$1(String string2, DownloadManagerApi downloadManagerApi, boolean bl, String string3, boolean bl2, Continuation continuation) {
        this.$subjectId = string2;
        this.this$0 = downloadManagerApi;
        this.$needNotify = bl;
        this.$resourceId = string3;
        this.$isSeries = bl2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subjectId;
        DownloadManagerApi downloadManagerApi = this.this$0;
        boolean bl = this.$needNotify;
        String string3 = this.$resourceId;
        boolean bl2 = this.$isSeries;
        object = new DownloadManagerApi$removePlayAvailable$1(string2, downloadManagerApi, bl, string3, bl2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerApi$removePlayAvailable$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerApi$removePlayAvailable$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        DownloadManagerApi downloadManagerApi;
        String string2;
        Object object2;
        boolean bl;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            bl = this.Z$1;
            n8 = this.Z$0 ? 1 : 0;
            object2 = (String)this.L$2;
            string2 = (String)this.L$1;
            downloadManagerApi = (DownloadManagerApi)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            string2 = this.$subjectId;
            if (string2 == null) {
                return null;
            }
            downloadManagerApi = this.this$0;
            n8 = this.$needNotify ? 1 : 0;
            object = this.$resourceId;
            boolean bl2 = this.$isSeries;
            DownloadEsHelper downloadEsHelper = DownloadEsHelper.m.a();
            this.L$0 = downloadManagerApi;
            this.L$1 = string2;
            this.L$2 = object;
            this.Z$0 = n8;
            this.Z$1 = bl2;
            this.label = n9;
            object2 = downloadEsHelper.o(string2, this);
            if (object2 == object3) {
                return object3;
            }
            bl = bl2;
            Object object4 = object2;
            object2 = object;
            object = object4;
        }
        object = (List)object;
        int n10 = object != null ? object.size() : -1;
        if (n10 > 0) return Unit.a;
        object = DownloadManagerApi.x(downloadManagerApi);
        object.remove(string2);
        if (n8 == 0) return Unit.a;
        n8 = 0;
        object = new AddToDownloadEvent(string2, (String)object2, false, bl);
        object3 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string3 = AddToDownloadEvent.class.getName();
        object2 = "getName(...)";
        Intrinsics.g(string3, (String)object2);
        long l8 = 0L;
        ((FlowEventBus)object3).postEvent(string3, object, l8);
        return Unit.a;
    }
}

