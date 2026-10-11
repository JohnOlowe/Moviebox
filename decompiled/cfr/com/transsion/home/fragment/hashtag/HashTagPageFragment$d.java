/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.helper.a;
import com.transsion.home.adapter.hashtag.a$a;
import com.transsion.home.fragment.hashtag.HashTagPageFragment;
import com.transsion.home.hashtag.model.HashTagItem;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ov.c;

public final class HashTagPageFragment$d
implements a$a {
    final /* synthetic */ HashTagPageFragment a;

    HashTagPageFragment$d(HashTagPageFragment hashTagPageFragment) {
        this.a = hashTagPageFragment;
    }

    public void a(UGCVideo object, int n8) {
        Intrinsics.h(object, "uGCVideo");
        int n9 = 3;
        c.i((UGCVideo)object, null, null, n9, null);
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        Object object2 = "item";
        hashMap.put("module_name", object2);
        hashMap.put("rank_category", object2);
        Object object3 = HashTagPageFragment.n0(this.a);
        hashMap.put("from_opt_id", object3);
        object3 = ((UGCVideo)object).getBelongToCollection();
        object2 = "";
        if (object3 == null || (object3 = ((UGCVideoBelongToCollection)object3).getCollectionId()) == null) {
            object3 = object2;
        }
        String string2 = "belong_to_collection_id";
        hashMap.put(string2, object3);
        object3 = ((UGCVideo)object).getUgcVideoId();
        if (object3 == null) {
            object3 = object2;
        }
        string2 = "content_id";
        hashMap.put(string2, object3);
        object3 = ((UGCVideo)object).getSubjectId();
        if (object3 == null) {
            object3 = object2;
        }
        hashMap.put("refer_subject_id", object3);
        string2 = "ugc_video";
        hashMap.put("content_type", string2);
        object3 = "position";
        String string3 = String.valueOf(n8);
        hashMap.put(object3, string3);
        object = ((UGCVideo)object).getOps();
        if (object != null) {
            object2 = object;
        }
        hashMap.put("ops", object2);
        com.transsion.baselib.helper.a.a.f("/home/hashtag", hashMap);
    }

    public void b(UGCVideoHashTag object) {
        Intrinsics.h(object, "tag");
        HashTagPageFragment.q0(this.a).x((UGCVideoHashTag)object);
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("module_name", "item");
        hashMap.put("rank_category", "btn");
        String string2 = HashTagPageFragment.n0(this.a);
        hashMap.put("from_opt_id", string2);
        string2 = ((UGCVideoHashTag)object).getTag();
        Object object2 = "";
        if (string2 == null) {
            string2 = object2;
        }
        String string3 = "click_tag";
        hashMap.put(string3, string2);
        object = ((UGCVideoHashTag)object).getTagType();
        if (object == null) {
            object = object2;
        }
        string2 = "click_tag_type";
        hashMap.put(string2, object);
        object = HashTagPageFragment.m0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (object = (HashTagItem)CollectionsKt.k0((List)object)) != null && (object = ((HashTagItem)object).getUgcVideo()) != null && (object = ((UGCVideo)object).getOps()) != null) {
            object2 = object;
        }
        hashMap.put("ops", object2);
        com.transsion.baselib.helper.a.a.f("/home/hashtag", hashMap);
    }
}

