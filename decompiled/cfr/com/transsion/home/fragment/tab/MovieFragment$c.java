/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.helper.a;
import com.transsion.home.bean.FilterItems;
import com.transsion.home.bean.MovieItem;
import com.transsion.home.fragment.tab.MovieFragment;
import java.util.HashMap;

public final class MovieFragment$c
implements hl.a {
    final /* synthetic */ MovieFragment a;

    MovieFragment$c(MovieFragment movieFragment) {
        this.a = movieFragment;
    }

    public void a(int n8, long l8, View object) {
        object = MovieFragment.H0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            int n9 = object.size();
            MovieFragment movieFragment = this.a;
            if (n8 < n9) {
                String string2;
                object = MovieFragment.H0(movieFragment);
                Object object2 = null;
                if (object != null) {
                    object = (MovieItem)((BaseQuickAdapter)object).getItem(n8);
                } else {
                    n9 = 0;
                    object = null;
                }
                HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
                String string3 = "";
                if (object == null || (string2 = ((MovieItem)object).getSubjectId()) == null) {
                    string2 = string3;
                }
                String string4 = "subject_id";
                hashMap.put(string4, string2);
                if (object != null) {
                    object2 = ((MovieItem)object).getHasResource();
                }
                object2 = String.valueOf(object2);
                string2 = "has_resource";
                hashMap.put(string2, object2);
                object2 = "sequence";
                Object object3 = String.valueOf(n8);
                hashMap.put(object2, object3);
                if (object != null && (object3 = ((MovieItem)object).getOps()) != null) {
                    string3 = object3;
                }
                hashMap.put("ops", string3);
                object = MovieFragment.G0(movieFragment);
                hashMap.put("filter_name", object);
                Object object4 = String.valueOf(l8);
                hashMap.put("browse_duration", object4);
                object3 = com.transsion.baselib.helper.a.a;
                object4 = MovieFragment.K0(movieFragment);
                object4 = movieFragment.f1((FilterItems)object4);
                ((a)object3).e((String)object4, hashMap);
            }
        }
    }
}

