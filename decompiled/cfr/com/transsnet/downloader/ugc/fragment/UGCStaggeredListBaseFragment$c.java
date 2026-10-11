/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsnet.downloader.ugc.adapter.c$e;
import com.transsnet.downloader.ugc.fragment.UGCStaggeredListBaseFragment;
import com.transsnet.downloader.ugc.util.e;
import lg.a$a;
import sj.a;

public final class UGCStaggeredListBaseFragment$c
implements a {
    final /* synthetic */ UGCStaggeredListBaseFragment a;

    UGCStaggeredListBaseFragment$c(UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment) {
        this.a = uGCStaggeredListBaseFragment;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View object) {
        Throwable throwable;
        block8: {
            int n9;
            try {
                object = this.a;
                object = ((UGCStaggeredListBaseFragment)object).D0();
                if (object == null) {
                    return;
                }
                if (n8 < 0) return;
                n9 = ((BaseQuickAdapter)object).getItemCount();
                if (n8 >= n9) {
                    return;
                }
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                break block8;
            }
            n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof c$e;
            if (n9 == 0) return;
            object = (c$e)object;
            if (object == null) {
                return;
            }
            Object object2 = ((c$e)object).a();
            if ((object2 = ((UGCVideo)object2).getUgcVideoId()) == null) {
                return;
            }
            Object object3 = this.a;
            boolean bl = (object3 = UGCStaggeredListBaseFragment.t0((UGCStaggeredListBaseFragment)object3)).contains(object2);
            if (bl) {
                return;
            }
            object3 = this.a;
            object3 = UGCStaggeredListBaseFragment.t0((UGCStaggeredListBaseFragment)object3);
            object3.add(object2);
            e e9 = e.a;
            object2 = this.a;
            String string2 = ((UGCStaggeredListBaseFragment)object2).getPageName();
            UGCVideo uGCVideo = ((c$e)object).a();
            int n10 = n8;
            e9.a(string2, uGCVideo, n8, l8);
            return;
        }
        a$a a$a = lg.a.a;
        UGCStaggeredListBaseFragment uGCStaggeredListBaseFragment = this.a;
        String string3 = uGCStaggeredListBaseFragment.getTAG();
        int n11 = 8;
        String string4 = "exposure error";
        Object var12_17 = null;
        a$a.k(a$a, string3, string4, throwable, false, n11, null);
    }
}

