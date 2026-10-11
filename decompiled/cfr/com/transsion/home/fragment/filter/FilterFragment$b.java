/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.helper.a;
import com.transsion.home.bean.FilterItems;
import com.transsion.home.bean.MovieItem;
import com.transsion.home.fragment.filter.FilterFragment;
import java.util.HashMap;

public final class FilterFragment$b
implements hl.a {
    final /* synthetic */ FilterFragment a;

    FilterFragment$b(FilterFragment filterFragment) {
        this.a = filterFragment;
    }

    public void a(int n8, long l8, View object) {
        Object object2 = FilterFragment.H0(this.a);
        if (object2 != null) {
            ((BaseQuickAdapter)object2).s0();
        }
        if ((object2 = FilterFragment.H0(this.a)) != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            int n9 = object2.size();
            FilterFragment filterFragment = this.a;
            if (n8 < n9) {
                String string2;
                object2 = FilterFragment.H0(filterFragment);
                object = null;
                if (object2 != null) {
                    object2 = (MovieItem)((BaseQuickAdapter)object2).getItem(n8);
                } else {
                    n9 = 0;
                    object2 = null;
                }
                HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
                String string3 = "";
                if (object2 == null || (string2 = ((MovieItem)object2).getSubjectId()) == null) {
                    string2 = string3;
                }
                String string4 = "subject_id";
                hashMap.put(string4, string2);
                if (object2 != null) {
                    object = ((MovieItem)object2).getHasResource();
                }
                object = String.valueOf(object);
                string2 = "has_resource";
                hashMap.put(string2, object);
                object = "sequence";
                Object object3 = String.valueOf(n8);
                hashMap.put(object, object3);
                if (object2 != null && (object3 = ((MovieItem)object2).getOps()) != null) {
                    string3 = object3;
                }
                hashMap.put("ops", string3);
                object3 = com.transsion.baselib.helper.a.a;
                object2 = FilterFragment.I0(filterFragment);
                object = FilterFragment.J0(filterFragment);
                object2 = filterFragment.Z0((String)object2, (FilterItems)object);
                ((a)object3).e((String)object2, hashMap);
            }
        }
    }
}

