/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.player.longvideo.helper.x;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.postdetail.layer.local.c0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class LongVodPlayerView$g
implements x {
    final /* synthetic */ LongVodPlayerView a;

    LongVodPlayerView$g(LongVodPlayerView longVodPlayerView) {
        this.a = longVodPlayerView;
    }

    public void b(boolean bl, boolean bl2) {
        LongVodPlayerView.access$bottomControllerVisibility(this.a, bl, bl2);
    }

    public void c(String string2) {
        Intrinsics.h(string2, "text");
        LongVodPlayerView.access$showToast(this.a, string2);
    }

    public void d(String string2, String string3) {
        c0 c02 = LongVodPlayerView.access$getVideoDot$p(this.a);
        if (c02 != null) {
            c02.t(string2, string3);
        }
    }

    public void e(List list2) {
        Intrinsics.h(list2, "list");
        c0 c02 = LongVodPlayerView.access$getVideoDot$p(this.a);
        if (c02 != null) {
            c02.r(list2);
        }
    }

    public void f(String string2) {
        LongVodPlayerView.access$setSubSelectId$p(this.a, string2);
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onSetSelectId, selectId:");
        stringBuilder.append(string2);
        stringBuilder.append(" ");
        String string3 = stringBuilder.toString();
        a$a.f(a$a, "LongVodPlayerView", string3, false, 4, null);
    }

    public void g(String string2, String string3, int n8) {
        Intrinsics.h(string2, "name");
        Intrinsics.h(string3, "lan");
        c0 c02 = LongVodPlayerView.access$getVideoDot$p(this.a);
        if (c02 != null) {
            c02.s(string2, string3, n8);
        }
    }
}

