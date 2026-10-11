package com.transsion.commercialization.task;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.therouter.TheRouter;
import com.transsion.commercialization.task.treasure.CheckLotteryLoadingDialog;
import com.transsion.commercialization.task.treasure.TreasureStyleADialog;
import com.transsion.commercializationapi.ITaskCenterApi;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberSceneType;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.OpType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ok.c;
import zm.a;

/* compiled from: source */
public final class TaskCenterProvider implements ITaskCenterApi {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f1702a = LazyKt.b(new o());

    /* compiled from: source */
    public static final class a implements zm.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TaskCenterProvider f53075a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ok.b f53076b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ MemberSceneType f53077c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f53078d;

        a(TaskCenterProvider taskCenterProvider, ok.b bVar, MemberSceneType memberSceneType, String str) {
            this.f53075a = taskCenterProvider;
            this.f53076b = bVar;
            this.f53077c = memberSceneType;
            this.f53078d = str;
        }

        /* access modifiers changed from: private */
        public static final Unit h(TaskCenterProvider taskCenterProvider, MemberSceneType memberSceneType, Object obj) {
            c cVar = c.f62876a;
            String j11 = taskCenterProvider.j();
            cVar.a(j11 + " --> checkMemberRights() --> sceneType = " + memberSceneType + " --> success");
            return Unit.f74408a;
        }

        public void a(MemberCheckResult memberCheckResult) {
            this.f53075a.m(this.f53076b, memberCheckResult);
        }

        public void b(MemberCheckResult memberCheckResult) {
            new DownloadInterceptAdHelper(this.f53076b, memberCheckResult, this.f53078d, false, 8, (DefaultConstructorMarker) null).h();
        }

        public void c(MemberCheckResult memberCheckResult) {
            a.C0734a.g(this, memberCheckResult);
            new TreasureStyleADialog().z0(memberCheckResult).x0(this.f53078d).A0(this.f53077c).y0(this.f53076b).k0(com.blankj.utilcode.util.a.b(), "TreasureStyleADialog");
        }

        public void d(MemberCheckResult memberCheckResult) {
            new DownloadInterceptAdHelper(this.f53076b, memberCheckResult, this.f53078d, false, 8, (DefaultConstructorMarker) null).h();
        }

        public void e() {
            this.f53076b.onSuccess();
            c cVar = c.f62876a;
            String j11 = this.f53075a.j();
            cVar.a(j11 + " --> checkMemberRights() --> passed() --> 会员权益通过验证 --> 继续下载任务");
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                iMemberApi.n(OpType.OP_DOWNLOAD, new p(this.f53075a, this.f53077c));
            }
        }

        public void f(MemberCheckResult memberCheckResult) {
            a.C0734a.a(this, memberCheckResult);
            c cVar = c.f62876a;
            String j11 = this.f53075a.j();
            cVar.b(j11 + " --> triggerDownload() --> showCheckMemberRights() --> notImplement() --> 当前类型没有实现");
        }

        public void onFail(String str) {
            Intrinsics.h(str, "errorMsg");
            a.C0734a.b(this, str);
            c cVar = c.f62876a;
            String j11 = this.f53075a.j();
            cVar.b(j11 + " --> checkMemberRights() --> showCheckMemberRightsDialog() --> " + str);
            this.f53076b.onFail();
        }
    }

    /* compiled from: source */
    public static final class b implements zm.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TaskCenterProvider f53079a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ok.b f53080b;

        b(TaskCenterProvider taskCenterProvider, ok.b bVar) {
            this.f53079a = taskCenterProvider;
            this.f53080b = bVar;
        }

        public void a() {
            c cVar = c.f62876a;
            String j11 = this.f53079a.j();
            cVar.a(j11 + " --> showMemberPage() --> checkMember() --> onFailed() --> 开通会员失败");
            ok.b bVar = this.f53080b;
            if (bVar != null) {
                bVar.onFail();
            }
        }

        public void onSuccess() {
            c cVar = c.f62876a;
            String j11 = this.f53079a.j();
            cVar.a(j11 + " --> showMemberPage() --> checkMember() --> onSuccess() --> 开通会员成功，直接下载不需要做任务了");
            ok.b bVar = this.f53080b;
            if (bVar != null) {
                bVar.onSuccess();
            }
        }
    }

    private final void i(ok.b bVar, Integer num, String str, MemberSceneType memberSceneType) {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.z(memberSceneType, num, new a(this, bVar, memberSceneType, str));
        }
    }

    private final com.transsion.commercialization.task.treasure.b k() {
        return (com.transsion.commercialization.task.treasure.b) this.f1702a.getValue();
    }

    /* access modifiers changed from: private */
    public static final com.transsion.commercialization.task.treasure.b l() {
        return (com.transsion.commercialization.task.treasure.b) zg.c.f2522e.a().h(com.transsion.commercialization.task.treasure.b.class);
    }

    /* access modifiers changed from: private */
    public final void m(ok.b bVar, MemberCheckResult memberCheckResult) {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.w(com.blankj.utilcode.util.a.b(), MemberSource.SOURCE_OTHER_DOWNLOAD_DIALOG, memberCheckResult, new b(this, bVar));
        }
    }

    public Object a(String str, String str2, boolean z10, Continuation continuation) {
        Activity b11 = com.blankj.utilcode.util.a.b();
        if (b11 != null) {
            new CheckLotteryLoadingDialog().x0(str, str2, z10).k0(b11, "CheckLotteryLoadingDialog");
        }
        return Unit.f74408a;
    }

    public void b(FragmentActivity fragmentActivity, Function1 function1) {
        new MemberPageVideoTaskDialog().t0(function1).k0(fragmentActivity, "MemberPageVideoTaskDialog");
    }

    public void c(ok.b bVar) {
        new DownloadInterceptAdHelper(bVar, (MemberCheckResult) null, (String) null, true, 6, (DefaultConstructorMarker) null).h();
    }

    public void d(String str, MemberCheckResult memberCheckResult, ok.b bVar) {
        Intrinsics.h(str, "genre");
        new TreasureStyleADialog().z0(memberCheckResult).x0(str).A0(MemberSceneType.SCENE_MULTIDL).y0(bVar).k0(com.blankj.utilcode.util.a.b(), "TreasureStyleADialog");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0050 A[Catch:{ all -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0057 A[Catch:{ all -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object e(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.transsion.commercialization.task.TaskCenterProvider$getLotteryUserInfoEntity$1
            if (r0 == 0) goto L_0x0014
            r0 = r9
            com.transsion.commercialization.task.TaskCenterProvider$getLotteryUserInfoEntity$1 r0 = (com.transsion.commercialization.task.TaskCenterProvider$getLotteryUserInfoEntity$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.commercialization.task.TaskCenterProvider$getLotteryUserInfoEntity$1 r0 = new com.transsion.commercialization.task.TaskCenterProvider$getLotteryUserInfoEntity$1
            r0.<init>(r8, r9)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r9 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r7 = 0
            r2 = 1
            if (r1 == 0) goto L_0x0036
            if (r1 != r2) goto L_0x002e
            kotlin.ResultKt.b(r9)     // Catch:{ all -> 0x002c }
            goto L_0x004c
        L_0x002c:
            r9 = move-exception
            goto L_0x005d
        L_0x002e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0036:
            kotlin.ResultKt.b(r9)
            kotlin.Result$Companion r9 = kotlin.Result.Companion     // Catch:{ all -> 0x002c }
            com.transsion.commercialization.task.treasure.b r1 = r8.k()     // Catch:{ all -> 0x002c }
            r4.label = r2     // Catch:{ all -> 0x002c }
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            java.lang.Object r9 = com.transsion.commercialization.task.treasure.b.a.b(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x002c }
            if (r9 != r0) goto L_0x004c
            return r0
        L_0x004c:
            com.tn.lib.net.bean.BaseDto r9 = (com.tn.lib.net.bean.BaseDto) r9     // Catch:{ all -> 0x002c }
            if (r9 == 0) goto L_0x0057
            java.lang.Object r9 = r9.getData()     // Catch:{ all -> 0x002c }
            com.transsion.bean.lottery.LotteryUserInfoEntity r9 = (com.transsion.bean.lottery.LotteryUserInfoEntity) r9     // Catch:{ all -> 0x002c }
            goto L_0x0058
        L_0x0057:
            r9 = r7
        L_0x0058:
            java.lang.Object r9 = kotlin.Result.m1constructorimpl(r9)     // Catch:{ all -> 0x002c }
            goto L_0x0067
        L_0x005d:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.a(r9)
            java.lang.Object r9 = kotlin.Result.m1constructorimpl(r9)
        L_0x0067:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r9)
            if (r0 != 0) goto L_0x006f
            r7 = r9
            goto L_0x008c
        L_0x006f:
            ok.c r9 = ok.c.f62876a
            java.lang.String r1 = r8.j()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " --> getLotteryUserInfoEntity() --> it = "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r9.b(r0)
        L_0x008c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.commercialization.task.TaskCenterProvider.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void f(Integer num, String str, ok.b bVar, MemberSceneType memberSceneType) {
        Intrinsics.h(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Intrinsics.h(memberSceneType, "sceneType");
        c cVar = c.f62876a;
        String j11 = j();
        String value = memberSceneType.getValue();
        cVar.b(j11 + " --> interception() --> resolution = " + num + " -- genre = " + str + " -- sceneType = " + value);
        i(bVar, num, str, memberSceneType);
    }

    public final String j() {
        String simpleName = TaskCenterProvider.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }
}
