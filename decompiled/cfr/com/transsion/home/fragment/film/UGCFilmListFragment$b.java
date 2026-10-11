/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.film;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.helper.a;
import com.transsion.home.fragment.film.UGCFilmListFragment;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import java.util.Map;

public final class UGCFilmListFragment$b
implements hl.a {
    final /* synthetic */ UGCFilmListFragment a;

    UGCFilmListFragment$b(UGCFilmListFragment uGCFilmListFragment) {
        this.a = uGCFilmListFragment;
    }

    public void a(int n8, long l8, View object) {
        Object object2;
        int n9;
        object = UGCFilmListFragment.s0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        if (n8 >= n9) {
            return;
        }
        object = UGCFilmListFragment.s0(this.a);
        if (object != null) {
            object2 = (UGCContent)((BaseQuickAdapter)object).getItem(n8);
        } else {
            n8 = 0;
            object2 = null;
        }
        object = new Object();
        String string2 = "browse_duration";
        Object object3 = String.valueOf(l8);
        object.put(string2, object3);
        Object object4 = "item";
        object.put("module_name", object4);
        object3 = this.a;
        boolean bl = UGCFilmListFragment.v0((UGCFilmListFragment)object3);
        if (bl) {
            object3 = UGCFilmListFragment.u0(this.a);
            object4 = "rank_category";
            object.put(object4, object3);
        }
        object3 = "";
        if (object2 == null || (object4 = ((UGCContent)object2).getVideo()) == null || (object4 = ((UGCVideo)object4).getBelongToCollection()) == null || (object4 = ((UGCVideoBelongToCollection)object4).getCollectionId()) == null) {
            object4 = object3;
        }
        string2 = "belong_to_collection_id";
        object.put(string2, object4);
        if (object2 == null || (object4 = ((UGCContent)object2).getVideo()) == null || (object4 = ((UGCVideo)object4).getUgcVideoId()) == null) {
            object4 = object3;
        }
        string2 = "content_id";
        object.put(string2, object4);
        if (object2 == null || (object4 = ((UGCContent)object2).getVideo()) == null || (object4 = ((UGCVideo)object4).getSubjectId()) == null) {
            object4 = object3;
        }
        object.put("refer_subject_id", object4);
        object4 = "content_type";
        string2 = "ugc_video";
        object.put(object4, string2);
        if (object2 != null && (object2 = ((UGCContent)object2).getVideo()) != null && (object2 = ((UGCVideo)object2).getOps()) != null) {
            object3 = object2;
        }
        object.put("ops", object3);
        object2 = this.a;
        n8 = UGCFilmListFragment.v0((UGCFilmListFragment)object2) ? 1 : 0;
        object2 = n8 != 0 ? UGCFilmListFragment.u0(this.a) : UGCFilmListFragment.t0(this.a);
        object.put("title", object2);
        object2 = com.transsion.baselib.helper.a.a;
        object3 = this.a.getPageName();
        ((a)object2).e((String)object3, (Map)object);
    }
}

