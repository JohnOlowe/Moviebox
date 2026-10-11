/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.helper;

import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import hj.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

public final class a {
    public static final a a;

    static {
        a a9;
        a = a9 = new a();
    }

    private a() {
    }

    public static /* synthetic */ void B(a a9, PostSubjectItem postSubjectItem, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = "postdetail";
        }
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        a9.A(postSubjectItem, string2, string3);
    }

    public static /* synthetic */ void D(a a9, PostSubjectItem postSubjectItem, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = "postdetail";
        }
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        a9.C(postSubjectItem, string2, string3);
    }

    public static /* synthetic */ void b(a a9, PostSubjectItem postSubjectItem, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = "postdetail";
        }
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        a9.a(postSubjectItem, string2, string3);
    }

    public static /* synthetic */ void d(a a9, PostSubjectItem postSubjectItem, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = "postdetail";
        }
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        a9.c(postSubjectItem, string2, string3);
    }

    public static /* synthetic */ void f(a a9, PostSubjectItem postSubjectItem, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = "postdetail";
        }
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        a9.e(postSubjectItem, string2, string3);
    }

    public static /* synthetic */ void j(a a9, PostSubjectItem postSubjectItem, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = "postdetail";
        }
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        a9.i(postSubjectItem, string2, string3);
    }

    public static /* synthetic */ void n(a a9, PostSubjectItem postSubjectItem, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = "postdetail";
        }
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        a9.m(postSubjectItem, string2, string3);
    }

    public static /* synthetic */ void q(a a9, PostSubjectItem postSubjectItem, boolean bl, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 4;
        if (n9 != 0) {
            string2 = "postdetail";
        }
        if ((n8 &= 8) != 0) {
            string3 = null;
        }
        a9.p(postSubjectItem, bl, string2, string3);
    }

    private final void r(PostSubjectItem object, String object2, String string2, String object3) {
        String string3;
        int n8;
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        if (object3 != null && (n8 = object3.length()) != 0) {
            string3 = "page_from";
            hashMap.put(string3, object3);
        }
        object3 = "module_name";
        hashMap.put((String)object3, object2);
        object2 = "";
        if (object == null || (object3 = ((PostSubjectItem)object).getSubject()) == null || (object3 = ((Subject)object3).getSubjectId()) == null) {
            object3 = object2;
        }
        string3 = "subject_id";
        hashMap.put(string3, object3);
        object3 = object != null && (object3 = ((PostSubjectItem)object).getSubject()) != null ? ((Subject)object3).getHasResource() : null;
        object3 = String.valueOf(object3);
        string3 = "has_resource";
        hashMap.put(string3, object3);
        if (object == null || (object3 = ((PostSubjectItem)object).getPostId()) == null) {
            object3 = object2;
        }
        string3 = "post_id";
        hashMap.put(string3, object3);
        if (object == null || (object3 = ((PostSubjectItem)object).getMedia()) == null || (object3 = ((Media)object3).getMediaType()) == null) {
            object3 = MediaType.TEXT.getValue();
        }
        string3 = "post_media_type";
        hashMap.put(string3, object3);
        if (object == null || (object3 = ((PostSubjectItem)object).getItemType()) == null) {
            object3 = PostItemType.SUBJECT.getValue();
        }
        String string4 = "item_type";
        hashMap.put(string4, object3);
        if (object == null || (object3 = ((PostSubjectItem)object).getMedia()) == null || (object3 = ((Media)object3).getMediaType()) == null) {
            object3 = MediaType.TEXT.getValue();
        }
        hashMap.put(string3, object3);
        if (object == null || (object3 = ((PostSubjectItem)object).getGroup()) == null || (object3 = ((Group)object3).getGroupId()) == null) {
            object3 = object2;
        }
        string3 = "group_id";
        hashMap.put(string3, object3);
        if (object == null || (object3 = ((PostSubjectItem)object).getTitle()) == null) {
            object3 = object2;
        }
        string3 = "title";
        hashMap.put(string3, object3);
        if (object == null || (object3 = ((PostSubjectItem)object).getLink()) == null || (object3 = ((Link)object3).getUrl()) == null) {
            object3 = object2;
        }
        string3 = "link_url";
        hashMap.put(string3, object3);
        if (object == null || (object3 = ((PostSubjectItem)object).getOps()) == null) {
            object3 = object2;
        }
        string3 = "ops";
        hashMap.put(string3, object3);
        if (object != null && (object = ((PostSubjectItem)object).getUser()) != null && (object = ((User)object).getUserId()) != null) {
            object2 = object;
        }
        hashMap.put("avatar_user_id", object2);
        com.transsion.baselib.helper.a.a.g(string2, hashMap);
    }

    public static /* synthetic */ void t(a a9, PostSubjectItem postSubjectItem, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = "postdetail";
        }
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        a9.s(postSubjectItem, string2, string3);
    }

    public static /* synthetic */ void v(a a9, PostSubjectItem postSubjectItem, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = "postdetail";
        }
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        a9.u(postSubjectItem, string2, string3);
    }

    public static /* synthetic */ void x(a a9, String string2, String string3, String string4, int n8, long l8, PostSubjectItem postSubjectItem, String string5, int n9, Object object) {
        String string6;
        int n10 = n9 & 0x40;
        if (n10 != 0) {
            n10 = 0;
            string6 = null;
        } else {
            string6 = string5;
        }
        a9.w(string2, string3, string4, n8, l8, postSubjectItem, string6);
    }

    public static /* synthetic */ void z(a a9, String string2, String string3, String string4, int n8, String string5, PostSubjectItem postSubjectItem, String string6, int n9, Object object) {
        String string7;
        int n10 = n9 & 0x40;
        if (n10 != 0) {
            n10 = 0;
            string7 = null;
        } else {
            string7 = string6;
        }
        a9.y(string2, string3, string4, n8, string5, postSubjectItem, string7);
    }

    public final void A(PostSubjectItem postSubjectItem, String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        this.r(postSubjectItem, "share", string2, string3);
    }

    public final void C(PostSubjectItem postSubjectItem, String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        this.r(postSubjectItem, "subject", string2, string3);
    }

    public final void a(PostSubjectItem postSubjectItem, String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        this.r(postSubjectItem, "audio_play", string2, string3);
    }

    public final void c(PostSubjectItem postSubjectItem, String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        this.r(postSubjectItem, "avatar", string2, string3);
    }

    public final void e(PostSubjectItem postSubjectItem, String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        this.r(postSubjectItem, "comment", string2, string3);
    }

    public final void g(String string2, int n8, long l8, String object, String object2, String object3, String string3, String string4, String string5, String string6, String string7, String string8) {
        int n9;
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(object3, "commentType");
        Pair[] pairArray = "";
        if (object == null) {
            object = pairArray;
        }
        object = TuplesKt.a("comment_id", object);
        Object object4 = String.valueOf(n8);
        object4 = TuplesKt.a("position", object4);
        Object object5 = String.valueOf(l8);
        object5 = TuplesKt.a("browse_duration", object5);
        String string9 = "comment";
        Pair pair = TuplesKt.a("module_name", string9);
        if (object2 == null) {
            object2 = pairArray;
        }
        object2 = TuplesKt.a("topic_id", object2);
        object3 = TuplesKt.a("comment_type", object3);
        int n10 = 6;
        pairArray = new Pair[n10];
        string9 = null;
        pairArray[0] = object;
        int n11 = 1;
        pairArray[n11] = object4;
        pairArray[2] = object5;
        pairArray[3] = pair;
        pairArray[4] = object2;
        n8 = 5;
        pairArray[n8] = object3;
        object4 = MapsKt.m(pairArray);
        if (string3 != null && (n9 = string3.length()) != 0) {
            object5 = "page_from";
            object4.put(object5, string3);
        }
        if (string4 != null) {
            object5 = "track_id";
            object4.put(object5, string4);
        }
        if (string5 != null) {
            object5 = "parent_track_id";
            object4.put(object5, string5);
        }
        if (string6 != null) {
            object5 = "parent_content_id";
            object4.put(object5, string6);
        }
        if (string7 != null) {
            object5 = "content_id";
            object4.put(object5, string7);
        }
        if (string8 != null) {
            object5 = "belong_to_collection_id";
            object4.put(object5, string8);
        }
        i.a.D(string2, (Map)object4);
    }

    public final void h(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11) {
        int n8;
        Intrinsics.h(string2, "postId");
        Intrinsics.h(string3, "moduleName");
        Intrinsics.h(string4, "pageName");
        Intrinsics.h(string6, "commentType");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string12 = "module_name";
        hashMap.put(string12, string3);
        string3 = "topic_id";
        hashMap.put(string3, string2);
        string2 = "comment_type";
        hashMap.put(string2, string6);
        if (string5 != null && (n8 = string5.length()) != 0) {
            string2 = "page_from";
            hashMap.put(string2, string5);
        }
        if (string7 != null) {
            string2 = "track_id";
            hashMap.put(string2, string7);
        }
        if (string8 != null) {
            string2 = "parent_track_id";
            hashMap.put(string2, string8);
        }
        if (string9 != null) {
            string2 = "parent_content_id";
            hashMap.put(string2, string9);
        }
        if (string10 != null) {
            string2 = "content_id";
            hashMap.put(string2, string10);
        }
        if (string11 != null) {
            string2 = "belong_to_collection_id";
            hashMap.put(string2, string11);
        }
        com.transsion.baselib.helper.a.a.g(string4, hashMap);
    }

    public final void i(PostSubjectItem postSubjectItem, String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        this.r(postSubjectItem, "download", string2, string3);
    }

    public final void k(PostSubjectItem postSubjectItem, String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        this.r(postSubjectItem, "downloaded", string2, string3);
    }

    public final void l(PostSubjectItem postSubjectItem, String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        this.r(postSubjectItem, "post_feedback", string2, string3);
    }

    public final void m(PostSubjectItem postSubjectItem, String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        this.r(postSubjectItem, "group", string2, string3);
    }

    public final void o(PostSubjectItem postSubjectItem, String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        this.r(postSubjectItem, "image", string2, string3);
    }

    public final void p(PostSubjectItem postSubjectItem, boolean bl, String string2, String string3) {
        String string4 = "pageName";
        Intrinsics.h(string2, string4);
        String string5 = bl ? "dislike" : "like";
        this.r(postSubjectItem, string5, string2, string3);
    }

    public final void s(PostSubjectItem postSubjectItem, String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        this.r(postSubjectItem, "pause", string2, string3);
    }

    public final void u(PostSubjectItem postSubjectItem, String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        this.r(postSubjectItem, "play", string2, string3);
    }

    public final void w(String string2, String string3, String string4, int n8, long l8, PostSubjectItem postSubjectItem, String string5) {
        String string6 = string3;
        Object object = string4;
        Intrinsics.h(string3, "pageName");
        Intrinsics.h(string4, "subpageName");
        Object object2 = "item";
        Serializable serializable = postSubjectItem;
        Intrinsics.h(postSubjectItem, (String)object2);
        Object object3 = postSubjectItem.getPostId();
        Object object4 = "";
        if (object3 == null) {
            object3 = object4;
        }
        object3 = TuplesKt.a("post_id", object3);
        Object object5 = String.valueOf(n8);
        Pair pair = TuplesKt.a("position", object5);
        Object object6 = string2;
        object5 = TuplesKt.a("page_from", string2);
        Object object7 = String.valueOf(l8);
        object6 = TuplesKt.a("browse_duration", object7);
        object = TuplesKt.a("subpage_name", object);
        object2 = TuplesKt.a("module_name", object2);
        boolean bl = postSubjectItem.isRoomCache();
        object7 = String.valueOf(bl);
        object7 = TuplesKt.a("is_cache_post", object7);
        Object object8 = postSubjectItem.getUser();
        if (object8 == null || (object8 = ((User)object8).getUserId()) == null) {
            object8 = object4;
        }
        Object object9 = "user_id";
        object8 = TuplesKt.a(object9, object8);
        if (string5 == null) {
            object9 = postSubjectItem.getGroup();
            object9 = object9 != null ? ((Group)object9).getGroupId() : null;
            if (object9 == null) {
                object9 = object4;
            }
        } else {
            object9 = string5;
        }
        object9 = TuplesKt.a("group_id", object9);
        Object object10 = postSubjectItem.getSubject();
        if (object10 == null || (object10 = ((Subject)object10).getSubjectId()) == null) {
            object10 = object4;
        }
        object10 = TuplesKt.a("subject_id", object10);
        Object object11 = postSubjectItem.getSubject();
        if (object11 == null || (object11 = ((Subject)object11).getSubjectType()) == null || (object11 = ((Integer)object11).toString()) == null) {
            object11 = object4;
        }
        Object object12 = "subject_type";
        object11 = TuplesKt.a(object12, object11);
        boolean bl2 = postSubjectItem.getBuiltIn();
        object12 = bl2 ? "1" : "0";
        object12 = TuplesKt.a("builtin", object12);
        Object object13 = postSubjectItem.getMedia();
        if (object13 == null || (object13 = object13.getMediaType()) == null) {
            object13 = MediaType.TEXT.getValue();
        }
        serializable = TuplesKt.a("post_media_type", object13);
        object13 = postSubjectItem.getOps();
        if (object13 != null) {
            object4 = object13;
        }
        object4 = TuplesKt.a("ops", object4);
        object13 = new Pair[]{object3, pair, object5, object6, object, object2, object7, object8, object9, object10, object11, object12, serializable, object4};
        object = MapsKt.m(object13);
        i.a.D(string6, (Map)object);
    }

    public final void y(String object, String string2, String object2, int n8, String object3, PostSubjectItem object4, String object5) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(object2, "subpageName");
        Intrinsics.h(object3, "moduleName");
        Intrinsics.h(object4, "item");
        Object object6 = ((PostSubjectItem)object4).getPostId();
        Object object7 = "";
        if (object6 == null) {
            object6 = object7;
        }
        object6 = TuplesKt.a("post_id", object6);
        Object object8 = String.valueOf(n8);
        object8 = TuplesKt.a("position", object8);
        object = TuplesKt.a("page_from", object);
        object2 = TuplesKt.a("subpage_name", object2);
        object3 = TuplesKt.a("module_name", object3);
        boolean bl = ((PostSubjectItem)object4).isRoomCache();
        Object object9 = String.valueOf(bl);
        object9 = TuplesKt.a("is_cache_post", object9);
        Object object10 = ((PostSubjectItem)object4).getUser();
        if (object10 == null || (object10 = ((User)object10).getUserId()) == null) {
            object10 = object7;
        }
        Object object11 = "user_id";
        object10 = TuplesKt.a(object11, object10);
        if (object5 == null && (object5 = (object5 = ((PostSubjectItem)object4).getGroup()) != null ? ((Group)object5).getGroupId() : null) == null) {
            object5 = object7;
        }
        object5 = TuplesKt.a("group_id", object5);
        object11 = ((PostSubjectItem)object4).getSubject();
        if (object11 == null || (object11 = ((Subject)object11).getSubjectId()) == null) {
            object11 = object7;
        }
        object11 = TuplesKt.a("subject_id", object11);
        Object object12 = ((PostSubjectItem)object4).getSubject();
        if (object12 != null && (object12 = ((Subject)object12).getSubjectType()) != null && (object12 = ((Integer)object12).toString()) != null) {
            object7 = object12;
        }
        object7 = TuplesKt.a("subject_type", object7);
        object12 = ((PostSubjectItem)object4).getMedia();
        if (object12 == null || (object12 = ((Media)object12).getMediaType()) == null) {
            object12 = MediaType.TEXT.getValue();
        }
        object12 = TuplesKt.a("post_media_type", object12);
        object4 = ((PostSubjectItem)object4).getOps();
        object4 = TuplesKt.a("ops", object4);
        Pair[] pairArray = new Pair[]{object6, object8, object, object2, object3, object9, object10, object5, object11, object7, object12, object4};
        object = MapsKt.m(pairArray);
        i.a.p(string2, (Map)object);
    }
}

