package com.transsnet.downloader.viewmodel;

import bh.b;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import okhttp3.RequestBody;
import qy.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.viewmodel.DownloadViewModel$getMovieRec$1", f = "DownloadViewModel.kt", l = {49}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadViewModel$getMovieRec$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $page;
    final /* synthetic */ int $perPage;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DownloadViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadViewModel$getMovieRec$1(DownloadViewModel downloadViewModel, int i11, int i12, Continuation<? super DownloadViewModel$getMovieRec$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadViewModel;
        this.$page = i11;
        this.$perPage = i12;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadViewModel$getMovieRec$1(this.this$0, this.$page, this.$perPage, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        DownloadViewModel downloadViewModel;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            this.this$0.f72002d = true;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("page", (Number) Boxing.d(this.$page));
            jsonObject.addProperty("perPage", (Number) Boxing.d(this.$perPage));
            b.a aVar = b.f21719a;
            String jsonElement = jsonObject.toString();
            Intrinsics.g(jsonElement, "toString(...)");
            RequestBody a11 = aVar.a(jsonElement);
            if (a11 != null) {
                DownloadViewModel downloadViewModel2 = this.this$0;
                a x10 = downloadViewModel2.W();
                this.L$0 = a11;
                this.L$1 = downloadViewModel2;
                this.label = 1;
                obj = x10.l(a11, this);
                if (obj == f11) {
                    return f11;
                }
                downloadViewModel = downloadViewModel2;
            }
            return Unit.f74408a;
        } else if (i11 == 1) {
            downloadViewModel = (DownloadViewModel) this.L$1;
            RequestBody requestBody = (RequestBody) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Exception unused) {
                this.this$0.T().n(new BaseDto());
                this.this$0.f72002d = false;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        downloadViewModel.T().n((BaseDto) obj);
        downloadViewModel.f72002d = false;
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadViewModel$getMovieRec$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
