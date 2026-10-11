/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.category.fragment.PlayListFragment;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import hl.a;
import rl.i;

public final class PlayListFragment$b
implements a {
    final /* synthetic */ PlayListFragment a;

    PlayListFragment$b(PlayListFragment playListFragment) {
        this.a = playListFragment;
    }

    public void a(int n8, long l8, View object) {
        Object object2 = this.a;
        int n9 = PlayListFragment.C0((PlayListFragment)object2);
        int n10 = 0;
        Object object3 = null;
        object = null;
        if (n9 != 0) {
            object2 = PlayListFragment.w0(this.a);
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n10 = object2.size();
            }
            if (n8 >= n10) {
                return;
            }
            object2 = PlayListFragment.w0(this.a);
            if (object2 != null) {
                object2 = (Staff)((BaseQuickAdapter)object2).getItem(n8);
            } else {
                n9 = 0;
                object2 = null;
            }
            object3 = this.a;
            i i8 = PlayListFragment.z0((PlayListFragment)object3);
            Object object4 = object2 != null ? (object3 = ((Staff)object2).getStaffId()) : null;
            if (object2 != null) {
                object = ((Staff)object2).getOps();
            }
            View view = object;
            Integer n11 = n8;
            String string2 = PlayListFragment.x0(this.a);
            String string3 = PlayListFragment.A0(this.a);
            PlayListFragment playListFragment = this.a;
            String string4 = PlayListFragment.y0(playListFragment);
            String string5 = "playlist";
            i8.b(string5, (String)object4, (String)object, n11, string2, string3, string4);
        } else {
            Object object5;
            object2 = PlayListFragment.B0(this.a);
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                n9 = object2.size();
            } else {
                n9 = 0;
                object2 = null;
            }
            if (n8 >= n9) {
                return;
            }
            object2 = PlayListFragment.B0(this.a);
            if (object2 != null) {
                object2 = (Subject)((BaseQuickAdapter)object2).getItem(n8);
            } else {
                n9 = 0;
                object2 = null;
            }
            Object object6 = this.a;
            i i9 = PlayListFragment.z0((PlayListFragment)object6);
            Object object7 = object2 != null ? (object6 = ((Subject)object2).getSubjectId()) : null;
            if (object2 != null) {
                object = ((Subject)object2).getOps();
            }
            Object object8 = object;
            Integer n12 = n8;
            if (object2 != null && (object5 = ((Subject)object2).getHasResource()) != null) {
                n10 = ((Boolean)object5).booleanValue() ? 1 : 0;
            }
            String string6 = PlayListFragment.x0(this.a);
            String string7 = PlayListFragment.A0(this.a);
            object5 = this.a;
            String string8 = PlayListFragment.y0((PlayListFragment)object5);
            String string9 = "playlist";
            i9.d(string9, (String)object7, (String)object8, n12, n10 != 0, string6, string7, string8);
        }
    }
}

