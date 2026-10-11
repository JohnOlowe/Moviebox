/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.a;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.bean.lottery.LotteryUserInfoEntity;
import com.transsion.commercialization.task.DownloadInterceptAdHelper;
import com.transsion.commercialization.task.MemberPageVideoTaskDialog;
import com.transsion.commercialization.task.TaskCenterProvider$a;
import com.transsion.commercialization.task.TaskCenterProvider$b;
import com.transsion.commercialization.task.TaskCenterProvider$getLotteryUserInfoEntity$1;
import com.transsion.commercialization.task.o;
import com.transsion.commercialization.task.treasure.CheckLotteryLoadingDialog;
import com.transsion.commercialization.task.treasure.TreasureStyleADialog;
import com.transsion.commercialization.task.treasure.b;
import com.transsion.commercialization.task.treasure.b$a;
import com.transsion.commercializationapi.ITaskCenterApi;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberSceneType;
import com.transsion.memberapi.MemberSource;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ok.c;

public final class TaskCenterProvider
implements ITaskCenterApi {
    private final Lazy a;

    public TaskCenterProvider() {
        Object object = new o();
        this.a = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ b g() {
        return TaskCenterProvider.l();
    }

    public static final /* synthetic */ void h(TaskCenterProvider taskCenterProvider, ok.b b9, MemberCheckResult memberCheckResult) {
        taskCenterProvider.m(b9, memberCheckResult);
    }

    private final void i(ok.b b9, Integer n8, String string2, MemberSceneType memberSceneType) {
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            clazz = new TaskCenterProvider$a(this, b9, memberSceneType, string2);
            object.z(memberSceneType, n8, (zm.a)((Object)clazz));
        }
    }

    private final b k() {
        return (b)this.a.getValue();
    }

    private static final b l() {
        return (b)zg.c.e.a().h(b.class);
    }

    private final void m(ok.b b9, MemberCheckResult memberCheckResult) {
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            clazz = com.blankj.utilcode.util.a.b();
            MemberSource memberSource = MemberSource.SOURCE_OTHER_DOWNLOAD_DIALOG;
            TaskCenterProvider$b taskCenterProvider$b = new TaskCenterProvider$b(this, b9);
            object.w((Activity)((Object)clazz), memberSource, memberCheckResult, taskCenterProvider$b);
        }
    }

    public Object a(String object, String string2, boolean bl, Continuation object2) {
        object2 = com.blankj.utilcode.util.a.b();
        if (object2 != null) {
            CheckLotteryLoadingDialog checkLotteryLoadingDialog = new CheckLotteryLoadingDialog();
            object = checkLotteryLoadingDialog.x0((String)object, string2, bl);
            string2 = "CheckLotteryLoadingDialog";
            ((BaseDialog)object).k0((Context)object2, string2);
        }
        return Unit.a;
    }

    public void b(FragmentActivity fragmentActivity, Function1 function1) {
        MemberPageVideoTaskDialog memberPageVideoTaskDialog = new MemberPageVideoTaskDialog();
        memberPageVideoTaskDialog.t0(function1).k0(fragmentActivity, "MemberPageVideoTaskDialog");
    }

    public void c(ok.b b9) {
        DownloadInterceptAdHelper downloadInterceptAdHelper = new DownloadInterceptAdHelper(b9, null, null, true, 6, null);
        downloadInterceptAdHelper.h();
    }

    public void d(String object, MemberCheckResult object2, ok.b b9) {
        Intrinsics.h(object, "genre");
        TreasureStyleADialog treasureStyleADialog = new TreasureStyleADialog();
        object = treasureStyleADialog.z0((MemberCheckResult)object2).x0((String)object);
        object2 = MemberSceneType.SCENE_MULTIDL;
        object = ((TreasureStyleADialog)object).A0((MemberSceneType)((Object)object2)).y0(b9);
        object2 = com.blankj.utilcode.util.a.b();
        ((BaseDialog)object).k0((Context)object2, "TreasureStyleADialog");
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object e(Continuation var1_1) {
        block13: {
            block12: {
                var2_3 = var1_1 instanceof TaskCenterProvider$getLotteryUserInfoEntity$1;
                if (!var2_3) ** GOTO lbl-1000
                var3_4 = var1_1;
                var3_4 = (TaskCenterProvider$getLotteryUserInfoEntity$1)var1_1;
                var4_5 = var3_4.label;
                var5_6 = -1 << -1;
                var6_7 = var4_5 & var5_6;
                if (var6_7 != 0) {
                    var3_4.label = var4_5 -= var5_6;
                } else lbl-1000:
                // 2 sources

                {
                    var3_4 = new TaskCenterProvider$getLotteryUserInfoEntity$1(this, (Continuation)var1_1);
                }
                var7_8 = var3_4;
                var1_1 = var3_4.result;
                var3_4 = IntrinsicsKt.f();
                var4_5 = var7_8.label;
                var8_9 = null;
                var5_6 = 1;
                if (var4_5 != 0) {
                    if (var4_5 != var5_6) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    try {
                        ResultKt.b(var1_1);
                        break block12;
                    }
                    finally {
                        break block13;
                    }
                }
                ResultKt.b(var1_1);
                try {
                    var1_1 = Result.Companion;
                    var9_10 = this.k();
                    var7_8.label = var5_6;
                    var5_6 = 0;
                    var10_11 = null;
                    var6_7 = 0;
                    var11_12 = 3;
                    var1_1 = b$a.b((b)var9_10, null, null, var7_8, var11_12, null);
                    if (var1_1 != var3_4) break block12;
                    return var3_4;
                }
                catch (Throwable var1_2) {}
            }
            var1_1 = (BaseDto)var1_1;
            if (var1_1 != null) {
                var1_1 = var1_1.getData();
                var1_1 = (LotteryUserInfoEntity)var1_1;
                return Result.constructor-impl(var1_1);
            } else {
                var1_1 = null;
            }
            return Result.constructor-impl(var1_1);
        }
        var3_4 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var3_4 = Result.exceptionOrNull-impl(var1_1);
        if (var3_4 == null) {
            return var1_1;
        }
        var1_1 = c.a;
        var9_10 = this.j();
        var10_11 = new StringBuilder();
        var10_11.append((String)var9_10);
        var9_10 = " --> getLotteryUserInfoEntity() --> it = ";
        var10_11.append((String)var9_10);
        var10_11.append(var3_4);
        var3_4 = var10_11.toString();
        var1_1.b((String)var3_4);
        return var8_9;
    }

    public void f(Integer n8, String string2, ok.b b9, MemberSceneType memberSceneType) {
        Intrinsics.h(b9, "listener");
        Intrinsics.h((Object)memberSceneType, "sceneType");
        c c9 = c.a;
        String string3 = this.j();
        String string4 = memberSceneType.getValue();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" --> interception() --> resolution = ");
        stringBuilder.append(n8);
        stringBuilder.append(" -- genre = ");
        stringBuilder.append(string2);
        stringBuilder.append(" -- sceneType = ");
        stringBuilder.append(string4);
        string3 = stringBuilder.toString();
        c9.b(string3);
        this.i(b9, n8, string2, memberSceneType);
    }

    public final String j() {
        String string2 = TaskCenterProvider.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }
}

