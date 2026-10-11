package com.transsion.ugcvideodetail.hepler;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final h f68502a = new h();

    private h() {
    }

    public static /* synthetic */ void b(h hVar, String str, String str2, UGCVideo uGCVideo, String str3, String str4, String str5, String str6, Boolean bool, Integer num, int i11, Object obj) {
        String str7;
        String str8;
        String str9;
        String str10;
        Boolean bool2;
        Integer num2;
        int i12 = i11;
        if ((i12 & 8) != 0) {
            str7 = null;
        } else {
            str7 = str3;
        }
        if ((i12 & 16) != 0) {
            str8 = null;
        } else {
            str8 = str4;
        }
        if ((i12 & 32) != 0) {
            str9 = null;
        } else {
            str9 = str5;
        }
        if ((i12 & 64) != 0) {
            str10 = null;
        } else {
            str10 = str6;
        }
        if ((i12 & 128) != 0) {
            bool2 = null;
        } else {
            bool2 = bool;
        }
        if ((i12 & 256) != 0) {
            num2 = null;
        } else {
            num2 = num;
        }
        hVar.a(str, str2, uGCVideo, str7, str8, str9, str10, bool2, num2);
    }

    public final void a(String str, String str2, UGCVideo uGCVideo, String str3, String str4, String str5, String str6, Boolean bool, Integer num) {
        String str7;
        String str8;
        String str9 = str;
        String str10 = str2;
        String str11 = str3;
        String str12 = str4;
        String str13 = str5;
        String str14 = str6;
        Intrinsics.h(str10, "moduleName");
        if (str9 != null && uGCVideo != null) {
            Pair a11 = TuplesKt.a("module_name", str10);
            String ugcVideoId = uGCVideo.getUgcVideoId();
            String str15 = "";
            if (ugcVideoId == null) {
                ugcVideoId = str15;
            }
            Pair a12 = TuplesKt.a("content_id", ugcVideoId);
            UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
            if (belongToCollection == null || (str7 = belongToCollection.getCollectionId()) == null) {
                str7 = str15;
            }
            Pair a13 = TuplesKt.a("belong_to_collection_id", str7);
            Pair a14 = TuplesKt.a("content_type", "ugc_video");
            String ops = uGCVideo.getOps();
            if (ops == null) {
                ops = str15;
            }
            Map m11 = MapsKt.m(a11, a12, a13, a14, TuplesKt.a("ops", ops));
            if (!(!Intrinsics.c(str10, "hash_tag") || str11 == null || str3.length() == 0)) {
                m11.put("tag_name", str11);
            }
            if (!(!Intrinsics.c(str10, "search") || str11 == null || str3.length() == 0)) {
                List<String> searchWord = uGCVideo.getSearchWord();
                if (!(searchWord == null || (str8 = (String) CollectionsKt.k0(searchWord)) == null)) {
                    str15 = str8;
                }
                m11.put("keyword", str15);
            }
            if (str12 != null) {
                m11.put("track_id", str12);
            }
            if (bool != null) {
                m11.put("is_collection", String.valueOf(bool.booleanValue()));
            }
            if (str13 != null) {
                m11.put("parent_track_id", str13);
            }
            if (str14 != null) {
                m11.put("parent_content_id", str14);
            }
            if (num != null) {
                m11.put(RequestParameters.POSITION, String.valueOf(num.intValue()));
            }
            i.f61672a.p(str, m11);
        }
    }

    public final void c(String str, UGCVideo uGCVideo, int i11, String str2, String str3, String str4, String str5) {
        String str6;
        Intrinsics.h(str, "pageName");
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        Pair a11 = TuplesKt.a("module_name", WebConstants.FIELD_ITEM);
        Pair a12 = TuplesKt.a("page_tab_name", "foryou");
        String ugcVideoId = uGCVideo.getUgcVideoId();
        if (ugcVideoId == null) {
            ugcVideoId = "";
        }
        Pair a13 = TuplesKt.a("content_id", ugcVideoId);
        UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
        if (belongToCollection == null || (str6 = belongToCollection.getCollectionId()) == null) {
            str6 = "";
        }
        Pair a14 = TuplesKt.a("belong_to_collection_id", str6);
        Pair a15 = TuplesKt.a("content_type", "ugc_video");
        String subjectId = uGCVideo.getSubjectId();
        if (subjectId == null) {
            subjectId = "";
        }
        Pair a16 = TuplesKt.a("refer_subject_id", subjectId);
        String ops = uGCVideo.getOps();
        if (ops == null) {
            ops = "";
        }
        Pair a17 = TuplesKt.a("ops", ops);
        Pair a18 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11));
        if (str2 == null) {
            str2 = "";
        }
        Map m11 = MapsKt.m(a11, a12, a13, a14, a15, a16, a17, a18, TuplesKt.a("entrance_content_id", str2));
        if (str3 != null) {
            m11.put("track_id", str3);
        }
        if (str4 != null) {
            m11.put("parent_track_id", str4);
        }
        if (str5 != null) {
            m11.put("parent_content_id", str5);
        }
        i.f61672a.p(str, m11);
    }

    public final void d(String str, UGCVideo uGCVideo, int i11, long j11, String str2, String str3, String str4, String str5) {
        String str6;
        String str7 = str;
        String str8 = str3;
        String str9 = str4;
        String str10 = str5;
        Intrinsics.h(str7, "pageName");
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        Pair a11 = TuplesKt.a("module_name", WebConstants.FIELD_ITEM);
        Pair a12 = TuplesKt.a("browse_duration", String.valueOf(j11));
        Pair a13 = TuplesKt.a("page_tab_name", "foryou");
        String ugcVideoId = uGCVideo.getUgcVideoId();
        String str11 = "";
        if (ugcVideoId == null) {
            ugcVideoId = str11;
        }
        Pair a14 = TuplesKt.a("content_id", ugcVideoId);
        UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
        if (belongToCollection == null || (str6 = belongToCollection.getCollectionId()) == null) {
            str6 = str11;
        }
        Pair a15 = TuplesKt.a("belong_to_collection_id", str6);
        String subjectId = uGCVideo.getSubjectId();
        if (subjectId == null) {
            subjectId = str11;
        }
        Pair a16 = TuplesKt.a("refer_subject_id", subjectId);
        Pair a17 = TuplesKt.a("content_type", "ugc_video");
        String ops = uGCVideo.getOps();
        if (ops == null) {
            ops = str11;
        }
        Pair a18 = TuplesKt.a("ops", ops);
        Pair a19 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11));
        if (str2 != null) {
            str11 = str2;
        }
        Map m11 = MapsKt.m(a11, a12, a13, a14, a15, a16, a17, a18, a19, TuplesKt.a("entrance_content_id", str11));
        if (str8 != null) {
            m11.put("track_id", str8);
        }
        if (str9 != null) {
            m11.put("parent_track_id", str9);
        }
        if (str10 != null) {
            m11.put("parent_content_id", str10);
        }
        i.f61672a.D(str7, m11);
    }

    public final void e(String str, String str2, DownloadBean downloadBean, String str3, String str4, String str5) {
        Intrinsics.h(str2, "moduleName");
        if (str != null && downloadBean != null) {
            Pair a11 = TuplesKt.a("module_name", str2);
            String ugcVideoId = downloadBean.getUgcVideoId();
            String str6 = "";
            if (ugcVideoId == null) {
                ugcVideoId = str6;
            }
            Pair a12 = TuplesKt.a("content_id", ugcVideoId);
            String ugcVideoCollectionId = downloadBean.getUgcVideoCollectionId();
            if (ugcVideoCollectionId == null) {
                ugcVideoCollectionId = str6;
            }
            Pair a13 = TuplesKt.a("belong_to_collection_id", ugcVideoCollectionId);
            Pair a14 = TuplesKt.a("content_type", "ugc_video");
            String ops = downloadBean.getOps();
            if (ops != null) {
                str6 = ops;
            }
            Map m11 = MapsKt.m(a11, a12, a13, a14, TuplesKt.a("ops", str6));
            if (str3 != null) {
                m11.put("track_id", str3);
            }
            if (str4 != null) {
                m11.put("parent_track_id", str4);
            }
            if (str5 != null) {
                m11.put("parent_content_id", str5);
            }
            i.f61672a.p(str, m11);
        }
    }

    public final void f(String str, UGCVideo uGCVideo, int i11, String str2, String str3, String str4) {
        String str5;
        Intrinsics.h(str, "pageName");
        String str6 = WebConstants.FIELD_ITEM;
        Intrinsics.h(uGCVideo, str6);
        if (!Intrinsics.c(str, "/ugc_video/immersive_detail")) {
            str6 = "play_list";
        }
        Pair a11 = TuplesKt.a("module_name", str6);
        Pair a12 = TuplesKt.a("module_name", "play_list");
        String ugcVideoId = uGCVideo.getUgcVideoId();
        String str7 = "";
        if (ugcVideoId == null) {
            ugcVideoId = str7;
        }
        Pair a13 = TuplesKt.a("content_id", ugcVideoId);
        UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
        if (belongToCollection == null || (str5 = belongToCollection.getCollectionId()) == null) {
            str5 = str7;
        }
        Pair a14 = TuplesKt.a("belong_to_collection_id", str5);
        Pair a15 = TuplesKt.a("content_type", "ugc_video");
        String ops = uGCVideo.getOps();
        if (ops == null) {
            ops = str7;
        }
        Pair a16 = TuplesKt.a("ops", ops);
        Pair a17 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11));
        String subjectId = uGCVideo.getSubjectId();
        if (subjectId != null) {
            str7 = subjectId;
        }
        Map m11 = MapsKt.m(a11, a12, a13, a14, a15, a16, a17, TuplesKt.a("refer_subject_id", str7));
        if (str2 != null) {
            m11.put("track_id", str2);
        }
        if (str3 != null) {
            m11.put("parent_track_id", str3);
        }
        if (str4 != null) {
            m11.put("parent_content_id", str4);
        }
        i.f61672a.p(str, m11);
    }

    public final void g(String str, UGCVideo uGCVideo, int i11, long j11, String str2, String str3, String str4, Boolean bool) {
        String str5;
        Intrinsics.h(str, "pageName");
        String str6 = WebConstants.FIELD_ITEM;
        Intrinsics.h(uGCVideo, str6);
        if (!Intrinsics.c(str, "/ugc_video/immersive_detail")) {
            str6 = "play_list";
        }
        Pair a11 = TuplesKt.a("module_name", str6);
        Pair a12 = TuplesKt.a("browse_duration", String.valueOf(j11));
        String ugcVideoId = uGCVideo.getUgcVideoId();
        String str7 = "";
        if (ugcVideoId == null) {
            ugcVideoId = str7;
        }
        Pair a13 = TuplesKt.a("content_id", ugcVideoId);
        UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
        if (belongToCollection == null || (str5 = belongToCollection.getCollectionId()) == null) {
            str5 = str7;
        }
        Pair a14 = TuplesKt.a("belong_to_collection_id", str5);
        Pair a15 = TuplesKt.a("content_type", "ugc_video");
        String ops = uGCVideo.getOps();
        if (ops == null) {
            ops = str7;
        }
        Pair a16 = TuplesKt.a("ops", ops);
        Pair a17 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11));
        String subjectId = uGCVideo.getSubjectId();
        if (subjectId != null) {
            str7 = subjectId;
        }
        Map m11 = MapsKt.m(a11, a12, a13, a14, a15, a16, a17, TuplesKt.a("refer_subject_id", str7));
        if (bool != null) {
            m11.put("is_collection", String.valueOf(bool.booleanValue()));
        }
        if (str2 != null) {
            m11.put("track_id", str2);
        }
        if (str3 != null) {
            m11.put("parent_track_id", str3);
        }
        if (str4 != null) {
            m11.put("parent_content_id", str4);
        }
        i.f61672a.D(str, m11);
    }
}
