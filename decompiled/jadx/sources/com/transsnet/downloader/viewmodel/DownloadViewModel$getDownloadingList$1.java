package com.transsnet.downloader.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
@DebugMetadata(c = "com.transsnet.downloader.viewmodel.DownloadViewModel$getDownloadingList$1", f = "DownloadViewModel.kt", l = {197}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadViewModel$getDownloadingList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DownloadViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadViewModel$getDownloadingList$1(DownloadViewModel downloadViewModel, Continuation<? super DownloadViewModel$getDownloadingList$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadViewModel$getDownloadingList$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
            this.label = 1;
            obj = a11.C(this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        ArrayList arrayList = new ArrayList();
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            Iterator it = list.iterator();
            int i12 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i12 = -1;
                    break;
                }
                DownloadBean downloadBean = (DownloadBean) it.next();
                if (downloadBean.isDownloading() && !downloadBean.isPreDownload()) {
                    break;
                }
                i12++;
            }
            if (i12 > 0) {
                Collections.swap(list, i12, 0);
            }
            arrayList.addAll(list);
        }
        a.C0299a aVar = a.f27369a;
        String y10 = this.this$0.f71999a;
        Intrinsics.g(y10, "access$getTAG$p(...)");
        a.C0299a.f(aVar, y10, "getDownloadingList, size = " + arrayList.size(), false, 4, (Object) null);
        this.this$0.f72013o.n(arrayList);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadViewModel$getDownloadingList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
