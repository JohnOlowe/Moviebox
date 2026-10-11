/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.fragment.likes;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.helper.a;
import com.transsion.room.sub.fragment.likes.UgcLikesFragment;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public final class UgcLikesFragment$b
implements sj.a {
    final /* synthetic */ UgcLikesFragment a;

    UgcLikesFragment$b(UgcLikesFragment ugcLikesFragment) {
        this.a = ugcLikesFragment;
    }

    public void a(int n8, long l8, View object) {
        object = UgcLikesFragment.p0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            int n9 = object.size();
            Object object2 = this.a;
            Serializable serializable = new StringBuilder();
            ((StringBuilder)serializable).append("\u66dd\u5149\u7684\u4f4d\u7f6eposition: ");
            ((StringBuilder)serializable).append(n8);
            serializable = new StringBuilder();
            String string2 = "\u66dd\u5149\u7684\u4f4d\u7f6eduration: ";
            ((StringBuilder)serializable).append(string2);
            ((StringBuilder)serializable).append(l8);
            if (n8 < n9) {
                object = UgcLikesFragment.p0((UgcLikesFragment)object2);
                object2 = null;
                if (object != null) {
                    object = (UGCVideo)((BaseQuickAdapter)object).getItem(n8);
                } else {
                    n9 = 0;
                    object = null;
                }
                serializable = new HashMap();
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
                object = "ugc_video";
                serializable.put("content_type", object);
                String string4 = String.valueOf(l8);
                serializable.put("browse_duration", string4);
                object3 = com.transsion.baselib.helper.a.a;
                string4 = "/ugc/likes";
                ((a)object3).e(string4, (Map)((Object)serializable));
            }
        }
    }
}

