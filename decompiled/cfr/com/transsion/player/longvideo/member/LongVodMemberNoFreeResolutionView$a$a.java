/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.transsion.memberapi.MemberSource;
import com.transsion.player.longvideo.member.LongVodMemberNoFreeResolutionView;
import com.transsion.player.longvideo.member.LongVodMemberNoFreeResolutionView$a$a$a;
import com.transsion.player.longvideo.member.ResolutionMemberManager;
import com.transsion.player.longvideo.member.k;
import go.a;
import kotlin.jvm.internal.Intrinsics;
import zm.b;

public final class LongVodMemberNoFreeResolutionView$a$a
implements b {
    final /* synthetic */ LongVodMemberNoFreeResolutionView a;
    final /* synthetic */ AppCompatActivity b;

    LongVodMemberNoFreeResolutionView$a$a(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView, AppCompatActivity appCompatActivity) {
        this.a = longVodMemberNoFreeResolutionView;
        this.b = appCompatActivity;
    }

    public void a() {
        Object object = k.a;
        String string2 = LongVodMemberNoFreeResolutionView.access$getClassTag(this.a);
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(" --> llUnlockBtn{} --> ka\u5f00\u901a\u4f1a\u5458\u5931\u8d25 --> \u5546\u4e1a\u5316\u903b\u8f91");
        string2 = ((StringBuilder)object2).toString();
        ((k)object).a(string2);
        object2 = ResolutionMemberManager.a;
        FragmentManager fragmentManager = this.b.getSupportFragmentManager();
        Intrinsics.g(fragmentManager, "getSupportFragmentManager(...)");
        MemberSource memberSource = MemberSource.SOURCE_STREAM_RESOLUTION_START_PLAY_ERROR;
        a a9 = LongVodMemberNoFreeResolutionView.access$getBean$p(this.a);
        String string3 = LongVodMemberNoFreeResolutionView.access$getPageName$p(this.a);
        object = this.a;
        LongVodMemberNoFreeResolutionView$a$a$a longVodMemberNoFreeResolutionView$a$a$a = new LongVodMemberNoFreeResolutionView$a$a$a((LongVodMemberNoFreeResolutionView)object);
        ((ResolutionMemberManager)object2).h(fragmentManager, memberSource, a9, string3, longVodMemberNoFreeResolutionView$a$a$a);
    }

    public void onSuccess() {
        LongVodMemberNoFreeResolutionView.access$unlock(this.a);
        k k8 = k.a;
        String string2 = LongVodMemberNoFreeResolutionView.access$getClassTag(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> llUnlockBtn{} --> ka\u5f00\u901a\u4f1a\u5458\u6210\u529f");
        string2 = stringBuilder.toString();
        k8.a(string2);
    }
}

