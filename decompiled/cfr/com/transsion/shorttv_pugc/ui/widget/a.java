/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;

public interface a
extends f {
    public long getProgress();

    public void onPageRelease(int var1);

    public void onPageSelected(g var1, ORPlayerView var2, ShorttvModel$UGCVideo var3);

    public void setData(ShorttvModel$UGCVideo var1, ShortTvDetailListFragment var2, Integer var3, boolean var4, String var5, String var6, boolean var7, boolean var8);
}

