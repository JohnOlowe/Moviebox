package com.transsion.search.fragment.result;

import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.net.dns.or.CacheIpPool;
import com.transsion.search.bean.SearchList;
import com.transsion.search.bean.SearchResultEntity;
import com.transsion.search.net.RequestSearchResultEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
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
import lg.a;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import yq.g;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.search.fragment.result.SearchResultViewModel$requestSearchResult$1", f = "SearchResultViewModel.kt", l = {56}, m = "invokeSuspend")
/* compiled from: source */
final class SearchResultViewModel$requestSearchResult$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isLoadMore;
    final /* synthetic */ String $keyword;
    final /* synthetic */ String $tabId;
    private /* synthetic */ Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ SearchResultViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SearchResultViewModel$requestSearchResult$1(SearchResultViewModel searchResultViewModel, String str, String str2, boolean z10, Continuation<? super SearchResultViewModel$requestSearchResult$1> continuation) {
        super(2, continuation);
        this.this$0 = searchResultViewModel;
        this.$keyword = str;
        this.$tabId = str2;
        this.$isLoadMore = z10;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SearchResultViewModel$requestSearchResult$1 searchResultViewModel$requestSearchResult$1 = new SearchResultViewModel$requestSearchResult$1(this.this$0, this.$keyword, this.$tabId, this.$isLoadMore, continuation);
        searchResultViewModel$requestSearchResult$1.L$0 = obj;
        return searchResultViewModel$requestSearchResult$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        SearchResultViewModel searchResultViewModel;
        boolean z10;
        List<SearchList> list;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            RequestSearchResultEntity requestSearchResultEntity = new RequestSearchResultEntity(this.this$0.f60924f, 10, this.$keyword);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("page", (Number) Boxing.d(requestSearchResultEntity.getPage()));
            jsonObject.addProperty("perPage", (Number) Boxing.d(requestSearchResultEntity.getPerPage()));
            jsonObject.addProperty("keyword", requestSearchResultEntity.getKeyword());
            String str = this.$tabId;
            if (!(str == null || str.length() == 0)) {
                jsonObject.addProperty("tabId", this.$tabId);
            }
            RequestBody.Companion companion = RequestBody.Companion;
            String jsonElement = jsonObject.toString();
            Intrinsics.g(jsonElement, "toString(...)");
            RequestBody create = companion.create(jsonElement, MediaType.Companion.parse("application/json"));
            searchResultViewModel = this.this$0;
            boolean z11 = this.$isLoadMore;
            Result.Companion companion2 = Result.Companion;
            g f12 = searchResultViewModel.l();
            String l11 = CacheIpPool.f1506a.l();
            this.L$0 = searchResultViewModel;
            this.Z$0 = z11;
            this.label = 1;
            obj = f12.c(l11, create, this);
            if (obj == f11) {
                return f11;
            }
            z10 = z11;
        } else if (i11 == 1) {
            z10 = this.Z$0;
            searchResultViewModel = (SearchResultViewModel) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        SearchResultEntity searchResultEntity = (SearchResultEntity) baseDto.getData();
        if (searchResultEntity != null) {
            SearchResultEntity searchResultEntity2 = (SearchResultEntity) baseDto.getData();
            if (searchResultEntity2 != null) {
                list = searchResultEntity2.getResults();
            } else {
                list = null;
            }
            searchResultEntity.setConvertData(searchResultViewModel.h(list));
        }
        if (z10) {
            searchResultViewModel.j().n(baseDto.getData());
        } else {
            searchResultViewModel.k().n(baseDto.getData());
        }
        int e11 = searchResultViewModel.f60924f;
        searchResultViewModel.f60924f = 1 + e11;
        obj2 = Result.m1constructorimpl(Boxing.d(e11));
        SearchResultViewModel searchResultViewModel2 = this.this$0;
        Throwable r11 = Result.m4exceptionOrNullimpl(obj2);
        if (r11 != null) {
            searchResultViewModel2.k().n((Object) null);
            a.C0299a.l(a.f27369a, "SearchResultViewModel", "requestSearchResult error: " + r11.getMessage(), false, 4, (Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SearchResultViewModel$requestSearchResult$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
