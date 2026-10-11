package com.transsion.shorttv_pugc.ui.widget;

import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv_pugc.ShorttvModel;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;

/* compiled from: source */
public interface a extends f {

    /* renamed from: com.transsion.shorttv_pugc.ui.widget.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0756a {
        public static /* synthetic */ void a(a aVar, ShorttvModel.UGCVideo uGCVideo, ShortTvDetailListFragment shortTvDetailListFragment, Integer num, boolean z10, String str, String str2, boolean z11, boolean z12, int i11, Object obj) {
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
                aVar.setData(uGCVideo, shortTvDetailListFragment, num, z10, str, str2, z13, z14);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setData");
        }
    }

    long getProgress();

    void onPageRelease(int i11);

    void onPageSelected(g gVar, ORPlayerView oRPlayerView, ShorttvModel.UGCVideo uGCVideo);

    void setData(ShorttvModel.UGCVideo uGCVideo, ShortTvDetailListFragment shortTvDetailListFragment, Integer num, boolean z10, String str, String str2, boolean z11, boolean z12);
}
