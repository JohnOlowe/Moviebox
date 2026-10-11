/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.widget;

import com.transsion.baselib.helper.a;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.GroupInfo;
import com.transsion.search.bean.HotSubject;
import com.transsion.search.bean.SuggestEntity;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.BaseSearchMainFragment;
import com.transsion.search.fragment.BaseSearchMainFragment$a;
import hj.i;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class d$a {
    private d$a() {
    }

    public /* synthetic */ d$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void a(Group object, int n8, long l8, String string2, String string3, String string4, String string5) {
        Intrinsics.h(string5, "sugSource");
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string6 = "result_item_browse";
        hashMap.put("event_type", string6);
        String string7 = "";
        if (string2 == null) {
            string2 = string7;
        }
        string6 = "keyword";
        hashMap.put(string6, string2);
        if (string3 == null) {
            string3 = string7;
        }
        hashMap.put("search_from", string3);
        String string8 = String.valueOf(n8);
        hashMap.put("index", string8);
        string8 = String.valueOf(string4);
        string2 = "tabId";
        hashMap.put(string2, string8);
        String string9 = String.valueOf(l8);
        hashMap.put("duration", string9);
        string8 = BaseSearchMainFragment.Companion.a();
        string9 = "search_id";
        hashMap.put(string9, string8);
        if (object != null && (string8 = ((Group)object).getGroupId()) != null) {
            string7 = string8;
        }
        string8 = "group_id";
        hashMap.put(string8, string7);
        object = object != null ? ((Group)object).getHasJoin() : null;
        object = String.valueOf(object);
        hashMap.put("hasJoin", object);
        hashMap.put("sug_source", string5);
        a.a.e("searchresult", hashMap);
    }

    public final void b(Group object, int n8, String string2, String string3, String string4, String string5) {
        Intrinsics.h(string5, "sugSource");
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string6 = "result_item_click";
        hashMap.put("event_type", string6);
        String string7 = "";
        if (string2 == null) {
            string2 = string7;
        }
        string6 = "keyword";
        hashMap.put(string6, string2);
        if (string3 == null) {
            string3 = string7;
        }
        hashMap.put("search_from", string3);
        String string8 = String.valueOf(n8);
        hashMap.put("index", string8);
        string8 = String.valueOf(string4);
        hashMap.put("tabId", string8);
        string8 = BaseSearchMainFragment.Companion.a();
        string2 = "search_id";
        hashMap.put(string2, string8);
        if (object != null && (string8 = ((Group)object).getGroupId()) != null) {
            string7 = string8;
        }
        string8 = "group_id";
        hashMap.put(string8, string7);
        object = object != null ? ((Group)object).getHasJoin() : null;
        object = String.valueOf(object);
        hashMap.put("hasJoin", object);
        hashMap.put("sug_source", string5);
        a.a.f("searchresult", hashMap);
    }

    public final void c(String object) {
        Intrinsics.h(object, "sugSource");
        a a9 = a.a;
        Pair pair = TuplesKt.a("event_type", "history_delete");
        Object object2 = BaseSearchMainFragment.Companion.a();
        object2 = TuplesKt.a("search_id", object2);
        object = TuplesKt.a("sug_source", object);
        Pair[] pairArray = new Pair[]{pair, object2, object};
        object = MapsKt.l(pairArray);
        a9.f("search_hot_subject", (Map)object);
    }

    public final void d(boolean bl, String string2) {
        Intrinsics.h(string2, "sugSource");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = String.valueOf(bl);
        hashMap.put("isExpand", string3);
        hashMap.put("event_type", "history_expand");
        string3 = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", string3);
        hashMap.put("sug_source", string2);
        a.a.f("search_hot_subject", hashMap);
    }

    public final void e(String string2, int n8, String string3) {
        Intrinsics.h(string3, "sugSource");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("keyword", string2);
        String string4 = String.valueOf(n8);
        hashMap.put("index", string4);
        hashMap.put("event_type", "history_browse");
        string2 = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", string2);
        hashMap.put("sug_source", string3);
        a.a.a("search_hot_subject", hashMap);
    }

    public final void f(String string2, int n8, String string3) {
        Intrinsics.h(string2, "keyWord");
        Intrinsics.h(string3, "sugSource");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("keyword", string2);
        String string4 = String.valueOf(n8);
        hashMap.put("index", string4);
        hashMap.put("event_type", "history_click");
        string2 = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", string2);
        hashMap.put("sug_source", string3);
        a.a.f("search_hot_subject", hashMap);
    }

    public final void g(String string2, int n8, String string3) {
        Intrinsics.h(string3, "sugSource");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("keyword", string2);
        String string4 = String.valueOf(n8);
        hashMap.put("index", string4);
        hashMap.put("event_type", "hot_word_browse");
        string2 = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", string2);
        hashMap.put("sug_source", string3);
        a.a.e("search_hot_subject", hashMap);
    }

    public final void h(String string2, int n8, String string3) {
        String string4 = "keyword";
        Intrinsics.h(string2, string4);
        Intrinsics.h(string3, "sugSource");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put(string4, string2);
        String string5 = String.valueOf(n8);
        hashMap.put("index", string5);
        hashMap.put("event_type", "hot_word_click");
        string2 = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", string2);
        hashMap.put("sug_source", string3);
        a.a.f("search_hot_subject", hashMap);
    }

    public final void i(String string2, String string3, String string4) {
        Intrinsics.h(string4, "sugSource");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string5 = "";
        if (string2 == null) {
            string2 = string5;
        }
        String string6 = "keyword";
        hashMap.put(string6, string2);
        if (string3 == null) {
            string3 = string5;
        }
        hashMap.put("search_from", string3);
        hashMap.put("event_type", "result_empty");
        string2 = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", string2);
        hashMap.put("sug_source", string4);
        a.a.e("searchresult", hashMap);
    }

    public final void j(VerticalRank object, int n8, long l8, String string2, String string3, String string4, String string5) {
        Intrinsics.h(string5, "sugSource");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string6 = "result_item_browse";
        hashMap.put("event_type", string6);
        Object object2 = "";
        if (string2 == null) {
            string2 = object2;
        }
        string6 = "keyword";
        hashMap.put(string6, string2);
        if (string3 == null) {
            string3 = object2;
        }
        hashMap.put("search_from", string3);
        String string7 = String.valueOf(n8);
        hashMap.put("index", string7);
        string7 = String.valueOf(string4);
        string2 = "tabId";
        hashMap.put(string2, string7);
        String string8 = String.valueOf(l8);
        hashMap.put("duration", string8);
        string7 = BaseSearchMainFragment.Companion.a();
        string8 = "search_id";
        hashMap.put(string8, string7);
        if (object != null && (object = ((VerticalRank)object).getTitle()) != null) {
            object2 = object;
        }
        hashMap.put("rank_title", (String)object2);
        hashMap.put("sug_source", string5);
        a.a.e("searchresult", hashMap);
    }

    public final void k(VerticalRank object, int n8, String string2, String string3, String string4, String string5) {
        Intrinsics.h(string5, "sugSource");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string6 = "result_item_click";
        hashMap.put("event_type", string6);
        Object object2 = "";
        if (string2 == null) {
            string2 = object2;
        }
        string6 = "keyword";
        hashMap.put(string6, string2);
        if (string3 == null) {
            string3 = object2;
        }
        hashMap.put("search_from", string3);
        String string7 = String.valueOf(n8);
        hashMap.put("index", string7);
        string7 = String.valueOf(string4);
        hashMap.put("tabId", string7);
        string7 = BaseSearchMainFragment.Companion.a();
        string2 = "search_id";
        hashMap.put(string2, string7);
        if (object != null && (object = ((VerticalRank)object).getTitle()) != null) {
            object2 = object;
        }
        hashMap.put("rank_title", (String)object2);
        hashMap.put("sug_source", string5);
        a.a.f("searchresult", hashMap);
    }

    public final void l(GroupInfo object, int n8, String string2, int n9, boolean bl, String string3) {
        Intrinsics.h(object, "group");
        Intrinsics.h(string2, "parentCategory");
        Intrinsics.h(string3, "sugSource");
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("event_type", "hot_rank_browse");
        String string4 = ((GroupInfo)object).getGroupId();
        hashMap.put("group_id", string4);
        object = ((GroupInfo)object).getOps();
        hashMap.put("ops", object);
        String string5 = String.valueOf(n8);
        hashMap.put("index", string5);
        string5 = String.valueOf(bl);
        hashMap.put("lowMemoryDevice", string5);
        hashMap.put("parentTitle", string2);
        string5 = String.valueOf(n9);
        hashMap.put("parentIndex", string5);
        object = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", object);
        hashMap.put("sug_source", string3);
        a.a.a("search_hot_subject", hashMap);
    }

    public final void m(GroupInfo object, int n8, String string2, int n9, boolean bl, String string3) {
        Intrinsics.h(object, "group");
        Intrinsics.h(string2, "parentCategory");
        Intrinsics.h(string3, "sugSource");
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("event_type", "hot_rank_click");
        String string4 = ((GroupInfo)object).getGroupId();
        hashMap.put("group_id", string4);
        String string5 = String.valueOf(n8);
        hashMap.put("index", string5);
        object = ((GroupInfo)object).getOps();
        hashMap.put("ops", object);
        string5 = String.valueOf(bl);
        hashMap.put("lowMemoryDevice", string5);
        hashMap.put("parentTitle", string2);
        string5 = String.valueOf(n9);
        hashMap.put("parentIndex", string5);
        object = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", object);
        hashMap.put("sug_source", string3);
        a.a.f("search_hot_subject", hashMap);
    }

    public final void n(HotSubject object, int n8, String string2, int n9, boolean bl, String string3) {
        Intrinsics.h(object, "hotSubject");
        Intrinsics.h(string2, "parentCategory");
        Intrinsics.h(string3, "sugSource");
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("event_type", "hot_rank_browse");
        String string4 = ((HotSubject)object).getSubjectId();
        Object object2 = "";
        if (string4 == null) {
            string4 = object2;
        }
        String string5 = "subject_id";
        hashMap.put(string5, string4);
        String string6 = String.valueOf(n8);
        hashMap.put("index", string6);
        string6 = String.valueOf(((HotSubject)object).getSubjectType());
        string4 = "subject_type";
        hashMap.put(string4, string6);
        object = ((HotSubject)object).getOps();
        if (object != null) {
            object2 = object;
        }
        hashMap.put("ops", object2);
        string6 = String.valueOf(bl);
        hashMap.put("lowMemoryDevice", string6);
        hashMap.put("parentTitle", string2);
        string6 = String.valueOf(n9);
        hashMap.put("parentIndex", string6);
        object = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", object);
        hashMap.put("sug_source", string3);
        a.a.a("search_hot_subject", hashMap);
    }

    public final void o(HotSubject object, int n8, String string2, int n9, boolean bl, String string3) {
        Intrinsics.h(object, "hotSubject");
        Intrinsics.h(string2, "parentCategory");
        Intrinsics.h(string3, "sugSource");
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("event_type", "hot_rank_click");
        String string4 = ((HotSubject)object).getSubjectId();
        Object object2 = "";
        if (string4 == null) {
            string4 = object2;
        }
        String string5 = "subject_id";
        hashMap.put(string5, string4);
        String string6 = String.valueOf(n8);
        hashMap.put("index", string6);
        string6 = String.valueOf(((HotSubject)object).getSubjectType());
        string4 = "subject_type";
        hashMap.put(string4, string6);
        object = ((HotSubject)object).getOps();
        if (object != null) {
            object2 = object;
        }
        hashMap.put("ops", object2);
        string6 = String.valueOf(bl);
        hashMap.put("lowMemoryDevice", string6);
        hashMap.put("parentTitle", string2);
        string6 = String.valueOf(n9);
        hashMap.put("parentIndex", string6);
        object = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", object);
        hashMap.put("sug_source", string3);
        a.a.f("search_hot_subject", hashMap);
    }

    public final void p(String string2, String string3, long l8, int n8, String string4) {
        Intrinsics.h(string4, "sugSource");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string5 = "event_type";
        String string6 = "result_scroll_skip";
        hashMap.put(string5, string6);
        if (string3 == null) {
            string3 = "";
        }
        hashMap.put("keyword", string3);
        string2 = String.valueOf(string2);
        hashMap.put("tabId", string2);
        string3 = String.valueOf(l8);
        hashMap.put("skip_item", string3);
        string3 = String.valueOf(n8);
        hashMap.put("fromIndex", string3);
        string2 = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", string2);
        hashMap.put("sug_source", string4);
        a.a.f("searchresult", hashMap);
    }

    public final void q(String object, String object2, String object3) {
        Object object4 = "keyword";
        Intrinsics.h(object, (String)object4);
        Object object5 = "sugSource";
        Intrinsics.h(object3, (String)object5);
        if (object2 == null) {
            object2 = "";
        }
        object2 = TuplesKt.a("search_from", object2);
        object = TuplesKt.a(object4, object);
        object4 = TuplesKt.a("event_type", "search");
        object5 = BaseSearchMainFragment.Companion.a();
        object5 = TuplesKt.a("search_id", object5);
        object3 = TuplesKt.a("sug_source", object3);
        Pair[] pairArray = new Pair[]{object2, object, object4, object5, object3};
        object = MapsKt.l(pairArray);
        a.a.b("searchresult", (Map)object);
    }

    public final void r(Staff object, int n8, long l8, String string2, String string3, String string4, String string5) {
        Intrinsics.h(string5, "sugSource");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string6 = "result_item_browse";
        hashMap.put("event_type", string6);
        Object object2 = "";
        if (string2 == null) {
            string2 = object2;
        }
        string6 = "keyword";
        hashMap.put(string6, string2);
        if (string3 == null) {
            string3 = object2;
        }
        hashMap.put("search_from", string3);
        String string7 = String.valueOf(n8);
        hashMap.put("index", string7);
        string7 = String.valueOf(string4);
        string2 = "tabId";
        hashMap.put(string2, string7);
        String string8 = String.valueOf(l8);
        hashMap.put("duration", string8);
        string7 = BaseSearchMainFragment.Companion.a();
        string8 = "search_id";
        hashMap.put(string8, string7);
        if (object == null || (string7 = ((Staff)object).getStaffId()) == null) {
            string7 = object2;
        }
        string8 = "staff_id";
        hashMap.put(string8, string7);
        if (object != null && (object = ((Staff)object).getOps()) != null) {
            object2 = object;
        }
        hashMap.put("ops", (String)object2);
        hashMap.put("sug_source", string5);
        a.a.e("searchresult", hashMap);
    }

    public final void s(Staff object, int n8, String string2, String string3, String string4, String string5) {
        Intrinsics.h(string5, "sugSource");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string6 = "result_item_click";
        hashMap.put("event_type", string6);
        Object object2 = "";
        if (string2 == null) {
            string2 = object2;
        }
        string6 = "keyword";
        hashMap.put(string6, string2);
        if (string3 == null) {
            string3 = object2;
        }
        hashMap.put("search_from", string3);
        String string7 = String.valueOf(n8);
        hashMap.put("index", string7);
        string7 = String.valueOf(string4);
        hashMap.put("tabId", string7);
        string7 = BaseSearchMainFragment.Companion.a();
        string2 = "search_id";
        hashMap.put(string2, string7);
        if (object == null || (string7 = ((Staff)object).getStaffId()) == null) {
            string7 = object2;
        }
        string2 = "staff_id";
        hashMap.put(string2, string7);
        if (object != null && (object = ((Staff)object).getOps()) != null) {
            object2 = object;
        }
        hashMap.put("ops", (String)object2);
        hashMap.put("sug_source", string5);
        a.a.f("searchresult", hashMap);
    }

    public final void t(Subject object, int n8, long l8, String string2, String string3, String string4, String string5) {
        int n9;
        Intrinsics.h(string5, "sugSource");
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string6 = "result_item_browse";
        hashMap.put("event_type", string6);
        Object object2 = "";
        if (string2 == null) {
            string2 = object2;
        }
        string6 = "keyword";
        hashMap.put(string6, string2);
        if (string3 == null) {
            string3 = object2;
        }
        hashMap.put("search_from", string3);
        Object object3 = String.valueOf(n8);
        hashMap.put("index", object3);
        object3 = String.valueOf(string4);
        string2 = "tabId";
        hashMap.put(string2, object3);
        String string7 = String.valueOf(l8);
        hashMap.put("duration", string7);
        object3 = BaseSearchMainFragment.Companion.a();
        string7 = "search_id";
        hashMap.put(string7, object3);
        if (object == null || (object3 = ((Subject)object).getSubjectId()) == null) {
            object3 = object2;
        }
        string7 = "subject_id";
        hashMap.put(string7, object3);
        if (object != null) {
            object3 = ((Subject)object).getSubjectType();
        } else {
            n8 = 0;
            object3 = null;
        }
        object3 = String.valueOf(object3);
        string7 = "subject_type";
        hashMap.put(string7, object3);
        if (object == null || (object3 = ((Subject)object).getOps()) == null) {
            object3 = object2;
        }
        string7 = "ops";
        hashMap.put(string7, object3);
        if (object != null && (object = Integer.valueOf(n9 = ((Subject)object).getSeason()).toString()) != null) {
            object2 = object;
        }
        hashMap.put("season", object2);
        hashMap.put("sug_source", string5);
        a.a.e("searchresult", hashMap);
    }

    public final void u(Subject object, int n8, String object2, String string2, String string3, String string4) {
        int n9;
        int n10;
        Intrinsics.h(string4, "sugSource");
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        String string5 = "result_item_click";
        hashMap.put("event_type", string5);
        Object object3 = "";
        if (object2 == null) {
            object2 = object3;
        }
        string5 = "keyword";
        hashMap.put(string5, object2);
        if (string2 == null) {
            string2 = object3;
        }
        hashMap.put("search_from", string2);
        String string6 = String.valueOf(n8);
        hashMap.put("index", string6);
        string6 = String.valueOf(string3);
        hashMap.put("tabId", string6);
        string6 = BaseSearchMainFragment.Companion.a();
        object2 = "search_id";
        hashMap.put(object2, string6);
        if (object == null || (string6 = ((Subject)object).getSubjectId()) == null) {
            string6 = object3;
        }
        object2 = "subject_id";
        hashMap.put(object2, string6);
        n8 = 0;
        string6 = null;
        if (object != null) {
            object2 = ((Subject)object).getSubjectType();
        } else {
            n10 = 0;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        string2 = "subject_type";
        hashMap.put(string2, object2);
        if (object == null || (object2 = ((Subject)object).getOps()) == null) {
            object2 = object3;
        }
        string2 = "ops";
        hashMap.put(string2, object2);
        if (object != null && (object2 = ((Subject)object).getPlayUrl()) != null) {
            object2 = ((PlayUrl)object2).getPlayUrl();
        } else {
            n10 = 0;
            object2 = null;
        }
        if (object2 != null && (n10 = object2.length()) != 0) {
            if (object != null && (object2 = ((Subject)object).getPlayUrl()) != null) {
                string6 = ((PlayUrl)object2).getUrlType();
            }
            string6 = String.valueOf(string6);
        } else {
            string6 = "NOT_URL";
        }
        object2 = "jump_type";
        hashMap.put(object2, string6);
        if (object != null && (object = Integer.valueOf(n9 = ((Subject)object).getSeason()).toString()) != null) {
            object3 = object;
        }
        hashMap.put("season", object3);
        hashMap.put("sug_source", string4);
        a.a.f("searchresult", hashMap);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void v(SuggestEntity object, Integer object2, String string2, String object3, String string3) {
        Throwable throwable2;
        block6: {
            Object object4;
            Object object5;
            Intrinsics.h(string2, "keyWord");
            HashMap<String, Object> hashMap = "sugSource";
            Intrinsics.h(string3, (String)((Object)hashMap));
            try {
                hashMap = Result.Companion;
                hashMap = new HashMap<String, Object>();
                object5 = "type";
                object4 = object != null ? ((SuggestEntity)object).getType() : null;
            }
            catch (Throwable throwable2) {
                break block6;
            }
            object4 = String.valueOf(object4);
            hashMap.put((String)object5, object4);
            object5 = "key_word";
            hashMap.put((String)object5, string2);
            string2 = "ops";
            object5 = "";
            if (object3 == null) {
                object3 = object5;
            }
            hashMap.put(string2, object3);
            string2 = "title";
            if (object == null || (object3 = ((SuggestEntity)object).getWord()) == null) {
                object3 = object5;
            }
            hashMap.put(string2, object3);
            string2 = "subject_id";
            if (object == null || (object3 = ((SuggestEntity)object).getSubject()) == null || (object3 = ((Subject)object3).getSubjectId()) == null) {
                object3 = object5;
            }
            hashMap.put(string2, object3);
            string2 = "word";
            if (object != null && (object = ((SuggestEntity)object).getVerticalRank()) != null && (object = ((VerticalRank)object).getTitle()) != null) {
                object5 = object;
            }
            hashMap.put(string2, object5);
            object = "index";
            object2 = String.valueOf(object2);
            hashMap.put((String)object, object2);
            object = "search_id";
            object2 = BaseSearchMainFragment.Companion;
            object2 = ((BaseSearchMainFragment$a)object2).a();
            hashMap.put((String)object, object2);
            object = "sug_source";
            hashMap.put((String)object, string3);
            object = i.a;
            object2 = "search_suggest";
            ((i)object).D((String)object2, hashMap);
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        object2 = Result.Companion;
        Object object6 = ResultKt.a(throwable2);
        Result.constructor-impl(object6);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void w(SuggestEntity object, int n8, String string2, String object2, String string3) {
        Throwable throwable2;
        block7: {
            Object object3;
            Object object4;
            Intrinsics.h(string2, "keyWord");
            HashMap<String, Object> hashMap = "sugSource";
            Intrinsics.h(string3, (String)((Object)hashMap));
            try {
                hashMap = Result.Companion;
                hashMap = new HashMap<String, Object>();
                object4 = "type";
                object3 = object != null ? ((SuggestEntity)object).getType() : null;
            }
            catch (Throwable throwable2) {
                break block7;
            }
            object3 = String.valueOf(object3);
            hashMap.put((String)object4, object3);
            object4 = "key_word";
            hashMap.put((String)object4, string2);
            string2 = "ops";
            object4 = "";
            if (object2 == null) {
                object2 = object4;
            }
            hashMap.put(string2, object2);
            string2 = "title";
            if (object == null || (object2 = ((SuggestEntity)object).getWord()) == null) {
                object2 = object4;
            }
            hashMap.put(string2, object2);
            string2 = "subject_id";
            if (object == null || (object2 = ((SuggestEntity)object).getSubject()) == null || (object2 = ((Subject)object2).getSubjectId()) == null) {
                object2 = object4;
            }
            hashMap.put(string2, object2);
            string2 = "word";
            if (object == null || (object2 = ((SuggestEntity)object).getVerticalRank()) == null || (object2 = ((VerticalRank)object2).getTitle()) == null) {
                object2 = object4;
            }
            hashMap.put(string2, object2);
            string2 = "staff_id";
            if (object != null && (object = ((SuggestEntity)object).getStaff()) != null && (object = ((Staff)object).getStaffId()) != null) {
                object4 = object;
            }
            hashMap.put(string2, object4);
            object = "index";
            Object object5 = String.valueOf(n8);
            hashMap.put((String)object, object5);
            object = "search_id";
            object5 = BaseSearchMainFragment.Companion;
            object5 = ((BaseSearchMainFragment$a)object5).a();
            hashMap.put((String)object, object5);
            object = "sug_source";
            hashMap.put((String)object, string3);
            object = i.a;
            object5 = "search_suggest";
            ((i)object).p((String)object5, hashMap);
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object6 = ResultKt.a(throwable2);
        Result.constructor-impl(object6);
    }

    public final void x(String string2, String string3, String string4) {
        Intrinsics.h(string4, "sugSource");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("keyword", string2);
        string2 = String.valueOf(string3);
        hashMap.put("tabId", string2);
        hashMap.put("event_type", "result_tab_click");
        string2 = BaseSearchMainFragment.Companion.a();
        hashMap.put("search_id", string2);
        hashMap.put("sug_source", string4);
        a.a.f("searchresult", hashMap);
    }
}

