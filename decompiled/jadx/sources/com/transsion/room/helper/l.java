package com.transsion.room.helper;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.cloud.tmc.integration.event.EventConstants;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.web.api.WebConstants;
import hj.i;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public static final l f60486a = new l();

    private l() {
    }

    public final void a(String str) {
        Intrinsics.h(str, "pageName");
        i.f61672a.p(str, MapsKt.m(TuplesKt.a(EventConstants.KEY_SOURCE, "my_room"), TuplesKt.a("module_name", IntegrationConstants.NAVIGATION_BAR_ALL_ACTION)));
    }

    public final void b(String str, RoomItem roomItem) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        Pair a11 = TuplesKt.a(EventConstants.KEY_SOURCE, "my_room");
        Pair a12 = TuplesKt.a("module_name", WebConstants.FIELD_ITEM);
        String groupId = roomItem.getGroupId();
        if (groupId == null) {
            groupId = "";
        }
        i.f61672a.p(str, MapsKt.m(a11, a12, TuplesKt.a("group_id", groupId), TuplesKt.a("ops", roomItem.getOps())));
    }

    public final void c(String str, String str2, PostSubjectItem postSubjectItem) {
        String str3;
        String str4;
        String str5;
        String str6;
        String groupId;
        Integer subjectType;
        Intrinsics.h(str, "pageName");
        Intrinsics.h(postSubjectItem, WebConstants.FIELD_ITEM);
        Pair a11 = TuplesKt.a(EventConstants.KEY_SOURCE, str2);
        Pair a12 = TuplesKt.a("module_name", "group");
        User user = postSubjectItem.getUser();
        String str7 = "";
        if (user == null || (str3 = user.getUserId()) == null) {
            str3 = str7;
        }
        Pair a13 = TuplesKt.a("user_id", str3);
        String postId = postSubjectItem.getPostId();
        if (postId == null) {
            postId = str7;
        }
        Pair a14 = TuplesKt.a("post_id", postId);
        Media media = postSubjectItem.getMedia();
        if (media == null || (str4 = media.getMediaType()) == null) {
            str4 = str7;
        }
        Pair a15 = TuplesKt.a("post_media_type", str4);
        Subject subject = postSubjectItem.getSubject();
        if (subject == null || (str5 = subject.getSubjectId()) == null) {
            str5 = str7;
        }
        Pair a16 = TuplesKt.a("subject_id", str5);
        Subject subject2 = postSubjectItem.getSubject();
        if (subject2 == null || (subjectType = subject2.getSubjectType()) == null || (str6 = subjectType.toString()) == null) {
            str6 = str7;
        }
        Pair a17 = TuplesKt.a("subject_type", str6);
        Pair a18 = TuplesKt.a("is_cache_post", String.valueOf(postSubjectItem.isRoomCache()));
        Group group = postSubjectItem.getGroup();
        if (!(group == null || (groupId = group.getGroupId()) == null)) {
            str7 = groupId;
        }
        i.f61672a.p(str, MapsKt.m(a11, a12, a13, a14, a15, a16, a17, a18, TuplesKt.a("group_id", str7), TuplesKt.a("ops", postSubjectItem.getOps())));
    }

    public final void d(String str, String str2) {
        Intrinsics.h(str, "pageName");
        i.f61672a.p(str, MapsKt.m(TuplesKt.a(EventConstants.KEY_SOURCE, str2), TuplesKt.a("module_name", IntegrationConstants.NAVIGATION_BAR_ALL_ACTION)));
    }

    public final void e(String str, String str2, RoomItem roomItem) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "moduleName");
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        Pair a11 = TuplesKt.a("module_name", str2);
        String groupId = roomItem.getGroupId();
        if (groupId == null) {
            groupId = "";
        }
        i.f61672a.D(str, MapsKt.m(a11, TuplesKt.a("group_id", groupId), TuplesKt.a("ops", roomItem.getOps())));
    }

    public final void f(String str, String str2) {
        Intrinsics.h(str, "pageName");
        i.f61672a.p(str, MapsKt.m(TuplesKt.a(EventConstants.KEY_SOURCE, str2), TuplesKt.a("module_name", "explore")));
    }

    public final void g(String str, String str2, RoomItem roomItem) {
        String str3;
        Intrinsics.h(str, "pageName");
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        Pair a11 = TuplesKt.a(EventConstants.KEY_SOURCE, str2);
        Pair a12 = TuplesKt.a("module_name", WebConstants.FIELD_ITEM);
        String groupId = roomItem.getGroupId();
        if (groupId == null) {
            groupId = "";
        }
        Pair a13 = TuplesKt.a("group_id", groupId);
        if (Intrinsics.c(roomItem.getHasJoin(), Boolean.TRUE)) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        i.f61672a.p(str, MapsKt.m(a11, a12, a13, TuplesKt.a("has_join", str3), TuplesKt.a("ops", roomItem.getOps())));
    }

    public final void h(String str) {
        Intrinsics.h(str, "pageName");
        i.f61672a.p(str, MapsKt.m(TuplesKt.a("opt_type", "room_list_more")));
    }

    public final void i(String str, String str2, int i11, long j11, RoomItem roomItem) {
        Intrinsics.h(str2, "pageName");
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        String groupId = roomItem.getGroupId();
        if (groupId == null) {
            groupId = "";
        }
        i.f61672a.D(str2, MapsKt.m(TuplesKt.a("group_id", groupId), TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11)), TuplesKt.a(WebConstants.PAGE_FROM, str), TuplesKt.a("browse_duration", String.valueOf(j11)), TuplesKt.a("module_name", WebConstants.FIELD_ITEM), TuplesKt.a("ops", roomItem.getOps())));
    }

    public final void j(String str, String str2, int i11, RoomItem roomItem) {
        Intrinsics.h(str2, "pageName");
        Intrinsics.h(roomItem, WebConstants.FIELD_ITEM);
        String groupId = roomItem.getGroupId();
        if (groupId == null) {
            groupId = "";
        }
        i.f61672a.p(str2, MapsKt.m(TuplesKt.a("group_id", groupId), TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11)), TuplesKt.a(WebConstants.PAGE_FROM, str), TuplesKt.a("module_name", WebConstants.FIELD_ITEM), TuplesKt.a("ops", roomItem.getOps())));
    }
}
