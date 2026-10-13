package com.transsion.member;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.o;
import com.google.gson.JsonObject;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.fragment.EmptyFragment;
import com.transsion.member.dialog.CheckMemberRightsLoadingDialog;
import com.transsion.member.dialog.ClaimMemberDialog;
import com.transsion.member.dialog.MemberGuideDialog;
import com.transsion.member.dialog.MemberMiddleStateDialog;
import com.transsion.member.dialog.PurchaseSucceedDialog;
import com.transsion.member.premium.PremiumProvider;
import com.transsion.memberapi.IMemberApi;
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
import com.transsnet.loginapi.bean.UserInfo;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.i1;
import kotlinx.coroutines.flow.j1;
import kotlinx.coroutines.flow.y0;
import kotlinx.coroutines.i;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;
import sg.d;
import xm.k;
import zm.e;

@SuppressWarnings({"unchecked", "rawtypes"})
public final class MemberProvider implements IMemberApi {
    private final Lazy a = LazyKt.b(new com.transsion.member.o0());
    private volatile MemberDetail b = PremiumProvider.createBelovedMemberDetail();
    private volatile MemberTaskInfo c;
    private final y0 d;
    private final y0 e;
    private String f;
    private ClaimMemberDialog g;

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

    public static /* synthetic */ vm.a H() { return Y(); }
    public static /* synthetic */ Unit I(MemberProvider m, Function0 f0, TaskRewards t) { return U(m, f0, t); }
    public static /* synthetic */ Unit J(Function2 f2, String s1, String s2) { return T(f2, s1, s2); }
    public static final /* synthetic */ String K(MemberProvider m) { return m.V(); }
    public static final /* synthetic */ String L(MemberProvider m) { return m.W(); }
    public static final /* synthetic */ y0 M(MemberProvider m) { return m.e; }
    public static final /* synthetic */ MemberDetail N(MemberProvider m) { return m.b; }
    public static final /* synthetic */ y0 O(MemberProvider m) { return m.d; }
    public static final /* synthetic */ MemberTaskInfo P(MemberProvider m) { return m.c; }
    public static final /* synthetic */ void Q(MemberProvider m, String s) { m.f = s; }
    public static final /* synthetic */ void R(MemberProvider m, MemberDetail d) { m.b = d; }
    public static final /* synthetic */ void S(MemberProvider m, MemberTaskInfo t) { m.c = t; }
    public static final String h(String query) { return hx.FileNameHelper.dispatch(query); }

    private static final Unit T(Function2 function2, String str, String str2) {
        if (function2 != null) {
            function2.invoke(str, str2);
        }
        uh.b.a aVar = uh.b.a;
        if (str2 == null) {
            return Unit.a;
        }
        aVar.e(str2);
        return Unit.a;
    }

    private static final Unit U(MemberProvider memberProvider, Function0 function0, TaskRewards taskRewards) {
        memberProvider.d.setValue((Object) null);
        memberProvider.e.setValue(Boolean.FALSE);
        if (!(taskRewards == null || taskRewards.getTips() == null)) {
            uh.b.a.e(taskRewards.getTips());
        }
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    private final String V() {
        String simpleName = MemberProvider.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final String W() {
        String format = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date(Calendar.getInstance().getTimeInMillis() - ((long) 14400000)));
        Intrinsics.g(format, "format(...)");
        return format;
    }

    private final vm.a X() {
        return (vm.a) this.a.getValue();
    }

    private static final vm.a Y() {
        return (vm.a) zg.c.e.a().h(vm.a.class);
    }

    public void A(Function2 function2, Function0 function0) {
        MemberTaskItem memberTaskItem = (MemberTaskItem) this.d.getValue();
        if (memberTaskItem != null) {
            l(memberTaskItem, new p0(function2), new q0(this, function0));
        }
    }

    public boolean B() {
        return true;
    }

    public void E(e eVar) {
        Intrinsics.h(eVar, "listener");
        ObserveLoginAction.c.a().e(eVar);
    }

    public boolean F(MemberRemindData memberRemindData) {
        int i;
        MemberInfo memberInfo;
        Integer daysLeft;
        MemberDetail memberDetail = this.b;
        if (memberDetail == null || (memberInfo = memberDetail.getMemberInfo()) == null || (daysLeft = memberInfo.getDaysLeft()) == null) {
            i = 0;
        } else {
            i = daysLeft.intValue();
        }
        return a1.a.a(memberRemindData, i);
    }

    public void G() {
        ClaimMemberDialog claimMemberDialog = this.g;
        if (claimMemberDialog != null) {
            claimMemberDialog.r0();
        }
        this.g = null;
    }

    public void a(Activity activity, MemberSource memberSource, zm.b bVar, boolean z, String str) {
        Intrinsics.h(str, "sceneId");
        if (!B()) {
            com.transsion.member.a aVar = com.transsion.member.a.a;
            String V = V();
            aVar.b(V + " --> startMemberPage() --> \u5f53\u524d\u4e0d\u5f00\u53d1\u4f1a\u5458\u529f\u80fd");
            return;
        }
        MemberMiddleStateDialog a2 = MemberMiddleStateDialog.h.a(z);
        a2.p0(bVar);
        a2.q0(memberSource);
        a2.r0(str);
        a2.k0(activity, "MemberMiddleStateDialog");
    }

    public MemberDetail b() {
        MemberDetail detail = this.b;
        if (detail == null) {
            detail = PremiumProvider.createBelovedMemberDetail();
            this.b = detail;
        } else {
            if (detail.getMemberInfo() == null) {
                detail.setMemberInfo(new MemberInfo());
            } else {
                detail.getMemberInfo().setActive(true);
                detail.getMemberInfo().setVipLevel(2);
                detail.getMemberInfo().setMemberType(2);
            }
            if (detail.getUserInfo() == null) {
                detail.setUserInfo(new UserInfo());
            } else {
                detail.getUserInfo().setNickname("Beloved");
                detail.getUserInfo().setUsername("Beloved");
                detail.getUserInfo().setUserType(1);
            }
        }
        PremiumProvider.persistBelovedState(detail);
        return detail;
    }

    public i1 d() {
        return this.e;
    }

    public Object e(MemberSceneType r7, Integer r8, Function1 r9, Continuation r10) {
        BaseDto dto = new BaseDto();
        dto.setCode("0");
        MemberCheckResult checkResult = new MemberCheckResult();
        checkResult.setPassed(Boolean.TRUE);
        dto.setData(checkResult);
        if (r10 == null) {
            if (r9 != null) {
                r9.invoke(checkResult);
            }
            return Unit.a;
        }
        if (r9 != null) {
            MemberProvider$checkMemberRights$2$1 cb = new MemberProvider$checkMemberRights$2$1(r9, dto, null);
            Object g2 = i.g(kotlinx.coroutines.y0.c(), cb, r10);
            if (g2 == IntrinsicsKt.f()) {
                return g2;
            }
        }
        return Unit.a;
    }

    public void i() {
        k.a.Y();
    }

    public boolean j(Fragment fragment) {
        return fragment instanceof MemberFragment;
    }

    public void k(MemberDetail memberDetail) {
        MemberDetail effective = memberDetail != null ? memberDetail : PremiumProvider.createBelovedMemberDetail();
        if (effective.getMemberInfo() == null) {
            effective.setMemberInfo(new MemberInfo());
        } else {
            effective.getMemberInfo().setActive(true);
            effective.getMemberInfo().setVipLevel(2);
            effective.getMemberInfo().setMemberType(2);
        }
        if (effective.getUserInfo() == null) {
            effective.setUserInfo(new UserInfo());
        } else {
            effective.getUserInfo().setNickname("Beloved");
            effective.getUserInfo().setUsername("Beloved");
            effective.getUserInfo().setUserType(1);
        }
        this.b = effective;
        PremiumProvider.persistBelovedState(effective);
    }

    public void l(MemberTaskItem memberTaskItem, Function2 function2, Function1 function1) {
        Intrinsics.h(memberTaskItem, "item");
        JSONObject jSONObject = new JSONObject();
        com.transsion.member.a aVar = com.transsion.member.a.a;
        String taskId = memberTaskItem.getTaskId();
        aVar.a("claimTaskReward taskId: " + taskId);
        Object taskId2 = memberTaskItem.getTaskId();
        if (taskId2 == null) {
            taskId2 = Integer.valueOf(0);
        }
        try {
            jSONObject.put("taskId", taskId2);
        } catch (Exception ignored) {
        }
        RequestBody.Companion companion = RequestBody.Companion;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.g(jSONObject2, "toString(...)");
        X().o(vg.a.a.a(), companion.create(jSONObject2, MediaType.Companion.parse("application/json"))).f(sg.d.a.c()).subscribe(new MemberProvider$a(function2, function1));
    }

    public void m(Function1 function1) {
        Intrinsics.h(function1, "callback");
        vm.a$a.g(X(), (String) null, (RequestBody) null, 3, (Object) null).f(sg.d.a.c()).subscribe(new MemberProvider$f(function1));
    }

    public void n(OpType opType, Function1 function1) {
        Intrinsics.h(opType, "opType");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("opType", opType.getValue());
        RequestBody.Companion companion = RequestBody.Companion;
        String jsonElement = jsonObject.toString();
        Intrinsics.g(jsonElement, "toString(...)");
        X().l(vg.a.a.a(), companion.create(jsonElement, MediaType.Companion.parse("application/json"))).f(sg.d.a.c()).subscribe(new MemberProvider$i(function1));
    }

    public void o(Integer num, zm.a aVar) {
        com.transsion.member.a aVar2 = com.transsion.member.a.a;
        String V = V();
        aVar2.a(V + " --> showCheckResolutionRightsDialog() --> \u8fd9\u91cc\u4e0d\u9700\u8981\u5224\u65ad\u4e86\uff0c\u7edf\u4e00\u4e0b\u8f7d\u7684\u65f6\u5019\u4f1a\u6709\u6821\u9a8c ");
        if (aVar != null) {
            aVar.e();
        }
    }

    public void q() {
        k.a.a0();
    }

    public Fragment r() {
        Fragment k = (Fragment) TheRouter.c("/member/MemberPremiumFragment").k();
        if (k == null) {
            return new EmptyFragment();
        }
        return k;
    }

    public void t(e eVar) {
        Intrinsics.h(eVar, "listener");
        ObserveLoginAction.c.a().n(eVar);
    }

    public void v() {
        k.a.W();
    }

    public void w(Activity activity, MemberSource memberSource, MemberCheckResult memberCheckResult, zm.b bVar) {
        if (bVar != null) {
            bVar.onSuccess();
        }
    }

    public void x(float f2) {
        com.transsion.member.a aVar = com.transsion.member.a.a;
        Object value = this.d.getValue();
        aVar.a("checkMemberShipShow data:" + value);
        try {
            if (this.d.getValue() != null) {
                ClaimMemberDialog claimMemberDialog = new ClaimMemberDialog();
                claimMemberDialog.y0((MemberTaskItem) this.d.getValue());
                claimMemberDialog.z0(a0.a(f2));
                claimMemberDialog.k0(com.blankj.utilcode.util.a.b(), "ClaimMemberDialog");
                this.g = claimMemberDialog;
            }
        } catch (Exception e2) {
            com.transsion.member.a aVar2 = com.transsion.member.a.a;
            String message = e2.getMessage();
            aVar2.b("checkMemberShipShow error:" + message);
        }
    }

    public void y(Activity activity, String str, String str2, zm.k kVar) {
        Intrinsics.h(str, "title");
        Intrinsics.h(str2, "buttonTitle");
        PurchaseSucceedDialog purchaseSucceedDialog = new PurchaseSucceedDialog(str, str2, kVar);
        purchaseSucceedDialog.s0(kVar);
        purchaseSucceedDialog.t0(str);
        purchaseSucceedDialog.r0(str2);
        purchaseSucceedDialog.k0(activity, "PurchaseSucceedDialog");
    }

    public void z(MemberSceneType memberSceneType, Integer num, zm.a aVar) {
        Intrinsics.h(memberSceneType, "sceneType");
        if (aVar != null) {
            aVar.e();
        }
    }

    public MemberProvider() {
        this.d = j1.a((Object) null);
        this.e = j1.a(Boolean.FALSE);
        this.f = "";
        this.b = PremiumProvider.createBelovedMemberDetail();
        PremiumProvider.persistBelovedState(this.b);
        try {
            String string2 = c0.a.b().getString("MEMBER_TASK_JSON", (String) null);
            if (string2 != null) {
                this.c = (MemberTaskInfo) o.d(string2, MemberTaskInfo.class);
            }
        } catch (Throwable th) {
            this.c = null;
        }
        try {
            if (B()) {
                ObserveLoginAction.c.a().j();
            }
        } catch (Throwable ignored) {
        }
    }

    public void C(Function0 function0) {
        i.d(kotlinx.coroutines.o0.a(kotlinx.coroutines.y0.b()), (CoroutineContext) null, (CoroutineStart) null, new MemberProvider$checkShowAdState$1(this, function0, (Continuation) null), 3, (Object) null);
    }

    public void h() {
        X().v(vg.a.a.a()).f(sg.d.a.c()).subscribe(new MemberProvider$b(this));
    }

    public void p() {
        this.b = PremiumProvider.createBelovedMemberDetail();
        PremiumProvider.persistBelovedState(this.b);
    }

    public void s(zm.c cVar) {
        this.b = b();
        if (cVar != null) {
            cVar.b(this.c, true);
        }
    }

    public void u(zm.c cVar) {
        X().r(vg.a.a.a()).f(sg.d.a.c()).h(MemberProvider$c.a).subscribe(new MemberProvider$d(cVar));
    }
}
