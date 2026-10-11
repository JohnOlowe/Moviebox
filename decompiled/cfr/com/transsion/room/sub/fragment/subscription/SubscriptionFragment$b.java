/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.fragment.subscription;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.helper.a;
import com.transsion.room.sub.fragment.subscription.SubscriptionFragment;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public final class SubscriptionFragment$b
implements sj.a {
    final /* synthetic */ SubscriptionFragment a;

    SubscriptionFragment$b(SubscriptionFragment subscriptionFragment) {
        this.a = subscriptionFragment;
    }

    public void a(int n8, long l8, View object) {
        object = SubscriptionFragment.w0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            int n9 = object.size();
            Object object2 = this.a;
            boolean bl = SubscriptionFragment.v0((SubscriptionFragment)object2);
            if (bl) {
                Serializable serializable = new StringBuilder();
                ((StringBuilder)serializable).append("Subscription\u66dd\u5149\u7684\u4f4d\u7f6eposition: ");
                ((StringBuilder)serializable).append(n8);
                serializable = new StringBuilder();
                String string2 = "Subscription\u66dd\u5149\u7684\u4f4d\u7f6eduration: ";
                ((StringBuilder)serializable).append(string2);
                ((StringBuilder)serializable).append(l8);
                if (n8 < n9) {
                    object = SubscriptionFragment.w0((SubscriptionFragment)object2);
                    object2 = null;
                    if (object != null) {
                        object = (UGCVideo)((BaseQuickAdapter)object).getItem(n8);
                    } else {
                        n9 = 0;
                        object = null;
                    }
                    serializable = new HashMap();
                    serializable.put("item_type", "subscription");
                    string2 = "module_name";
                    String string3 = "item";
                    serializable.put(string2, string3);
                    string2 = object != null ? ((UGCVideo)object).getOps() : null;
                    string2 = String.valueOf(string2);
                    string3 = "ops";
                    serializable.put(string3, string2);
                    string2 = "position";
                    Object object3 = String.valueOf(n8);
                    serializable.put(string2, object3);
                    if (object != null) {
                        object2 = ((UGCVideo)object).getSubjectId();
                    }
                    object3 = String.valueOf(object2);
                    serializable.put("refer_subject_id", object3);
                    object2 = "ugc_video";
                    serializable.put("content_type", object2);
                    object3 = "";
                    if (object == null || (object2 = ((UGCVideo)object).getUgcVideoId()) == null) {
                        object2 = object3;
                    }
                    string2 = "content_id";
                    serializable.put(string2, object2);
                    object2 = "browse_duration";
                    Object object4 = String.valueOf(l8);
                    serializable.put(object2, object4);
                    if (object != null && (object4 = ((UGCVideo)object).getBelongToCollection()) != null && (object4 = ((UGCVideoBelongToCollection)object4).getCollectionId()) != null) {
                        object3 = object4;
                    }
                    serializable.put("belong_to_collection_id", object3);
                    object3 = com.transsion.baselib.helper.a.a;
                    object4 = "/subscription/subscription";
                    ((a)object3).e((String)object4, (Map)((Object)serializable));
                }
            }
        }
    }
}

