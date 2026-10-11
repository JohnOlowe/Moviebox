/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import android.util.Log;
import androidx.lifecycle.b0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.search_pugc.bean.SecondTab;
import com.transsion.search_pugc.fragment.result.SearchResultViewModel;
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
import okhttp3.MediaType;
import okhttp3.MediaType$Companion;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import vg.a;
import vg.a$a;

final class SearchResultViewModel$requestUGCSearchResult$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isLoadMore;
    final /* synthetic */ String $keyword;
    final /* synthetic */ String $pageFrom;
    final /* synthetic */ SecondTab $secondTab;
    final /* synthetic */ String $tabId;
    private /* synthetic */ Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ SearchResultViewModel this$0;

    SearchResultViewModel$requestUGCSearchResult$1(SearchResultViewModel searchResultViewModel, String string2, String string3, String string4, SecondTab secondTab, boolean bl, Continuation continuation) {
        this.this$0 = searchResultViewModel;
        this.$keyword = string2;
        this.$pageFrom = string3;
        this.$tabId = string4;
        this.$secondTab = secondTab;
        this.$isLoadMore = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SearchResultViewModel searchResultViewModel = this.this$0;
        String string2 = this.$keyword;
        String string3 = this.$pageFrom;
        String string4 = this.$tabId;
        SecondTab secondTab = this.$secondTab;
        boolean bl = this.$isLoadMore;
        SearchResultViewModel$requestUGCSearchResult$1 searchResultViewModel$requestUGCSearchResult$1 = new SearchResultViewModel$requestUGCSearchResult$1(searchResultViewModel, string2, string3, string4, secondTab, bl, continuation);
        searchResultViewModel$requestUGCSearchResult$1.L$0 = object;
        return searchResultViewModel$requestUGCSearchResult$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SearchResultViewModel$requestUGCSearchResult$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SearchResultViewModel$requestUGCSearchResult$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        int n8;
        Object object3;
        int n9;
        block15: {
            int n10;
            block14: {
                int n11;
                block16: {
                    n9 = 1;
                    object3 = IntrinsicsKt.f();
                    n8 = this.label;
                    if (n8 != 0) {
                        if (n8 != n9) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        n10 = this.Z$0;
                        object2 = (SearchResultViewModel)this.L$0;
                        try {
                            ResultKt.b(object);
                            break block14;
                        }
                        finally {
                            break block15;
                        }
                    }
                    ResultKt.b(object);
                    object = (n0)this.L$0;
                    object = new JsonObject();
                    object2 = this.this$0;
                    Object object4 = this.$keyword;
                    Object object5 = this.$pageFrom;
                    Object object6 = this.$tabId;
                    SecondTab secondTab = this.$secondTab;
                    Object object7 = Boxing.d(SearchResultViewModel.d((SearchResultViewModel)object2));
                    ((JsonObject)object).addProperty("page", (Number)object7);
                    int n12 = 20;
                    object7 = Boxing.d(n12);
                    String string2 = "perPage";
                    ((JsonObject)object).addProperty(string2, (Number)object7);
                    object7 = "keyword";
                    ((JsonObject)object).addProperty((String)object7, (String)object4);
                    object4 = "pageFrom";
                    ((JsonObject)object).addProperty((String)object4, (String)object5);
                    if (object6 != null && (n11 = object6.length()) != 0) {
                        object4 = "tabId";
                        ((JsonObject)object).addProperty((String)object4, (String)object6);
                    }
                    if ((object4 = ((SearchResultViewModel)object2).g()) != null && (n11 = object4.length()) != 0) {
                        object4 = "ugcVideoId";
                        object2 = ((SearchResultViewModel)object2).g();
                        ((JsonObject)object).addProperty((String)object4, (String)object2);
                    }
                    if (secondTab != null) {
                        object2 = new JsonObject();
                        object5 = secondTab.getTagType();
                        ((JsonObject)object2).addProperty("tagType", (String)object5);
                        object5 = secondTab.getTagValue();
                        ((JsonObject)object2).addProperty("tagValue", (String)object5);
                        object4 = "secondTab";
                        ((JsonObject)object).add((String)object4, (JsonElement)object2);
                    }
                    object2 = RequestBody.Companion;
                    object = ((JsonElement)object).toString();
                    Intrinsics.g(object, "toString(...)");
                    object4 = MediaType.Companion;
                    object5 = "application/json";
                    object4 = ((MediaType$Companion)object4).parse((String)object5);
                    object = ((RequestBody$Companion)object2).create((String)object, (MediaType)object4);
                    object2 = this.this$0;
                    n11 = this.$isLoadMore ? 1 : 0;
                    try {
                        object5 = Result.Companion;
                        object5 = SearchResultViewModel.e((SearchResultViewModel)object2);
                        object6 = a.a;
                        object6 = ((a$a)object6).a();
                        this.L$0 = object2;
                        this.Z$0 = n11;
                        this.label = n9;
                        object = object5.b((String)object6, (RequestBody)object, this);
                        if (object != object3) break block16;
                        return object3;
                    }
                    catch (Throwable throwable2) {}
                }
                n10 = n11;
            }
            object = (BaseDto)object;
            if (n10 != 0) {
                object3 = ((SearchResultViewModel)object2).k();
                object = ((BaseDto)object).getData();
                ((b0)object3).n(object);
            } else {
                object3 = ((SearchResultViewModel)object2).l();
                object = ((BaseDto)object).getData();
                ((b0)object3).n(object);
            }
            int n13 = SearchResultViewModel.d((SearchResultViewModel)object2);
            SearchResultViewModel.f((SearchResultViewModel)object2, n9 += n13);
            object = Boxing.d(n13);
            return Result.constructor-impl(object);
        }
        Object object8 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        n9 = this.$isLoadMore ? 1 : 0;
        object3 = this.this$0;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) return Unit.a;
        n8 = 0;
        object2 = null;
        if (n9 != 0) {
            object8 = ((SearchResultViewModel)object3).k();
            ((b0)object8).n(null);
        } else {
            object8 = ((SearchResultViewModel)object3).l();
            ((b0)object8).n(null);
        }
        object8 = ((Throwable)object).getMessage();
        object3 = new StringBuilder();
        object2 = "getUGCSearchResult error: ";
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append((String)object8);
        object8 = ((StringBuilder)object3).toString();
        object3 = "SearchResultViewModel";
        Log.e((String)object3, (String)object8, (Throwable)object);
        return Unit.a;
    }
}

