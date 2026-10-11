package com.transsion.home.viewmodel;

import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.FilmListRequest;
import com.transsion.home.bean.FilmListResponse;
import com.transsion.home.bean.UgcGenreTopRespGenreItem;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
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
import ol.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.viewmodel.UGCFilmListViewModel$getFilmList$1", f = "UGCFilmListViewModel.kt", l = {127}, m = "invokeSuspend")
/* compiled from: source */
final class UGCFilmListViewModel$getFilmList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $currentPage;
    int label;
    final /* synthetic */ UGCFilmListViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCFilmListViewModel$getFilmList$1(UGCFilmListViewModel uGCFilmListViewModel, int i11, Continuation<? super UGCFilmListViewModel$getFilmList$1> continuation) {
        super(2, continuation);
        this.this$0 = uGCFilmListViewModel;
        this.$currentPage = i11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCFilmListViewModel$getFilmList$1(this.this$0, this.$currentPage, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Pager pager;
        List<UgcGenreTopRespGenreItem> list;
        Boolean bool;
        String str;
        String str2;
        String str3;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            FilmListRequest filmListRequest = new FilmListRequest(this.this$0.f54927c, this.$currentPage, 20);
            String j11 = o.j(filmListRequest);
            a.C0299a.f(a.f27369a, "FilmListViewModel", "getFilmList: request params=" + j11, false, 4, (Object) null);
            b f12 = this.this$0.f54926b;
            String a11 = vg.a.f27554a.a();
            String type = filmListRequest.getType();
            int page = filmListRequest.getPage();
            int perPage = filmListRequest.getPerPage();
            this.label = 1;
            obj = f12.b(a11, type, page, perPage, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Exception e11) {
                e11.printStackTrace();
                a.f27369a.i("FilmListViewModel", "getFilmList exception: " + e11.getMessage(), true);
                this.this$0.k().n((Object) null);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "FilmListViewModel", "getFilmList: response code=" + baseDto.getCode() + ", msg=" + baseDto.getMsg(), false, 4, (Object) null);
        if (!Intrinsics.c(baseDto.getCode(), "0") || baseDto.getData() == null) {
            this.this$0.k().n((Object) null);
            a.C0299a.l(aVar, "FilmListViewModel", "getFilmList failed: code=" + baseDto.getCode() + ", msg=" + baseDto.getMsg(), false, 4, (Object) null);
            return Unit.f74408a;
        }
        FilmListResponse filmListResponse = (FilmListResponse) baseDto.getData();
        UGCFilmListViewModel uGCFilmListViewModel = this.this$0;
        if (filmListResponse != null) {
            pager = filmListResponse.getPager();
        } else {
            pager = null;
        }
        uGCFilmListViewModel.f54929e = pager;
        if (filmListResponse == null || (list = filmListResponse.getItems()) == null) {
            list = CollectionsKt.l();
        }
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            UGCContent ugcContent = ((UgcGenreTopRespGenreItem) next).getUgcContent();
            if (ugcContent != null) {
                str3 = ugcContent.getTopicType();
            } else {
                str3 = null;
            }
            if (Intrinsics.c(str3, "UGC_VIDEO") && ugcContent.getVideo() != null) {
                arrayList.add(next);
            }
        }
        a.C0299a aVar2 = a.f27369a;
        int size = arrayList.size();
        Pager e12 = this.this$0.f54929e;
        if (e12 != null) {
            bool = e12.getHasMore();
        } else {
            bool = null;
        }
        Pager e13 = this.this$0.f54929e;
        if (e13 != null) {
            str = e13.getNextPage();
        } else {
            str = null;
        }
        a.C0299a.f(aVar2, "FilmListViewModel", "getFilmList success, size=" + size + ", hasMore=" + bool + ", nextPage=" + str, false, 4, (Object) null);
        this.this$0.k().n(arrayList);
        if (filmListResponse != null) {
            str2 = filmListResponse.getDesc();
        } else {
            str2 = null;
        }
        if (!this.this$0.f54933i && this.$currentPage == 1 && str2 != null) {
            if (str2.length() != 0) {
                a.C0299a.f(aVar2, "FilmListViewModel", "getFilmList: emit title desc='" + str2 + "' for first load", false, 4, (Object) null);
                this.this$0.j().n(str2);
                this.this$0.f54933i = true;
            }
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCFilmListViewModel$getFilmList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
