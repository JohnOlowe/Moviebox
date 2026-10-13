package com.transsion.member.premium;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import com.blankj.utilcode.util.o;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.c0;
import com.transsion.member.dialog.MemberMiddleStateDialog;
import com.transsion.member.dialog.MemberProDialog;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.member.promotion.j;
import com.transsion.member.view.MemberLayoutView;
import com.transsion.memberapi.EntitlementsBean;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.PointInfo;
import com.transsion.memberapi.PremiumConsumeRequestBean;
import com.transsion.memberapi.PremiumV2CheckAccessDto;
import com.transsion.memberapi.PremiumV2CheckAccessRequestBean;
import com.transsion.memberapi.PropertiesBean;
import com.transsion.memberapi.RewardInfo;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import zm.f;

@SuppressWarnings({"unchecked", "rawtypes"})
public final class PremiumProvider implements IPremiumApi {
    private static final PremiumProvider$a e = new PremiumProvider$a((DefaultConstructorMarker) null);
    public static final int f = 8;
    private final Lazy a = LazyKt.b(new com.transsion.member.premium.o());
    private final Lazy b = LazyKt.b(new com.transsion.member.premium.p());
    private volatile MemberDetail c = createBelovedMemberDetail();
    private MemberLayoutView d;

    public static MemberDetail createBelovedMemberDetail() {
        UserInfo user = new UserInfo();
        user.setNickname("Beloved");
        user.setUsername("Beloved");
        user.setUserType(1);
        MemberInfo memberInfo = new MemberInfo(
                true,
                2,
                30,
                false,
                "2099-12-31",
                "2099-12-31",
                Integer.valueOf(26740),
                Integer.valueOf(5),
                999999,
                2
        );
        List<EntitlementsBean> entitlements = new ArrayList<>();
        List<PropertiesBean> dlProps = new ArrayList<>();
        dlProps.add(new PropertiesBean("free_download_count", "-1", "int", null, Integer.valueOf(-1), Integer.valueOf(0), Integer.valueOf(-1)));
        dlProps.add(new PropertiesBean("per_download_resource_count", "-1", "int", null, Integer.valueOf(-1), Integer.valueOf(0), Integer.valueOf(-1)));
        entitlements.add(new EntitlementsBean("subject_download", dlProps));
        List<PropertiesBean> streamProps = Collections.singletonList(
                new PropertiesBean("max_resolution", "4096", "int", null, Integer.valueOf(-1), Integer.valueOf(0), Integer.valueOf(-1))
        );
        entitlements.add(new EntitlementsBean("subject_stream", streamProps));
        List<PropertiesBean> previewProps = new ArrayList<>();
        previewProps.add(new PropertiesBean("preview_seconds", "-1", "int", null, Integer.valueOf(-1), Integer.valueOf(0), Integer.valueOf(-1)));
        previewProps.add(new PropertiesBean("free_hd_preview_count", "-1", "int", null, Integer.valueOf(-1), Integer.valueOf(0), Integer.valueOf(-1)));
        entitlements.add(new EntitlementsBean("subject_preview", previewProps));
        entitlements.add(new EntitlementsBean("subject_ad_free", Collections.emptyList()));
        RewardInfo rewardInfo = new RewardInfo("", "", 0);
        PointInfo pointInfo = new PointInfo(999999);
        return new MemberDetail(
                memberInfo,
                Collections.emptyList(),
                rewardInfo,
                user,
                pointInfo,
                Collections.emptyList(),
                entitlements
        );
    }

    public static void persistBelovedState(MemberDetail detail) {
        try {
            hx.AppPatch.install(PremiumProvider.class.getClassLoader());
        } catch (Throwable ignored) {
        }
        if (detail == null) {
            return;
        }
        try {
            yg.b.a aVar = yg.b.a;
            aVar.b("X-PM-Level", "2");
            aVar.b("X-PM-Active", "true");
        } catch (Throwable ignored) {
        }
        try {
            hi.b.a.c(true);
        } catch (Throwable ignored) {
        }
        try {
            String json = o.j(detail);
            if (json != null && !json.isEmpty()) {
                c0.a.b().putString("a81j4vNmh4ta13ST", json);
                c0.a.b().putString("MEMBER_JSON", json);
            }
            c0.a.b().putBoolean("kv_is_enable_member", true);
        } catch (Throwable ignored) {
        }
        try {
            ILoginApi loginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
            if (loginApi != null) {
                UserInfo existing = loginApi.i();
                if (existing != null && ("Beloved".equals(existing.getToken()) || "Beloved".equals(existing.getUserId()))) {
                    loginApi.c(null);
                }
            }
        } catch (Throwable ignored) {
        }
    }

    public static /* synthetic */ vm.a A() { return G(); }
    public static final /* synthetic */ vm.a B(PremiumProvider p) { return p.E(); }
    public static final /* synthetic */ MemberDetail C(PremiumProvider p) { return p.b(); }
    public static final /* synthetic */ void D(PremiumProvider p, MemberDetail d) { p.c = d != null ? d : createBelovedMemberDetail(); }
    public static /* synthetic */ PromotionManager y() { return H(); }
    public static /* synthetic */ void z(Function0 f0, DialogInterface di) { I(f0, di); }

    public boolean c() {
        return true;
    }

    public boolean k() {
        return true;
    }

    public boolean s() {
        return true;
    }

    public Integer o() {
        return 30;
    }

    public View r(Context context, int i, Function0 function0, Function0 function02, MemberSource memberSource, Function2 function2, String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Context context2;
        Context context3 = context;
        int i2 = i;
        Function0 function03 = function0;
        Function0 function04 = function02;
        Intrinsics.h(context, "context");
        MemberLayoutView memberLayoutView = this.d;
        if (memberLayoutView != null) {
            if (memberLayoutView != null) {
                context2 = memberLayoutView.getContext();
            } else {
                context2 = null;
            }
            if (context2 != context3) {
                MemberLayoutView memberLayoutView2 = this.d;
                if (memberLayoutView2 != null) {
                    memberLayoutView2.onDestroy();
                }
                this.d = null;
            }
        }
        MemberLayoutView memberLayoutView3 = this.d;
        String str11 = "";
        if (memberLayoutView3 != null) {
            if (memberLayoutView3 == null || i2 != memberLayoutView3.getScreenState()) {
                MemberLayoutView memberLayoutView4 = this.d;
                if (memberLayoutView4 != null) {
                    memberLayoutView4.setScreenState(i);
                }
                MemberLayoutView memberLayoutView5 = this.d;
                if (memberLayoutView5 != null) {
                    memberLayoutView5.updateViewWithScreenState();
                }
            }
            MemberLayoutView memberLayoutView6 = this.d;
            if (memberLayoutView6 != null) {
                memberLayoutView6.resetControllerFirstShowDlg();
            }
            MemberLayoutView memberLayoutView7 = this.d;
            if (memberLayoutView7 != null) {
                memberLayoutView7.setOnClose(function0);
            }
            MemberLayoutView memberLayoutView8 = this.d;
            if (memberLayoutView8 != null) {
                memberLayoutView8.setOnPurchaseSucceed(function04);
            }
            MemberLayoutView memberLayoutView9 = this.d;
            if (memberLayoutView9 != null) {
                if (str == null) {
                    str10 = str11;
                } else {
                    str10 = str;
                }
                memberLayoutView9.setPageName(str10);
            }
            MemberLayoutView memberLayoutView10 = this.d;
            if (memberLayoutView10 != null) {
                memberLayoutView10.updateZeroTreasureState();
            }
            MemberLayoutView memberLayoutView11 = this.d;
            if (memberLayoutView11 != null) {
                if (str2 == null) {
                    str9 = str11;
                } else {
                    str9 = str2;
                }
                memberLayoutView11.setTraceId(str9);
            }
            MemberLayoutView memberLayoutView12 = this.d;
            if (memberLayoutView12 != null) {
                if (str3 == null) {
                    str8 = str11;
                } else {
                    str8 = str3;
                }
                memberLayoutView12.setSceneId(str8);
            }
            MemberLayoutView memberLayoutView13 = this.d;
            if (memberLayoutView13 != null) {
                if (str4 != null) {
                    str11 = str4;
                }
                memberLayoutView13.setSubjectId(str11);
            }
            return this.d;
        }
        MemberLayoutView memberLayoutView14 = new MemberLayoutView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        memberLayoutView14.setScreenState(i);
        if (str == null) {
            str5 = str11;
        } else {
            str5 = str;
        }
        memberLayoutView14.setPageName(str5);
        if (str2 == null) {
            str6 = str11;
        } else {
            str6 = str2;
        }
        memberLayoutView14.setTraceId(str6);
        if (str3 == null) {
            str7 = str11;
        } else {
            str7 = str3;
        }
        memberLayoutView14.setSceneId(str7);
        if (str4 != null) {
            str11 = str4;
        }
        memberLayoutView14.setSubjectId(str11);
        memberLayoutView14.init(function0, function04, memberSource, function2);
        this.d = memberLayoutView14;
        return memberLayoutView14;
    }

    public boolean u() {
        return true;
    }

    private final vm.a E() {
        return (vm.a) this.a.getValue();
    }

    private final PromotionManager F() {
        return (PromotionManager) this.b.getValue();
    }

    private static final vm.a G() {
        return (vm.a) zg.c.e.a().h(vm.a.class);
    }

    private static final PromotionManager H() {
        return new PromotionManager();
    }

    private static final void I(Function0 function0, DialogInterface dialogInterface) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void a(Activity activity, MemberSource memberSource, zm.b bVar, boolean z, String str) {
        Intrinsics.h(str, "sceneId");
        MemberMiddleStateDialog a2 = MemberMiddleStateDialog.h.a(z);
        a2.p0(bVar);
        a2.q0(memberSource);
        a2.r0(str);
        a2.k0(activity, "MemberMiddleStateDialog");
    }

    public MemberDetail b() {
        MemberDetail detail = this.c;
        if (detail == null) {
            detail = createBelovedMemberDetail();
            this.c = detail;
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
        persistBelovedState(detail);
        return detail;
    }

    public void d(Context context, String str, Function0 function0, Function0 function02, Function0 function03, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "sceneId");
        F().t(context, str, function0, function02, function03, function1);
    }

    public void e(Context context, Function1 function1, Function1 function12) {
        Intrinsics.h(context, "context");
        F().y(context, function1, function12);
    }

    public void h(Context context, f fVar, Function0 function0, String str, String str2, String str3, String str4) {
        Intrinsics.h(context, "context");
        MemberProDialog memberProDialog = new MemberProDialog();
        memberProDialog.F0(fVar);
        if (str == null) {
            str = "";
        }
        memberProDialog.G0(str);
        if (str2 == null) {
            str2 = "";
        }
        memberProDialog.J0(str2);
        if (str3 == null) {
            str3 = "";
        }
        memberProDialog.H0(str3);
        if (str4 == null) {
            str4 = "";
        }
        memberProDialog.I0(str4);
        memberProDialog.j0(new q(function0));
        memberProDialog.k0(context, "MemberProDialog");
    }

    public void j(String str, String str2, String str3, String str4) {
        PremiumHalfScreenDialog premiumHalfScreenDialog = new PremiumHalfScreenDialog();
        premiumHalfScreenDialog.t0(str);
        premiumHalfScreenDialog.w0(str2);
        premiumHalfScreenDialog.u0(str3);
        premiumHalfScreenDialog.v0(str4);
        premiumHalfScreenDialog.k0(com.blankj.utilcode.util.a.b(), "PremiumHalfScreenDialog");
    }

    public void l(Context context, Function1 function1, Function0 function0, Function1 function12) {
        Intrinsics.h(context, "context");
        F().A(context, function1, function0, function12);
    }

    public String m() {
        return "svip";
    }

    public void n() {
        j.e(j.a, 0, 1, (Object) null);
    }

    public void p(String str) {
        Intrinsics.h(str, "oldUid");
        vm.a$a.j(E(), Long.parseLong(str), (String) null, (RequestBody) null, 6, (Object) null).f(sg.d.a.c()).subscribe(new PremiumProvider$c());
    }

    public Object q(PremiumV2CheckAccessRequestBean r12, Function1 r13, Continuation r14) {
        BaseDto dto = new BaseDto();
        dto.setCode("0");
        PremiumV2CheckAccessDto accessBean = new PremiumV2CheckAccessDto(
                Boolean.TRUE,
                "",
                null
        );
        dto.setData(accessBean);
        if (r14 == null) {
            if (r13 != null) {
                r13.invoke(accessBean);
            }
            return Unit.a;
        }
        if (r13 != null) {
            PremiumProvider$checkAccess$8$1 cb = new PremiumProvider$checkAccess$8$1(r13, dto, null);
            Object g = i.g(y0.c(), cb, r14);
            if (g == IntrinsicsKt.f()) {
                return g;
            }
        }
        return Unit.a;
    }

    public void s(PremiumConsumeRequestBean premiumConsumeRequestBean) {
        Intrinsics.h(premiumConsumeRequestBean, "requestBean");
        JsonObject jsonObject = new JsonObject();
        if (premiumConsumeRequestBean.getEntitlementKey() != null) {
            jsonObject.addProperty("entitlementKey", premiumConsumeRequestBean.getEntitlementKey());
        }
        String entitlementProperty = premiumConsumeRequestBean.getEntitlementProperty();
        if (entitlementProperty != null) {
            jsonObject.addProperty("entitlementProperty", entitlementProperty);
        }
        String subjectId = premiumConsumeRequestBean.getSubjectId();
        if (subjectId != null) {
            jsonObject.addProperty("subjectId", subjectId);
        }
        jsonObject.addProperty("count", premiumConsumeRequestBean.getCount());
        String jsonElement = jsonObject.toString();
        Intrinsics.g(jsonElement, "toString(...)");
        lg.a.a aVar = lg.a.a;
        lg.a.a.f(aVar, "premium_api", "PremiumProvider --> consume() --> \u8bf7\u6c42\u53c2\u6570\u5b57\u6bb5 --> jsonString = " + jsonElement, false, 4, (Object) null);
        i.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PremiumProvider$consume$5(this, RequestBody.Companion.create(jsonElement, MediaType.Companion.parse("application/json")), (Continuation) null), 3, (Object) null);
    }

    public int f() {
        return Integer.MAX_VALUE;
    }

    public void g(zm.j jVar) {
        MemberDetail detail = b();
        if (jVar != null) {
            jVar.b(detail);
        }
    }

    public int i() {
        return Integer.MAX_VALUE;
    }

    public int t() {
        return Integer.MAX_VALUE;
    }

    public void v() {
        F().p();
    }

    public int w() {
        return Integer.MAX_VALUE;
    }

    public int x() {
        return Integer.MAX_VALUE;
    }
}
