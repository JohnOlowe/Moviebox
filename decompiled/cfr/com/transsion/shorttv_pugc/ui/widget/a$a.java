/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv_pugc.ui.widget.a;

public abstract class a$a {
    public static /* synthetic */ void a(a a9, ShorttvModel$UGCVideo shorttvModel$UGCVideo, ShortTvDetailListFragment shortTvDetailListFragment, Integer n8, boolean bl, String string2, String string3, boolean bl2, boolean bl3, int n9, Object object) {
        int n10 = n9;
        if (object == null) {
            int n11 = n9 & 0x40;
            boolean bl4 = n11 != 0 ? false : bl2;
            boolean bl5 = (n10 &= 0x80) != 0 ? false : bl3;
            a9.setData(shorttvModel$UGCVideo, shortTvDetailListFragment, n8, bl, string2, string3, bl4, bl5);
            return;
        }
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setData");
        throw unsupportedOperationException;
    }
}

