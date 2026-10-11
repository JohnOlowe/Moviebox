/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.therouter.TheRouter;
import com.transsion.commercializationapi.ITaskCenterApi;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.OpType;
import com.transsion.player.longvideo.member.LongVodMemberNoFreeResolutionView;
import com.transsion.player.longvideo.member.LongVodMemberNoFreeResolutionView$a$a;
import com.transsion.player.longvideo.member.LongVodMemberNoFreeResolutionView$a$b;
import com.transsion.player.longvideo.member.b;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ok.c;
import zm.a;
import zm.a$a;

public final class LongVodMemberNoFreeResolutionView$a
implements a {
    final /* synthetic */ LongVodMemberNoFreeResolutionView a;

    LongVodMemberNoFreeResolutionView$a(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView) {
        this.a = longVodMemberNoFreeResolutionView;
    }

    public static /* synthetic */ Unit g(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView, Object object) {
        return LongVodMemberNoFreeResolutionView$a.h(longVodMemberNoFreeResolutionView, object);
    }

    private static final Unit h(LongVodMemberNoFreeResolutionView object, Object object2) {
        object2 = c.a;
        object = LongVodMemberNoFreeResolutionView.access$getClassTag((LongVodMemberNoFreeResolutionView)object);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> checkMemberRights() --> sceneType = MemberSceneType.SCENE_PREDL --> success");
        object = stringBuilder.toString();
        ((c)object2).a((String)object);
        return Unit.a;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a(MemberCheckResult object) {
        object = this.a.getContext();
        boolean bl = object instanceof AppCompatActivity;
        if (!bl) return;
        object = (AppCompatActivity)object;
        Object object2 = object;
        if (object == null) return;
        object = this.a;
        bl = false;
        Class<IMemberApi> clazz = IMemberApi.class;
        Object[] objectArray = new Object[0];
        IMemberApi iMemberApi = (IMemberApi)TheRouter.d(clazz, objectArray);
        if (iMemberApi == null) return;
        clazz = MemberSource.SOURCE_STREAM_RESOLUTION_START_PLAY_ERROR;
        LongVodMemberNoFreeResolutionView$a$a longVodMemberNoFreeResolutionView$a$a = new LongVodMemberNoFreeResolutionView$a$a((LongVodMemberNoFreeResolutionView)object, (AppCompatActivity)object2);
        int n8 = 24;
        IMemberApi$a.c(iMemberApi, (Activity)object2, (MemberSource)((Object)clazz), longVodMemberNoFreeResolutionView$a$a, false, null, n8, null);
    }

    public void b(MemberCheckResult memberCheckResult) {
        a$a.d(this, memberCheckResult);
    }

    public void c(MemberCheckResult memberCheckResult) {
        a$a.g(this, memberCheckResult);
        Object object = new Object[]{};
        Object object2 = ITaskCenterApi.class;
        object = (ITaskCenterApi)TheRouter.d(object2, (Object[])object);
        if (object != null) {
            Object object3 = this.a;
            object2 = new LongVodMemberNoFreeResolutionView$a$b((LongVodMemberNoFreeResolutionView)object3);
            object3 = "";
            object.d((String)object3, memberCheckResult, (ok.b)object2);
        }
    }

    public void d(MemberCheckResult memberCheckResult) {
        a$a.e(this, memberCheckResult);
    }

    public void e() {
        LongVodMemberNoFreeResolutionView.access$unlock(this.a);
        Object object = c.a;
        Object object2 = LongVodMemberNoFreeResolutionView.access$getClassTag(this.a);
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> checkMemberRights() --> passed() --> \u4f1a\u5458\u6743\u76ca\u901a\u8fc7\u9a8c\u8bc1 --> \u7ee7\u7eed\u4e0b\u8f7d\u4efb\u52a1");
        object2 = ((StringBuilder)object3).toString();
        ((c)object).a((String)object2);
        object = new Object[]{};
        object2 = IMemberApi.class;
        object = (IMemberApi)TheRouter.d((Class)object2, (Object[])object);
        if (object != null) {
            object2 = OpType.OP_DOWNLOAD;
            object3 = this.a;
            b b9 = new b((LongVodMemberNoFreeResolutionView)object3);
            object.n((OpType)((Object)object2), b9);
        }
    }

    public void f(MemberCheckResult object) {
        a$a.a(this, (MemberCheckResult)object);
        object = c.a;
        String string2 = LongVodMemberNoFreeResolutionView.access$getClassTag(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> triggerDownload() --> showCheckMemberRights() --> notImplement() --> \u5f53\u524d\u7c7b\u578b\u6ca1\u6709\u5b9e\u73b0");
        string2 = stringBuilder.toString();
        ((c)object).b(string2);
    }

    public void onFail(String string2) {
        Intrinsics.h(string2, "errorMsg");
        a$a.b(this, string2);
        c c9 = c.a;
        String string3 = LongVodMemberNoFreeResolutionView.access$getClassTag(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" --> checkMemberRights() --> showCheckMemberRightsDialog() --> ");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        c9.b(string2);
    }
}

