package com.transsion.search.fragment.result;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.google.gson.JsonObject;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.model.PostEntity;
import com.transsion.search.bean.SearchList;
import com.transsion.search.bean.VerticalRank;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import yq.g;
import zg.c;

/* compiled from: source */
public final class SearchResultViewModel extends b {

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f60920b = LazyKt.b(new p());

    /* renamed from: c  reason: collision with root package name */
    private final b0 f60921c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f60922d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f60923e = new b0();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f60924f = 1;

    /* compiled from: source */
    public static final class a extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SearchResultViewModel f60925d;

        a(SearchResultViewModel searchResultViewModel) {
            this.f60925d = searchResultViewModel;
        }

        public void a(String str, String str2) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "search", "SearchValuesFragment --> postRequestResource --> failed to post request resources " + str2, false, 4, (Object) null);
            this.f60925d.i().n((Object) null);
        }

        /* renamed from: e */
        public void c(PostEntity postEntity) {
            if (postEntity != null) {
                this.f60925d.i().n(postEntity);
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SearchResultViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public final List h(List list) {
        ArrayList arrayList = new ArrayList();
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SearchList searchList = (SearchList) it.next();
                String title = searchList.getTitle();
                if (!(title == null || title.length() == 0)) {
                    arrayList.add(new ResultWrapData(ResultType.TITLE, (Subject) null, (Staff) null, (Group) null, (VerticalRank) null, searchList.getTitle(), (String) null, 94, (DefaultConstructorMarker) null));
                }
                List<Subject> subjects = searchList.getSubjects();
                if (subjects != null) {
                    for (Subject resultWrapData : subjects) {
                        arrayList.add(new ResultWrapData(ResultType.SUBJECT, resultWrapData, (Staff) null, (Group) null, (VerticalRank) null, (String) null, (String) null, Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, (DefaultConstructorMarker) null));
                    }
                }
                List<Staff> staffs = searchList.getStaffs();
                if (staffs != null) {
                    for (Staff resultWrapData2 : staffs) {
                        arrayList.add(new ResultWrapData(ResultType.STAFF, (Subject) null, resultWrapData2, (Group) null, (VerticalRank) null, (String) null, (String) null, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, (DefaultConstructorMarker) null));
                    }
                }
                List<Group> groups = searchList.getGroups();
                if (groups != null) {
                    for (Group resultWrapData3 : groups) {
                        arrayList.add(new ResultWrapData(ResultType.GROUP, (Subject) null, (Staff) null, resultWrapData3, (VerticalRank) null, (String) null, (String) null, Sdk$SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, (DefaultConstructorMarker) null));
                    }
                }
                List<VerticalRank> verticalRanks = searchList.getVerticalRanks();
                if (verticalRanks != null) {
                    for (VerticalRank resultWrapData4 : verticalRanks) {
                        arrayList.add(new ResultWrapData(ResultType.VERTICAL_RANK, (Subject) null, (Staff) null, (Group) null, resultWrapData4, (String) null, (String) null, 110, (DefaultConstructorMarker) null));
                    }
                }
                if (Intrinsics.c(searchList.getShowMore(), Boolean.TRUE)) {
                    arrayList.add(new ResultWrapData(ResultType.MORE, (Subject) null, (Staff) null, (Group) null, (VerticalRank) null, (String) null, searchList.getMoreTabId(), 62, (DefaultConstructorMarker) null));
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final g l() {
        return (g) this.f60920b.getValue();
    }

    public static /* synthetic */ void n(SearchResultViewModel searchResultViewModel, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        searchResultViewModel.m(str, z10);
    }

    public static /* synthetic */ void p(SearchResultViewModel searchResultViewModel, String str, String str2, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        searchResultViewModel.o(str, str2, z10);
    }

    /* access modifiers changed from: private */
    public static final g q() {
        return (g) c.f2522e.a().h(g.class);
    }

    public final b0 i() {
        return this.f60923e;
    }

    public final b0 j() {
        return this.f60922d;
    }

    public final b0 k() {
        return this.f60921c;
    }

    public final void m(String str, boolean z10) {
        Intrinsics.h(str, "keyword");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(CampaignEx.JSON_KEY_AD_Q, str);
        jsonObject.addProperty("before", Boolean.valueOf(z10));
        RequestBody.Companion companion = RequestBody.Companion;
        String jsonElement = jsonObject.toString();
        Intrinsics.g(jsonElement, "toString(...)");
        l().f(vg.a.f27554a.a(), companion.create(jsonElement, MediaType.Companion.parse("application/json"))).E(qz.a.c()).subscribe(new a(this));
    }

    public final void o(String str, String str2, boolean z10) {
        Intrinsics.h(str, "keyword");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new SearchResultViewModel$requestSearchResult$1(this, str, str2, z10, (Continuation<? super SearchResultViewModel$requestSearchResult$1>) null), 3, (Object) null);
    }

    public final void r(int i11) {
        this.f60924f = i11;
    }
}
