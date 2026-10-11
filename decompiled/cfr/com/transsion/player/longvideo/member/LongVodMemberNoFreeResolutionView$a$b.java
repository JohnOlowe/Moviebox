/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import com.transsion.player.longvideo.member.LongVodMemberNoFreeResolutionView;
import com.transsion.player.longvideo.member.k;
import ok.b;
import ok.b$a;

public final class LongVodMemberNoFreeResolutionView$a$b
implements b {
    final /* synthetic */ LongVodMemberNoFreeResolutionView a;

    LongVodMemberNoFreeResolutionView$a$b(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView) {
        this.a = longVodMemberNoFreeResolutionView;
    }

    public void a(boolean bl) {
        b$a.a(this, bl);
    }

    public void onFail() {
        k k8 = k.a;
        String string2 = LongVodMemberNoFreeResolutionView.access$getClassTag(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> llUnlockBtn{} --> \u4e09\u5408\u4e00\u5f39\u7a97 \u5931\u8d25");
        string2 = stringBuilder.toString();
        k8.a(string2);
    }

    public void onSuccess() {
        LongVodMemberNoFreeResolutionView.access$unlock(this.a);
        k k8 = k.a;
        String string2 = LongVodMemberNoFreeResolutionView.access$getClassTag(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> showTreasureDialog() --> \u4e09\u5408\u4e00\u5f39\u7a97 \u6210\u529f");
        string2 = stringBuilder.toString();
        k8.a(string2);
    }
}

