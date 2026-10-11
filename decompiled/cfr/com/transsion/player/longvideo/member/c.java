/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import android.content.Context;
import android.view.View;
import com.transsion.player.longvideo.member.LongVodResolutionMemberTipView;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ LongVodResolutionMemberTipView a;
    public final /* synthetic */ Context b;

    public /* synthetic */ c(LongVodResolutionMemberTipView longVodResolutionMemberTipView, Context context) {
        this.a = longVodResolutionMemberTipView;
        this.b = context;
    }

    public final void onClick(View view) {
        LongVodResolutionMemberTipView longVodResolutionMemberTipView = this.a;
        Context context = this.b;
        LongVodResolutionMemberTipView.a(longVodResolutionMemberTipView, context, view);
    }
}

