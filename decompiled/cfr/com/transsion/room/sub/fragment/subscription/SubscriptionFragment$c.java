/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.fragment.subscription;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.helper.a;
import com.transsion.room.sub.bean.subscription.ItemTrending;
import com.transsion.room.sub.bean.subscription.TopicItemTrending;
import com.transsion.room.sub.fragment.subscription.SubscriptionFragment;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public final class SubscriptionFragment$c
implements sj.a {
    final /* synthetic */ SubscriptionFragment a;

    SubscriptionFragment$c(SubscriptionFragment subscriptionFragment) {
        this.a = subscriptionFragment;
    }

    public void a(int n8, long l8, View object) {
        object = SubscriptionFragment.x0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            boolean bl;
            int n9 = object.size();
            Object object2 = this.a;
            boolean bl2 = SubscriptionFragment.v0((SubscriptionFragment)object2);
            if (bl2 != (bl = true)) {
                Serializable serializable = new StringBuilder();
                ((StringBuilder)serializable).append("Recommend\u66dd\u5149\u7684\u4f4d\u7f6eposition: ");
                ((StringBuilder)serializable).append(n8);
                serializable = new StringBuilder();
                Object object3 = "Recommend\u66dd\u5149\u7684\u4f4d\u7f6eduration: ";
                ((StringBuilder)serializable).append((String)object3);
                ((StringBuilder)serializable).append(l8);
                if (n8 < n9) {
                    object = SubscriptionFragment.x0((SubscriptionFragment)object2);
                    object2 = null;
                    if (object != null) {
                        object = (ItemTrending)((BaseQuickAdapter)object).getItem(n8);
                    } else {
                        n9 = 0;
                        object = null;
                    }
                    serializable = new HashMap();
                    serializable.put("item_type", "recommend");
                    object3 = "module_name";
                    String string2 = "item";
                    serializable.put(object3, string2);
                    if (object != null && (object3 = ((ItemTrending)object).getContent()) != null && (object3 = ((TopicItemTrending)object3).getVideo()) != null) {
                        object3 = ((UGCVideo)object3).getOps();
                    } else {
                        bl = false;
                        object3 = null;
                    }
                    object3 = String.valueOf(object3);
                    string2 = "ops";
                    serializable.put(string2, object3);
                    object3 = "position";
                    Object object4 = String.valueOf(n8);
                    serializable.put(object3, object4);
                    if (object != null && (object4 = ((ItemTrending)object).getContent()) != null && (object4 = ((TopicItemTrending)object4).getVideo()) != null) {
                        object2 = ((UGCVideo)object4).getSubjectId();
                    }
                    object4 = String.valueOf(object2);
                    serializable.put("refer_subject_id", object4);
                    object2 = "ugc_video";
                    serializable.put("content_type", object2);
                    Object object5 = String.valueOf(l8);
                    serializable.put("browse_duration", object5);
                    object4 = "";
                    if (object == null || (object5 = ((ItemTrending)object).getContent()) == null || (object5 = ((TopicItemTrending)object5).getVideo()) == null || (object5 = ((UGCVideo)object5).getUgcVideoId()) == null) {
                        object5 = object4;
                    }
                    String string3 = "content_id";
                    serializable.put(string3, object5);
                    if (object != null && (object5 = ((ItemTrending)object).getContent()) != null && (object5 = ((TopicItemTrending)object5).getVideo()) != null && (object5 = ((UGCVideo)object5).getBelongToCollection()) != null && (object5 = ((UGCVideoBelongToCollection)object5).getCollectionId()) != null) {
                        object4 = object5;
                    }
                    serializable.put("belong_to_collection_id", object4);
                    object4 = com.transsion.baselib.helper.a.a;
                    object5 = "/subscription/subscription";
                    ((a)object4).e((String)object5, (Map)((Object)serializable));
                }
            }
        }
    }
}

