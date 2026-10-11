/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv._channel.ui.fragment.ShortTvPlayListFragment;
import com.transsion.shorttv.bean.Staff;
import com.transsion.shorttv.bean.Subject;
import tr.d;
import xr.a;

public final class ShortTvPlayListFragment$b
implements a {
    final /* synthetic */ ShortTvPlayListFragment a;

    ShortTvPlayListFragment$b(ShortTvPlayListFragment shortTvPlayListFragment) {
        this.a = shortTvPlayListFragment;
    }

    public void a(int n8, long l8, View object) {
        Object object2 = this.a;
        int n9 = ShortTvPlayListFragment.y0((ShortTvPlayListFragment)object2);
        int n10 = 0;
        Object object3 = null;
        object = null;
        if (n9 != 0) {
            object2 = ShortTvPlayListFragment.s0(this.a);
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n10 = object2.size();
            }
            if (n8 >= n10) {
                return;
            }
            object2 = ShortTvPlayListFragment.s0(this.a);
            if (object2 != null) {
                object2 = (Staff)((BaseQuickAdapter)object2).getItem(n8);
            } else {
                n9 = 0;
                object2 = null;
            }
            object3 = this.a;
            d d9 = ShortTvPlayListFragment.v0((ShortTvPlayListFragment)object3);
            Object object4 = object2 != null ? (object3 = ((Staff)object2).getStaffId()) : null;
            if (object2 != null) {
                object = ((Staff)object2).getOps();
            }
            View view = object;
            Integer n11 = n8;
            String string2 = ShortTvPlayListFragment.t0(this.a);
            String string3 = ShortTvPlayListFragment.w0(this.a);
            ShortTvPlayListFragment shortTvPlayListFragment = this.a;
            String string4 = ShortTvPlayListFragment.u0(shortTvPlayListFragment);
            String string5 = "playlist";
            d9.b(string5, (String)object4, (String)object, n11, string2, string3, string4);
        } else {
            Object object5;
            object2 = ShortTvPlayListFragment.x0(this.a);
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n9 = object2.size();
            } else {
                n9 = 0;
                object2 = null;
            }
            if (n8 >= n9) {
                return;
            }
            object2 = ShortTvPlayListFragment.x0(this.a);
            if (object2 != null) {
                object2 = (Subject)((BaseQuickAdapter)object2).getItem(n8);
            } else {
                n9 = 0;
                object2 = null;
            }
            Object object6 = this.a;
            d d10 = ShortTvPlayListFragment.v0((ShortTvPlayListFragment)object6);
            Object object7 = object2 != null ? (object6 = ((Subject)object2).getSubjectId()) : null;
            if (object2 != null) {
                object = ((Subject)object2).getOps();
            }
            Object object8 = object;
            Integer n12 = n8;
            if (object2 != null && (object5 = ((Subject)object2).getHasResource()) != null) {
                n10 = ((Boolean)object5).booleanValue() ? 1 : 0;
            }
            String string6 = ShortTvPlayListFragment.t0(this.a);
            String string7 = ShortTvPlayListFragment.w0(this.a);
            object5 = this.a;
            String string8 = ShortTvPlayListFragment.u0((ShortTvPlayListFragment)object5);
            String string9 = "playlist";
            d10.d(string9, (String)object7, (String)object8, n12, n10 != 0, string6, string7, string8);
        }
    }
}

