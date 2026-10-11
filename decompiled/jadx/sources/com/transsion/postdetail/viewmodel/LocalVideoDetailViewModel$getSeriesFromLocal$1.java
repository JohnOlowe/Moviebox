package com.transsion.postdetail.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel$getSeriesFromLocal$1", f = "LocalVideoDetailViewModel.kt", l = {44}, m = "invokeSuspend")
/* compiled from: source */
final class LocalVideoDetailViewModel$getSeriesFromLocal$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadBean $curBean;
    int label;
    final /* synthetic */ LocalVideoDetailViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocalVideoDetailViewModel$getSeriesFromLocal$1(DownloadBean downloadBean, LocalVideoDetailViewModel localVideoDetailViewModel, Continuation<? super LocalVideoDetailViewModel$getSeriesFromLocal$1> continuation) {
        super(2, continuation);
        this.$curBean = downloadBean;
        this.this$0 = localVideoDetailViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalVideoDetailViewModel$getSeriesFromLocal$1(this.$curBean, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        int i11;
        String str;
        String str2;
        Object f11 = IntrinsicsKt.f();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.b(obj);
            DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
            DownloadBean downloadBean = this.$curBean;
            if (downloadBean == null || (str2 = downloadBean.getSubjectId()) == null) {
                str2 = "";
            }
            this.label = 1;
            obj = a11.H(str2, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i12 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            LocalVideoDetailViewModel localVideoDetailViewModel = this.this$0;
            DownloadBean downloadBean2 = this.$curBean;
            int i13 = 0;
            for (Object next : list) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.u();
                }
                DownloadBean downloadBean3 = (DownloadBean) next;
                a.C0299a aVar = a.f27369a;
                String c11 = localVideoDetailViewModel.f59088a;
                int epse = downloadBean3.getEpse();
                if (downloadBean2 != null) {
                    i11 = downloadBean2.getEpse();
                } else {
                    i11 = -1;
                }
                a.C0299a.f(aVar, c11, "on get series, episode = " + epse + ", cur epse = " + i11 + ", index = " + i13, false, 4, (Object) null);
                if (downloadBean3.isSeries()) {
                    if (downloadBean2 != null) {
                        str = downloadBean2.getResourceId();
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.c(str, downloadBean3.getResourceId())) {
                        downloadBean3.setPlaying(false);
                    }
                    arrayList.add(downloadBean3);
                }
                i13 = i14;
            }
        }
        this.this$0.i().n(arrayList);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LocalVideoDetailViewModel$getSeriesFromLocal$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
