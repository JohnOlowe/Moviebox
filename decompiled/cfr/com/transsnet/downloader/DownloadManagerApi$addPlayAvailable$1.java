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

final class DownloadManagerApi$addPlayAvailable$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $needNotify;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ int $totalEpisode;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    final /* synthetic */ DownloadManagerApi this$0;

    DownloadManagerApi$addPlayAvailable$1(String string2, int n8, DownloadManagerApi downloadManagerApi, boolean bl, String string3, Continuation continuation) {
        this.$subjectId = string2;
        this.$totalEpisode = n8;
        this.this$0 = downloadManagerApi;
        this.$needNotify = bl;
        this.$resourceId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subjectId;
        int n8 = this.$totalEpisode;
        DownloadManagerApi downloadManagerApi = this.this$0;
        boolean bl = this.$needNotify;
        String string3 = this.$resourceId;
        object = new DownloadManagerApi$addPlayAvailable$1(string2, n8, downloadManagerApi, bl, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerApi$addPlayAvailable$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerApi$addPlayAvailable$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        void var9_15;
        void var3_6;
        DownloadManagerApi downloadManagerApi;
        String string2;
        String string3;
        boolean bl;
        Object object2 = IntrinsicsKt.f();
        boolean bl2 = this.label;
        boolean bl3 = true;
        if (bl2) {
            if (bl2 != bl3) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            bl = this.Z$0;
            int n8 = this.I$0;
            string3 = (String)this.L$2;
            string2 = (String)this.L$1;
            downloadManagerApi = (DownloadManagerApi)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            string2 = this.$subjectId;
            if (string2 == null) {
                return null;
            }
            int n9 = this.$totalEpisode;
            downloadManagerApi = this.this$0;
            boolean bl4 = this.$needNotify;
            string3 = this.$resourceId;
            Object object3 = DownloadEsHelper.m.a();
            this.L$0 = downloadManagerApi;
            this.L$1 = string2;
            this.L$2 = string3;
            this.I$0 = n9;
            this.Z$0 = bl4;
            this.label = bl3;
            if ((object3 = ((DownloadEsHelper)object3).o(string2, this)) == object2) {
                return object2;
            }
            bl = bl4;
            object = object3;
        }
        object = (List)object;
        if (object != null) {
            int n10 = object.size();
        } else {
            int n11 = -1;
        }
        if (var3_6 > var9_15) return Unit.a;
        object = DownloadManagerApi.y(downloadManagerApi);
        object.add(string2);
        if (!bl) return Unit.a;
        object = new AddToDownloadEvent(string2, string3, bl3, bl3);
        object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string4 = AddToDownloadEvent.class.getName();
        String string5 = "getName(...)";
        Intrinsics.g(string4, string5);
        long l8 = 0L;
        ((FlowEventBus)object2).postEvent(string4, object, l8);
        return Unit.a;
    }
}

