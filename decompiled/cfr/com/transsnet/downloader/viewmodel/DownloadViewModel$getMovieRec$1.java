/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import bh.b;
import bh.b$a;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import okhttp3.RequestBody;

final class DownloadViewModel$getMovieRec$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $page;
    final /* synthetic */ int $perPage;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DownloadViewModel this$0;

    DownloadViewModel$getMovieRec$1(DownloadViewModel downloadViewModel, int n8, int n9, Continuation continuation) {
        this.this$0 = downloadViewModel;
        this.$page = n8;
        this.$perPage = n9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadViewModel downloadViewModel = this.this$0;
        int n8 = this.$page;
        int n9 = this.$perPage;
        object = new DownloadViewModel$getMovieRec$1(downloadViewModel, n8, n9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadViewModel$getMovieRec$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadViewModel$getMovieRec$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block28: {
            Object object2;
            Object object3;
            block27: {
                object3 = IntrinsicsKt.f();
                int n8 = this.label;
                int n9 = 1;
                if (n8 != 0) {
                    if (n8 == n9) {
                        object3 = (DownloadViewModel)this.L$1;
                        object2 = (RequestBody)this.L$0;
                        ResultKt.b(object);
                        break block27;
                    }
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = this.this$0;
                DownloadViewModel.C((DownloadViewModel)object, n9 != 0);
                object = new JsonObject();
                object2 = "page";
                int n10 = this.$page;
                Object object4 = Boxing.d(n10);
                ((JsonObject)object).addProperty((String)object2, (Number)object4);
                object2 = "perPage";
                n10 = this.$perPage;
                object4 = Boxing.d(n10);
                ((JsonObject)object).addProperty((String)object2, (Number)object4);
                object2 = b.a;
                object = ((JsonElement)object).toString();
                object4 = "toString(...)";
                Intrinsics.g(object, (String)object4);
                object = ((b$a)object2).a(object);
                if (object == null) break block28;
                object2 = this.this$0;
                object4 = DownloadViewModel.x((DownloadViewModel)object2);
                this.L$0 = object;
                this.L$1 = object2;
                this.label = n9;
                object = object4.l((RequestBody)object, this);
                if (object == object3) {
                    return object3;
                }
                object3 = object2;
            }
            object = (BaseDto)object;
            object2 = ((DownloadViewModel)object3).T();
            ((b0)object2).n(object);
            try {
                DownloadViewModel.C((DownloadViewModel)object3, false);
            }
            catch (Exception exception) {
                object = this.this$0.T();
                object3 = new BaseDto();
                ((b0)object).n(object3);
                object = this.this$0;
                DownloadViewModel.C((DownloadViewModel)object, false);
            }
        }
        return Unit.a;
    }
}

