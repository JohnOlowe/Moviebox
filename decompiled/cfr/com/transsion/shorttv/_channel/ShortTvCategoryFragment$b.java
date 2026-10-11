/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv._channel.ShortTvCategoryFragment;
import com.transsion.shorttv._channel.model.ShortTvCategoryItemBean;
import com.transsion.shorttv.bean.Subject;
import java.io.Serializable;
import tr.a;

public final class ShortTvCategoryFragment$b
implements xr.a {
    final /* synthetic */ ShortTvCategoryFragment a;

    ShortTvCategoryFragment$b(ShortTvCategoryFragment shortTvCategoryFragment) {
        this.a = shortTvCategoryFragment;
    }

    public void a(int n8, long l8, View object) {
        Serializable serializable;
        int n9;
        Object object2 = ShortTvCategoryFragment.r0(this.a);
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
        object2 = ShortTvCategoryFragment.r0(this.a);
        object = null;
        if (object2 != null) {
            object2 = (ShortTvCategoryItemBean)((BaseQuickAdapter)object2).getItem(n8);
        } else {
            n9 = 0;
            object2 = null;
        }
        a a9 = ShortTvCategoryFragment.p0(this.a);
        Object object3 = this.a;
        String string2 = ShortTvCategoryFragment.s0((ShortTvCategoryFragment)object3);
        Object object4 = object2 != null && (object3 = ((ShortTvCategoryItemBean)object2).getSubject()) != null ? (object3 = ((Subject)object3).getSubjectId()) : null;
        Object object5 = object2 != null && (object3 = ((ShortTvCategoryItemBean)object2).getSubject()) != null ? (object3 = ((Subject)object3).getOps()) : null;
        Integer n10 = n8;
        if (object2 != null) {
            object = ((ShortTvCategoryItemBean)object2).getItemType();
        }
        View view = object;
        if (object2 != null && (serializable = ((ShortTvCategoryItemBean)object2).getSubject()) != null && (serializable = ((Subject)serializable).getHasResource()) != null) {
            bl = (Boolean)serializable;
        }
        String string3 = ShortTvCategoryFragment.q0(this.a);
        a9.a(string2, (String)object4, (String)object5, n10, (String)((Object)view), bl, string3);
    }
}

