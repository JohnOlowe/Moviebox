package com.transsnet.downloader.util;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.transfer.impl.entity.FileData;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.util.DownloadTransferUtils$getTransferDataList$2$1", f = "DownloadTransferUtils.kt", l = {82}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadTransferUtils$getTransferDataList$2$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<List<FileData>, Unit> $callback;
    final /* synthetic */ int $coverWidth;
    final /* synthetic */ Map<String, String> $pathMap;
    final /* synthetic */ List<DownloadBean> $selectedList;
    int label;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsnet.downloader.util.DownloadTransferUtils$getTransferDataList$2$1$2", f = "DownloadTransferUtils.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsnet.downloader.util.DownloadTransferUtils$getTransferDataList$2$1$2  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(function1, arrayList, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                a.C0299a.f(a.f27369a, TransferBottomToolsView.TAG, "getTransferDataList-----3", false, 4, (Object) null);
                function1.invoke(arrayList);
                return Unit.f74408a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadTransferUtils$getTransferDataList$2$1(List<DownloadBean> list, Map<String, String> map, int i11, Function1<? super List<FileData>, Unit> function1, Continuation<? super DownloadTransferUtils$getTransferDataList$2$1> continuation) {
        super(2, continuation);
        this.$selectedList = list;
        this.$pathMap = map;
        this.$coverWidth = i11;
        this.$callback = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadTransferUtils$getTransferDataList$2$1(this.$selectedList, this.$pathMap, this.$coverWidth, this.$callback, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            final ArrayList arrayList = new ArrayList();
            Map<String, String> map = this.$pathMap;
            int i12 = this.$coverWidth;
            for (DownloadBean downloadBean : this.$selectedList) {
                if (downloadBean.isSeriesCollection()) {
                    for (DownloadBean downloadBean2 : downloadBean.getSeriesList()) {
                        if (downloadBean2.isCheck()) {
                            DownloadTransferUtils downloadTransferUtils = DownloadTransferUtils.f71875a;
                            arrayList.add(downloadTransferUtils.h(downloadTransferUtils.d(map, i12, downloadBean), downloadBean2));
                        }
                    }
                } else {
                    DownloadTransferUtils downloadTransferUtils2 = DownloadTransferUtils.f71875a;
                    Boxing.a(arrayList.add(downloadTransferUtils2.h(downloadTransferUtils2.d(map, i12, downloadBean), downloadBean)));
                }
            }
            a2 c11 = y0.c();
            final Function1<List<FileData>, Unit> function1 = this.$callback;
            AnonymousClass2 r32 = new AnonymousClass2((Continuation<? super AnonymousClass2>) null);
            this.label = 1;
            if (i.g(c11, r32, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadTransferUtils$getTransferDataList$2$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
