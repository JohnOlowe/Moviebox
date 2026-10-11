/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.player.longvideo.member.q;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import go.b;
import java.util.List;
import ok.c;
import zx.e;

public final class LongVodPlayerView$j
implements e {
    final /* synthetic */ LongVodPlayerView a;

    LongVodPlayerView$j(LongVodPlayerView longVodPlayerView) {
        this.a = longVodPlayerView;
    }

    public void a(boolean bl) {
        CharSequence charSequence;
        Object object;
        Object object2;
        if (bl) {
            LongVodPlayerView.access$getViewBinding$p((LongVodPlayerView)this.a).h.r.onShowComplete();
            object2 = q.a;
            object = LongVodPlayerView.access$getResolutionList$p(this.a);
            object2 = ((q)object2).a((List)object);
            if (object2 != null) {
                LongVodPlayerView.access$getConfigViewModel(this.a).c((b)object2);
                object = c.a;
                charSequence = LongVodPlayerView.access$getClassTag(this.a);
                object2 = ((b)object2).d();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)charSequence);
                charSequence = " --> onResolutionTipFailedFromMemberTipView() --> \u81ea\u52a8\u64ad\u653e\u6700\u9ad8\u5206\u8fa8\u7387 --> maxResolution = ";
                stringBuilder.append((String)charSequence);
                stringBuilder.append((String)object2);
                object2 = stringBuilder.toString();
                ((c)object).a((String)object2);
            }
        }
        LongVodPlayerView.access$getPlayerControl$p(this.a).play();
        object2 = c.a;
        object = LongVodPlayerView.access$getClassTag(this.a);
        charSequence = new StringBuilder();
        charSequence.append((String)object);
        charSequence.append(" --> onResolutionTipFailedFromMemberTipView() --> \u7ee7\u7eed\u64ad\u653e");
        object = charSequence.toString();
        ((c)object2).a((String)object);
    }
}

