package com.transsion.search.widget;

import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.bean.GroupInfo;
import com.transsion.search.bean.HotSubject;
import com.transsion.search.bean.SuggestEntity;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.BaseSearchMainFragment;
import com.transsion.search.fragment.hot.SearchHotFragment;
import hj.i;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final a f61074a = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Group group, int i11, long j11, String str, String str2, String str3, String str4) {
            Boolean bool;
            String groupId;
            Intrinsics.h(str4, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "result_item_browse");
            String str5 = "";
            if (str == null) {
                str = str5;
            }
            hashMap.put("keyword", str);
            if (str2 == null) {
                str2 = str5;
            }
            hashMap.put("search_from", str2);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("tabId", String.valueOf(str3));
            hashMap.put("duration", String.valueOf(j11));
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            if (!(group == null || (groupId = group.getGroupId()) == null)) {
                str5 = groupId;
            }
            hashMap.put("group_id", str5);
            if (group != null) {
                bool = group.getHasJoin();
            } else {
                bool = null;
            }
            hashMap.put("hasJoin", String.valueOf(bool));
            hashMap.put("sug_source", str4);
            com.transsion.baselib.helper.a.f52514a.e("searchresult", hashMap);
        }

        public final void b(Group group, int i11, String str, String str2, String str3, String str4) {
            Boolean bool;
            String groupId;
            Intrinsics.h(str4, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "result_item_click");
            String str5 = "";
            if (str == null) {
                str = str5;
            }
            hashMap.put("keyword", str);
            if (str2 == null) {
                str2 = str5;
            }
            hashMap.put("search_from", str2);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("tabId", String.valueOf(str3));
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            if (!(group == null || (groupId = group.getGroupId()) == null)) {
                str5 = groupId;
            }
            hashMap.put("group_id", str5);
            if (group != null) {
                bool = group.getHasJoin();
            } else {
                bool = null;
            }
            hashMap.put("hasJoin", String.valueOf(bool));
            hashMap.put("sug_source", str4);
            com.transsion.baselib.helper.a.f52514a.f("searchresult", hashMap);
        }

        public final void c(String str) {
            Intrinsics.h(str, "sugSource");
            com.transsion.baselib.helper.a.f52514a.f(SearchHotFragment.PAGE_NAME, MapsKt.l(TuplesKt.a("event_type", "history_delete"), TuplesKt.a("search_id", BaseSearchMainFragment.Companion.a()), TuplesKt.a("sug_source", str)));
        }

        public final void d(boolean z10, String str) {
            Intrinsics.h(str, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("isExpand", String.valueOf(z10));
            hashMap.put("event_type", "history_expand");
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            hashMap.put("sug_source", str);
            com.transsion.baselib.helper.a.f52514a.f(SearchHotFragment.PAGE_NAME, hashMap);
        }

        public final void e(String str, int i11, String str2) {
            Intrinsics.h(str2, "sugSource");
            HashMap hashMap = new HashMap();
            if (str == null) {
                str = "";
            }
            hashMap.put("keyword", str);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("event_type", "history_browse");
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            hashMap.put("sug_source", str2);
            com.transsion.baselib.helper.a.f52514a.a(SearchHotFragment.PAGE_NAME, hashMap);
        }

        public final void f(String str, int i11, String str2) {
            Intrinsics.h(str, "keyWord");
            Intrinsics.h(str2, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("keyword", str);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("event_type", "history_click");
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            hashMap.put("sug_source", str2);
            com.transsion.baselib.helper.a.f52514a.f(SearchHotFragment.PAGE_NAME, hashMap);
        }

        public final void g(String str, int i11, String str2) {
            Intrinsics.h(str2, "sugSource");
            HashMap hashMap = new HashMap();
            if (str == null) {
                str = "";
            }
            hashMap.put("keyword", str);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("event_type", "hot_word_browse");
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            hashMap.put("sug_source", str2);
            com.transsion.baselib.helper.a.f52514a.e(SearchHotFragment.PAGE_NAME, hashMap);
        }

        public final void h(String str, int i11, String str2) {
            Intrinsics.h(str, "keyword");
            Intrinsics.h(str2, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("keyword", str);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("event_type", "hot_word_click");
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            hashMap.put("sug_source", str2);
            com.transsion.baselib.helper.a.f52514a.f(SearchHotFragment.PAGE_NAME, hashMap);
        }

        public final void i(String str, String str2, String str3) {
            Intrinsics.h(str3, "sugSource");
            HashMap hashMap = new HashMap();
            if (str == null) {
                str = "";
            }
            hashMap.put("keyword", str);
            if (str2 == null) {
                str2 = "";
            }
            hashMap.put("search_from", str2);
            hashMap.put("event_type", "result_empty");
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            hashMap.put("sug_source", str3);
            com.transsion.baselib.helper.a.f52514a.e("searchresult", hashMap);
        }

        public final void j(VerticalRank verticalRank, int i11, long j11, String str, String str2, String str3, String str4) {
            String title;
            Intrinsics.h(str4, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "result_item_browse");
            String str5 = "";
            if (str == null) {
                str = str5;
            }
            hashMap.put("keyword", str);
            if (str2 == null) {
                str2 = str5;
            }
            hashMap.put("search_from", str2);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("tabId", String.valueOf(str3));
            hashMap.put("duration", String.valueOf(j11));
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            if (!(verticalRank == null || (title = verticalRank.getTitle()) == null)) {
                str5 = title;
            }
            hashMap.put("rank_title", str5);
            hashMap.put("sug_source", str4);
            com.transsion.baselib.helper.a.f52514a.e("searchresult", hashMap);
        }

        public final void k(VerticalRank verticalRank, int i11, String str, String str2, String str3, String str4) {
            String title;
            Intrinsics.h(str4, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "result_item_click");
            String str5 = "";
            if (str == null) {
                str = str5;
            }
            hashMap.put("keyword", str);
            if (str2 == null) {
                str2 = str5;
            }
            hashMap.put("search_from", str2);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("tabId", String.valueOf(str3));
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            if (!(verticalRank == null || (title = verticalRank.getTitle()) == null)) {
                str5 = title;
            }
            hashMap.put("rank_title", str5);
            hashMap.put("sug_source", str4);
            com.transsion.baselib.helper.a.f52514a.f("searchresult", hashMap);
        }

        public final void l(GroupInfo groupInfo, int i11, String str, int i12, boolean z10, String str2) {
            Intrinsics.h(groupInfo, "group");
            Intrinsics.h(str, "parentCategory");
            Intrinsics.h(str2, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "hot_rank_browse");
            hashMap.put("group_id", groupInfo.getGroupId());
            hashMap.put("ops", groupInfo.getOps());
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("lowMemoryDevice", String.valueOf(z10));
            hashMap.put("parentTitle", str);
            hashMap.put("parentIndex", String.valueOf(i12));
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            hashMap.put("sug_source", str2);
            com.transsion.baselib.helper.a.f52514a.a(SearchHotFragment.PAGE_NAME, hashMap);
        }

        public final void m(GroupInfo groupInfo, int i11, String str, int i12, boolean z10, String str2) {
            Intrinsics.h(groupInfo, "group");
            Intrinsics.h(str, "parentCategory");
            Intrinsics.h(str2, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "hot_rank_click");
            hashMap.put("group_id", groupInfo.getGroupId());
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("ops", groupInfo.getOps());
            hashMap.put("lowMemoryDevice", String.valueOf(z10));
            hashMap.put("parentTitle", str);
            hashMap.put("parentIndex", String.valueOf(i12));
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            hashMap.put("sug_source", str2);
            com.transsion.baselib.helper.a.f52514a.f(SearchHotFragment.PAGE_NAME, hashMap);
        }

        public final void n(HotSubject hotSubject, int i11, String str, int i12, boolean z10, String str2) {
            Intrinsics.h(hotSubject, "hotSubject");
            Intrinsics.h(str, "parentCategory");
            Intrinsics.h(str2, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "hot_rank_browse");
            String subjectId = hotSubject.getSubjectId();
            String str3 = "";
            if (subjectId == null) {
                subjectId = str3;
            }
            hashMap.put("subject_id", subjectId);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("subject_type", String.valueOf(hotSubject.getSubjectType()));
            String ops = hotSubject.getOps();
            if (ops != null) {
                str3 = ops;
            }
            hashMap.put("ops", str3);
            hashMap.put("lowMemoryDevice", String.valueOf(z10));
            hashMap.put("parentTitle", str);
            hashMap.put("parentIndex", String.valueOf(i12));
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            hashMap.put("sug_source", str2);
            com.transsion.baselib.helper.a.f52514a.a(SearchHotFragment.PAGE_NAME, hashMap);
        }

        public final void o(HotSubject hotSubject, int i11, String str, int i12, boolean z10, String str2) {
            Intrinsics.h(hotSubject, "hotSubject");
            Intrinsics.h(str, "parentCategory");
            Intrinsics.h(str2, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "hot_rank_click");
            String subjectId = hotSubject.getSubjectId();
            String str3 = "";
            if (subjectId == null) {
                subjectId = str3;
            }
            hashMap.put("subject_id", subjectId);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("subject_type", String.valueOf(hotSubject.getSubjectType()));
            String ops = hotSubject.getOps();
            if (ops != null) {
                str3 = ops;
            }
            hashMap.put("ops", str3);
            hashMap.put("lowMemoryDevice", String.valueOf(z10));
            hashMap.put("parentTitle", str);
            hashMap.put("parentIndex", String.valueOf(i12));
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            hashMap.put("sug_source", str2);
            com.transsion.baselib.helper.a.f52514a.f(SearchHotFragment.PAGE_NAME, hashMap);
        }

        public final void p(String str, String str2, long j11, int i11, String str3) {
            Intrinsics.h(str3, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "result_scroll_skip");
            if (str2 == null) {
                str2 = "";
            }
            hashMap.put("keyword", str2);
            hashMap.put("tabId", String.valueOf(str));
            hashMap.put("skip_item", String.valueOf(j11));
            hashMap.put("fromIndex", String.valueOf(i11));
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            hashMap.put("sug_source", str3);
            com.transsion.baselib.helper.a.f52514a.f("searchresult", hashMap);
        }

        public final void q(String str, String str2, String str3) {
            Intrinsics.h(str, "keyword");
            Intrinsics.h(str3, "sugSource");
            if (str2 == null) {
                str2 = "";
            }
            com.transsion.baselib.helper.a.f52514a.b("searchresult", MapsKt.l(TuplesKt.a("search_from", str2), TuplesKt.a("keyword", str), TuplesKt.a("event_type", "search"), TuplesKt.a("search_id", BaseSearchMainFragment.Companion.a()), TuplesKt.a("sug_source", str3)));
        }

        public final void r(Staff staff, int i11, long j11, String str, String str2, String str3, String str4) {
            String str5;
            String ops;
            Intrinsics.h(str4, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "result_item_browse");
            String str6 = "";
            if (str == null) {
                str = str6;
            }
            hashMap.put("keyword", str);
            if (str2 == null) {
                str2 = str6;
            }
            hashMap.put("search_from", str2);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("tabId", String.valueOf(str3));
            hashMap.put("duration", String.valueOf(j11));
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            if (staff == null || (str5 = staff.getStaffId()) == null) {
                str5 = str6;
            }
            hashMap.put("staff_id", str5);
            if (!(staff == null || (ops = staff.getOps()) == null)) {
                str6 = ops;
            }
            hashMap.put("ops", str6);
            hashMap.put("sug_source", str4);
            com.transsion.baselib.helper.a.f52514a.e("searchresult", hashMap);
        }

        public final void s(Staff staff, int i11, String str, String str2, String str3, String str4) {
            String str5;
            String ops;
            Intrinsics.h(str4, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "result_item_click");
            String str6 = "";
            if (str == null) {
                str = str6;
            }
            hashMap.put("keyword", str);
            if (str2 == null) {
                str2 = str6;
            }
            hashMap.put("search_from", str2);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("tabId", String.valueOf(str3));
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            if (staff == null || (str5 = staff.getStaffId()) == null) {
                str5 = str6;
            }
            hashMap.put("staff_id", str5);
            if (!(staff == null || (ops = staff.getOps()) == null)) {
                str6 = ops;
            }
            hashMap.put("ops", str6);
            hashMap.put("sug_source", str4);
            com.transsion.baselib.helper.a.f52514a.f("searchresult", hashMap);
        }

        public final void t(Subject subject, int i11, long j11, String str, String str2, String str3, String str4) {
            String str5;
            Integer num;
            String str6;
            String num2;
            Intrinsics.h(str4, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "result_item_browse");
            String str7 = "";
            if (str == null) {
                str = str7;
            }
            hashMap.put("keyword", str);
            if (str2 == null) {
                str2 = str7;
            }
            hashMap.put("search_from", str2);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("tabId", String.valueOf(str3));
            hashMap.put("duration", String.valueOf(j11));
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            if (subject == null || (str5 = subject.getSubjectId()) == null) {
                str5 = str7;
            }
            hashMap.put("subject_id", str5);
            if (subject != null) {
                num = subject.getSubjectType();
            } else {
                num = null;
            }
            hashMap.put("subject_type", String.valueOf(num));
            if (subject == null || (str6 = subject.getOps()) == null) {
                str6 = str7;
            }
            hashMap.put("ops", str6);
            if (!(subject == null || (num2 = Integer.valueOf(subject.getSeason()).toString()) == null)) {
                str7 = num2;
            }
            hashMap.put("season", str7);
            hashMap.put("sug_source", str4);
            com.transsion.baselib.helper.a.f52514a.e("searchresult", hashMap);
        }

        public final void u(Subject subject, int i11, String str, String str2, String str3, String str4) {
            String str5;
            Integer num;
            String str6;
            String str7;
            String str8;
            String num2;
            PlayUrl playUrl;
            PlayUrl playUrl2;
            Intrinsics.h(str4, "sugSource");
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "result_item_click");
            String str9 = "";
            if (str == null) {
                str = str9;
            }
            hashMap.put("keyword", str);
            if (str2 == null) {
                str2 = str9;
            }
            hashMap.put("search_from", str2);
            hashMap.put("index", String.valueOf(i11));
            hashMap.put("tabId", String.valueOf(str3));
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            if (subject == null || (str5 = subject.getSubjectId()) == null) {
                str5 = str9;
            }
            hashMap.put("subject_id", str5);
            String str10 = null;
            if (subject != null) {
                num = subject.getSubjectType();
            } else {
                num = null;
            }
            hashMap.put("subject_type", String.valueOf(num));
            if (subject == null || (str6 = subject.getOps()) == null) {
                str6 = str9;
            }
            hashMap.put("ops", str6);
            if (subject == null || (playUrl2 = subject.getPlayUrl()) == null) {
                str7 = null;
            } else {
                str7 = playUrl2.getPlayUrl();
            }
            if (str7 == null || str7.length() == 0) {
                str8 = "NOT_URL";
            } else {
                if (!(subject == null || (playUrl = subject.getPlayUrl()) == null)) {
                    str10 = playUrl.getUrlType();
                }
                str8 = String.valueOf(str10);
            }
            hashMap.put("jump_type", str8);
            if (!(subject == null || (num2 = Integer.valueOf(subject.getSeason()).toString()) == null)) {
                str9 = num2;
            }
            hashMap.put("season", str9);
            hashMap.put("sug_source", str4);
            com.transsion.baselib.helper.a.f52514a.f("searchresult", hashMap);
        }

        public final void v(SuggestEntity suggestEntity, Integer num, String str, String str2, String str3) {
            Integer num2;
            String str4;
            String str5;
            VerticalRank verticalRank;
            Subject subject;
            Intrinsics.h(str, "keyWord");
            Intrinsics.h(str3, "sugSource");
            try {
                Result.Companion companion = Result.Companion;
                HashMap hashMap = new HashMap();
                if (suggestEntity != null) {
                    num2 = suggestEntity.getType();
                } else {
                    num2 = null;
                }
                hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(num2));
                hashMap.put(MBridgeConstans.KEY_WORD, str);
                String str6 = "";
                if (str2 == null) {
                    str2 = str6;
                }
                hashMap.put("ops", str2);
                if (suggestEntity == null || (str4 = suggestEntity.getWord()) == null) {
                    str4 = str6;
                }
                hashMap.put(CampaignEx.JSON_KEY_TITLE, str4);
                if (suggestEntity == null || (subject = suggestEntity.getSubject()) == null || (str5 = subject.getSubjectId()) == null) {
                    str5 = str6;
                }
                hashMap.put("subject_id", str5);
                if (!(suggestEntity == null || (verticalRank = suggestEntity.getVerticalRank()) == null)) {
                    String title = verticalRank.getTitle();
                    if (title != null) {
                        str6 = title;
                    }
                }
                hashMap.put("word", str6);
                hashMap.put("index", String.valueOf(num));
                hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
                hashMap.put("sug_source", str3);
                i.f61672a.D("search_suggest", hashMap);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }

        public final void w(SuggestEntity suggestEntity, int i11, String str, String str2, String str3) {
            Integer num;
            String str4;
            String str5;
            String str6;
            Staff staff;
            VerticalRank verticalRank;
            Subject subject;
            Intrinsics.h(str, "keyWord");
            Intrinsics.h(str3, "sugSource");
            try {
                Result.Companion companion = Result.Companion;
                HashMap hashMap = new HashMap();
                if (suggestEntity != null) {
                    num = suggestEntity.getType();
                } else {
                    num = null;
                }
                hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(num));
                hashMap.put(MBridgeConstans.KEY_WORD, str);
                String str7 = "";
                if (str2 == null) {
                    str2 = str7;
                }
                hashMap.put("ops", str2);
                if (suggestEntity == null || (str4 = suggestEntity.getWord()) == null) {
                    str4 = str7;
                }
                hashMap.put(CampaignEx.JSON_KEY_TITLE, str4);
                if (suggestEntity == null || (subject = suggestEntity.getSubject()) == null || (str5 = subject.getSubjectId()) == null) {
                    str5 = str7;
                }
                hashMap.put("subject_id", str5);
                if (suggestEntity == null || (verticalRank = suggestEntity.getVerticalRank()) == null || (str6 = verticalRank.getTitle()) == null) {
                    str6 = str7;
                }
                hashMap.put("word", str6);
                if (!(suggestEntity == null || (staff = suggestEntity.getStaff()) == null)) {
                    String staffId = staff.getStaffId();
                    if (staffId != null) {
                        str7 = staffId;
                    }
                }
                hashMap.put("staff_id", str7);
                hashMap.put("index", String.valueOf(i11));
                hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
                hashMap.put("sug_source", str3);
                i.f61672a.p("search_suggest", hashMap);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }

        public final void x(String str, String str2, String str3) {
            Intrinsics.h(str3, "sugSource");
            HashMap hashMap = new HashMap();
            if (str == null) {
                str = "";
            }
            hashMap.put("keyword", str);
            hashMap.put("tabId", String.valueOf(str2));
            hashMap.put("event_type", "result_tab_click");
            hashMap.put("search_id", BaseSearchMainFragment.Companion.a());
            hashMap.put("sug_source", str3);
            com.transsion.baselib.helper.a.f52514a.f("searchresult", hashMap);
        }

        private a() {
        }
    }
}
