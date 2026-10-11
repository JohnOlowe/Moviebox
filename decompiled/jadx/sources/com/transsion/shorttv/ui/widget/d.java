package com.transsion.shorttv.ui.widget;

import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import js.e;

/* compiled from: source */
public interface d extends f {

    /* compiled from: source */
    public static final class a {
        public static /* synthetic */ void a(d dVar, e eVar, ShortTvDetailListFragment shortTvDetailListFragment, Integer num, boolean z10, String str, String str2, boolean z11, boolean z12, int i11, Object obj) {
            boolean z13;
            boolean z14;
            int i12 = i11;
            if (obj == null) {
                if ((i12 & 64) != 0) {
                    z13 = false;
                } else {
                    z13 = z11;
                }
                if ((i12 & 128) != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                dVar.setData(eVar, shortTvDetailListFragment, num, z10, str, str2, z13, z14);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setData");
        }
    }

    long getProgress();

    void onAudioTrackChange();

    void onGetDubsInfo();

    void onPageRelease(int i11);

    void onPageSelected(g gVar, ORPlayerView oRPlayerView, e eVar);

    void setData(e eVar, ShortTvDetailListFragment shortTvDetailListFragment, Integer num, boolean z10, String str, String str2, boolean z11, boolean z12);
}
