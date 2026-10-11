/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import hj.i;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

public final class h {
    public static final h a;

    static {
        h h9;
        a = h9 = new h();
    }

    private h() {
    }

    public static /* synthetic */ void b(h h9, String string2, String string3, UGCVideo uGCVideo, String string4, String string5, String string6, String string7, Boolean bl, Integer n8, int n9, Object object) {
        int n10 = n9;
        int n11 = n9 & 8;
        String string8 = n11 != 0 ? null : string4;
        n11 = n10 & 0x10;
        String string9 = n11 != 0 ? null : string5;
        n11 = n10 & 0x20;
        String string10 = n11 != 0 ? null : string6;
        n11 = n10 & 0x40;
        String string11 = n11 != 0 ? null : string7;
        n11 = n10 & 0x80;
        Boolean bl2 = n11 != 0 ? null : bl;
        Integer n12 = (n10 &= 0x100) != 0 ? null : n8;
        h9.a(string2, string3, uGCVideo, string8, string9, string10, string11, bl2, n12);
    }

    public final void a(String string2, String string3, UGCVideo uGCVideo, String string4, String string5, String string6, String string7, Boolean bl, Integer n8) {
        int n9;
        Object object = string3;
        String string8 = string4;
        String string9 = string5;
        String string10 = string6;
        String string11 = string7;
        Object object2 = "moduleName";
        Intrinsics.h(string3, (String)object2);
        if (string2 == null) {
            return;
        }
        if (uGCVideo == null) {
            return;
        }
        object2 = TuplesKt.a("module_name", string3);
        Object object3 = uGCVideo.getUgcVideoId();
        Object object4 = "";
        if (object3 == null) {
            object3 = object4;
        }
        object3 = TuplesKt.a("content_id", object3);
        Object object5 = uGCVideo.getBelongToCollection();
        if (object5 == null || (object5 = ((UGCVideoBelongToCollection)object5).getCollectionId()) == null) {
            object5 = object4;
        }
        object5 = TuplesKt.a("belong_to_collection_id", object5);
        Pair pair = TuplesKt.a("content_type", "ugc_video");
        Object object6 = uGCVideo.getOps();
        if (object6 == null) {
            object6 = object4;
        }
        object6 = TuplesKt.a("ops", object6);
        int n10 = 5;
        Pair[] pairArray = new Pair[n10];
        pairArray[0] = object2;
        pairArray[1] = object3;
        pairArray[2] = object5;
        pairArray[3] = pair;
        int n11 = 4;
        pairArray[n11] = object6;
        object2 = MapsKt.m(pairArray);
        object3 = "hash_tag";
        int n12 = Intrinsics.c(object, object3);
        if (n12 != 0 && string8 != null && (n12 = string4.length()) != 0) {
            object3 = "tag_name";
            object2.put(object3, string8);
        }
        if ((n9 = Intrinsics.c(object, object3 = "search")) != 0 && string8 != null && (n9 = string4.length()) != 0) {
            object = uGCVideo.getSearchWord();
            if (object != null && (object = (String)CollectionsKt.k0((List)object)) != null) {
                object4 = object;
            }
            object = "keyword";
            object2.put(object, object4);
        }
        if (string9 != null) {
            object = "track_id";
            object2.put(object, string9);
        }
        if (bl != null) {
            n9 = bl.booleanValue() ? 1 : 0;
            string8 = "is_collection";
            object = String.valueOf(n9 != 0);
            object2.put(string8, object);
        }
        if (string10 != null) {
            object = "parent_track_id";
            object2.put(object, string10);
        }
        if (string11 != null) {
            object = "parent_content_id";
            object2.put(object, string11);
        }
        if (n8 != null) {
            n9 = n8;
            string8 = "position";
            object = String.valueOf(n9);
            object2.put(string8, object);
        }
        i.a.p(string2, (Map)object2);
    }

    public final void c(String string2, UGCVideo object, int n8, String object2, String string3, String string4, String string5) {
        Intrinsics.h(string2, "pageName");
        Object object3 = "item";
        Intrinsics.h(object, (String)object3);
        object3 = TuplesKt.a("module_name", object3);
        Pair pair = TuplesKt.a("page_tab_name", "foryou");
        Object object4 = ((UGCVideo)object).getUgcVideoId();
        Pair[] pairArray = "";
        if (object4 == null) {
            object4 = pairArray;
        }
        object4 = TuplesKt.a("content_id", object4);
        Object object5 = ((UGCVideo)object).getBelongToCollection();
        if (object5 == null || (object5 = ((UGCVideoBelongToCollection)object5).getCollectionId()) == null) {
            object5 = pairArray;
        }
        object5 = TuplesKt.a("belong_to_collection_id", object5);
        Pair pair2 = TuplesKt.a("content_type", "ugc_video");
        Object object6 = ((UGCVideo)object).getSubjectId();
        if (object6 == null) {
            object6 = pairArray;
        }
        String string6 = "refer_subject_id";
        object6 = TuplesKt.a(string6, object6);
        if ((object = ((UGCVideo)object).getOps()) == null) {
            object = pairArray;
        }
        object = TuplesKt.a("ops", object);
        string6 = "position";
        Object object7 = String.valueOf(n8);
        object7 = TuplesKt.a(string6, object7);
        if (object2 == null) {
            object2 = pairArray;
        }
        object2 = TuplesKt.a("entrance_content_id", object2);
        int n9 = 9;
        pairArray = new Pair[n9];
        string6 = null;
        pairArray[0] = object3;
        pairArray[1] = pair;
        pairArray[2] = object4;
        pairArray[3] = object5;
        pairArray[4] = pair2;
        pairArray[5] = object6;
        int n10 = 6;
        pairArray[n10] = object;
        pairArray[7] = object7;
        int n11 = 8;
        pairArray[n11] = object2;
        object = MapsKt.m(pairArray);
        if (string3 != null) {
            object7 = "track_id";
            object.put(object7, string3);
        }
        if (string4 != null) {
            object7 = "parent_track_id";
            object.put(object7, string4);
        }
        if (string5 != null) {
            object7 = "parent_content_id";
            object.put(object7, string5);
        }
        i.a.p(string2, (Map)object);
    }

    public final void d(String string2, UGCVideo uGCVideo, int n8, long l8, String string3, String string4, String string5, String string6) {
        String string7 = string2;
        String string8 = string4;
        String string9 = string5;
        String string10 = string6;
        Intrinsics.h(string2, "pageName");
        Object object = "item";
        Object object2 = uGCVideo;
        Intrinsics.h(uGCVideo, (String)object);
        object = TuplesKt.a("module_name", object);
        Object object3 = String.valueOf(l8);
        Pair pair = TuplesKt.a("browse_duration", object3);
        object3 = TuplesKt.a("page_tab_name", "foryou");
        Object object4 = uGCVideo.getUgcVideoId();
        Object object5 = "";
        if (object4 == null) {
            object4 = object5;
        }
        object4 = TuplesKt.a("content_id", object4);
        Object object6 = uGCVideo.getBelongToCollection();
        if (object6 == null || (object6 = ((UGCVideoBelongToCollection)object6).getCollectionId()) == null) {
            object6 = object5;
        }
        object6 = TuplesKt.a("belong_to_collection_id", object6);
        Object object7 = uGCVideo.getSubjectId();
        if (object7 == null) {
            object7 = object5;
        }
        object7 = TuplesKt.a("refer_subject_id", object7);
        Object object8 = "ugc_video";
        Pair pair2 = TuplesKt.a("content_type", object8);
        object2 = uGCVideo.getOps();
        if (object2 == null) {
            object2 = object5;
        }
        object2 = TuplesKt.a("ops", object2);
        Pair[] pairArray = String.valueOf(n8);
        object8 = TuplesKt.a("position", pairArray);
        if (string3 != null) {
            object5 = string3;
        }
        object5 = TuplesKt.a("entrance_content_id", object5);
        int n9 = 10;
        pairArray = new Pair[n9];
        pairArray[0] = object;
        pairArray[1] = pair;
        pairArray[2] = object3;
        pairArray[3] = object4;
        pairArray[4] = object6;
        pairArray[5] = object7;
        pairArray[6] = pair2;
        pairArray[7] = object2;
        pairArray[8] = object8;
        int n10 = 9;
        pairArray[n10] = object5;
        object = MapsKt.m(pairArray);
        if (string8 != null) {
            object2 = "track_id";
            object.put(object2, string8);
        }
        if (string9 != null) {
            string8 = "parent_track_id";
            object.put(string8, string9);
        }
        if (string10 != null) {
            string8 = "parent_content_id";
            object.put(string8, string10);
        }
        i.a.D(string7, (Map)object);
    }

    public final void e(String string2, String object, DownloadBean object2, String string3, String string4, String string5) {
        Object object3 = "moduleName";
        Intrinsics.h(object, (String)object3);
        if (string2 == null) {
            return;
        }
        if (object2 == null) {
            return;
        }
        object = TuplesKt.a("module_name", object);
        object3 = ((DownloadBean)object2).getUgcVideoId();
        Pair[] pairArray = "";
        if (object3 == null) {
            object3 = pairArray;
        }
        object3 = TuplesKt.a("content_id", object3);
        Object object4 = ((DownloadBean)object2).getUgcVideoCollectionId();
        if (object4 == null) {
            object4 = pairArray;
        }
        object4 = TuplesKt.a("belong_to_collection_id", object4);
        String string6 = "ugc_video";
        Pair pair = TuplesKt.a("content_type", string6);
        if ((object2 = ((DownloadBean)object2).getOps()) != null) {
            pairArray = object2;
        }
        object2 = TuplesKt.a("ops", pairArray);
        int n8 = 5;
        pairArray = new Pair[n8];
        string6 = null;
        pairArray[0] = object;
        pairArray[1] = object3;
        pairArray[2] = object4;
        pairArray[3] = pair;
        int n9 = 4;
        pairArray[n9] = object2;
        object = MapsKt.m(pairArray);
        if (string3 != null) {
            object2 = "track_id";
            object.put(object2, string3);
        }
        if (string4 != null) {
            object2 = "parent_track_id";
            object.put(object2, string4);
        }
        if (string5 != null) {
            object2 = "parent_content_id";
            object.put(object2, string5);
        }
        i.a.p(string2, (Map)object);
    }

    public final void f(String string2, UGCVideo object, int n8, String string3, String string4, String string5) {
        Intrinsics.h(string2, "pageName");
        Object object2 = "item";
        Intrinsics.h(object, (String)object2);
        Object object3 = "/ugc_video/immersive_detail";
        boolean bl = Intrinsics.c(string2, object3);
        Object object4 = "play_list";
        if (!bl) {
            object2 = object4;
        }
        object3 = "module_name";
        object2 = TuplesKt.a(object3, object2);
        object3 = TuplesKt.a(object3, object4);
        object4 = ((UGCVideo)object).getUgcVideoId();
        Pair[] pairArray = "";
        if (object4 == null) {
            object4 = pairArray;
        }
        object4 = TuplesKt.a("content_id", object4);
        Object object5 = ((UGCVideo)object).getBelongToCollection();
        if (object5 == null || (object5 = ((UGCVideoBelongToCollection)object5).getCollectionId()) == null) {
            object5 = pairArray;
        }
        object5 = TuplesKt.a("belong_to_collection_id", object5);
        Pair pair = TuplesKt.a("content_type", "ugc_video");
        Object object6 = ((UGCVideo)object).getOps();
        if (object6 == null) {
            object6 = pairArray;
        }
        object6 = TuplesKt.a("ops", object6);
        String string6 = "position";
        Object object7 = String.valueOf(n8);
        object7 = TuplesKt.a(string6, object7);
        if ((object = ((UGCVideo)object).getSubjectId()) != null) {
            pairArray = object;
        }
        object = TuplesKt.a("refer_subject_id", pairArray);
        int n9 = 8;
        pairArray = new Pair[n9];
        string6 = null;
        pairArray[0] = object2;
        pairArray[1] = object3;
        pairArray[2] = object4;
        pairArray[3] = object5;
        pairArray[4] = pair;
        pairArray[5] = object6;
        int n10 = 6;
        pairArray[n10] = object7;
        n8 = 7;
        pairArray[n8] = object;
        object = MapsKt.m(pairArray);
        if (string3 != null) {
            object7 = "track_id";
            object.put(object7, string3);
        }
        if (string4 != null) {
            object7 = "parent_track_id";
            object.put(object7, string4);
        }
        if (string5 != null) {
            object7 = "parent_content_id";
            object.put(object7, string5);
        }
        i.a.p(string2, (Map)object);
    }

    public final void g(String string2, UGCVideo object, int n8, long l8, String string3, String string4, String string5, Boolean bl) {
        Intrinsics.h(string2, "pageName");
        Object object2 = "item";
        Intrinsics.h(object, (String)object2);
        Pair[] pairArray = "/ugc_video/immersive_detail";
        int n9 = Intrinsics.c(string2, pairArray);
        if (n9 == 0) {
            object2 = "play_list";
        }
        object2 = TuplesKt.a("module_name", object2);
        Object object3 = String.valueOf(l8);
        object3 = TuplesKt.a("browse_duration", object3);
        Object object4 = ((UGCVideo)object).getUgcVideoId();
        pairArray = "";
        if (object4 == null) {
            object4 = pairArray;
        }
        object4 = TuplesKt.a("content_id", object4);
        Object object5 = ((UGCVideo)object).getBelongToCollection();
        if (object5 == null || (object5 = ((UGCVideoBelongToCollection)object5).getCollectionId()) == null) {
            object5 = pairArray;
        }
        object5 = TuplesKt.a("belong_to_collection_id", object5);
        Pair pair = TuplesKt.a("content_type", "ugc_video");
        Object object6 = ((UGCVideo)object).getOps();
        if (object6 == null) {
            object6 = pairArray;
        }
        object6 = TuplesKt.a("ops", object6);
        String string6 = "position";
        Object object7 = String.valueOf(n8);
        object7 = TuplesKt.a(string6, object7);
        if ((object = ((UGCVideo)object).getSubjectId()) != null) {
            pairArray = object;
        }
        object = TuplesKt.a("refer_subject_id", pairArray);
        n9 = 8;
        pairArray = new Pair[n9];
        string6 = null;
        pairArray[0] = object2;
        int n10 = 1;
        pairArray[n10] = object3;
        pairArray[2] = object4;
        pairArray[3] = object5;
        pairArray[4] = pair;
        pairArray[5] = object6;
        int n11 = 6;
        pairArray[n11] = object7;
        n8 = 7;
        pairArray[n8] = object;
        object = MapsKt.m(pairArray);
        if (bl != null) {
            n8 = bl.booleanValue() ? 1 : 0;
            object3 = "is_collection";
            object7 = String.valueOf(n8 != 0);
            object.put(object3, object7);
        }
        if (string3 != null) {
            object7 = "track_id";
            object.put(object7, string3);
        }
        if (string4 != null) {
            object7 = "parent_track_id";
            object.put(object7, string4);
        }
        if (string5 != null) {
            object7 = "parent_content_id";
            object.put(object7, string5);
        }
        i.a.D(string2, (Map)object);
    }
}

