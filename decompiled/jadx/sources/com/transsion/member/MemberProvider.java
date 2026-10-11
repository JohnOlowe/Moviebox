package com.transsion.member;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.o;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.gson.JsonObject;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.fragment.EmptyFragment;
import com.transsion.member.dialog.CheckMemberRightsLoadingDialog;
import com.transsion.member.dialog.ClaimMemberDialog;
import com.transsion.member.dialog.MemberGuideDialog;
import com.transsion.member.dialog.MemberMiddleStateDialog;
import com.transsion.member.dialog.PurchaseSucceedDialog;
import com.transsion.memberapi.GlobalTaskInfo;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberAdTaskInfo;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.memberapi.MemberSceneType;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.MemberTaskInfo;
import com.transsion.memberapi.MemberTaskItem;
import com.transsion.memberapi.OpType;
import com.transsion.memberapi.TaskRewards;
import com.transsion.web.api.WebConstants;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.i1;
import kotlinx.coroutines.flow.j1;
import kotlinx.coroutines.flow.y0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;
import uh.b;
import vm.a;
import xm.k;

/* compiled from: source */
public final class MemberProvider implements IMemberApi {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f69a = LazyKt.b(new o0());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public volatile MemberDetail f70b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public volatile MemberTaskInfo f71c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final y0 f72d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final y0 f73e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String f74f;

    /* renamed from: g  reason: collision with root package name */
    private ClaimMemberDialog f75g;

    /* compiled from: source */
    public static final class a extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Function2 f55271d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Function1 f55272e;

        a(Function2 function2, Function1 function1) {
            this.f55271d = function2;
            this.f55272e = function1;
        }

        public void a(String str, String str2) {
            a aVar = a.f55325a;
            aVar.b("claimTaskReward error:" + str2);
            Function2 function2 = this.f55271d;
            if (function2 != null) {
                function2.invoke(str, str2);
            }
        }

        /* renamed from: e */
        public void c(TaskRewards taskRewards) {
            a.f55325a.a("claimTaskReward success");
            Function1 function1 = this.f55272e;
            if (function1 != null) {
                function1.invoke(taskRewards);
            }
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MemberProvider f55273d;

        b(MemberProvider memberProvider) {
            this.f55273d = memberProvider;
        }

        public void a(String str, String str2) {
            a aVar = a.f55325a;
            aVar.b("fetchGlobalTasks failed, code: " + str + ", message: " + str2);
        }

        /* renamed from: e */
        public void c(GlobalTaskInfo globalTaskInfo) {
            boolean z10;
            super.c(globalTaskInfo);
            if (globalTaskInfo != null) {
                a aVar = a.f55325a;
                MemberTaskItem taskInfo = globalTaskInfo.getTaskInfo();
                aVar.a("fetchGlobalTasks succeed " + taskInfo);
                this.f55273d.f72d.setValue(globalTaskInfo.getTaskInfo());
                y0 M = this.f55273d.f73e;
                if (globalTaskInfo.getTaskInfo() != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                M.setValue(Boolean.valueOf(z10));
                k.f64320a.T(globalTaskInfo.getGlobalTaskConf());
                return;
            }
            a.f55325a.b("fetchGlobalTasks data error");
        }
    }

    /* compiled from: source */
    static final class c implements lz.f {

        /* renamed from: a  reason: collision with root package name */
        public static final c f55274a = new c();

        c() {
        }

        /* renamed from: a */
        public final void accept(BaseDto baseDto) {
            Intrinsics.h(baseDto, "it");
            MemberAdTaskInfo memberAdTaskInfo = (MemberAdTaskInfo) baseDto.getData();
        }
    }

    /* compiled from: source */
    public static final class d extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ zm.c f55275d;

        d(zm.c cVar) {
            this.f55275d = cVar;
        }

        public void a(String str, String str2) {
            a aVar = a.f55325a;
            aVar.b("fetchMemberAdTaskInfo onFailure:" + str + ", " + str2);
        }

        /* renamed from: e */
        public void c(MemberAdTaskInfo memberAdTaskInfo) {
            super.c(memberAdTaskInfo);
            a aVar = a.f55325a;
            aVar.b("fetchMemberAdTaskInfo onSuccess:" + memberAdTaskInfo);
            zm.c cVar = this.f55275d;
            if (cVar != null) {
                cVar.a(memberAdTaskInfo, false);
            }
        }
    }

    /* compiled from: source */
    public static final class e extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MemberProvider f55276d;

        e(MemberProvider memberProvider) {
            this.f55276d = memberProvider;
        }

        public void a(String str, String str2) {
            a aVar = a.f55325a;
            aVar.b("Fetch member detail failed " + str + ", " + str2);
        }

        /* renamed from: e */
        public void c(MemberDetail memberDetail) {
            super.c(memberDetail);
            if (memberDetail != null) {
                a aVar = a.f55325a;
                aVar.a("Fetch member detail succeed " + memberDetail);
                this.f55276d.f70b = memberDetail;
                c0.f1968a.b().putString("MEMBER_JSON", o.j(this.f55276d.f70b));
                return;
            }
            a.f55325a.b("Fetch member detail failed");
        }
    }

    /* compiled from: source */
    public static final class f extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Function1 f55277d;

        f(Function1 function1) {
            this.f55277d = function1;
        }

        public void a(String str, String str2) {
            a aVar = a.f55325a;
            aVar.b("Fetch member remind failed " + str + ", " + str2);
            this.f55277d.invoke((Object) null);
        }

        /* renamed from: e */
        public void c(List list) {
            super.c(list);
            Collection collection = list;
            if (collection == null || collection.isEmpty()) {
                this.f55277d.invoke((Object) null);
                a.f55325a.b("Fetch member remind failed");
                return;
            }
            this.f55277d.invoke(list.get(0));
        }
    }

    /* compiled from: source */
    static final class g implements lz.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MemberProvider f55278a;

        g(MemberProvider memberProvider) {
            this.f55278a = memberProvider;
        }

        /* renamed from: a */
        public final void accept(BaseDto baseDto) {
            Intrinsics.h(baseDto, "it");
            MemberTaskInfo memberTaskInfo = (MemberTaskInfo) baseDto.getData();
            if (memberTaskInfo != null) {
                MemberProvider memberProvider = this.f55278a;
                c0.f1968a.b().putString("MEMBER_TASK_JSON", o.j(memberTaskInfo));
                memberProvider.f71c = memberTaskInfo;
                memberProvider.f74f = memberProvider.W();
            }
        }
    }

    /* compiled from: source */
    public static final class h extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MemberProvider f55279d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ zm.c f55280e;

        h(MemberProvider memberProvider, zm.c cVar) {
            this.f55279d = memberProvider;
            this.f55280e = cVar;
        }

        public void a(String str, String str2) {
            a aVar = a.f55325a;
            aVar.b("MemberProvider --> fetchMemberTaskInfo onFailure:" + str + ", " + str2);
            k.f64320a.S(this.f55279d.f71c);
            zm.c cVar = this.f55280e;
            if (cVar != null) {
                cVar.b(this.f55279d.f71c, true);
            }
        }

        /* renamed from: e */
        public void c(MemberTaskInfo memberTaskInfo) {
            super.c(memberTaskInfo);
            a aVar = a.f55325a;
            aVar.b("MemberProvider --> fetchMemberTaskInfo onSuccess:" + memberTaskInfo);
            k.f64320a.S(memberTaskInfo);
            zm.c cVar = this.f55280e;
            if (cVar != null) {
                cVar.b(memberTaskInfo, false);
            }
        }
    }

    /* compiled from: source */
    public static final class i extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Function1 f55281d;

        i(Function1 function1) {
            this.f55281d = function1;
        }

        public void a(String str, String str2) {
            a aVar = a.f55325a;
            aVar.b("Upload operation stat failed " + str + ", " + str2);
            Function1 function1 = this.f55281d;
            if (function1 != null) {
                function1.invoke((Object) null);
            }
        }

        public void c(Object obj) {
            super.c(obj);
            a aVar = a.f55325a;
            aVar.b("Upload operation stat succeed " + obj);
            Function1 function1 = this.f55281d;
            if (function1 != null) {
                function1.invoke("ok");
            }
        }
    }

    public int D() {
        return 5;
    }

    public boolean c() {
        return true;
    }

    public boolean f() {
        return true;
    }

    public boolean g() {
        return true;
    }

    /* access modifiers changed from: private */
    public static final Unit T(Function2 function2, String str, String str2) {
        if (function2 != null) {
            function2.invoke(str, str2);
        }
        b.a aVar = uh.b.f35468a;
        if (str2 == null) {
            return Unit.f74408a;
        }
        aVar.e(str2);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit U(MemberProvider memberProvider, Function0 function0, TaskRewards taskRewards) {
        memberProvider.f72d.setValue((Object) null);
        memberProvider.f73e.setValue(Boolean.FALSE);
        if (!(taskRewards == null || taskRewards.getTips() == null)) {
            uh.b.f35468a.e(taskRewards.getTips());
        }
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final String V() {
        String simpleName = MemberProvider.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final String W() {
        String format = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date(Calendar.getInstance().getTimeInMillis() - ((long) 14400000)));
        Intrinsics.g(format, "format(...)");
        return format;
    }

    private final vm.a X() {
        return (vm.a) this.f69a.getValue();
    }

    /* access modifiers changed from: private */
    public static final vm.a Y() {
        return (vm.a) zg.c.f2522e.a().h(vm.a.class);
    }

    public void A(Function2 function2, Function0 function0) {
        MemberTaskItem memberTaskItem = (MemberTaskItem) this.f72d.getValue();
        if (memberTaskItem != null) {
            l(memberTaskItem, new p0(function2), new q0(this, function0));
        }
    }

    public boolean B() {
        return c0.f1968a.b().getBoolean("kv_is_enable_member", true);
    }

    public void E(zm.e eVar) {
        Intrinsics.h(eVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ObserveLoginAction.f1963c.a().e(eVar);
    }

    public boolean F(MemberRemindData memberRemindData) {
        int i11;
        MemberInfo memberInfo;
        Integer daysLeft;
        MemberDetail memberDetail = this.f70b;
        if (memberDetail == null || (memberInfo = memberDetail.getMemberInfo()) == null || (daysLeft = memberInfo.getDaysLeft()) == null) {
            i11 = 0;
        } else {
            i11 = daysLeft.intValue();
        }
        return a1.f55327a.a(memberRemindData, i11);
    }

    public void G() {
        ClaimMemberDialog claimMemberDialog = this.f75g;
        if (claimMemberDialog != null) {
            claimMemberDialog.r0();
        }
        this.f75g = null;
    }

    public void a(Activity activity, MemberSource memberSource, zm.b bVar, boolean z10, String str) {
        Intrinsics.h(str, "sceneId");
        if (!B()) {
            a aVar = a.f55325a;
            String V = V();
            aVar.b(V + " --> startMemberPage() --> 当前不开发会员功能");
            return;
        }
        MemberMiddleStateDialog a11 = MemberMiddleStateDialog.f55378h.a(z10);
        a11.p0(bVar);
        a11.q0(memberSource);
        a11.r0(str);
        a11.k0(activity, "MemberMiddleStateDialog");
    }

    public MemberDetail b() {
        return this.f70b;
    }

    public i1 d() {
        return this.f73e;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v18, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object e(com.transsion.memberapi.MemberSceneType r7, java.lang.Integer r8, kotlin.jvm.functions.Function1 r9, kotlin.coroutines.Continuation r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.transsion.member.MemberProvider$checkMemberRights$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsion.member.MemberProvider$checkMemberRights$1 r0 = (com.transsion.member.MemberProvider$checkMemberRights$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.member.MemberProvider$checkMemberRights$1 r0 = new com.transsion.member.MemberProvider$checkMemberRights$1
            r0.<init>(r6, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0041
            if (r2 == r4) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            kotlin.ResultKt.b(r10)
            goto L_0x00d9
        L_0x002e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0036:
            java.lang.Object r7 = r0.L$0
            r9 = r7
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            kotlin.ResultKt.b(r10)     // Catch:{ all -> 0x003f }
            goto L_0x008b
        L_0x003f:
            r7 = move-exception
            goto L_0x0092
        L_0x0041:
            kotlin.ResultKt.b(r10)
            com.google.gson.JsonObject r10 = new com.google.gson.JsonObject
            r10.<init>()
            if (r7 == 0) goto L_0x0050
            java.lang.String r7 = r7.getValue()
            goto L_0x0051
        L_0x0050:
            r7 = r5
        L_0x0051:
            java.lang.String r2 = "sceneType"
            r10.addProperty((java.lang.String) r2, (java.lang.String) r7)
            if (r8 == 0) goto L_0x005d
            java.lang.String r7 = "resolution"
            r10.addProperty((java.lang.String) r7, (java.lang.Number) r8)
        L_0x005d:
            okhttp3.RequestBody$Companion r7 = okhttp3.RequestBody.Companion
            java.lang.String r8 = r10.toString()
            java.lang.String r10 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r8, r10)
            okhttp3.MediaType$Companion r10 = okhttp3.MediaType.Companion
            java.lang.String r2 = "application/json"
            okhttp3.MediaType r10 = r10.parse(r2)
            okhttp3.RequestBody r7 = r7.create((java.lang.String) r8, (okhttp3.MediaType) r10)
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch:{ all -> 0x003f }
            vm.a r8 = r6.X()     // Catch:{ all -> 0x003f }
            vg.a$a r10 = vg.a.f27554a     // Catch:{ all -> 0x003f }
            java.lang.String r10 = r10.a()     // Catch:{ all -> 0x003f }
            r0.L$0 = r9     // Catch:{ all -> 0x003f }
            r0.label = r4     // Catch:{ all -> 0x003f }
            java.lang.Object r10 = r8.s(r10, r7, r0)     // Catch:{ all -> 0x003f }
            if (r10 != r1) goto L_0x008b
            return r1
        L_0x008b:
            com.tn.lib.net.bean.BaseDto r10 = (com.tn.lib.net.bean.BaseDto) r10     // Catch:{ all -> 0x003f }
            java.lang.Object r7 = kotlin.Result.m1constructorimpl(r10)     // Catch:{ all -> 0x003f }
            goto L_0x009c
        L_0x0092:
            kotlin.Result$Companion r8 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.a(r7)
            java.lang.Object r7 = kotlin.Result.m1constructorimpl(r7)
        L_0x009c:
            java.lang.Throwable r8 = kotlin.Result.m4exceptionOrNullimpl(r7)
            if (r8 != 0) goto L_0x00a3
            goto L_0x00c1
        L_0x00a3:
            com.transsion.member.a r7 = com.transsion.member.a.f55325a
            java.lang.String r10 = r6.V()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r10)
            java.lang.String r10 = " --> checkMemberRights() ---> getOrElse() --> it = "
            r2.append(r10)
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            r7.b(r8)
            r7 = r5
        L_0x00c1:
            com.tn.lib.net.bean.BaseDto r7 = (com.tn.lib.net.bean.BaseDto) r7
            if (r9 == 0) goto L_0x00d9
            kotlinx.coroutines.a2 r8 = kotlinx.coroutines.y0.c()
            com.transsion.member.MemberProvider$checkMemberRights$2$1 r10 = new com.transsion.member.MemberProvider$checkMemberRights$2$1
            r10.<init>(r9, r7, r5)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.i.g(r8, r10, r0)
            if (r7 != r1) goto L_0x00d9
            return r1
        L_0x00d9:
            kotlin.Unit r7 = kotlin.Unit.f74408a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.MemberProvider.e(com.transsion.memberapi.MemberSceneType, java.lang.Integer, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void i() {
        k.f64320a.Y();
    }

    public boolean j(Fragment fragment) {
        return fragment instanceof MemberFragment;
    }

    public void k(MemberDetail memberDetail) {
        this.f70b = memberDetail;
    }

    public void l(MemberTaskItem memberTaskItem, Function2 function2, Function1 function1) {
        Intrinsics.h(memberTaskItem, WebConstants.FIELD_ITEM);
        JSONObject jSONObject = new JSONObject();
        a aVar = a.f55325a;
        String taskId = memberTaskItem.getTaskId();
        aVar.a("claimTaskReward taskId: " + taskId);
        int taskId2 = memberTaskItem.getTaskId();
        if (taskId2 == null) {
            taskId2 = 0;
        }
        jSONObject.put("taskId", taskId2);
        RequestBody.Companion companion = RequestBody.Companion;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.g(jSONObject2, "toString(...)");
        X().o(vg.a.f27554a.a(), companion.create(jSONObject2, MediaType.Companion.parse("application/json"))).f(sg.d.f27513a.c()).subscribe(new a(function2, function1));
    }

    public void m(Function1 function1) {
        Intrinsics.h(function1, "callback");
        a.C0729a.g(X(), (String) null, (RequestBody) null, 3, (Object) null).f(sg.d.f27513a.c()).subscribe(new f(function1));
    }

    public void n(OpType opType, Function1 function1) {
        Intrinsics.h(opType, "opType");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("opType", opType.getValue());
        RequestBody.Companion companion = RequestBody.Companion;
        String jsonElement = jsonObject.toString();
        Intrinsics.g(jsonElement, "toString(...)");
        X().l(vg.a.f27554a.a(), companion.create(jsonElement, MediaType.Companion.parse("application/json"))).f(sg.d.f27513a.c()).subscribe(new i(function1));
    }

    public void o(Integer num, zm.a aVar) {
        a aVar2 = a.f55325a;
        String V = V();
        aVar2.a(V + " --> showCheckResolutionRightsDialog() --> 这里不需要判断了，统一下载的时候会有校验 ");
        if (aVar != null) {
            aVar.e();
        }
    }

    public void q() {
        k.f64320a.a0();
    }

    public Fragment r() {
        Fragment k11 = TheRouter.c("/member/MemberPremiumFragment").k();
        if (k11 == null) {
            return new EmptyFragment();
        }
        return k11;
    }

    public void t(zm.e eVar) {
        Intrinsics.h(eVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ObserveLoginAction.f1963c.a().n(eVar);
    }

    public void v() {
        k.f64320a.W();
    }

    public void w(Activity activity, MemberSource memberSource, MemberCheckResult memberCheckResult, zm.b bVar) {
        Intrinsics.h(memberSource, EventConstants.KEY_SOURCE);
        Intrinsics.h(bVar, "callback");
        MemberGuideDialog memberGuideDialog = new MemberGuideDialog();
        memberGuideDialog.r0(bVar);
        memberGuideDialog.w0(memberSource);
        memberGuideDialog.v0(memberCheckResult);
        memberGuideDialog.k0(activity, "MemberGuideDialog");
    }

    public void x(float f11) {
        a aVar = a.f55325a;
        Object value = this.f72d.getValue();
        aVar.a("checkMemberShipShow data:" + value);
        try {
            if (this.f72d.getValue() != null) {
                ClaimMemberDialog claimMemberDialog = new ClaimMemberDialog();
                claimMemberDialog.y0((MemberTaskItem) this.f72d.getValue());
                claimMemberDialog.z0(a0.a(f11));
                claimMemberDialog.k0(com.blankj.utilcode.util.a.b(), "ClaimMemberDialog");
                this.f75g = claimMemberDialog;
            }
        } catch (Exception e11) {
            a aVar2 = a.f55325a;
            String message = e11.getMessage();
            aVar2.b("checkMemberShipShow error:" + message);
        }
    }

    public void y(Activity activity, String str, String str2, zm.k kVar) {
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.h(str2, "buttonTitle");
        PurchaseSucceedDialog purchaseSucceedDialog = new PurchaseSucceedDialog(str, str2, kVar);
        purchaseSucceedDialog.s0(kVar);
        purchaseSucceedDialog.t0(str);
        purchaseSucceedDialog.r0(str2);
        purchaseSucceedDialog.k0(activity, "PurchaseSucceedDialog");
    }

    public void z(MemberSceneType memberSceneType, Integer num, zm.a aVar) {
        Intrinsics.h(memberSceneType, "sceneType");
        CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog = new CheckMemberRightsLoadingDialog();
        checkMemberRightsLoadingDialog.u0(aVar);
        checkMemberRightsLoadingDialog.v0(memberSceneType, num);
        checkMemberRightsLoadingDialog.k0(com.blankj.utilcode.util.a.b(), "CheckMemberRightsDialog");
    }

    public MemberProvider() {
        Object obj;
        MemberTaskInfo memberTaskInfo = null;
        this.f72d = j1.a((Object) null);
        this.f73e = j1.a(Boolean.FALSE);
        this.f74f = "";
        String string = c0.f1968a.b().getString("MEMBER_JSON", (String) null);
        if (string == null || string.length() == 0) {
            this.f70b = null;
        } else {
            try {
                this.f70b = (MemberDetail) o.d(string, MemberDetail.class);
            } catch (Exception unused) {
                this.f70b = null;
            }
        }
        String string2 = c0.f1968a.b().getString("MEMBER_TASK_JSON", (String) null);
        if (string2 != null) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m1constructorimpl((MemberTaskInfo) o.d(string2, MemberTaskInfo.class));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            this.f71c = !Result.m7isFailureimpl(obj) ? obj : memberTaskInfo;
        }
        if (B()) {
            ObserveLoginAction.f1963c.a().j();
        }
    }

    public void C(Function0 function0) {
        t1 unused = k.d(o0.a(kotlinx.coroutines.y0.b()), (CoroutineContext) null, (CoroutineStart) null, new MemberProvider$checkShowAdState$1(this, function0, (Continuation<? super MemberProvider$checkShowAdState$1>) null), 3, (Object) null);
    }

    public void h() {
        X().v(vg.a.f27554a.a()).f(sg.d.f27513a.c()).subscribe(new b(this));
    }

    public void p() {
        X().p(vg.a.f27554a.a()).f(sg.d.f27513a.c()).subscribe(new e(this));
    }

    public void s(zm.c cVar) {
        X().u(vg.a.f27554a.a()).f(sg.d.f27513a.c()).h(new g(this)).subscribe(new h(this, cVar));
    }

    public void u(zm.c cVar) {
        X().r(vg.a.f27554a.a()).f(sg.d.f27513a.c()).h(c.f55274a).subscribe(new d(cVar));
    }
}
