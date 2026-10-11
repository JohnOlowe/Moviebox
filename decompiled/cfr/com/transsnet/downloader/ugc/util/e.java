/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.util;

import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import hj.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

public final class e {
    public static final e a;

    static {
        e e9;
        a = e9 = new e();
    }

    private e() {
    }

    public final void a(String string2, UGCVideo object, int n8, long l8) {
        Intrinsics.h(string2, "pageName");
        Object object2 = "item";
        Intrinsics.h(object, (String)object2);
        Object object3 = String.valueOf(l8);
        object3 = TuplesKt.a("browse_duration", object3);
        Pair pair = TuplesKt.a("module_name", object2);
        object2 = TuplesKt.a("page_tab_name", "foryou");
        Object object4 = ((UGCVideo)object).getBelongToCollection();
        Pair[] pairArray = "";
        if (object4 == null || (object4 = ((UGCVideoBelongToCollection)object4).getCollectionId()) == null) {
            object4 = pairArray;
        }
        object4 = TuplesKt.a("belong_to_collection_id", object4);
        Object object5 = ((UGCVideo)object).getUgcVideoId();
        if (object5 == null) {
            object5 = pairArray;
        }
        object5 = TuplesKt.a("content_id", object5);
        Object object6 = ((UGCVideo)object).getSubjectId();
        if (object6 == null) {
            object6 = pairArray;
        }
        object6 = TuplesKt.a("refer_subject_id", object6);
        String string3 = "ugc_video";
        Pair pair2 = TuplesKt.a("content_type", string3);
        if ((object = ((UGCVideo)object).getOps()) != null) {
            pairArray = object;
        }
        object = TuplesKt.a("ops", pairArray);
        Object object7 = String.valueOf(n8);
        object7 = TuplesKt.a("position", object7);
        pairArray = new Pair[]{object3, pair, object2, object4, object5, object6, pair2, object, object7};
        object = MapsKt.l(pairArray);
        i.a.D(string2, (Map)object);
    }

    public final void b(String string2, UGCVideo object, int n8) {
        Intrinsics.h(string2, "pageName");
        Object object2 = "item";
        Intrinsics.h(object, (String)object2);
        object2 = TuplesKt.a("module_name", object2);
        Pair pair = TuplesKt.a("page_tab_name", "foryou");
        Object object3 = ((UGCVideo)object).getUgcVideoId();
        Pair[] pairArray = "";
        if (object3 == null) {
            object3 = pairArray;
        }
        object3 = TuplesKt.a("content_id", object3);
        Object object4 = ((UGCVideo)object).getBelongToCollection();
        if (object4 == null || (object4 = ((UGCVideoBelongToCollection)object4).getCollectionId()) == null) {
            object4 = pairArray;
        }
        object4 = TuplesKt.a("belong_to_collection_id", object4);
        Pair pair2 = TuplesKt.a("content_type", "ugc_video");
        Object object5 = ((UGCVideo)object).getSubjectId();
        if (object5 == null) {
            object5 = pairArray;
        }
        String string3 = "refer_subject_id";
        object5 = TuplesKt.a(string3, object5);
        if ((object = ((UGCVideo)object).getOps()) != null) {
            pairArray = object;
        }
        object = TuplesKt.a("ops", pairArray);
        Object object6 = String.valueOf(n8);
        object6 = TuplesKt.a("position", object6);
        pairArray = new Pair[]{object2, pair, object3, object4, pair2, object5, object, object6};
        object = MapsKt.l(pairArray);
        i.a.p(string2, (Map)object);
    }
}

