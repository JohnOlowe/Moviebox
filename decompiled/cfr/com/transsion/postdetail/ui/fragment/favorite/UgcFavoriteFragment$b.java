/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.favorite;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.helper.a;
import com.transsion.postdetail.ui.fragment.favorite.UgcFavoriteFragment;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.HashMap;

public final class UgcFavoriteFragment$b
implements sj.a {
    final /* synthetic */ UgcFavoriteFragment a;

    UgcFavoriteFragment$b(UgcFavoriteFragment ugcFavoriteFragment) {
        this.a = ugcFavoriteFragment;
    }

    public void a(int n8, long l8, View object) {
        object = UgcFavoriteFragment.r0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            int n9 = object.size();
            UgcFavoriteFragment ugcFavoriteFragment = this.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("\u66dd\u5149\u7684\u4f4d\u7f6eposition: ");
            charSequence.append(n8);
            charSequence = new StringBuilder();
            HashMap<String, String> hashMap = "\u66dd\u5149\u7684\u4f4d\u7f6eduration: ";
            charSequence.append((String)((Object)hashMap));
            charSequence.append(l8);
            if (n8 < n9) {
                object = UgcFavoriteFragment.r0(ugcFavoriteFragment);
                charSequence = null;
                if (object != null) {
                    object = (UGCVideo)((BaseQuickAdapter)object).getItem(n8);
                } else {
                    n9 = 0;
                    object = null;
                }
                hashMap = new HashMap<String, String>();
                String string2 = "module_name";
                String string3 = "item";
                hashMap.put(string2, string3);
                string2 = object != null ? ((UGCVideo)object).getOps() : null;
                string2 = String.valueOf(string2);
                string3 = "ops";
                hashMap.put(string3, string2);
                string2 = "position";
                Object object2 = String.valueOf(n8);
                hashMap.put(string2, (String)object2);
                if (object != null) {
                    charSequence = ((UGCVideo)object).getSubjectId();
                }
                object2 = String.valueOf(charSequence);
                hashMap.put("refer_subject_id", (String)object2);
                object = "ugc_video";
                hashMap.put("content_type", (String)object);
                String string4 = String.valueOf(l8);
                hashMap.put("browse_duration", string4);
                object2 = com.transsion.baselib.helper.a.a;
                string4 = UgcFavoriteFragment.q0(ugcFavoriteFragment);
                ((a)object2).e(string4, hashMap);
            }
        }
    }
}

