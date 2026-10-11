/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv._channel.model.ShortTvMovieItem;
import com.transsion.shorttv._channel.ui.fragment.ShortTvMovieFragment;
import hj.i;
import java.util.HashMap;
import xr.a;

public final class ShortTvMovieFragment$c
implements a {
    final /* synthetic */ ShortTvMovieFragment a;

    ShortTvMovieFragment$c(ShortTvMovieFragment shortTvMovieFragment) {
        this.a = shortTvMovieFragment;
    }

    public void a(int n8, long l8, View object) {
        object = ShortTvMovieFragment.s0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            int n9 = object.size();
            ShortTvMovieFragment shortTvMovieFragment = this.a;
            if (n8 < n9) {
                String string2;
                object = ShortTvMovieFragment.s0(shortTvMovieFragment);
                Object object2 = null;
                if (object != null) {
                    object = (ShortTvMovieItem)((BaseQuickAdapter)object).getItem(n8);
                } else {
                    n9 = 0;
                    object = null;
                }
                HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
                String string3 = "";
                if (object == null || (string2 = ((ShortTvMovieItem)object).getSubjectId()) == null) {
                    string2 = string3;
                }
                String string4 = "subject_id";
                hashMap.put(string4, string2);
                if (object != null) {
                    object2 = ((ShortTvMovieItem)object).getHasResource();
                }
                object2 = String.valueOf(object2);
                string2 = "has_resource";
                hashMap.put(string2, object2);
                object2 = "sequence";
                Object object3 = String.valueOf(n8);
                hashMap.put(object2, object3);
                if (object != null && (object3 = ((ShortTvMovieItem)object).getOps()) != null) {
                    string3 = object3;
                }
                hashMap.put("ops", string3);
                object = ShortTvMovieFragment.r0(shortTvMovieFragment);
                hashMap.put("filter_name", object);
                String string5 = String.valueOf(l8);
                hashMap.put("browse_duration", string5);
                object3 = i.a;
                string5 = shortTvMovieFragment.M0();
                ((i)object3).D(string5, hashMap);
            }
        }
    }
}

