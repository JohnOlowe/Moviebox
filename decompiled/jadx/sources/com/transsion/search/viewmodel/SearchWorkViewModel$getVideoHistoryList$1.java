package com.transsion.search.viewmodel;

import android.text.TextUtils;
import android.util.Log;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.search.viewmodel.SearchWorkViewModel$getVideoHistoryList$1", f = "SearchWorkViewModel.kt", l = {44}, m = "invokeSuspend")
/* compiled from: source */
final class SearchWorkViewModel$getVideoHistoryList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefreshAll;
    int label;
    final /* synthetic */ SearchWorkViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SearchWorkViewModel$getVideoHistoryList$1(boolean z10, SearchWorkViewModel searchWorkViewModel, Continuation<? super SearchWorkViewModel$getVideoHistoryList$1> continuation) {
        super(2, continuation);
        this.$isRefreshAll = z10;
        this.this$0 = searchWorkViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchWorkViewModel$getVideoHistoryList$1(this.$isRefreshAll, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            if (this.$isRefreshAll) {
                this.this$0.m(0);
                this.this$0.f61054a = true;
                this.this$0.f61056c.clear();
            }
            VideoDetailPlayDao e11 = this.this$0.j();
            int i12 = this.this$0.i();
            int d11 = this.this$0.f61059f;
            this.label = 1;
            obj = e11.d(i12, d11, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        Collection collection = list;
        if (collection == null || collection.isEmpty() || list.size() < this.this$0.f61059f) {
            this.this$0.f61054a = false;
        }
        Integer num = null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object next : list) {
                if (TextUtils.isDigitsOnly(((VideoDetailPlayBean) next).getId())) {
                    arrayList.add(next);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            num = Boxing.d(arrayList.size());
        }
        Log.e("SearchWork", "获取视频播放记录 数量： " + num + "，hasMore:" + this.this$0.g());
        if (arrayList == null) {
            return Unit.f74408a;
        }
        this.this$0.f61056c.addAll(arrayList);
        SearchWorkViewModel searchWorkViewModel = this.this$0;
        searchWorkViewModel.m(searchWorkViewModel.i() + arrayList.size());
        this.this$0.h().n(CollectionsKt.U0(this.this$0.f61056c));
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SearchWorkViewModel$getVideoHistoryList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
