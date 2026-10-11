/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc;

import androidx.lifecycle.u;
import com.transsion.baselib.helper.a;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.bean.SearchSuggestItem;
import com.transsion.search_pugc.bean.SearchTab;
import com.transsion.search_pugc.bean.SecondTab;
import com.transsion.search_pugc.f;
import com.transsion.search_pugc.g$a;
import com.transsion.search_pugc.g$b;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import hj.b;
import hj.i;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class g {
    public static final g$b h;
    private static final Map i;
    private static final Lazy j;
    private final u a;
    private final Map b;
    private final String c;
    private String d;
    private final String e;
    private String f;
    private String g;

    static {
        Object object = new g$b(null);
        h = object;
        object = new LinkedHashMap();
        i = object;
        object = new f();
        j = LazyKt.b((Function0)object);
    }

    private g(u object) {
        this.a = object;
        object = new LinkedHashMap();
        this.b = object;
        this.c = object = hj.i.a.i();
        this.d = "mb_sug";
        object = UUID.randomUUID().toString();
        Intrinsics.g(object, "toString(...)");
        this.e = object;
    }

    public /* synthetic */ g(u u8, DefaultConstructorMarker defaultConstructorMarker) {
        this(u8);
    }

    public static /* synthetic */ g a() {
        return com.transsion.search_pugc.g.d();
    }

    public static final /* synthetic */ Lazy b() {
        return j;
    }

    public static final /* synthetic */ Map c() {
        return i;
    }

    private static final g d() {
        g$a g$a = g$a.a;
        g g9 = new g(g$a);
        return g9;
    }

    private final HashMap h() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = this.e;
        hashMap.put("search_id", string2);
        string2 = this.d;
        hashMap.put("sug_source", string2);
        return hashMap;
    }

    public final void A(SearchSuggestItem object, Integer object2, String string2, String string3) {
        Intrinsics.h(string2, "keyWord");
        HashMap hashMap = this.h();
        String string4 = "keyword";
        hashMap.put(string4, string2);
        string2 = "";
        if (object == null || (object = ((SearchSuggestItem)object).getWord()) == null) {
            object = string2;
        }
        string4 = "title";
        hashMap.put(string4, object);
        object = String.valueOf(object2);
        object2 = "position";
        hashMap.put(object2, object);
        if (string3 == null) {
            string3 = string2;
        }
        hashMap.put("ops", string3);
        hj.i.a.D("/ugc_search/search_suggest", hashMap);
    }

    public final void B(SearchSuggestItem object, int n8, String string2, String string3) {
        Intrinsics.h(string2, "keyWord");
        HashMap hashMap = this.h();
        String string4 = "keyword";
        hashMap.put(string4, string2);
        string2 = "";
        if (object == null || (object = ((SearchSuggestItem)object).getWord()) == null) {
            object = string2;
        }
        string4 = "title";
        hashMap.put(string4, object);
        object = "position";
        String string5 = String.valueOf(n8);
        hashMap.put(object, string5);
        if (string3 == null) {
            string3 = string2;
        }
        hashMap.put("ops", string3);
        hj.i.a.p("/ugc_search/search_suggest", hashMap);
    }

    public final void C(String string2, SearchTab object, String string3) {
        HashMap hashMap = this.h();
        String string4 = "";
        if (string2 == null) {
            string2 = string4;
        }
        String string5 = "keyword";
        hashMap.put(string5, string2);
        if (object == null || (string2 = ((SearchTab)object).getName()) == null) {
            string2 = string4;
        }
        hashMap.put("page_tab_name", string2);
        hashMap.put("module_name", "result_tab_click");
        string2 = String.valueOf(this.f);
        hashMap.put("search_from", string2);
        string2 = "content_type";
        object = "ugc_video";
        hashMap.put(string2, object);
        if (string3 == null) {
            string3 = string4;
        }
        hashMap.put("ops", string3);
        com.transsion.baselib.helper.a.a.f("/ugc_search/search_result", hashMap);
    }

    public final void D(b object) {
        if (object != null) {
            Object object2 = ((b)object).g();
            String string2 = this.f;
            object2.put("search_from", string2);
            object = ((b)object).g();
            object2 = "keyword";
            String string3 = this.g;
            object.put(object2, string3);
        }
    }

    public final void E(String string2, String string3) {
        Intrinsics.h(string2, "searchFrom");
        Intrinsics.h(string3, "keyword");
        this.f = string2;
        this.g = string3;
    }

    public final void F(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.d = string2;
    }

    public final String e() {
        return this.g;
    }

    public final String f() {
        return this.c;
    }

    public final b g(String object) {
        Intrinsics.h(object, "pageName");
        b b9 = new b((String)object, false, 2, null);
        object = b9.g();
        String string2 = this.e;
        object.put("search_id", string2);
        object = b9.g();
        string2 = this.d;
        object.put("sug_source", string2);
        return b9;
    }

    public final void i(b object) {
        Object object2;
        if (object != null && (object2 = (Long)this.b.remove(object)) != null) {
            long l8 = ((Number)object2).longValue();
            object = ((b)object).g();
            long l9 = System.currentTimeMillis() - l8;
            object2 = String.valueOf(l9);
            String string2 = "load_duration";
            object.put(string2, object2);
        }
    }

    public final void j(b b9) {
        if (b9 != null) {
            Map map2 = this.b;
            Object object = map2.get(b9);
            if (object == null) {
                long l8 = System.currentTimeMillis();
                object = l8;
                map2.put(b9, object);
            }
            object = (Number)object;
            ((Number)object).longValue();
        }
    }

    public final void k(UGCVideo object, int n8, String string2, SearchTab object2, SecondTab secondTab) {
        Intrinsics.h(object2, "tab");
        HashMap hashMap = this.h();
        Object object3 = "";
        if (string2 == null) {
            string2 = object3;
        }
        String string3 = "keyword";
        hashMap.put(string3, string2);
        string2 = "position";
        Object object4 = String.valueOf(n8);
        hashMap.put(string2, object4);
        object4 = String.valueOf(((SearchTab)object2).getName());
        if (secondTab != null) {
            string2 = secondTab.getTagValue();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(object4);
            ((StringBuilder)object2).append("/");
            ((StringBuilder)object2).append(string2);
            object4 = ((StringBuilder)object2).toString();
        }
        hashMap.put("page_tab_name", object4);
        hashMap.put("content_type", "ugc_video");
        object4 = String.valueOf(this.f);
        hashMap.put("search_from", object4);
        object4 = "module_name";
        string2 = "item";
        hashMap.put(object4, string2);
        if (object == null || (object4 = ((UGCVideo)object).getUgcVideoId()) == null) {
            object4 = object3;
        }
        string2 = "content_id";
        hashMap.put(string2, object4);
        if (object == null || (object4 = ((UGCVideo)object).getSubjectId()) == null) {
            object4 = object3;
        }
        string2 = "refer_subject_id";
        hashMap.put(string2, object4);
        if (object == null || (object4 = ((UGCVideo)object).getBelongToCollection()) == null || (object4 = ((UGCVideoBelongToCollection)object4).getCollectionId()) == null) {
            object4 = object3;
        }
        string2 = "belong_to_collection_id";
        hashMap.put(string2, object4);
        if (object != null && (object = ((UGCVideo)object).getOps()) != null) {
            object3 = object;
        }
        hashMap.put("ops", object3);
        com.transsion.baselib.helper.a.a.e("/ugc_search/search_result", hashMap);
    }

    public final void l(UGCVideo object, int n8, String string2, SearchTab object2, SecondTab secondTab) {
        Intrinsics.h(object2, "tab");
        HashMap hashMap = this.h();
        Object object3 = "";
        if (string2 == null) {
            string2 = object3;
        }
        String string3 = "keyword";
        hashMap.put(string3, string2);
        string2 = "position";
        Object object4 = String.valueOf(n8);
        hashMap.put(string2, object4);
        object4 = String.valueOf(((SearchTab)object2).getName());
        if (secondTab != null) {
            string2 = secondTab.getTagValue();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(object4);
            ((StringBuilder)object2).append("/");
            ((StringBuilder)object2).append(string2);
            object4 = ((StringBuilder)object2).toString();
        }
        hashMap.put("page_tab_name", object4);
        hashMap.put("content_type", "ugc_video");
        object4 = String.valueOf(this.f);
        hashMap.put("search_from", object4);
        object4 = "module_name";
        string2 = "item";
        hashMap.put(object4, string2);
        if (object == null || (object4 = ((UGCVideo)object).getUgcVideoId()) == null) {
            object4 = object3;
        }
        string2 = "content_id";
        hashMap.put(string2, object4);
        if (object == null || (object4 = ((UGCVideo)object).getSubjectId()) == null) {
            object4 = object3;
        }
        string2 = "refer_subject_id";
        hashMap.put(string2, object4);
        if (object == null || (object4 = ((UGCVideo)object).getBelongToCollection()) == null || (object4 = ((UGCVideoBelongToCollection)object4).getCollectionId()) == null) {
            object4 = object3;
        }
        string2 = "belong_to_collection_id";
        hashMap.put(string2, object4);
        if (object != null && (object = ((UGCVideo)object).getOps()) != null) {
            object3 = object;
        }
        hashMap.put("ops", object3);
        com.transsion.baselib.helper.a.a.f("/ugc_search/search_result", hashMap);
    }

    public final void m() {
        HashMap hashMap = this.h();
        hashMap.put("module_name", "history_delete");
        com.transsion.baselib.helper.a.a.f("/ugc_search/search_manager", hashMap);
    }

    public final void n(boolean bl) {
        HashMap hashMap = this.h();
        String string2 = String.valueOf(bl);
        hashMap.put("isExpand", string2);
        hashMap.put("module_name", "history_expand");
        com.transsion.baselib.helper.a.a.f("/ugc_search/search_manager", hashMap);
    }

    public final void o(String string2, int n8) {
        HashMap hashMap = this.h();
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("keyword", string2);
        String string3 = String.valueOf(n8);
        hashMap.put("position", string3);
        hashMap.put("module_name", "history_browse");
        hashMap.put("content_type", "ugc_video");
        com.transsion.baselib.helper.a.a.a("/ugc_search/search_manager", hashMap);
    }

    public final void p(String string2, int n8) {
        Intrinsics.h(string2, "keyWord");
        HashMap hashMap = this.h();
        hashMap.put("keyword", string2);
        String string3 = String.valueOf(n8);
        hashMap.put("position", string3);
        hashMap.put("module_name", "history_click");
        hashMap.put("content_type", "ugc_video");
        com.transsion.baselib.helper.a.a.f("/ugc_search/search_manager", hashMap);
    }

    public final void q(String string2, int n8) {
        HashMap hashMap = this.h();
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("keyword", string2);
        String string3 = String.valueOf(n8);
        hashMap.put("position", string3);
        hashMap.put("module_name", "hot_word_browse");
        hashMap.put("content_type", "ugc_video");
        com.transsion.baselib.helper.a.a.e("/ugc_search/search_manager", hashMap);
    }

    public final void r(String string2, int n8) {
        String string3 = "keyword";
        Intrinsics.h(string2, string3);
        HashMap hashMap = this.h();
        hashMap.put(string3, string2);
        String string4 = String.valueOf(n8);
        hashMap.put("position", string4);
        hashMap.put("module_name", "hot_word_click");
        hashMap.put("content_type", "ugc_video");
        com.transsion.baselib.helper.a.a.f("/ugc_search/search_manager", hashMap);
    }

    public final void s(UGCVideo object, int n8, String string2, int n9) {
        Intrinsics.h(object, "ugcVideo");
        Intrinsics.h(string2, "tabName");
        HashMap hashMap = this.h();
        hashMap.put("module_name", "hot_rank_browse");
        String string3 = ((UGCVideo)object).getUgcVideoId();
        Object object2 = "";
        if (string3 == null) {
            string3 = object2;
        }
        String string4 = "content_id";
        hashMap.put(string4, string3);
        string3 = "position";
        Object object3 = String.valueOf(n8);
        hashMap.put(string3, object3);
        object3 = ((UGCVideo)object).getSubjectId();
        if (object3 == null) {
            object3 = object2;
        }
        string3 = "refer_subject_id";
        hashMap.put(string3, object3);
        object3 = ((UGCVideo)object).getBelongToCollection();
        if (object3 == null || (object3 = ((UGCVideoBelongToCollection)object3).getCollectionId()) == null) {
            object3 = object2;
        }
        hashMap.put("belong_to_collection_id", object3);
        string3 = "ugc_video";
        hashMap.put("content_type", string3);
        object3 = "page_tab_name";
        hashMap.put(object3, string2);
        object = ((UGCVideo)object).getOps();
        if (object != null) {
            object2 = object;
        }
        hashMap.put("ops", object2);
        com.transsion.baselib.helper.a.a.a("/ugc_search/search_manager", hashMap);
    }

    public final void t(UGCVideo object, int n8, String string2, int n9) {
        Intrinsics.h(object, "ugcVideo");
        Intrinsics.h(string2, "tabName");
        HashMap hashMap = this.h();
        hashMap.put("module_name", "hot_rank_click");
        String string3 = ((UGCVideo)object).getUgcVideoId();
        Object object2 = "";
        if (string3 == null) {
            string3 = object2;
        }
        String string4 = "content_id";
        hashMap.put(string4, string3);
        string3 = "position";
        Object object3 = String.valueOf(n8);
        hashMap.put(string3, object3);
        object3 = ((UGCVideo)object).getSubjectId();
        if (object3 == null) {
            object3 = object2;
        }
        string3 = "refer_subject_id";
        hashMap.put(string3, object3);
        object3 = ((UGCVideo)object).getBelongToCollection();
        if (object3 == null || (object3 = ((UGCVideoBelongToCollection)object3).getCollectionId()) == null) {
            object3 = object2;
        }
        hashMap.put("belong_to_collection_id", object3);
        string3 = "ugc_video";
        hashMap.put("content_type", string3);
        object3 = "page_tab_name";
        hashMap.put(object3, string2);
        object = ((UGCVideo)object).getOps();
        if (object != null) {
            object2 = object;
        }
        hashMap.put("ops", object2);
        com.transsion.baselib.helper.a.a.f("/ugc_search/search_manager", hashMap);
    }

    public final void u(UGCVideo object, int n8, String string2, SearchTab object2, SecondTab secondTab) {
        Intrinsics.h(object, "ugcVideo");
        Intrinsics.h(object2, "tab");
        HashMap hashMap = this.h();
        Object object3 = "";
        if (string2 == null) {
            string2 = object3;
        }
        String string3 = "keyword";
        hashMap.put(string3, string2);
        Object object4 = String.valueOf(n8);
        hashMap.put("position", object4);
        hashMap.put("content_type", "ugc_video");
        string2 = "item";
        hashMap.put("module_name", string2);
        object4 = ((UGCVideo)object).getUgcVideoId();
        if (object4 == null) {
            object4 = object3;
        }
        string2 = "content_id";
        hashMap.put(string2, object4);
        object4 = ((UGCVideo)object).getSubjectId();
        if (object4 == null) {
            object4 = object3;
        }
        string2 = "refer_subject_id";
        hashMap.put(string2, object4);
        object4 = ((UGCVideo)object).getBelongToCollection();
        if (object4 == null || (object4 = ((UGCVideoBelongToCollection)object4).getCollectionId()) == null) {
            object4 = object3;
        }
        string2 = "belong_to_collection_id";
        hashMap.put(string2, object4);
        object4 = String.valueOf(((SearchTab)object2).getName());
        if (secondTab != null) {
            string2 = secondTab.getTagValue();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(object4);
            ((StringBuilder)object2).append("/");
            ((StringBuilder)object2).append(string2);
            object4 = ((StringBuilder)object2).toString();
        }
        hashMap.put("page_tab_name", object4);
        object4 = String.valueOf(this.f);
        string2 = "search_from";
        hashMap.put(string2, object4);
        object = ((UGCVideo)object).getOps();
        if (object != null) {
            object3 = object;
        }
        hashMap.put("ops", object3);
        com.transsion.baselib.helper.a.a.f("/ugc_search/search_result", hashMap);
    }

    public final void v(SearchResultItem object, int n8, long l8, String string2, SearchTab object2, SecondTab object3) {
        String string3 = "item";
        Intrinsics.h(object, string3);
        HashMap hashMap = this.h();
        Object object4 = "";
        if (string2 == null) {
            string2 = object4;
        }
        String string4 = "keyword";
        hashMap.put(string4, string2);
        string2 = "position";
        Object object5 = String.valueOf(n8);
        hashMap.put(string2, object5);
        if (object2 != null) {
            object5 = ((SearchTab)object2).getName();
        } else {
            n8 = 0;
            object5 = null;
        }
        object5 = String.valueOf(object5);
        if (object3 != null) {
            string2 = ((SecondTab)object3).getTagValue();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(object5);
            ((StringBuilder)object2).append("/");
            ((StringBuilder)object2).append(string2);
            object5 = ((StringBuilder)object2).toString();
        }
        hashMap.put("page_tab_name", object5);
        object5 = String.valueOf(this.f);
        string2 = "search_from";
        hashMap.put(string2, object5);
        object5 = ((SearchResultItem)object).getTopicType();
        if (object5 != null) {
            int n9 = ((String)object5).hashCode();
            object2 = "ops";
            object3 = "content_id";
            string4 = "content_type";
            String string5 = "module_name";
            switch (n9) {
                default: {
                    break;
                }
                case 2033770325: {
                    string3 = "VERTICAL_RANK";
                    n8 = ((String)object5).equals(string3) ? 1 : 0;
                    if (n8 == 0) break;
                    hashMap.put(string5, "verticalRank");
                    hashMap.put(string4, "vertical_rank");
                    object5 = ((SearchResultItem)object).getVerticalRank();
                    if (object5 != null && (object5 = ((UGCVerticalRank)object5).getId()) != null) {
                        object4 = object5;
                    }
                    hashMap.put(object3, object4);
                    object = ((SearchResultItem)object).getOps();
                    hashMap.put(object2, object);
                    break;
                }
                case 932115657: {
                    string3 = "HASH_TAG";
                    n8 = ((String)object5).equals(string3) ? 1 : 0;
                    if (n8 == 0) break;
                    object5 = "hashtag";
                    hashMap.put(string5, object5);
                    hashMap.put(string4, object5);
                    object5 = ((SearchResultItem)object).getHashTag();
                    if (object5 == null || (object5 = ((UGCVideoHashTag)object5).getReferId()) == null) {
                        object5 = object4;
                    }
                    hashMap.put(object3, object5);
                    object = ((SearchResultItem)object).getHashTag();
                    if (object != null && (object = ((UGCVideoHashTag)object).getTitle()) != null) {
                        object4 = object;
                    }
                    object = "title";
                    hashMap.put(object, object4);
                    break;
                }
                case 511113132: {
                    string3 = "UGC_COLLECTION";
                    n8 = ((String)object5).equals(string3) ? 1 : 0;
                    if (n8 == 0) break;
                    object5 = "collection";
                    hashMap.put(string5, object5);
                    hashMap.put(string4, object5);
                    object5 = ((SearchResultItem)object).getCollection();
                    if (object5 != null && (object5 = ((UGCCollection)object5).getCollectionId()) != null) {
                        object4 = object5;
                    }
                    hashMap.put(object3, object4);
                    object = ((SearchResultItem)object).getOps();
                    hashMap.put(object2, object);
                    break;
                }
                case -1989652851: {
                    string2 = "UGC_VIDEO";
                    n8 = ((String)object5).equals(string2) ? 1 : 0;
                    if (n8 == 0) break;
                    hashMap.put(string5, string3);
                    hashMap.put(string4, "ugc_video");
                    object5 = ((SearchResultItem)object).getVideo();
                    if (object5 == null || (object5 = ((UGCVideo)object5).getUgcVideoId()) == null) {
                        object5 = object4;
                    }
                    hashMap.put(object3, object5);
                    object5 = ((SearchResultItem)object).getVideo();
                    if (object5 == null || (object5 = ((UGCVideo)object5).getSubjectId()) == null) {
                        object5 = object4;
                    }
                    string3 = "refer_subject_id";
                    hashMap.put(string3, object5);
                    object5 = ((SearchResultItem)object).getVideo();
                    if (object5 == null || (object5 = ((UGCVideo)object5).getBelongToCollection()) == null || (object5 = ((UGCVideoBelongToCollection)object5).getCollectionId()) == null) {
                        object5 = object4;
                    }
                    string3 = "belong_to_collection_id";
                    hashMap.put(string3, object5);
                    object = ((SearchResultItem)object).getVideo();
                    if (object != null && (object = ((UGCVideo)object).getOps()) != null) {
                        object4 = object;
                    }
                    hashMap.put(object2, object4);
                }
            }
        }
        com.transsion.baselib.helper.a.a.e("/ugc_search/search_result", hashMap);
    }

    public final void w(SearchResultItem object, int n8, String string2, SearchTab object2, SecondTab object3) {
        String string3 = "item";
        Intrinsics.h(object, string3);
        Intrinsics.h(object2, "tab");
        HashMap hashMap = this.h();
        Object object4 = "";
        if (string2 == null) {
            string2 = object4;
        }
        String string4 = "keyword";
        hashMap.put(string4, string2);
        string2 = "position";
        Object object5 = String.valueOf(n8);
        hashMap.put(string2, object5);
        object5 = String.valueOf(((SearchTab)object2).getName());
        if (object3 != null) {
            string2 = ((SecondTab)object3).getTagValue();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(object5);
            ((StringBuilder)object2).append("/");
            ((StringBuilder)object2).append(string2);
            object5 = ((StringBuilder)object2).toString();
        }
        hashMap.put("page_tab_name", object5);
        hashMap.put("content_type", "ugc_video");
        object5 = String.valueOf(this.f);
        string2 = "search_from";
        hashMap.put(string2, object5);
        object5 = ((SearchResultItem)object).getTopicType();
        if (object5 != null) {
            int n9 = ((String)object5).hashCode();
            object2 = "content_id";
            object3 = "module_name";
            string4 = "ops";
            switch (n9) {
                default: {
                    break;
                }
                case 2033770325: {
                    string2 = "VERTICAL_RANK";
                    n8 = ((String)object5).equals(string2) ? 1 : 0;
                    if (n8 == 0) break;
                    hashMap.put(object3, "verticalRank");
                    object5 = ((SearchResultItem)object).getVerticalRank();
                    if (object5 == null || (object5 = ((UGCVerticalRank)object5).getId()) == null) {
                        object5 = object4;
                    }
                    hashMap.put(object2, object5);
                    object5 = ((SearchResultItem)object).getVideo();
                    if (object5 != null && (object5 = ((UGCVideo)object5).getOps()) != null) {
                        object4 = object5;
                    }
                    hashMap.put(string4, object4);
                    object = ((SearchResultItem)object).getOps();
                    hashMap.put(string4, object);
                    break;
                }
                case 932115657: {
                    string2 = "HASH_TAG";
                    n8 = ((String)object5).equals(string2) ? 1 : 0;
                    if (n8 == 0) break;
                    hashMap.put(object3, "hashtag");
                    object5 = ((SearchResultItem)object).getHashTag();
                    if (object5 == null || (object5 = ((UGCVideoHashTag)object5).getReferId()) == null) {
                        object5 = object4;
                    }
                    hashMap.put(object2, object5);
                    object5 = ((SearchResultItem)object).getHashTag();
                    if (object5 != null && (object5 = ((UGCVideoHashTag)object5).getTitle()) != null) {
                        object4 = object5;
                    }
                    object5 = "title";
                    hashMap.put(object5, object4);
                    object = ((SearchResultItem)object).getOps();
                    hashMap.put(string4, object);
                    break;
                }
                case 511113132: {
                    string2 = "UGC_COLLECTION";
                    n8 = ((String)object5).equals(string2) ? 1 : 0;
                    if (n8 == 0) break;
                    hashMap.put(object3, "collection");
                    object5 = ((SearchResultItem)object).getCollection();
                    if (object5 != null && (object5 = ((UGCCollection)object5).getCollectionId()) != null) {
                        object4 = object5;
                    }
                    hashMap.put(object2, object4);
                    object = ((SearchResultItem)object).getOps();
                    hashMap.put(string4, object);
                    break;
                }
                case -1989652851: {
                    string2 = "UGC_VIDEO";
                    n8 = ((String)object5).equals(string2) ? 1 : 0;
                    if (n8 == 0) break;
                    hashMap.put(object3, string3);
                    object5 = ((SearchResultItem)object).getVideo();
                    if (object5 == null || (object5 = ((UGCVideo)object5).getUgcVideoId()) == null) {
                        object5 = object4;
                    }
                    hashMap.put(object2, object5);
                    object5 = ((SearchResultItem)object).getVideo();
                    if (object5 == null || (object5 = ((UGCVideo)object5).getSubjectId()) == null) {
                        object5 = object4;
                    }
                    string2 = "refer_subject_id";
                    hashMap.put(string2, object5);
                    object5 = ((SearchResultItem)object).getVideo();
                    if (object5 == null || (object5 = ((UGCVideo)object5).getBelongToCollection()) == null || (object5 = ((UGCVideoBelongToCollection)object5).getCollectionId()) == null) {
                        object5 = object4;
                    }
                    string2 = "belong_to_collection_id";
                    hashMap.put(string2, object5);
                    object = ((SearchResultItem)object).getVideo();
                    if (object != null && (object = ((UGCVideo)object).getOps()) != null) {
                        object4 = object;
                    }
                    hashMap.put(string4, object4);
                }
            }
        }
        com.transsion.baselib.helper.a.a.f("/ugc_search/search_result", hashMap);
    }

    public final void x(String string2, String string3) {
        Intrinsics.h(string2, "searchResult");
        HashMap hashMap = this.h();
        String string4 = String.valueOf(this.g);
        hashMap.put("keyword", string4);
        string4 = String.valueOf(this.f);
        String string5 = "search_from";
        hashMap.put(string5, string4);
        string4 = "search_result";
        hashMap.put(string4, string2);
        if (string3 != null) {
            string2 = "ops";
            hashMap.put(string2, string3);
        }
        hj.i.a.F("/ugc_search/search_manager", "search", hashMap);
    }

    public final void y(UGCVideo object, int n8, String string2, SearchTab object2, SecondTab secondTab) {
        Intrinsics.h(object, "ugcVideo");
        Intrinsics.h(object2, "tab");
        HashMap hashMap = this.h();
        Object object3 = "";
        if (string2 == null) {
            string2 = object3;
        }
        String string3 = "keyword";
        hashMap.put(string3, string2);
        Object object4 = String.valueOf(n8);
        hashMap.put("position", object4);
        hashMap.put("content_type", "ugc_video");
        string2 = "item";
        hashMap.put("module_name", string2);
        object4 = ((UGCVideo)object).getUgcVideoId();
        if (object4 == null) {
            object4 = object3;
        }
        string2 = "content_id";
        hashMap.put(string2, object4);
        object4 = ((UGCVideo)object).getSubjectId();
        if (object4 == null) {
            object4 = object3;
        }
        string2 = "refer_subject_id";
        hashMap.put(string2, object4);
        object4 = ((UGCVideo)object).getBelongToCollection();
        if (object4 == null || (object4 = ((UGCVideoBelongToCollection)object4).getCollectionId()) == null) {
            object4 = object3;
        }
        string2 = "belong_to_collection_id";
        hashMap.put(string2, object4);
        object4 = String.valueOf(((SearchTab)object2).getName());
        if (secondTab != null) {
            string2 = secondTab.getTagValue();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(object4);
            ((StringBuilder)object2).append("/");
            ((StringBuilder)object2).append(string2);
            object4 = ((StringBuilder)object2).toString();
        }
        hashMap.put("page_tab_name", object4);
        object4 = String.valueOf(this.f);
        string2 = "search_from";
        hashMap.put(string2, object4);
        object = ((UGCVideo)object).getOps();
        if (object != null) {
            object3 = object;
        }
        hashMap.put("ops", object3);
        com.transsion.baselib.helper.a.a.f("/ugc_search/search_result", hashMap);
    }

    public final void z(String string2, SearchTab object, SecondTab object2, String string3) {
        HashMap hashMap = this.h();
        String string4 = "";
        if (string2 == null) {
            string2 = string4;
        }
        String string5 = "keyword";
        hashMap.put(string5, string2);
        string2 = object != null ? ((SearchTab)object).getName() : null;
        string2 = String.valueOf(string2);
        if (object2 != null) {
            object = ((SecondTab)object2).getTagValue();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((Object)string2);
            ((StringBuilder)object2).append("/");
            ((StringBuilder)object2).append((String)object);
            string2 = ((StringBuilder)object2).toString();
        }
        hashMap.put("page_tab_name", string2);
        hashMap.put("module_name", "result_second_tab_click");
        string2 = String.valueOf(this.f);
        hashMap.put("search_from", string2);
        string2 = "content_type";
        object = "ugc_video";
        hashMap.put(string2, object);
        if (string3 == null) {
            string3 = string4;
        }
        hashMap.put("ops", string3);
        com.transsion.baselib.helper.a.a.f("/ugc_search/search_result", hashMap);
    }
}

