/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.category.fragment.CategoryFragment;
import com.transsion.moviedetailapi.bean.CategoryItemBean;
import com.transsion.moviedetailapi.bean.Subject;
import hl.a;
import java.io.Serializable;
import rl.b;

public final class CategoryFragment$b
implements a {
    final /* synthetic */ CategoryFragment a;

    CategoryFragment$b(CategoryFragment categoryFragment) {
        this.a = categoryFragment;
    }

    public void a(int n8, long l8, View object) {
        Serializable serializable;
        int n9;
        Object object2 = CategoryFragment.v0(this.a);
        boolean bl = false;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            n9 = object2.size();
        } else {
            n9 = 0;
            object2 = null;
        }
        if (n8 >= n9) {
            return;
        }
        object2 = CategoryFragment.v0(this.a);
        object = null;
        if (object2 != null) {
            object2 = (CategoryItemBean)((BaseQuickAdapter)object2).f0(n8);
        } else {
            n9 = 0;
            object2 = null;
        }
        b b9 = CategoryFragment.t0(this.a);
        Object object3 = this.a;
        String string2 = CategoryFragment.w0((CategoryFragment)object3);
        Object object4 = object2 != null && (object3 = ((CategoryItemBean)object2).getSubject()) != null ? (object3 = ((Subject)object3).getSubjectId()) : null;
        Object object5 = object2 != null && (object3 = ((CategoryItemBean)object2).getSubject()) != null ? (object3 = ((Subject)object3).getOps()) : null;
        Integer n10 = n8;
        if (object2 != null) {
            object = ((CategoryItemBean)object2).getItemType();
        }
        View view = object;
        if (object2 != null && (serializable = ((CategoryItemBean)object2).getSubject()) != null && (serializable = ((Subject)serializable).getHasResource()) != null) {
            bl = (Boolean)serializable;
        }
        String string3 = CategoryFragment.u0(this.a);
        b9.a(string2, (String)object4, (String)object5, n10, (String)((Object)view), bl, string3);
    }
}

