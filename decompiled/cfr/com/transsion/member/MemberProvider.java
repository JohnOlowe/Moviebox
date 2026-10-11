/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.a0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.EmptyFragment;
import com.transsion.member.MemberFragment;
import com.transsion.member.MemberProvider$a;
import com.transsion.member.MemberProvider$b;
import com.transsion.member.MemberProvider$c;
import com.transsion.member.MemberProvider$checkMemberRights$1;
import com.transsion.member.MemberProvider$checkMemberRights$2$1;
import com.transsion.member.MemberProvider$checkShowAdState$1;
import com.transsion.member.MemberProvider$d;
import com.transsion.member.MemberProvider$e;
import com.transsion.member.MemberProvider$f;
import com.transsion.member.MemberProvider$g;
import com.transsion.member.MemberProvider$h;
import com.transsion.member.MemberProvider$i;
import com.transsion.member.ObserveLoginAction;
import com.transsion.member.a;
import com.transsion.member.a1;
import com.transsion.member.c0;
import com.transsion.member.dialog.CheckMemberRightsLoadingDialog;
import com.transsion.member.dialog.ClaimMemberDialog;
import com.transsion.member.dialog.MemberGuideDialog;
import com.transsion.member.dialog.MemberMiddleStateDialog;
import com.transsion.member.dialog.PurchaseSucceedDialog;
import com.transsion.member.o0;
import com.transsion.member.p0;
import com.transsion.member.q0;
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
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i1;
import kotlinx.coroutines.flow.j1;
import kotlinx.coroutines.flow.y0;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lz.f;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import org.json.JSONObject;
import sg.d;
import uh.b$a;
import vm.a$a;
import zg.c;
import zm.b;
import zm.e;
import zm.k;

public final class MemberProvider
implements IMemberApi {
    private final Lazy a;
    private volatile MemberDetail b;
    private volatile MemberTaskInfo c;
    private final y0 d;
    private final y0 e;
    private String f;
    private ClaimMemberDialog g;

    public MemberProvider() {
        int n8;
        Object object = new o0();
        this.a = object = LazyKt.b((Function0)object);
        boolean bl = false;
        object = null;
        Object object2 = j1.a(null);
        this.d = object2;
        object2 = j1.a(Boolean.FALSE);
        this.e = object2;
        this.f = "";
        object2 = c0.a.b();
        Object object3 = "MEMBER_JSON";
        object2 = ((MMKV)object2).getString((String)object3, null);
        if (object2 != null && (n8 = object2.length()) != 0) {
            object3 = MemberDetail.class;
            object2 = com.blankj.utilcode.util.o.d((String)object2, (Class)object3);
            object2 = (MemberDetail)object2;
            try {
                this.b = object2;
            }
            catch (Exception exception) {
                this.b = null;
            }
        } else {
            this.b = null;
        }
        object2 = c0.a.b();
        object3 = "MEMBER_TASK_JSON";
        if ((object2 = ((MMKV)object2).getString((String)object3, null)) != null) {
            object3 = Result.Companion;
            object3 = MemberTaskInfo.class;
            object2 = com.blankj.utilcode.util.o.d((String)object2, (Class)object3);
            object2 = (MemberTaskInfo)object2;
            try {
                object2 = Result.constructor-impl(object2);
            }
            catch (Throwable throwable) {
                object3 = Result.Companion;
                object2 = Result.constructor-impl(ResultKt.a(throwable));
            }
            n8 = Result.isFailure-impl(object2) ? 1 : 0;
            if (n8 == 0) {
                object = object2;
            }
            this.c = object = (MemberTaskInfo)object;
        }
        if (bl = this.B()) {
            object = ObserveLoginAction.c.a();
            ((ObserveLoginAction)object).j();
        }
    }

    public static /* synthetic */ vm.a H() {
        return MemberProvider.Y();
    }

    public static /* synthetic */ Unit I(MemberProvider memberProvider, Function0 function0, TaskRewards taskRewards) {
        return MemberProvider.U(memberProvider, function0, taskRewards);
    }

    public static /* synthetic */ Unit J(Function2 function2, String string2, String string3) {
        return MemberProvider.T(function2, string2, string3);
    }

    public static final /* synthetic */ String K(MemberProvider memberProvider) {
        return memberProvider.V();
    }

    public static final /* synthetic */ String L(MemberProvider memberProvider) {
        return memberProvider.W();
    }

    public static final /* synthetic */ y0 M(MemberProvider memberProvider) {
        return memberProvider.e;
    }

    public static final /* synthetic */ MemberDetail N(MemberProvider memberProvider) {
        return memberProvider.b;
    }

    public static final /* synthetic */ y0 O(MemberProvider memberProvider) {
        return memberProvider.d;
    }

    public static final /* synthetic */ MemberTaskInfo P(MemberProvider memberProvider) {
        return memberProvider.c;
    }

    public static final /* synthetic */ void Q(MemberProvider memberProvider, String string2) {
        memberProvider.f = string2;
    }

    public static final /* synthetic */ void R(MemberProvider memberProvider, MemberDetail memberDetail) {
        memberProvider.b = memberDetail;
    }

    public static final /* synthetic */ void S(MemberProvider memberProvider, MemberTaskInfo memberTaskInfo) {
        memberProvider.c = memberTaskInfo;
    }

    private static final Unit T(Function2 object, String string2, String string3) {
        if (object != null) {
            object.invoke(string2, string3);
        }
        object = uh.b.a;
        if (string3 == null) {
            return Unit.a;
        }
        ((b$a)object).e(string3);
        return Unit.a;
    }

    private static final Unit U(MemberProvider object, Function0 function0, TaskRewards object2) {
        ((MemberProvider)object).d.setValue(null);
        object = ((MemberProvider)object).e;
        Boolean bl = Boolean.FALSE;
        object.setValue(bl);
        if (object2 != null && (object = ((TaskRewards)object2).getTips()) != null) {
            object = uh.b.a;
            object2 = ((TaskRewards)object2).getTips();
            ((b$a)object).e((CharSequence)object2);
        }
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    private final String V() {
        String string2 = MemberProvider.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final String W() {
        Locale locale = Locale.getDefault();
        Object object = new SimpleDateFormat("yyyyMMdd", locale);
        long l8 = Calendar.getInstance().getTimeInMillis();
        long l9 = 14400000;
        Date date = new Date(l8 -= l9);
        object = ((DateFormat)object).format(date);
        Intrinsics.g(object, "format(...)");
        return object;
    }

    private final vm.a X() {
        return (vm.a)this.a.getValue();
    }

    private static final vm.a Y() {
        return (vm.a)zg.c.e.a().h(vm.a.class);
    }

    public void A(Function2 function, Function0 function0) {
        MemberTaskItem memberTaskItem = (MemberTaskItem)this.d.getValue();
        if (memberTaskItem != null) {
            p0 p02 = new p0((Function2)function);
            function = new q0(this, function0);
            this.l(memberTaskItem, p02, (Function1)function);
        }
    }

    public boolean B() {
        return c0.a.b().getBoolean("kv_is_enable_member", true);
    }

    public void C(Function0 function0) {
        n0 n02 = kotlinx.coroutines.o0.a(kotlinx.coroutines.y0.b());
        MemberProvider$checkShowAdState$1 memberProvider$checkShowAdState$1 = new MemberProvider$checkShowAdState$1(this, function0, null);
        i.d(n02, null, null, memberProvider$checkShowAdState$1, 3, null);
    }

    public int D() {
        return 5;
    }

    public void E(e e9) {
        Intrinsics.h(e9, "listener");
        ObserveLoginAction.c.a().e(e9);
    }

    public boolean F(MemberRemindData memberRemindData) {
        int n8;
        Serializable serializable = this.b;
        if (serializable != null && (serializable = ((MemberDetail)serializable).getMemberInfo()) != null && (serializable = ((MemberInfo)serializable).getDaysLeft()) != null) {
            n8 = (Integer)serializable;
        } else {
            n8 = 0;
            serializable = null;
        }
        return a1.a.a(memberRemindData, n8);
    }

    public void G() {
        ClaimMemberDialog claimMemberDialog = this.g;
        if (claimMemberDialog != null) {
            claimMemberDialog.r0();
        }
        this.g = null;
    }

    public void a(Activity object, MemberSource object2, b object3, boolean bl, String string2) {
        String string3 = "sceneId";
        Intrinsics.h(string2, string3);
        boolean bl2 = this.B();
        if (!bl2) {
            object = com.transsion.member.a.a;
            object2 = this.V();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" --> startMemberPage() --> \u5f53\u524d\u4e0d\u5f00\u53d1\u4f1a\u5458\u529f\u80fd");
            object2 = ((StringBuilder)object3).toString();
            ((a)object).b((String)object2);
            return;
        }
        MemberMiddleStateDialog memberMiddleStateDialog = MemberMiddleStateDialog.h.a(bl);
        memberMiddleStateDialog.p0((b)object3);
        memberMiddleStateDialog.q0((MemberSource)object2);
        memberMiddleStateDialog.r0(string2);
        memberMiddleStateDialog.k0((Context)object, "MemberMiddleStateDialog");
    }

    public MemberDetail b() {
        return this.b;
    }

    public boolean c() {
        return true;
    }

    public i1 d() {
        return this.e;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object e(MemberSceneType var1_1, Integer var2_3, Function1 var3_4, Continuation var4_5) {
        block13: {
            block12: {
                var5_6 = var4_5 instanceof MemberProvider$checkMemberRights$1;
                if (!var5_6) ** GOTO lbl-1000
                var6_7 = var4_5;
                var6_7 = (MemberProvider$checkMemberRights$1)var4_5;
                var7_8 = var6_7.label;
                var8_9 = -1 << -1;
                var9_10 = var7_8 & var8_9;
                if (var9_10 != 0) {
                    var6_7.label = var7_8 -= var8_9;
                } else lbl-1000:
                // 2 sources

                {
                    var6_7 = new MemberProvider$checkMemberRights$1(this, (Continuation)var4_5);
                }
                var4_5 = var6_7.result;
                var10_11 = IntrinsicsKt.f();
                var8_9 = var6_7.label;
                var9_10 = 2;
                var11_12 = 1;
                if (var8_9 != 0) {
                    if (var8_9 != var11_12) {
                        if (var8_9 == var9_10) {
                            ResultKt.b(var4_5);
                            return Unit.a;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var1_1 = var6_7.L$0;
                    var3_4 /* !! */  = var1_1;
                    var3_4 /* !! */  = (Function1)var1_1;
                    try {
                        ResultKt.b(var4_5);
                        break block12;
                    }
                    finally {
                        break block13;
                    }
                }
                ResultKt.b(var4_5);
                var4_5 = new JsonObject();
                var1_1 = var1_1 != null ? var1_1.getValue() : null;
                var12_13 = "sceneType";
                var4_5.addProperty((String)var12_13, (String)var1_1);
                if (var2_3 != null) {
                    var1_1 = "resolution";
                    var4_5.addProperty((String)var1_1, (Number)var2_3);
                }
                var1_1 = RequestBody.Companion;
                var2_3 = var4_5.toString();
                Intrinsics.g(var2_3, "toString(...)");
                var4_5 = MediaType.Companion;
                var12_13 = "application/json";
                var4_5 = var4_5.parse((String)var12_13);
                var1_1 = var1_1.create((String)var2_3, (MediaType)var4_5);
                try {
                    var2_3 = Result.Companion;
                    var2_3 = this.X();
                    var4_5 = vg.a.a;
                    var4_5 = var4_5.a();
                    var6_7.L$0 = var3_4 /* !! */ ;
                    var6_7.label = var11_12;
                    var4_5 = var2_3.s((String)var4_5, (RequestBody)var1_1, var6_7);
                    if (var4_5 != var10_11) break block12;
                    return var10_11;
                }
                catch (Throwable var1_2) {}
            }
            var4_5 = (BaseDto)var4_5;
            return Result.constructor-impl(var4_5);
        }
        var2_3 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var2_3 = Result.exceptionOrNull-impl(var1_1);
        if (var2_3 != null) {
            var1_1 = com.transsion.member.a.a;
            var4_5 = this.V();
            var12_13 = new StringBuilder();
            var12_13.append((String)var4_5);
            var4_5 = " --> checkMemberRights() ---> getOrElse() --> it = ";
            var12_13.append((String)var4_5);
            var12_13.append(var2_3);
            var2_3 = var12_13.toString();
            var1_1.b((String)var2_3);
            var1_1 = null;
        }
        var1_1 = (BaseDto)var1_1;
        if (var3_4 /* !! */  == null) return Unit.a;
        var2_3 = kotlinx.coroutines.y0.c();
        var4_5 = new MemberProvider$checkMemberRights$2$1(var3_4 /* !! */ , (BaseDto)var1_1, null);
        var6_7.L$0 = null;
        var6_7.label = var9_10;
        var1_1 = i.g((CoroutineContext)var2_3, (Function2)var4_5, var6_7);
        if (var1_1 != var10_11) return Unit.a;
        return var10_11;
    }

    public boolean f() {
        return true;
    }

    public boolean g() {
        return true;
    }

    public void h() {
        Object object = this.X();
        Object object2 = vg.a.a.a();
        object = object.v((String)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new MemberProvider$b(this);
        ((j)object).subscribe((o)object2);
    }

    public void i() {
        xm.k.a.Y();
    }

    public boolean j(Fragment fragment) {
        return fragment instanceof MemberFragment;
    }

    public void k(MemberDetail memberDetail) {
        this.b = memberDetail;
    }

    public void l(MemberTaskItem object, Function2 function2, Function1 function1) {
        Intrinsics.h(object, "item");
        Object object2 = new JSONObject();
        Object object3 = com.transsion.member.a.a;
        String string2 = ((MemberTaskItem)object).getTaskId();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "claimTaskReward taskId: ";
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        ((a)object3).a(string2);
        object = ((MemberTaskItem)object).getTaskId();
        if (object == null) {
            object = 0;
        }
        ((JSONObject)object2).put("taskId", object);
        object = RequestBody.Companion;
        object2 = ((JSONObject)object2).toString();
        Intrinsics.g(object2, "toString(...)");
        object3 = MediaType.Companion.parse("application/json");
        object = ((RequestBody$Companion)object).create((String)object2, (MediaType)object3);
        object2 = this.X();
        object3 = vg.a.a.a();
        object = object2.o((String)object3, (RequestBody)object);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new MemberProvider$a(function2, function1);
        ((j)object).subscribe((o)object2);
    }

    public void m(Function1 function1) {
        Intrinsics.h(function1, "callback");
        j j8 = a$a.g(this.X(), null, null, 3, null);
        Object object = sg.d.a.c();
        j8 = j8.f((n)object);
        object = new MemberProvider$f(function1);
        j8.subscribe((o)object);
    }

    public void n(OpType object, Function1 function1) {
        Object object2 = "opType";
        Intrinsics.h(object, (String)object2);
        Object object3 = new JsonObject();
        object = ((OpType)((Object)object)).getValue();
        ((JsonObject)object3).addProperty((String)object2, (String)object);
        object = RequestBody.Companion;
        object2 = ((JsonElement)object3).toString();
        Intrinsics.g(object2, "toString(...)");
        object3 = MediaType.Companion.parse("application/json");
        object = ((RequestBody$Companion)object).create((String)object2, (MediaType)object3);
        object2 = this.X();
        object3 = vg.a.a.a();
        object = object2.l((String)object3, (RequestBody)object);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new MemberProvider$i(function1);
        ((j)object).subscribe((o)object2);
    }

    public void o(Integer object, zm.a a9) {
        object = com.transsion.member.a.a;
        String string2 = this.V();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> showCheckResolutionRightsDialog() --> \u8fd9\u91cc\u4e0d\u9700\u8981\u5224\u65ad\u4e86\uff0c\u7edf\u4e00\u4e0b\u8f7d\u7684\u65f6\u5019\u4f1a\u6709\u6821\u9a8c ");
        string2 = stringBuilder.toString();
        ((a)object).a(string2);
        if (a9 != null) {
            a9.e();
        }
    }

    public void p() {
        Object object = this.X();
        Object object2 = vg.a.a.a();
        object = object.p((String)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new MemberProvider$e(this);
        ((j)object).subscribe((o)object2);
    }

    public void q() {
        xm.k.a.a0();
    }

    public Fragment r() {
        Fragment fragment = TheRouter.c("/member/MemberPremiumFragment").k();
        if (fragment == null) {
            fragment = new EmptyFragment();
        }
        return fragment;
    }

    public void s(zm.c c9) {
        Object object = this.X();
        Object object2 = vg.a.a.a();
        object = object.u((String)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new MemberProvider$g(this);
        object = ((j)object).h((f)object2);
        object2 = new MemberProvider$h(this, c9);
        ((j)object).subscribe((o)object2);
    }

    public void t(e e9) {
        Intrinsics.h(e9, "listener");
        ObserveLoginAction.c.a().n(e9);
    }

    public void u(zm.c c9) {
        Object object = this.X();
        Object object2 = vg.a.a.a();
        object = object.r((String)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = MemberProvider$c.a;
        object = ((j)object).h((f)object2);
        object2 = new MemberProvider$d(c9);
        ((j)object).subscribe((o)object2);
    }

    public void v() {
        xm.k.a.W();
    }

    public void w(Activity activity, MemberSource memberSource, MemberCheckResult memberCheckResult, b b9) {
        Intrinsics.h(memberSource, "source");
        Intrinsics.h(b9, "callback");
        MemberGuideDialog memberGuideDialog = new MemberGuideDialog();
        memberGuideDialog.r0(b9);
        memberGuideDialog.w0(memberSource);
        memberGuideDialog.v0(memberCheckResult);
        memberGuideDialog.k0(activity, "MemberGuideDialog");
    }

    public void x(float f9) {
        block11: {
            Object object = com.transsion.member.a.a;
            Object object2 = this.d.getValue();
            CharSequence charSequence = new StringBuilder();
            String string2 = "checkMemberShipShow data:";
            charSequence.append(string2);
            charSequence.append(object2);
            object2 = charSequence.toString();
            ((a)object).a((String)object2);
            object = this.d;
            object = object.getValue();
            if (object == null) break block11;
            object = new ClaimMemberDialog();
            object2 = this.d;
            object2 = object2.getValue();
            object2 = (MemberTaskItem)object2;
            ((ClaimMemberDialog)object).y0((MemberTaskItem)object2);
            int n8 = a0.a(f9);
            ((ClaimMemberDialog)object).z0(n8);
            Activity activity = com.blankj.utilcode.util.a.b();
            object2 = "ClaimMemberDialog";
            ((BaseDialog)object).k0(activity, (String)object2);
            try {
                this.g = object;
            }
            catch (Exception exception) {
                object = com.transsion.member.a.a;
                String string3 = exception.getMessage();
                object2 = new StringBuilder();
                charSequence = "checkMemberShipShow error:";
                ((StringBuilder)object2).append((String)charSequence);
                ((StringBuilder)object2).append(string3);
                string3 = ((StringBuilder)object2).toString();
                ((a)object).b(string3);
            }
        }
    }

    public void y(Activity activity, String string2, String string3, k k8) {
        Intrinsics.h(string2, "title");
        Intrinsics.h(string3, "buttonTitle");
        PurchaseSucceedDialog purchaseSucceedDialog = new PurchaseSucceedDialog(string2, string3, k8);
        purchaseSucceedDialog.s0(k8);
        purchaseSucceedDialog.t0(string2);
        purchaseSucceedDialog.r0(string3);
        purchaseSucceedDialog.k0(activity, "PurchaseSucceedDialog");
    }

    public void z(MemberSceneType object, Integer n8, zm.a a9) {
        Intrinsics.h(object, "sceneType");
        CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog = new CheckMemberRightsLoadingDialog();
        checkMemberRightsLoadingDialog.u0(a9);
        checkMemberRightsLoadingDialog.v0((MemberSceneType)((Object)object), n8);
        object = com.blankj.utilcode.util.a.b();
        checkMemberRightsLoadingDialog.k0((Context)object, "CheckMemberRightsDialog");
    }
}

