/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import android.view.View;
import com.blankj.utilcode.util.o;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.fragment.hashtag.HashTagPageFragment;
import com.transsion.home.hashtag.model.HashTagItem;
import com.transsion.home.hashtag.model.HashTagItemType;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import hl.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;

public final class HashTagPageFragment$c
implements a {
    final /* synthetic */ HashTagPageFragment a;

    HashTagPageFragment$c(HashTagPageFragment hashTagPageFragment) {
        this.a = hashTagPageFragment;
    }

    public void a(int n8, long l8, View object) {
        HashTagItemType hashTagItemType;
        int n9;
        object = HashTagPageFragment.m0(this.a);
        if (object == null) {
            return;
        }
        Object object2 = ((BaseQuickAdapter)object).getData();
        int n10 = object2.size();
        if (n10 <= 0) {
            return;
        }
        int n11 = 0;
        HashMap<Object, Object> hashMap = null;
        int n12 = ((BaseQuickAdapter)object).getItemViewType(0);
        if (n12 == (n9 = (hashTagItemType = HashTagItemType.TAGS).ordinal())) {
            n11 = 1;
        }
        if ((n8 -= n11) >= 0 && n8 < (n10 -= n11) && (object2 = (HashTagItem)CollectionsKt.l0(((BaseQuickAdapter)object).getData(), n8)) != null && (object2 = ((HashTagItem)object2).getUgcVideo()) != null) {
            hashMap = new HashMap<Object, Object>();
            String string2 = "browse_duration";
            List list2 = String.valueOf(l8);
            hashMap.put(string2, list2);
            Object object3 = "item";
            hashMap.put("module_name", object3);
            list2 = (HashTagItem)CollectionsKt.k0(((BaseQuickAdapter)object).getData());
            list2 = list2 != null ? ((HashTagItem)((Object)list2)).getSelectedTags() : null;
            if (list2 != null) {
                boolean bl;
                list2 = list2;
                object3 = new ArrayList();
                list2 = list2.iterator();
                while (bl = list2.hasNext()) {
                    object = ((UGCVideoHashTag)list2.next()).getTag();
                    if (object == null) continue;
                    object3.add(object);
                }
            } else {
                object3 = CollectionsKt.l();
            }
            list2 = new LinkedHashMap();
            object = HashTagPageFragment.p0(this.a);
            string2 = "sort";
            list2.put(string2, object);
            object = "selected_tags";
            list2.put(object, object3);
            list2 = o.j(list2);
            hashMap.put("rank_category", list2);
            list2 = HashTagPageFragment.n0(this.a);
            hashMap.put("from_opt_id", list2);
            list2 = HashTagPageFragment.o0(this.a);
            object3 = "title";
            hashMap.put(object3, list2);
            list2 = ((UGCVideo)object2).getBelongToCollection();
            if (list2 == null || (list2 = ((UGCVideoBelongToCollection)((Object)list2)).getCollectionId()) == null) {
                list2 = "";
            }
            hashMap.put("belong_to_collection_id", list2);
            list2 = String.valueOf(((UGCVideo)object2).getUgcVideoId());
            hashMap.put("content_id", list2);
            list2 = String.valueOf(((UGCVideo)object2).getSubjectId());
            hashMap.put("refer_subject_id", list2);
            object3 = "ugc_video";
            hashMap.put("content_type", object3);
            Object object4 = String.valueOf(n8);
            hashMap.put("position", object4);
            object4 = String.valueOf(((UGCVideo)object2).getOps());
            hashMap.put("ops", object4);
            object4 = com.transsion.baselib.helper.a.a;
            list2 = "/home/hashtag";
            ((com.transsion.baselib.helper.a)object4).e((String)((Object)list2), hashMap);
        }
    }
}

