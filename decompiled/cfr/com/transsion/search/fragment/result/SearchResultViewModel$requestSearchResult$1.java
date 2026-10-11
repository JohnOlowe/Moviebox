/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import androidx.lifecycle.b0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.net.dns.or.CacheIpPool;
import com.transsion.search.bean.SearchResultEntity;
import com.transsion.search.fragment.result.SearchResultViewModel;
import com.transsion.search.net.RequestSearchResultEntity;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import okhttp3.MediaType;
import okhttp3.MediaType$Companion;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;

final class SearchResultViewModel$requestSearchResult$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isLoadMore;
    final /* synthetic */ String $keyword;
    final /* synthetic */ String $tabId;
    private /* synthetic */ Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ SearchResultViewModel this$0;

    SearchResultViewModel$requestSearchResult$1(SearchResultViewModel searchResultViewModel, String string2, String string3, boolean bl, Continuation continuation) {
        this.this$0 = searchResultViewModel;
        this.$keyword = string2;
        this.$tabId = string3;
        this.$isLoadMore = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SearchResultViewModel searchResultViewModel = this.this$0;
        String string2 = this.$keyword;
        String string3 = this.$tabId;
        boolean bl = this.$isLoadMore;
        SearchResultViewModel$requestSearchResult$1 searchResultViewModel$requestSearchResult$1 = new SearchResultViewModel$requestSearchResult$1(searchResultViewModel, string2, string3, bl, continuation);
        searchResultViewModel$requestSearchResult$1.L$0 = object;
        return searchResultViewModel$requestSearchResult$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SearchResultViewModel$requestSearchResult$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SearchResultViewModel$requestSearchResult$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        Object object3;
        List list2;
        Object object4;
        block12: {
            int n8;
            Object object5;
            int n9;
            block11: {
                int n10;
                block13: {
                    int n11 = 1;
                    object4 = IntrinsicsKt.f();
                    int n12 = this.label;
                    if (n12 != 0) {
                        if (n12 != n11) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        n9 = this.Z$0;
                        object5 = (SearchResultViewModel)this.L$0;
                        try {
                            ResultKt.b(object);
                            break block11;
                        }
                        finally {
                            break block12;
                        }
                    }
                    ResultKt.b(object);
                    object = (n0)this.L$0;
                    n12 = SearchResultViewModel.e(this.this$0);
                    list2 = this.$keyword;
                    object = new RequestSearchResultEntity(n12, 10, (String)((Object)list2));
                    object5 = new JsonObject();
                    object3 = Boxing.d(((RequestSearchResultEntity)object).getPage());
                    ((JsonObject)object5).addProperty("page", (Number)object3);
                    n10 = ((RequestSearchResultEntity)object).getPerPage();
                    object3 = Boxing.d(n10);
                    list2 = "perPage";
                    ((JsonObject)object5).addProperty((String)((Object)list2), (Number)object3);
                    object3 = "keyword";
                    object = ((RequestSearchResultEntity)object).getKeyword();
                    ((JsonObject)object5).addProperty((String)object3, (String)object);
                    object = this.$tabId;
                    if (object != null && (n8 = object.length()) != 0) {
                        object = "tabId";
                        object3 = this.$tabId;
                        ((JsonObject)object5).addProperty((String)object, (String)object3);
                    }
                    object = RequestBody.Companion;
                    object5 = ((JsonElement)object5).toString();
                    Intrinsics.g(object5, "toString(...)");
                    object3 = MediaType.Companion;
                    list2 = "application/json";
                    object3 = ((MediaType$Companion)object3).parse((String)((Object)list2));
                    object = ((RequestBody$Companion)object).create((String)object5, (MediaType)object3);
                    object5 = this.this$0;
                    n10 = this.$isLoadMore ? 1 : 0;
                    try {
                        list2 = Result.Companion;
                        list2 = SearchResultViewModel.f((SearchResultViewModel)object5);
                        object2 = CacheIpPool.a;
                        object2 = ((CacheIpPool)object2).l();
                        this.L$0 = object5;
                        this.Z$0 = n10;
                        this.label = n11;
                        object = list2.c((String)object2, (RequestBody)object, this);
                        if (object != object4) break block13;
                        return object4;
                    }
                    catch (Throwable throwable2) {}
                }
                n9 = n10;
            }
            object = (BaseDto)object;
            object3 = ((BaseDto)object).getData();
            object3 = (SearchResultEntity)object3;
            if (object3 != null) {
                list2 = ((BaseDto)object).getData();
                list2 = (list2 = (SearchResultEntity)((Object)list2)) != null ? ((SearchResultEntity)((Object)list2)).getResults() : null;
                list2 = SearchResultViewModel.d((SearchResultViewModel)object5, list2);
                ((SearchResultEntity)object3).setConvertData(list2);
            }
            if (n9 != 0) {
                object4 = ((SearchResultViewModel)object5).j();
                object = ((BaseDto)object).getData();
                ((b0)object4).n(object);
            } else {
                object4 = ((SearchResultViewModel)object5).k();
                object = ((BaseDto)object).getData();
                ((b0)object4).n(object);
            }
            n8 = SearchResultViewModel.e((SearchResultViewModel)object5);
            SearchResultViewModel.g((SearchResultViewModel)object5, n11 += n8);
            object = Boxing.d(n8);
            return Result.constructor-impl(object);
        }
        Object object6 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object6 = this.this$0;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) return Unit.a;
        ((SearchResultViewModel)object6).k().n(null);
        object3 = a.a;
        object = ((Throwable)object).getMessage();
        object6 = new StringBuilder();
        object4 = "requestSearchResult error: ";
        ((StringBuilder)object6).append((String)object4);
        ((StringBuilder)object6).append((String)object);
        object2 = ((StringBuilder)object6).toString();
        int n13 = 4;
        list2 = "SearchResultViewModel";
        a$a.l((a$a)object3, (String)((Object)list2), (String)object2, false, n13, null);
        return Unit.a;
    }
}

