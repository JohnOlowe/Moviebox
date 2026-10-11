/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import android.content.Context;
import com.blankj.utilcode.util.a;
import com.therouter.TheRouter;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.commercialization.task.DownloadInterceptAdHelper;
import com.transsion.commercialization.task.TaskCenterProvider;
import com.transsion.commercialization.task.p;
import com.transsion.commercialization.task.treasure.TreasureStyleADialog;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberSceneType;
import com.transsion.memberapi.OpType;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ok.b;
import ok.c;
import zm.a$a;

public final class TaskCenterProvider$a
implements zm.a {
    final /* synthetic */ TaskCenterProvider a;
    final /* synthetic */ b b;
    final /* synthetic */ MemberSceneType c;
    final /* synthetic */ String d;

    TaskCenterProvider$a(TaskCenterProvider taskCenterProvider, b b9, MemberSceneType memberSceneType, String string2) {
        this.a = taskCenterProvider;
        this.b = b9;
        this.c = memberSceneType;
        this.d = string2;
    }

    public static /* synthetic */ Unit g(TaskCenterProvider taskCenterProvider, MemberSceneType memberSceneType, Object object) {
        return TaskCenterProvider$a.h(taskCenterProvider, memberSceneType, object);
    }

    private static final Unit h(TaskCenterProvider object, MemberSceneType memberSceneType, Object object2) {
        object2 = ok.c.a;
        object = ((TaskCenterProvider)object).j();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> checkMemberRights() --> sceneType = ");
        stringBuilder.append((Object)memberSceneType);
        stringBuilder.append(" --> success");
        object = stringBuilder.toString();
        ((c)object2).a((String)object);
        return Unit.a;
    }

    public void a(MemberCheckResult memberCheckResult) {
        TaskCenterProvider taskCenterProvider = this.a;
        b b9 = this.b;
        TaskCenterProvider.h(taskCenterProvider, b9, memberCheckResult);
    }

    public void b(MemberCheckResult memberCheckResult) {
        b b9 = this.b;
        String string2 = this.d;
        DownloadInterceptAdHelper downloadInterceptAdHelper = new DownloadInterceptAdHelper(b9, memberCheckResult, string2, false, 8, null);
        downloadInterceptAdHelper.h();
    }

    public void c(MemberCheckResult object) {
        a$a.g(this, (MemberCheckResult)object);
        Object object2 = new TreasureStyleADialog();
        object = ((TreasureStyleADialog)object2).z0((MemberCheckResult)object);
        object2 = this.d;
        object = ((TreasureStyleADialog)object).x0((String)object2);
        object2 = this.c;
        object = ((TreasureStyleADialog)object).A0((MemberSceneType)((Object)object2));
        object2 = this.b;
        object = ((TreasureStyleADialog)object).y0((b)object2);
        object2 = com.blankj.utilcode.util.a.b();
        ((BaseDialog)object).k0((Context)object2, "TreasureStyleADialog");
    }

    public void d(MemberCheckResult memberCheckResult) {
        b b9 = this.b;
        String string2 = this.d;
        DownloadInterceptAdHelper downloadInterceptAdHelper = new DownloadInterceptAdHelper(b9, memberCheckResult, string2, false, 8, null);
        downloadInterceptAdHelper.h();
    }

    public void e() {
        this.b.onSuccess();
        Object object = ok.c.a;
        Object object2 = this.a.j();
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
            MemberSceneType memberSceneType = this.c;
            p p8 = new p((TaskCenterProvider)object3, memberSceneType);
            object.n((OpType)((Object)object2), p8);
        }
    }

    public void f(MemberCheckResult object) {
        a$a.a(this, (MemberCheckResult)object);
        object = ok.c.a;
        String string2 = this.a.j();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> triggerDownload() --> showCheckMemberRights() --> notImplement() --> \u5f53\u524d\u7c7b\u578b\u6ca1\u6709\u5b9e\u73b0");
        string2 = stringBuilder.toString();
        ((c)object).b(string2);
    }

    public void onFail(String string2) {
        Intrinsics.h(string2, "errorMsg");
        a$a.b(this, string2);
        c c9 = ok.c.a;
        String string3 = this.a.j();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" --> checkMemberRights() --> showCheckMemberRightsDialog() --> ");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        c9.b(string2);
        this.b.onFail();
    }
}

