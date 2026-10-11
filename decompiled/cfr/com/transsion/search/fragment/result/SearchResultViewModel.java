/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.SearchList;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.result.ResultType;
import com.transsion.search.fragment.result.ResultWrapData;
import com.transsion.search.fragment.result.SearchResultViewModel$a;
import com.transsion.search.fragment.result.SearchResultViewModel$requestSearchResult$1;
import com.transsion.search.fragment.result.p;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import qz.a;
import yq.g;
import zg.c;

public final class SearchResultViewModel
extends b {
    private final Lazy b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private int f;

    public SearchResultViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new p();
        this.b = object = LazyKt.b((Function0)object);
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        this.f = 1;
    }

    public static /* synthetic */ g c() {
        return SearchResultViewModel.q();
    }

    public static final /* synthetic */ List d(SearchResultViewModel searchResultViewModel, List list2) {
        return searchResultViewModel.h(list2);
    }

    public static final /* synthetic */ int e(SearchResultViewModel searchResultViewModel) {
        return searchResultViewModel.f;
    }

    public static final /* synthetic */ g f(SearchResultViewModel searchResultViewModel) {
        return searchResultViewModel.l();
    }

    public static final /* synthetic */ void g(SearchResultViewModel searchResultViewModel, int n8) {
        searchResultViewModel.f = n8;
    }

    private final List h(List object) {
        boolean bl;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object2 = object;
        object2 = (Collection)object;
        if (object2 != null && !(bl = object2.isEmpty())) {
            object = object.iterator();
            while (bl = object.hasNext()) {
                boolean bl2;
                Object object3;
                String string2;
                Group group;
                Staff staff;
                Object object4;
                ResultType resultType;
                int n8;
                int n9;
                Object object5;
                Object object6;
                int n10;
                object2 = (SearchList)object.next();
                Object object7 = ((SearchList)object2).getTitle();
                if (object7 != null && (n10 = object7.length()) != 0) {
                    object6 = ResultType.TITLE;
                    object5 = ((SearchList)object2).getTitle();
                    n9 = 94;
                    n8 = 0;
                    resultType = null;
                    object4 = null;
                    staff = null;
                    group = null;
                    string2 = null;
                    object3 = object7;
                    object7 = new ResultWrapData((ResultType)((Object)object6), null, null, null, null, (String)object5, null, n9, null);
                    arrayList.add(object7);
                }
                if ((object7 = ((SearchList)object2).getSubjects()) != null) {
                    object7 = ((Iterable)object7).iterator();
                    while (bl2 = object7.hasNext()) {
                        object4 = object3 = object7.next();
                        object4 = (Subject)object3;
                        resultType = ResultType.SUBJECT;
                        n8 = 124;
                        staff = null;
                        group = null;
                        object5 = null;
                        string2 = null;
                        n9 = 0;
                        object6 = object3;
                        object3 = new Object(resultType, (Subject)object4, null, null, null, null, null, n8, null);
                        arrayList.add(object3);
                    }
                }
                if ((object7 = ((SearchList)object2).getStaffs()) != null) {
                    object7 = ((Iterable)object7).iterator();
                    while (bl2 = object7.hasNext()) {
                        object3 = object7.next();
                        staff = (Staff)object3;
                        staff = (Staff)object3;
                        resultType = ResultType.STAFF;
                        n8 = 122;
                        object4 = null;
                        group = null;
                        object5 = null;
                        string2 = null;
                        n9 = 0;
                        object6 = object3;
                        object3 = new Object(resultType, null, staff, null, null, null, null, n8, null);
                        arrayList.add(object3);
                    }
                }
                if ((object7 = ((SearchList)object2).getGroups()) != null) {
                    object7 = ((Iterable)object7).iterator();
                    while (bl2 = object7.hasNext()) {
                        object3 = object7.next();
                        group = (Group)object3;
                        group = (Group)object3;
                        resultType = ResultType.GROUP;
                        n8 = 118;
                        object4 = null;
                        staff = null;
                        object5 = null;
                        string2 = null;
                        n9 = 0;
                        object6 = object3;
                        object3 = new Object(resultType, null, null, group, null, null, null, n8, null);
                        arrayList.add(object3);
                    }
                }
                if ((object7 = ((SearchList)object2).getVerticalRanks()) != null) {
                    object7 = ((Iterable)object7).iterator();
                    while (bl2 = object7.hasNext()) {
                        object3 = object7.next();
                        object5 = object3;
                        object5 = (VerticalRank)object3;
                        resultType = ResultType.VERTICAL_RANK;
                        n8 = 110;
                        object4 = null;
                        staff = null;
                        group = null;
                        string2 = null;
                        n9 = 0;
                        object6 = object3;
                        object3 = new Object(resultType, null, null, null, (VerticalRank)object5, null, null, n8, null);
                        arrayList.add(object3);
                    }
                }
                if ((n10 = (int)(Intrinsics.c(object7 = ((SearchList)object2).getShowMore(), object3 = Boolean.TRUE) ? 1 : 0)) == 0) continue;
                object6 = ResultType.MORE;
                string2 = ((SearchList)object2).getMoreTabId();
                n9 = 62;
                n8 = 0;
                resultType = null;
                object4 = null;
                staff = null;
                group = null;
                object5 = null;
                object3 = object7;
                object7 = new ResultWrapData((ResultType)((Object)object6), null, null, null, null, null, string2, n9, null);
                arrayList.add(object7);
            }
        }
        return arrayList;
    }

    private final g l() {
        return (g)this.b.getValue();
    }

    public static /* synthetic */ void n(SearchResultViewModel searchResultViewModel, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        searchResultViewModel.m(string2, bl);
    }

    public static /* synthetic */ void p(SearchResultViewModel searchResultViewModel, String string2, String string3, boolean bl, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string3 = null;
        }
        if ((n8 &= 4) != 0) {
            bl = false;
        }
        searchResultViewModel.o(string2, string3, bl);
    }

    private static final g q() {
        return (g)zg.c.e.a().h(g.class);
    }

    public final b0 i() {
        return this.e;
    }

    public final b0 j() {
        return this.d;
    }

    public final b0 k() {
        return this.c;
    }

    public final void m(String object, boolean bl) {
        Intrinsics.h(object, "keyword");
        Object object2 = new JsonObject();
        ((JsonObject)object2).addProperty("q", (String)object);
        object = bl;
        ((JsonObject)object2).addProperty("before", (Boolean)object);
        object = RequestBody.Companion;
        Object object3 = ((JsonElement)object2).toString();
        Intrinsics.g(object3, "toString(...)");
        object2 = MediaType.Companion.parse("application/json");
        object = ((RequestBody$Companion)object).create((String)object3, (MediaType)object2);
        object3 = this.l();
        object2 = vg.a.a.a();
        object = object3.f((String)object2, (RequestBody)object);
        object3 = a.c();
        object = ((j)object).E((Scheduler)object3);
        object3 = new SearchResultViewModel$a(this);
        ((j)object).subscribe((o)object3);
    }

    public final void o(String string2, String string3, boolean bl) {
        Intrinsics.h(string2, "keyword");
        n0 n02 = u0.a(this);
        SearchResultViewModel$requestSearchResult$1 searchResultViewModel$requestSearchResult$1 = new SearchResultViewModel$requestSearchResult$1(this, string2, string3, bl, null);
        i.d(n02, null, null, searchResultViewModel$requestSearchResult$1, 3, null);
    }

    public final void r(int n8) {
        this.f = n8;
    }
}

