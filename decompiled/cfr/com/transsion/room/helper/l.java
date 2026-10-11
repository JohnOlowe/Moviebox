/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import hj.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

public final class l {
    public static final l a;

    static {
        l l8;
        a = l8 = new l();
    }

    private l() {
    }

    public final void a(String string2) {
        Intrinsics.h(string2, "pageName");
        Object object = TuplesKt.a("source", "my_room");
        Pair pair = TuplesKt.a("module_name", "all");
        Pair[] pairArray = new Pair[]{object, pair};
        object = MapsKt.m(pairArray);
        i.a.p(string2, (Map)object);
    }

    public final void b(String string2, RoomItem object) {
        Intrinsics.h(string2, "pageName");
        Object object2 = "item";
        Intrinsics.h(object, (String)object2);
        Pair pair = TuplesKt.a("source", "my_room");
        object2 = TuplesKt.a("module_name", object2);
        Object object3 = ((RoomItem)object).getGroupId();
        if (object3 == null) {
            object3 = "";
        }
        object3 = TuplesKt.a("group_id", object3);
        object = ((RoomItem)object).getOps();
        object = TuplesKt.a("ops", object);
        Pair[] pairArray = new Pair[]{pair, object2, object3, object};
        object = MapsKt.m(pairArray);
        i.a.p(string2, (Map)object);
    }

    public final void c(String string2, String object, PostSubjectItem object2) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(object2, "item");
        object = TuplesKt.a("source", object);
        Pair pair = TuplesKt.a("module_name", "group");
        Object object3 = ((PostSubjectItem)object2).getUser();
        Object object4 = "";
        if (object3 == null || (object3 = ((User)object3).getUserId()) == null) {
            object3 = object4;
        }
        object3 = TuplesKt.a("user_id", object3);
        Object object5 = ((PostSubjectItem)object2).getPostId();
        if (object5 == null) {
            object5 = object4;
        }
        object5 = TuplesKt.a("post_id", object5);
        Object object6 = ((PostSubjectItem)object2).getMedia();
        if (object6 == null || (object6 = ((Media)object6).getMediaType()) == null) {
            object6 = object4;
        }
        object6 = TuplesKt.a("post_media_type", object6);
        Object object7 = ((PostSubjectItem)object2).getSubject();
        if (object7 == null || (object7 = ((Subject)object7).getSubjectId()) == null) {
            object7 = object4;
        }
        object7 = TuplesKt.a("subject_id", object7);
        Object object8 = ((PostSubjectItem)object2).getSubject();
        if (object8 == null || (object8 = ((Subject)object8).getSubjectType()) == null || (object8 = ((Integer)object8).toString()) == null) {
            object8 = object4;
        }
        object8 = TuplesKt.a("subject_type", object8);
        boolean bl = ((PostSubjectItem)object2).isRoomCache();
        Object object9 = String.valueOf(bl);
        object9 = TuplesKt.a("is_cache_post", object9);
        Object object10 = ((PostSubjectItem)object2).getGroup();
        if (object10 != null && (object10 = object10.getGroupId()) != null) {
            object4 = object10;
        }
        object4 = TuplesKt.a("group_id", object4);
        object2 = ((PostSubjectItem)object2).getOps();
        object2 = TuplesKt.a("ops", object2);
        object10 = new Pair[]{object, pair, object3, object5, object6, object7, object8, object9, object4, object2};
        object = MapsKt.m(object10);
        i.a.p(string2, (Map)object);
    }

    public final void d(String string2, String object) {
        Intrinsics.h(string2, "pageName");
        object = TuplesKt.a("source", object);
        Pair pair = TuplesKt.a("module_name", "all");
        Pair[] pairArray = new Pair[]{object, pair};
        object = MapsKt.m(pairArray);
        i.a.p(string2, (Map)object);
    }

    public final void e(String string2, String object, RoomItem object2) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(object, "moduleName");
        Intrinsics.h(object2, "item");
        object = TuplesKt.a("module_name", object);
        Object object3 = ((RoomItem)object2).getGroupId();
        if (object3 == null) {
            object3 = "";
        }
        object3 = TuplesKt.a("group_id", object3);
        object2 = ((RoomItem)object2).getOps();
        object2 = TuplesKt.a("ops", object2);
        Pair[] pairArray = new Pair[]{object, object3, object2};
        object = MapsKt.m(pairArray);
        i.a.D(string2, (Map)object);
    }

    public final void f(String string2, String object) {
        Intrinsics.h(string2, "pageName");
        object = TuplesKt.a("source", object);
        Pair pair = TuplesKt.a("module_name", "explore");
        Pair[] pairArray = new Pair[]{object, pair};
        object = MapsKt.m(pairArray);
        i.a.p(string2, (Map)object);
    }

    public final void g(String string2, String object, RoomItem object2) {
        Pair[] pairArray;
        Intrinsics.h(string2, "pageName");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        object = TuplesKt.a("source", object);
        object3 = TuplesKt.a("module_name", object3);
        Object object4 = ((RoomItem)object2).getGroupId();
        if (object4 == null) {
            object4 = "";
        }
        object4 = TuplesKt.a("group_id", object4);
        Object object5 = ((RoomItem)object2).getHasJoin();
        boolean bl = Intrinsics.c(object5, pairArray = Boolean.TRUE);
        object5 = bl ? "1" : "0";
        object5 = TuplesKt.a("has_join", object5);
        object2 = ((RoomItem)object2).getOps();
        object2 = TuplesKt.a("ops", object2);
        pairArray = new Pair[]{object, object3, object4, object5, object2};
        object = MapsKt.m(pairArray);
        i.a.p(string2, (Map)object);
    }

    public final void h(String string2) {
        Intrinsics.h(string2, "pageName");
        Object object = TuplesKt.a("opt_type", "room_list_more");
        Pair[] pairArray = new Pair[]{object};
        object = MapsKt.m(pairArray);
        i.a.p(string2, (Map)object);
    }

    public final void i(String object, String string2, int n8, long l8, RoomItem object2) {
        Intrinsics.h(string2, "pageName");
        Pair[] pairArray = "item";
        Intrinsics.h(object2, (String)pairArray);
        Object object3 = ((RoomItem)object2).getGroupId();
        if (object3 == null) {
            object3 = "";
        }
        object3 = TuplesKt.a("group_id", object3);
        Object object4 = String.valueOf(n8);
        object4 = TuplesKt.a("position", object4);
        object = TuplesKt.a("page_from", object);
        Object object5 = String.valueOf(l8);
        object5 = TuplesKt.a("browse_duration", object5);
        Pair pair = TuplesKt.a("module_name", pairArray);
        object2 = ((RoomItem)object2).getOps();
        object2 = TuplesKt.a("ops", object2);
        pairArray = new Pair[]{object3, object4, object, object5, pair, object2};
        object = MapsKt.m(pairArray);
        i.a.D(string2, (Map)object);
    }

    public final void j(String object, String string2, int n8, RoomItem object2) {
        Intrinsics.h(string2, "pageName");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        Object object4 = ((RoomItem)object2).getGroupId();
        if (object4 == null) {
            object4 = "";
        }
        object4 = TuplesKt.a("group_id", object4);
        Object object5 = String.valueOf(n8);
        object5 = TuplesKt.a("position", object5);
        object = TuplesKt.a("page_from", object);
        object3 = TuplesKt.a("module_name", object3);
        object2 = ((RoomItem)object2).getOps();
        object2 = TuplesKt.a("ops", object2);
        Pair[] pairArray = new Pair[]{object4, object5, object, object3, object2};
        object = MapsKt.m(pairArray);
        i.a.p(string2, (Map)object);
    }
}

