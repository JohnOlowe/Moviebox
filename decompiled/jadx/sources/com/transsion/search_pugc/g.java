package com.transsion.search_pugc;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import androidx.lifecycle.w;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.bean.SearchSuggestItem;
import com.transsion.search_pugc.bean.SearchTab;
import com.transsion.search_pugc.bean.SecondTab;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class g {

    /* renamed from: h  reason: collision with root package name */
    public static final b f61110h = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final Map f61111i = new LinkedHashMap();
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static final Lazy f61112j = LazyKt.b(new f());

    /* renamed from: a  reason: collision with root package name */
    private final u f61113a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f61114b;

    /* renamed from: c  reason: collision with root package name */
    private final String f61115c;

    /* renamed from: d  reason: collision with root package name */
    private String f61116d;

    /* renamed from: e  reason: collision with root package name */
    private final String f61117e;

    /* renamed from: f  reason: collision with root package name */
    private String f61118f;

    /* renamed from: g  reason: collision with root package name */
    private String f61119g;

    /* compiled from: source */
    private static final class a implements u {

        /* renamed from: a  reason: collision with root package name */
        public static final a f61120a;

        /* renamed from: b  reason: collision with root package name */
        private static final w f61121b;

        static {
            a aVar = new a();
            f61120a = aVar;
            f61121b = new w(aVar);
        }

        private a() {
        }

        public Lifecycle getLifecycle() {
            return f61121b;
        }
    }

    /* compiled from: source */
    public static final class b {

        /* compiled from: source */
        public static final class a implements f {
            a() {
            }

            public /* synthetic */ void onCreate(u uVar) {
                e.a(this, uVar);
            }

            public void onDestroy(u uVar) {
                Intrinsics.h(uVar, "owner");
                g.f61111i.remove(uVar);
            }

            public /* synthetic */ void onPause(u uVar) {
                e.c(this, uVar);
            }

            public /* synthetic */ void onResume(u uVar) {
                e.d(this, uVar);
            }

            public /* synthetic */ void onStart(u uVar) {
                e.e(this, uVar);
            }

            public /* synthetic */ void onStop(u uVar) {
                e.f(this, uVar);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final g c() {
            return (g) g.f61112j.getValue();
        }

        public final g a(Context context) {
            g gVar;
            if (context != null) {
                if (context instanceof u) {
                    gVar = g.f61110h.b((u) context);
                } else {
                    gVar = g.f61110h.c();
                }
                if (gVar != null) {
                    return gVar;
                }
            }
            return c();
        }

        public final g b(u uVar) {
            g gVar = (g) g.f61111i.get(uVar);
            if (gVar == null) {
                return c();
            }
            return gVar;
        }

        public final g d(u uVar) {
            Intrinsics.h(uVar, "lifecycleOwner");
            Map c11 = g.f61111i;
            Object obj = c11.get(uVar);
            if (obj == null) {
                obj = new g(uVar, (DefaultConstructorMarker) null);
                uVar.getLifecycle().a(new a());
                c11.put(uVar, obj);
            }
            return (g) obj;
        }

        private b() {
        }
    }

    public /* synthetic */ g(u uVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(uVar);
    }

    /* access modifiers changed from: private */
    public static final g d() {
        return new g(a.f61120a);
    }

    private final HashMap h() {
        HashMap hashMap = new HashMap();
        hashMap.put("search_id", this.f61117e);
        hashMap.put("sug_source", this.f61116d);
        return hashMap;
    }

    public final void A(SearchSuggestItem searchSuggestItem, Integer num, String str, String str2) {
        String str3;
        Intrinsics.h(str, "keyWord");
        HashMap h11 = h();
        h11.put("keyword", str);
        if (searchSuggestItem == null || (str3 = searchSuggestItem.getWord()) == null) {
            str3 = "";
        }
        h11.put(CampaignEx.JSON_KEY_TITLE, str3);
        h11.put(RequestParameters.POSITION, String.valueOf(num));
        if (str2 == null) {
            str2 = "";
        }
        h11.put("ops", str2);
        i.f61672a.D("/ugc_search/search_suggest", h11);
    }

    public final void B(SearchSuggestItem searchSuggestItem, int i11, String str, String str2) {
        String str3;
        Intrinsics.h(str, "keyWord");
        HashMap h11 = h();
        h11.put("keyword", str);
        if (searchSuggestItem == null || (str3 = searchSuggestItem.getWord()) == null) {
            str3 = "";
        }
        h11.put(CampaignEx.JSON_KEY_TITLE, str3);
        h11.put(RequestParameters.POSITION, String.valueOf(i11));
        if (str2 == null) {
            str2 = "";
        }
        h11.put("ops", str2);
        i.f61672a.p("/ugc_search/search_suggest", h11);
    }

    public final void C(String str, SearchTab searchTab, String str2) {
        String str3;
        HashMap h11 = h();
        if (str == null) {
            str = "";
        }
        h11.put("keyword", str);
        if (searchTab == null || (str3 = searchTab.getName()) == null) {
            str3 = "";
        }
        h11.put("page_tab_name", str3);
        h11.put("module_name", "result_tab_click");
        h11.put("search_from", String.valueOf(this.f61118f));
        h11.put("content_type", "ugc_video");
        if (str2 == null) {
            str2 = "";
        }
        h11.put("ops", str2);
        com.transsion.baselib.helper.a.f52514a.f("/ugc_search/search_result", h11);
    }

    public final void D(hj.b bVar) {
        if (bVar != null) {
            bVar.g().put("search_from", this.f61118f);
            bVar.g().put("keyword", this.f61119g);
        }
    }

    public final void E(String str, String str2) {
        Intrinsics.h(str, "searchFrom");
        Intrinsics.h(str2, "keyword");
        this.f61118f = str;
        this.f61119g = str2;
    }

    public final void F(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f61116d = str;
    }

    public final String e() {
        return this.f61119g;
    }

    public final String f() {
        return this.f61115c;
    }

    public final hj.b g(String str) {
        Intrinsics.h(str, "pageName");
        hj.b bVar = new hj.b(str, false, 2, (DefaultConstructorMarker) null);
        bVar.g().put("search_id", this.f61117e);
        bVar.g().put("sug_source", this.f61116d);
        return bVar;
    }

    public final void i(hj.b bVar) {
        Long l11;
        if (bVar != null && (l11 = (Long) this.f61114b.remove(bVar)) != null) {
            bVar.g().put("load_duration", String.valueOf(System.currentTimeMillis() - l11.longValue()));
        }
    }

    public final void j(hj.b bVar) {
        if (bVar != null) {
            Map map = this.f61114b;
            Object obj = map.get(bVar);
            if (obj == null) {
                obj = Long.valueOf(System.currentTimeMillis());
                map.put(bVar, obj);
            }
            ((Number) obj).longValue();
        }
    }

    public final void k(UGCVideo uGCVideo, int i11, String str, SearchTab searchTab, SecondTab secondTab) {
        String str2;
        String str3;
        String str4;
        String ops;
        UGCVideoBelongToCollection belongToCollection;
        Intrinsics.h(searchTab, "tab");
        HashMap h11 = h();
        String str5 = "";
        if (str == null) {
            str = str5;
        }
        h11.put("keyword", str);
        h11.put(RequestParameters.POSITION, String.valueOf(i11));
        String valueOf = String.valueOf(searchTab.getName());
        if (secondTab != null) {
            valueOf = valueOf + "/" + secondTab.getTagValue();
        }
        h11.put("page_tab_name", valueOf);
        h11.put("content_type", "ugc_video");
        h11.put("search_from", String.valueOf(this.f61118f));
        h11.put("module_name", WebConstants.FIELD_ITEM);
        if (uGCVideo == null || (str2 = uGCVideo.getUgcVideoId()) == null) {
            str2 = str5;
        }
        h11.put("content_id", str2);
        if (uGCVideo == null || (str3 = uGCVideo.getSubjectId()) == null) {
            str3 = str5;
        }
        h11.put("refer_subject_id", str3);
        if (uGCVideo == null || (belongToCollection = uGCVideo.getBelongToCollection()) == null || (str4 = belongToCollection.getCollectionId()) == null) {
            str4 = str5;
        }
        h11.put("belong_to_collection_id", str4);
        if (!(uGCVideo == null || (ops = uGCVideo.getOps()) == null)) {
            str5 = ops;
        }
        h11.put("ops", str5);
        com.transsion.baselib.helper.a.f52514a.e("/ugc_search/search_result", h11);
    }

    public final void l(UGCVideo uGCVideo, int i11, String str, SearchTab searchTab, SecondTab secondTab) {
        String str2;
        String str3;
        String str4;
        String ops;
        UGCVideoBelongToCollection belongToCollection;
        Intrinsics.h(searchTab, "tab");
        HashMap h11 = h();
        String str5 = "";
        if (str == null) {
            str = str5;
        }
        h11.put("keyword", str);
        h11.put(RequestParameters.POSITION, String.valueOf(i11));
        String valueOf = String.valueOf(searchTab.getName());
        if (secondTab != null) {
            valueOf = valueOf + "/" + secondTab.getTagValue();
        }
        h11.put("page_tab_name", valueOf);
        h11.put("content_type", "ugc_video");
        h11.put("search_from", String.valueOf(this.f61118f));
        h11.put("module_name", WebConstants.FIELD_ITEM);
        if (uGCVideo == null || (str2 = uGCVideo.getUgcVideoId()) == null) {
            str2 = str5;
        }
        h11.put("content_id", str2);
        if (uGCVideo == null || (str3 = uGCVideo.getSubjectId()) == null) {
            str3 = str5;
        }
        h11.put("refer_subject_id", str3);
        if (uGCVideo == null || (belongToCollection = uGCVideo.getBelongToCollection()) == null || (str4 = belongToCollection.getCollectionId()) == null) {
            str4 = str5;
        }
        h11.put("belong_to_collection_id", str4);
        if (!(uGCVideo == null || (ops = uGCVideo.getOps()) == null)) {
            str5 = ops;
        }
        h11.put("ops", str5);
        com.transsion.baselib.helper.a.f52514a.f("/ugc_search/search_result", h11);
    }

    public final void m() {
        HashMap h11 = h();
        h11.put("module_name", "history_delete");
        com.transsion.baselib.helper.a.f52514a.f(SearchHotFragment.PAGE_NAME, h11);
    }

    public final void n(boolean z10) {
        HashMap h11 = h();
        h11.put("isExpand", String.valueOf(z10));
        h11.put("module_name", "history_expand");
        com.transsion.baselib.helper.a.f52514a.f(SearchHotFragment.PAGE_NAME, h11);
    }

    public final void o(String str, int i11) {
        HashMap h11 = h();
        if (str == null) {
            str = "";
        }
        h11.put("keyword", str);
        h11.put(RequestParameters.POSITION, String.valueOf(i11));
        h11.put("module_name", "history_browse");
        h11.put("content_type", "ugc_video");
        com.transsion.baselib.helper.a.f52514a.a(SearchHotFragment.PAGE_NAME, h11);
    }

    public final void p(String str, int i11) {
        Intrinsics.h(str, "keyWord");
        HashMap h11 = h();
        h11.put("keyword", str);
        h11.put(RequestParameters.POSITION, String.valueOf(i11));
        h11.put("module_name", "history_click");
        h11.put("content_type", "ugc_video");
        com.transsion.baselib.helper.a.f52514a.f(SearchHotFragment.PAGE_NAME, h11);
    }

    public final void q(String str, int i11) {
        HashMap h11 = h();
        if (str == null) {
            str = "";
        }
        h11.put("keyword", str);
        h11.put(RequestParameters.POSITION, String.valueOf(i11));
        h11.put("module_name", "hot_word_browse");
        h11.put("content_type", "ugc_video");
        com.transsion.baselib.helper.a.f52514a.e(SearchHotFragment.PAGE_NAME, h11);
    }

    public final void r(String str, int i11) {
        Intrinsics.h(str, "keyword");
        HashMap h11 = h();
        h11.put("keyword", str);
        h11.put(RequestParameters.POSITION, String.valueOf(i11));
        h11.put("module_name", "hot_word_click");
        h11.put("content_type", "ugc_video");
        com.transsion.baselib.helper.a.f52514a.f(SearchHotFragment.PAGE_NAME, h11);
    }

    public final void s(UGCVideo uGCVideo, int i11, String str, int i12) {
        String str2;
        Intrinsics.h(uGCVideo, "ugcVideo");
        Intrinsics.h(str, "tabName");
        HashMap h11 = h();
        h11.put("module_name", "hot_rank_browse");
        String ugcVideoId = uGCVideo.getUgcVideoId();
        String str3 = "";
        if (ugcVideoId == null) {
            ugcVideoId = str3;
        }
        h11.put("content_id", ugcVideoId);
        h11.put(RequestParameters.POSITION, String.valueOf(i11));
        String subjectId = uGCVideo.getSubjectId();
        if (subjectId == null) {
            subjectId = str3;
        }
        h11.put("refer_subject_id", subjectId);
        UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
        if (belongToCollection == null || (str2 = belongToCollection.getCollectionId()) == null) {
            str2 = str3;
        }
        h11.put("belong_to_collection_id", str2);
        h11.put("content_type", "ugc_video");
        h11.put("page_tab_name", str);
        String ops = uGCVideo.getOps();
        if (ops != null) {
            str3 = ops;
        }
        h11.put("ops", str3);
        com.transsion.baselib.helper.a.f52514a.a(SearchHotFragment.PAGE_NAME, h11);
    }

    public final void t(UGCVideo uGCVideo, int i11, String str, int i12) {
        String str2;
        Intrinsics.h(uGCVideo, "ugcVideo");
        Intrinsics.h(str, "tabName");
        HashMap h11 = h();
        h11.put("module_name", "hot_rank_click");
        String ugcVideoId = uGCVideo.getUgcVideoId();
        String str3 = "";
        if (ugcVideoId == null) {
            ugcVideoId = str3;
        }
        h11.put("content_id", ugcVideoId);
        h11.put(RequestParameters.POSITION, String.valueOf(i11));
        String subjectId = uGCVideo.getSubjectId();
        if (subjectId == null) {
            subjectId = str3;
        }
        h11.put("refer_subject_id", subjectId);
        UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
        if (belongToCollection == null || (str2 = belongToCollection.getCollectionId()) == null) {
            str2 = str3;
        }
        h11.put("belong_to_collection_id", str2);
        h11.put("content_type", "ugc_video");
        h11.put("page_tab_name", str);
        String ops = uGCVideo.getOps();
        if (ops != null) {
            str3 = ops;
        }
        h11.put("ops", str3);
        com.transsion.baselib.helper.a.f52514a.f(SearchHotFragment.PAGE_NAME, h11);
    }

    public final void u(UGCVideo uGCVideo, int i11, String str, SearchTab searchTab, SecondTab secondTab) {
        String str2;
        Intrinsics.h(uGCVideo, "ugcVideo");
        Intrinsics.h(searchTab, "tab");
        HashMap h11 = h();
        String str3 = "";
        if (str == null) {
            str = str3;
        }
        h11.put("keyword", str);
        h11.put(RequestParameters.POSITION, String.valueOf(i11));
        h11.put("content_type", "ugc_video");
        h11.put("module_name", WebConstants.FIELD_ITEM);
        String ugcVideoId = uGCVideo.getUgcVideoId();
        if (ugcVideoId == null) {
            ugcVideoId = str3;
        }
        h11.put("content_id", ugcVideoId);
        String subjectId = uGCVideo.getSubjectId();
        if (subjectId == null) {
            subjectId = str3;
        }
        h11.put("refer_subject_id", subjectId);
        UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
        if (belongToCollection == null || (str2 = belongToCollection.getCollectionId()) == null) {
            str2 = str3;
        }
        h11.put("belong_to_collection_id", str2);
        String valueOf = String.valueOf(searchTab.getName());
        if (secondTab != null) {
            valueOf = valueOf + "/" + secondTab.getTagValue();
        }
        h11.put("page_tab_name", valueOf);
        h11.put("search_from", String.valueOf(this.f61118f));
        String ops = uGCVideo.getOps();
        if (ops != null) {
            str3 = ops;
        }
        h11.put("ops", str3);
        com.transsion.baselib.helper.a.f52514a.f("/ugc_search/search_result", h11);
    }

    public final void v(SearchResultItem searchResultItem, int i11, long j11, String str, SearchTab searchTab, SecondTab secondTab) {
        String str2;
        String str3;
        String str4;
        String str5;
        String ops;
        UGCVideoBelongToCollection belongToCollection;
        String collectionId;
        String str6;
        String title;
        String id2;
        Intrinsics.h(searchResultItem, WebConstants.FIELD_ITEM);
        HashMap h11 = h();
        String str7 = "";
        if (str == null) {
            str = str7;
        }
        h11.put("keyword", str);
        h11.put(RequestParameters.POSITION, String.valueOf(i11));
        if (searchTab != null) {
            str2 = searchTab.getName();
        } else {
            str2 = null;
        }
        String valueOf = String.valueOf(str2);
        if (secondTab != null) {
            valueOf = valueOf + "/" + secondTab.getTagValue();
        }
        h11.put("page_tab_name", valueOf);
        h11.put("search_from", String.valueOf(this.f61118f));
        String topicType = searchResultItem.getTopicType();
        if (topicType != null) {
            switch (topicType.hashCode()) {
                case -1989652851:
                    if (topicType.equals("UGC_VIDEO")) {
                        h11.put("module_name", WebConstants.FIELD_ITEM);
                        h11.put("content_type", "ugc_video");
                        UGCVideo video = searchResultItem.getVideo();
                        if (video == null || (str3 = video.getUgcVideoId()) == null) {
                            str3 = str7;
                        }
                        h11.put("content_id", str3);
                        UGCVideo video2 = searchResultItem.getVideo();
                        if (video2 == null || (str4 = video2.getSubjectId()) == null) {
                            str4 = str7;
                        }
                        h11.put("refer_subject_id", str4);
                        UGCVideo video3 = searchResultItem.getVideo();
                        if (video3 == null || (belongToCollection = video3.getBelongToCollection()) == null || (str5 = belongToCollection.getCollectionId()) == null) {
                            str5 = str7;
                        }
                        h11.put("belong_to_collection_id", str5);
                        UGCVideo video4 = searchResultItem.getVideo();
                        if (!(video4 == null || (ops = video4.getOps()) == null)) {
                            str7 = ops;
                        }
                        h11.put("ops", str7);
                        break;
                    }
                    break;
                case 511113132:
                    if (topicType.equals("UGC_COLLECTION")) {
                        h11.put("module_name", "collection");
                        h11.put("content_type", "collection");
                        UGCCollection collection = searchResultItem.getCollection();
                        if (!(collection == null || (collectionId = collection.getCollectionId()) == null)) {
                            str7 = collectionId;
                        }
                        h11.put("content_id", str7);
                        h11.put("ops", searchResultItem.getOps());
                        break;
                    }
                    break;
                case 932115657:
                    if (topicType.equals("HASH_TAG")) {
                        h11.put("module_name", "hashtag");
                        h11.put("content_type", "hashtag");
                        UGCVideoHashTag hashTag = searchResultItem.getHashTag();
                        if (hashTag == null || (str6 = hashTag.getReferId()) == null) {
                            str6 = str7;
                        }
                        h11.put("content_id", str6);
                        UGCVideoHashTag hashTag2 = searchResultItem.getHashTag();
                        if (!(hashTag2 == null || (title = hashTag2.getTitle()) == null)) {
                            str7 = title;
                        }
                        h11.put(CampaignEx.JSON_KEY_TITLE, str7);
                        break;
                    }
                    break;
                case 2033770325:
                    if (topicType.equals("VERTICAL_RANK")) {
                        h11.put("module_name", "verticalRank");
                        h11.put("content_type", "vertical_rank");
                        UGCVerticalRank verticalRank = searchResultItem.getVerticalRank();
                        if (!(verticalRank == null || (id2 = verticalRank.getId()) == null)) {
                            str7 = id2;
                        }
                        h11.put("content_id", str7);
                        h11.put("ops", searchResultItem.getOps());
                        break;
                    }
                    break;
            }
        }
        com.transsion.baselib.helper.a.f52514a.e("/ugc_search/search_result", h11);
    }

    public final void w(SearchResultItem searchResultItem, int i11, String str, SearchTab searchTab, SecondTab secondTab) {
        String str2;
        String str3;
        String str4;
        String ops;
        UGCVideoBelongToCollection belongToCollection;
        String collectionId;
        String str5;
        String title;
        String str6;
        String ops2;
        Intrinsics.h(searchResultItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(searchTab, "tab");
        HashMap h11 = h();
        String str7 = "";
        if (str == null) {
            str = str7;
        }
        h11.put("keyword", str);
        h11.put(RequestParameters.POSITION, String.valueOf(i11));
        String valueOf = String.valueOf(searchTab.getName());
        if (secondTab != null) {
            valueOf = valueOf + "/" + secondTab.getTagValue();
        }
        h11.put("page_tab_name", valueOf);
        h11.put("content_type", "ugc_video");
        h11.put("search_from", String.valueOf(this.f61118f));
        String topicType = searchResultItem.getTopicType();
        if (topicType != null) {
            switch (topicType.hashCode()) {
                case -1989652851:
                    if (topicType.equals("UGC_VIDEO")) {
                        h11.put("module_name", WebConstants.FIELD_ITEM);
                        UGCVideo video = searchResultItem.getVideo();
                        if (video == null || (str2 = video.getUgcVideoId()) == null) {
                            str2 = str7;
                        }
                        h11.put("content_id", str2);
                        UGCVideo video2 = searchResultItem.getVideo();
                        if (video2 == null || (str3 = video2.getSubjectId()) == null) {
                            str3 = str7;
                        }
                        h11.put("refer_subject_id", str3);
                        UGCVideo video3 = searchResultItem.getVideo();
                        if (video3 == null || (belongToCollection = video3.getBelongToCollection()) == null || (str4 = belongToCollection.getCollectionId()) == null) {
                            str4 = str7;
                        }
                        h11.put("belong_to_collection_id", str4);
                        UGCVideo video4 = searchResultItem.getVideo();
                        if (!(video4 == null || (ops = video4.getOps()) == null)) {
                            str7 = ops;
                        }
                        h11.put("ops", str7);
                        break;
                    }
                    break;
                case 511113132:
                    if (topicType.equals("UGC_COLLECTION")) {
                        h11.put("module_name", "collection");
                        UGCCollection collection = searchResultItem.getCollection();
                        if (!(collection == null || (collectionId = collection.getCollectionId()) == null)) {
                            str7 = collectionId;
                        }
                        h11.put("content_id", str7);
                        h11.put("ops", searchResultItem.getOps());
                        break;
                    }
                    break;
                case 932115657:
                    if (topicType.equals("HASH_TAG")) {
                        h11.put("module_name", "hashtag");
                        UGCVideoHashTag hashTag = searchResultItem.getHashTag();
                        if (hashTag == null || (str5 = hashTag.getReferId()) == null) {
                            str5 = str7;
                        }
                        h11.put("content_id", str5);
                        UGCVideoHashTag hashTag2 = searchResultItem.getHashTag();
                        if (!(hashTag2 == null || (title = hashTag2.getTitle()) == null)) {
                            str7 = title;
                        }
                        h11.put(CampaignEx.JSON_KEY_TITLE, str7);
                        h11.put("ops", searchResultItem.getOps());
                        break;
                    }
                    break;
                case 2033770325:
                    if (topicType.equals("VERTICAL_RANK")) {
                        h11.put("module_name", "verticalRank");
                        UGCVerticalRank verticalRank = searchResultItem.getVerticalRank();
                        if (verticalRank == null || (str6 = verticalRank.getId()) == null) {
                            str6 = str7;
                        }
                        h11.put("content_id", str6);
                        UGCVideo video5 = searchResultItem.getVideo();
                        if (!(video5 == null || (ops2 = video5.getOps()) == null)) {
                            str7 = ops2;
                        }
                        h11.put("ops", str7);
                        h11.put("ops", searchResultItem.getOps());
                        break;
                    }
                    break;
            }
        }
        com.transsion.baselib.helper.a.f52514a.f("/ugc_search/search_result", h11);
    }

    public final void x(String str, String str2) {
        Intrinsics.h(str, "searchResult");
        HashMap h11 = h();
        h11.put("keyword", String.valueOf(this.f61119g));
        h11.put("search_from", String.valueOf(this.f61118f));
        h11.put("search_result", str);
        if (str2 != null) {
            h11.put("ops", str2);
        }
        i.f61672a.F(SearchHotFragment.PAGE_NAME, "search", h11);
    }

    public final void y(UGCVideo uGCVideo, int i11, String str, SearchTab searchTab, SecondTab secondTab) {
        String str2;
        Intrinsics.h(uGCVideo, "ugcVideo");
        Intrinsics.h(searchTab, "tab");
        HashMap h11 = h();
        String str3 = "";
        if (str == null) {
            str = str3;
        }
        h11.put("keyword", str);
        h11.put(RequestParameters.POSITION, String.valueOf(i11));
        h11.put("content_type", "ugc_video");
        h11.put("module_name", WebConstants.FIELD_ITEM);
        String ugcVideoId = uGCVideo.getUgcVideoId();
        if (ugcVideoId == null) {
            ugcVideoId = str3;
        }
        h11.put("content_id", ugcVideoId);
        String subjectId = uGCVideo.getSubjectId();
        if (subjectId == null) {
            subjectId = str3;
        }
        h11.put("refer_subject_id", subjectId);
        UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
        if (belongToCollection == null || (str2 = belongToCollection.getCollectionId()) == null) {
            str2 = str3;
        }
        h11.put("belong_to_collection_id", str2);
        String valueOf = String.valueOf(searchTab.getName());
        if (secondTab != null) {
            valueOf = valueOf + "/" + secondTab.getTagValue();
        }
        h11.put("page_tab_name", valueOf);
        h11.put("search_from", String.valueOf(this.f61118f));
        String ops = uGCVideo.getOps();
        if (ops != null) {
            str3 = ops;
        }
        h11.put("ops", str3);
        com.transsion.baselib.helper.a.f52514a.f("/ugc_search/search_result", h11);
    }

    public final void z(String str, SearchTab searchTab, SecondTab secondTab, String str2) {
        String str3;
        HashMap h11 = h();
        if (str == null) {
            str = "";
        }
        h11.put("keyword", str);
        if (searchTab != null) {
            str3 = searchTab.getName();
        } else {
            str3 = null;
        }
        String valueOf = String.valueOf(str3);
        if (secondTab != null) {
            valueOf = valueOf + "/" + secondTab.getTagValue();
        }
        h11.put("page_tab_name", valueOf);
        h11.put("module_name", "result_second_tab_click");
        h11.put("search_from", String.valueOf(this.f61118f));
        h11.put("content_type", "ugc_video");
        if (str2 == null) {
            str2 = "";
        }
        h11.put("ops", str2);
        com.transsion.baselib.helper.a.f52514a.f("/ugc_search/search_result", h11);
    }

    private g(u uVar) {
        this.f61113a = uVar;
        this.f61114b = new LinkedHashMap();
        this.f61115c = i.f61672a.i();
        this.f61116d = "mb_sug";
        String uuid = UUID.randomUUID().toString();
        Intrinsics.g(uuid, "toString(...)");
        this.f61117e = uuid;
    }
}
