package com.transsion.postdetail.helper;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f57755a = new a();

    private a() {
    }

    public static /* synthetic */ void B(a aVar, PostSubjectItem postSubjectItem, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "postdetail";
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        aVar.A(postSubjectItem, str, str2);
    }

    public static /* synthetic */ void D(a aVar, PostSubjectItem postSubjectItem, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "postdetail";
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        aVar.C(postSubjectItem, str, str2);
    }

    public static /* synthetic */ void b(a aVar, PostSubjectItem postSubjectItem, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "postdetail";
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        aVar.a(postSubjectItem, str, str2);
    }

    public static /* synthetic */ void d(a aVar, PostSubjectItem postSubjectItem, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "postdetail";
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        aVar.c(postSubjectItem, str, str2);
    }

    public static /* synthetic */ void f(a aVar, PostSubjectItem postSubjectItem, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "postdetail";
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        aVar.e(postSubjectItem, str, str2);
    }

    public static /* synthetic */ void j(a aVar, PostSubjectItem postSubjectItem, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "postdetail";
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        aVar.i(postSubjectItem, str, str2);
    }

    public static /* synthetic */ void n(a aVar, PostSubjectItem postSubjectItem, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "postdetail";
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        aVar.m(postSubjectItem, str, str2);
    }

    public static /* synthetic */ void q(a aVar, PostSubjectItem postSubjectItem, boolean z10, String str, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = "postdetail";
        }
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        aVar.p(postSubjectItem, z10, str, str2);
    }

    private final void r(PostSubjectItem postSubjectItem, String str, String str2, String str3) {
        String str4;
        Boolean bool;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        User user;
        String userId;
        Link link;
        Group group;
        Media media;
        Media media2;
        Subject subject;
        Subject subject2;
        HashMap hashMap = new HashMap();
        if (!(str3 == null || str3.length() == 0)) {
            hashMap.put(WebConstants.PAGE_FROM, str3);
        }
        hashMap.put("module_name", str);
        String str13 = "";
        if (postSubjectItem == null || (subject2 = postSubjectItem.getSubject()) == null || (str4 = subject2.getSubjectId()) == null) {
            str4 = str13;
        }
        hashMap.put("subject_id", str4);
        if (postSubjectItem == null || (subject = postSubjectItem.getSubject()) == null) {
            bool = null;
        } else {
            bool = subject.getHasResource();
        }
        hashMap.put("has_resource", String.valueOf(bool));
        if (postSubjectItem == null || (str5 = postSubjectItem.getPostId()) == null) {
            str5 = str13;
        }
        hashMap.put("post_id", str5);
        if (postSubjectItem == null || (media2 = postSubjectItem.getMedia()) == null || (str6 = media2.getMediaType()) == null) {
            str6 = MediaType.TEXT.getValue();
        }
        hashMap.put("post_media_type", str6);
        if (postSubjectItem == null || (str7 = postSubjectItem.getItemType()) == null) {
            str7 = PostItemType.SUBJECT.getValue();
        }
        hashMap.put("item_type", str7);
        if (postSubjectItem == null || (media = postSubjectItem.getMedia()) == null || (str8 = media.getMediaType()) == null) {
            str8 = MediaType.TEXT.getValue();
        }
        hashMap.put("post_media_type", str8);
        if (postSubjectItem == null || (group = postSubjectItem.getGroup()) == null || (str9 = group.getGroupId()) == null) {
            str9 = str13;
        }
        hashMap.put("group_id", str9);
        if (postSubjectItem == null || (str10 = postSubjectItem.getTitle()) == null) {
            str10 = str13;
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, str10);
        if (postSubjectItem == null || (link = postSubjectItem.getLink()) == null || (str11 = link.getUrl()) == null) {
            str11 = str13;
        }
        hashMap.put("link_url", str11);
        if (postSubjectItem == null || (str12 = postSubjectItem.getOps()) == null) {
            str12 = str13;
        }
        hashMap.put("ops", str12);
        if (!(postSubjectItem == null || (user = postSubjectItem.getUser()) == null || (userId = user.getUserId()) == null)) {
            str13 = userId;
        }
        hashMap.put("avatar_user_id", str13);
        com.transsion.baselib.helper.a.f52514a.g(str2, hashMap);
    }

    public static /* synthetic */ void t(a aVar, PostSubjectItem postSubjectItem, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "postdetail";
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        aVar.s(postSubjectItem, str, str2);
    }

    public static /* synthetic */ void v(a aVar, PostSubjectItem postSubjectItem, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "postdetail";
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        aVar.u(postSubjectItem, str, str2);
    }

    public static /* synthetic */ void x(a aVar, String str, String str2, String str3, int i11, long j11, PostSubjectItem postSubjectItem, String str4, int i12, Object obj) {
        String str5;
        if ((i12 & 64) != 0) {
            str5 = null;
        } else {
            str5 = str4;
        }
        aVar.w(str, str2, str3, i11, j11, postSubjectItem, str5);
    }

    public static /* synthetic */ void z(a aVar, String str, String str2, String str3, int i11, String str4, PostSubjectItem postSubjectItem, String str5, int i12, Object obj) {
        String str6;
        if ((i12 & 64) != 0) {
            str6 = null;
        } else {
            str6 = str5;
        }
        aVar.y(str, str2, str3, i11, str4, postSubjectItem, str6);
    }

    public final void A(PostSubjectItem postSubjectItem, String str, String str2) {
        Intrinsics.h(str, "pageName");
        r(postSubjectItem, "share", str, str2);
    }

    public final void C(PostSubjectItem postSubjectItem, String str, String str2) {
        Intrinsics.h(str, "pageName");
        r(postSubjectItem, "subject", str, str2);
    }

    public final void a(PostSubjectItem postSubjectItem, String str, String str2) {
        Intrinsics.h(str, "pageName");
        r(postSubjectItem, "audio_play", str, str2);
    }

    public final void c(PostSubjectItem postSubjectItem, String str, String str2) {
        Intrinsics.h(str, "pageName");
        r(postSubjectItem, "avatar", str, str2);
    }

    public final void e(PostSubjectItem postSubjectItem, String str, String str2) {
        Intrinsics.h(str, "pageName");
        r(postSubjectItem, "comment", str, str2);
    }

    public final void g(String str, int i11, long j11, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str4, "commentType");
        if (str2 == null) {
            str2 = "";
        }
        Pair a11 = TuplesKt.a("comment_id", str2);
        Pair a12 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11));
        Pair a13 = TuplesKt.a("browse_duration", String.valueOf(j11));
        Pair a14 = TuplesKt.a("module_name", "comment");
        if (str3 == null) {
            str3 = "";
        }
        Map m11 = MapsKt.m(a11, a12, a13, a14, TuplesKt.a("topic_id", str3), TuplesKt.a("comment_type", str4));
        if (!(str5 == null || str5.length() == 0)) {
            m11.put(WebConstants.PAGE_FROM, str5);
        }
        if (str6 != null) {
            m11.put("track_id", str6);
        }
        if (str7 != null) {
            m11.put("parent_track_id", str7);
        }
        if (str8 != null) {
            m11.put("parent_content_id", str8);
        }
        if (str9 != null) {
            m11.put("content_id", str9);
        }
        if (str10 != null) {
            m11.put("belong_to_collection_id", str10);
        }
        i.f61672a.D(str, m11);
    }

    public final void h(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        Intrinsics.h(str, "postId");
        Intrinsics.h(str2, "moduleName");
        Intrinsics.h(str3, "pageName");
        Intrinsics.h(str5, "commentType");
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", str2);
        hashMap.put("topic_id", str);
        hashMap.put("comment_type", str5);
        if (!(str4 == null || str4.length() == 0)) {
            hashMap.put(WebConstants.PAGE_FROM, str4);
        }
        if (str6 != null) {
            hashMap.put("track_id", str6);
        }
        if (str7 != null) {
            hashMap.put("parent_track_id", str7);
        }
        if (str8 != null) {
            hashMap.put("parent_content_id", str8);
        }
        if (str9 != null) {
            hashMap.put("content_id", str9);
        }
        if (str10 != null) {
            hashMap.put("belong_to_collection_id", str10);
        }
        com.transsion.baselib.helper.a.f52514a.g(str3, hashMap);
    }

    public final void i(PostSubjectItem postSubjectItem, String str, String str2) {
        Intrinsics.h(str, "pageName");
        r(postSubjectItem, "download", str, str2);
    }

    public final void k(PostSubjectItem postSubjectItem, String str, String str2) {
        Intrinsics.h(str, "pageName");
        r(postSubjectItem, "downloaded", str, str2);
    }

    public final void l(PostSubjectItem postSubjectItem, String str, String str2) {
        Intrinsics.h(str, "pageName");
        r(postSubjectItem, "post_feedback", str, str2);
    }

    public final void m(PostSubjectItem postSubjectItem, String str, String str2) {
        Intrinsics.h(str, "pageName");
        r(postSubjectItem, "group", str, str2);
    }

    public final void o(PostSubjectItem postSubjectItem, String str, String str2) {
        Intrinsics.h(str, "pageName");
        r(postSubjectItem, "image", str, str2);
    }

    public final void p(PostSubjectItem postSubjectItem, boolean z10, String str, String str2) {
        String str3;
        Intrinsics.h(str, "pageName");
        if (z10) {
            str3 = "dislike";
        } else {
            str3 = "like";
        }
        r(postSubjectItem, str3, str, str2);
    }

    public final void s(PostSubjectItem postSubjectItem, String str, String str2) {
        Intrinsics.h(str, "pageName");
        r(postSubjectItem, "pause", str, str2);
    }

    public final void u(PostSubjectItem postSubjectItem, String str, String str2) {
        Intrinsics.h(str, "pageName");
        r(postSubjectItem, MediaItem.MUSIC_FLOAT_STATE_PLAY, str, str2);
    }

    public final void w(String str, String str2, String str3, int i11, long j11, PostSubjectItem postSubjectItem, String str4) {
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Integer subjectType;
        String str11 = str2;
        String str12 = str3;
        Intrinsics.h(str11, "pageName");
        Intrinsics.h(str12, "subpageName");
        Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
        String postId = postSubjectItem.getPostId();
        String str13 = "";
        if (postId == null) {
            postId = str13;
        }
        Pair a11 = TuplesKt.a("post_id", postId);
        Pair a12 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11));
        Pair a13 = TuplesKt.a(WebConstants.PAGE_FROM, str);
        Pair a14 = TuplesKt.a("browse_duration", String.valueOf(j11));
        Pair a15 = TuplesKt.a("subpage_name", str12);
        Pair a16 = TuplesKt.a("module_name", WebConstants.FIELD_ITEM);
        Pair a17 = TuplesKt.a("is_cache_post", String.valueOf(postSubjectItem.isRoomCache()));
        User user = postSubjectItem.getUser();
        if (user == null || (str5 = user.getUserId()) == null) {
            str5 = str13;
        }
        Pair a18 = TuplesKt.a("user_id", str5);
        if (str4 == null) {
            Group group = postSubjectItem.getGroup();
            if (group != null) {
                str6 = group.getGroupId();
            } else {
                str6 = null;
            }
            if (str6 == null) {
                str6 = str13;
            }
        } else {
            str6 = str4;
        }
        Pair a19 = TuplesKt.a("group_id", str6);
        Subject subject = postSubjectItem.getSubject();
        if (subject == null || (str7 = subject.getSubjectId()) == null) {
            str7 = str13;
        }
        Pair a20 = TuplesKt.a("subject_id", str7);
        Subject subject2 = postSubjectItem.getSubject();
        if (subject2 == null || (subjectType = subject2.getSubjectType()) == null || (str8 = subjectType.toString()) == null) {
            str8 = str13;
        }
        Pair a21 = TuplesKt.a("subject_type", str8);
        if (postSubjectItem.getBuiltIn()) {
            str9 = "1";
        } else {
            str9 = "0";
        }
        Pair a22 = TuplesKt.a("builtin", str9);
        Media media = postSubjectItem.getMedia();
        if (media == null || (str10 = media.getMediaType()) == null) {
            str10 = MediaType.TEXT.getValue();
        }
        Pair a23 = TuplesKt.a("post_media_type", str10);
        String ops = postSubjectItem.getOps();
        if (ops != null) {
            str13 = ops;
        }
        i.f61672a.D(str11, MapsKt.m(a11, a12, a13, a14, a15, a16, a17, a18, a19, a20, a21, a22, a23, TuplesKt.a("ops", str13)));
    }

    public final void y(String str, String str2, String str3, int i11, String str4, PostSubjectItem postSubjectItem, String str5) {
        String str6;
        String str7;
        String str8;
        Integer subjectType;
        String num;
        Intrinsics.h(str2, "pageName");
        Intrinsics.h(str3, "subpageName");
        Intrinsics.h(str4, "moduleName");
        Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
        String postId = postSubjectItem.getPostId();
        String str9 = "";
        if (postId == null) {
            postId = str9;
        }
        Pair a11 = TuplesKt.a("post_id", postId);
        Pair a12 = TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11));
        Pair a13 = TuplesKt.a(WebConstants.PAGE_FROM, str);
        Pair a14 = TuplesKt.a("subpage_name", str3);
        Pair a15 = TuplesKt.a("module_name", str4);
        Pair a16 = TuplesKt.a("is_cache_post", String.valueOf(postSubjectItem.isRoomCache()));
        User user = postSubjectItem.getUser();
        if (user == null || (str6 = user.getUserId()) == null) {
            str6 = str9;
        }
        Pair a17 = TuplesKt.a("user_id", str6);
        if (str5 == null) {
            Group group = postSubjectItem.getGroup();
            if (group != null) {
                str5 = group.getGroupId();
            } else {
                str5 = null;
            }
            if (str5 == null) {
                str5 = str9;
            }
        }
        Pair a18 = TuplesKt.a("group_id", str5);
        Subject subject = postSubjectItem.getSubject();
        if (subject == null || (str7 = subject.getSubjectId()) == null) {
            str7 = str9;
        }
        Pair a19 = TuplesKt.a("subject_id", str7);
        Subject subject2 = postSubjectItem.getSubject();
        if (!(subject2 == null || (subjectType = subject2.getSubjectType()) == null || (num = subjectType.toString()) == null)) {
            str9 = num;
        }
        Pair a20 = TuplesKt.a("subject_type", str9);
        Media media = postSubjectItem.getMedia();
        if (media == null || (str8 = media.getMediaType()) == null) {
            str8 = MediaType.TEXT.getValue();
        }
        i.f61672a.p(str2, MapsKt.m(a11, a12, a13, a14, a15, a16, a17, a18, a19, a20, TuplesKt.a("post_media_type", str8), TuplesKt.a("ops", postSubjectItem.getOps())));
    }
}
