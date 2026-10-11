package com.transsion.member.premium;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import com.blankj.utilcode.util.o;
import com.google.gson.JsonObject;
import com.transsion.member.c0;
import com.transsion.member.dialog.MemberMiddleStateDialog;
import com.transsion.member.dialog.MemberProDialog;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.member.view.MemberLayoutView;
import com.transsion.memberapi.EntitlementsBean;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.MigrateVipAssetsData;
import com.transsion.memberapi.PremiumConsumeRequestBean;
import com.transsion.memberapi.PropertiesBean;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import sg.d;
import vm.a;
import yg.b;
import zm.f;
import zm.j;

/* compiled from: source */
public final class PremiumProvider implements IPremiumApi {

    /* renamed from: e  reason: collision with root package name */
    private static final a f76e = new a((DefaultConstructorMarker) null);

    /* renamed from: f  reason: collision with root package name */
    public static final int f77f = 8;

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f78a = LazyKt.b(new o());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f79b = LazyKt.b(new p());
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public volatile MemberDetail f80c;

    /* renamed from: d  reason: collision with root package name */
    private MemberLayoutView f81d;

    /* compiled from: source */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ j f55543d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ PremiumProvider f55544e;

        b(j jVar, PremiumProvider premiumProvider) {
            this.f55543d = jVar;
            this.f55544e = premiumProvider;
        }

        public void a(String str, String str2) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "premium_api", "Fetch member detail failed " + str + ", " + str2, false, 4, (Object) null);
            j jVar = this.f55543d;
            if (jVar != null) {
                jVar.a(str, str2);
            }
        }

        /* renamed from: e */
        public void c(MemberDetail memberDetail) {
            super.c(memberDetail);
            if (memberDetail != null) {
                this.f55544e.f80c = memberDetail;
                c0.f1968a.b().putString("a81j4vNmh4ta13ST", o.j(this.f55544e.f80c));
                MemberInfo memberInfo = memberDetail.getMemberInfo();
                if (memberInfo != null) {
                    b.a aVar = yg.b.f27678a;
                    aVar.b("X-PM-Level", String.valueOf(memberInfo.getVipLevel()));
                    aVar.b("X-PM-Active", String.valueOf(memberInfo.isActive()));
                }
                List<EntitlementsBean> entitlements = memberDetail.getEntitlements();
                boolean z10 = false;
                if (entitlements != null) {
                    for (EntitlementsBean entitlementKey : entitlements) {
                        if (Intrinsics.c(entitlementKey.getEntitlementKey(), "subject_ad_free")) {
                            z10 = true;
                        }
                    }
                }
                hi.b.f61634a.c(z10);
                a.C0299a aVar2 = lg.a.f27369a;
                boolean c11 = this.f55544e.c();
                int f11 = this.f55544e.f();
                int i11 = this.f55544e.i();
                int t11 = this.f55544e.t();
                a.C0299a.f(aVar2, "premium_api", "Fetch member detail succeed --> isActive = " + c11 + " --> FreeDownloadTimes = " + f11 + " --> OnceDownloadLimit = " + i11 + " --> VipResolutionRatio = " + t11, false, 4, (Object) null);
            } else {
                a.C0299a.l(lg.a.f27369a, "premium_api", "Fetch member detail failed", false, 4, (Object) null);
            }
            j jVar = this.f55543d;
            if (jVar != null) {
                jVar.b(memberDetail);
            }
        }
    }

    /* compiled from: source */
    public static final class c extends sg.a {
        c() {
        }

        public void a(String str, String str2) {
            com.transsion.member.a aVar = com.transsion.member.a.f55325a;
            aVar.b("migrateVipAssets failed " + str + ", " + str2);
        }

        /* renamed from: e */
        public void c(MigrateVipAssetsData migrateVipAssetsData) {
            super.c(migrateVipAssetsData);
            com.transsion.member.a aVar = com.transsion.member.a.f55325a;
            aVar.b("migrateVipAssets onSuccess:" + migrateVipAssetsData);
        }
    }

    public boolean c() {
        return true;
    }

    public boolean k() {
        return true;
    }

    public Integer o() {
        return 30;
    }

    public View r(Context context, int i11, Function0 function0, Function0 function02, MemberSource memberSource, Function2 function2, String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Context context2;
        Context context3 = context;
        int i12 = i11;
        Function0 function03 = function0;
        Function0 function04 = function02;
        Intrinsics.h(context, "context");
        MemberLayoutView memberLayoutView = this.f81d;
        if (memberLayoutView != null) {
            if (memberLayoutView != null) {
                context2 = memberLayoutView.getContext();
            } else {
                context2 = null;
            }
            if (context2 != context3) {
                MemberLayoutView memberLayoutView2 = this.f81d;
                if (memberLayoutView2 != null) {
                    memberLayoutView2.onDestroy();
                }
                this.f81d = null;
            }
        }
        MemberLayoutView memberLayoutView3 = this.f81d;
        String str11 = "";
        if (memberLayoutView3 != null) {
            if (memberLayoutView3 == null || i12 != memberLayoutView3.getScreenState()) {
                MemberLayoutView memberLayoutView4 = this.f81d;
                if (memberLayoutView4 != null) {
                    memberLayoutView4.setScreenState(i11);
                }
                MemberLayoutView memberLayoutView5 = this.f81d;
                if (memberLayoutView5 != null) {
                    memberLayoutView5.updateViewWithScreenState();
                }
            }
            MemberLayoutView memberLayoutView6 = this.f81d;
            if (memberLayoutView6 != null) {
                memberLayoutView6.resetControllerFirstShowDlg();
            }
            MemberLayoutView memberLayoutView7 = this.f81d;
            if (memberLayoutView7 != null) {
                memberLayoutView7.setOnClose(function0);
            }
            MemberLayoutView memberLayoutView8 = this.f81d;
            if (memberLayoutView8 != null) {
                memberLayoutView8.setOnPurchaseSucceed(function04);
            }
            MemberLayoutView memberLayoutView9 = this.f81d;
            if (memberLayoutView9 != null) {
                if (str == null) {
                    str10 = str11;
                } else {
                    str10 = str;
                }
                memberLayoutView9.setPageName(str10);
            }
            MemberLayoutView memberLayoutView10 = this.f81d;
            if (memberLayoutView10 != null) {
                memberLayoutView10.updateZeroTreasureState();
            }
            MemberLayoutView memberLayoutView11 = this.f81d;
            if (memberLayoutView11 != null) {
                if (str2 == null) {
                    str9 = str11;
                } else {
                    str9 = str2;
                }
                memberLayoutView11.setTraceId(str9);
            }
            MemberLayoutView memberLayoutView12 = this.f81d;
            if (memberLayoutView12 != null) {
                if (str3 == null) {
                    str8 = str11;
                } else {
                    str8 = str3;
                }
                memberLayoutView12.setSceneId(str8);
            }
            MemberLayoutView memberLayoutView13 = this.f81d;
            if (memberLayoutView13 != null) {
                if (str4 != null) {
                    str11 = str4;
                }
                memberLayoutView13.setSubjectId(str11);
            }
            return this.f81d;
        }
        MemberLayoutView memberLayoutView14 = new MemberLayoutView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        memberLayoutView14.setScreenState(i11);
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
        this.f81d = memberLayoutView14;
        return memberLayoutView14;
    }

    public boolean u() {
        return true;
    }

    /* access modifiers changed from: private */
    public final vm.a E() {
        return (vm.a) this.f78a.getValue();
    }

    private final PromotionManager F() {
        return (PromotionManager) this.f79b.getValue();
    }

    /* access modifiers changed from: private */
    public static final vm.a G() {
        return (vm.a) zg.c.f2522e.a().h(vm.a.class);
    }

    /* access modifiers changed from: private */
    public static final PromotionManager H() {
        return new PromotionManager();
    }

    /* access modifiers changed from: private */
    public static final void I(Function0 function0, DialogInterface dialogInterface) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void a(Activity activity, MemberSource memberSource, zm.b bVar, boolean z10, String str) {
        Intrinsics.h(str, "sceneId");
        MemberMiddleStateDialog a11 = MemberMiddleStateDialog.f55378h.a(z10);
        a11.p0(bVar);
        a11.q0(memberSource);
        a11.r0(str);
        a11.k0(activity, "MemberMiddleStateDialog");
    }

    public MemberDetail b() {
        if (this.f80c == null) {
            String string = c0.f1968a.b().getString("a81j4vNmh4ta13ST", (String) null);
            if (string == null || string.length() == 0) {
                this.f80c = null;
            } else {
                try {
                    MemberDetail memberDetail = (MemberDetail) o.d(string, MemberDetail.class);
                    MemberInfo memberInfo = memberDetail.getMemberInfo();
                    if (memberInfo != null) {
                        b.a aVar = yg.b.f27678a;
                        aVar.b("X-PM-Level", String.valueOf(memberInfo.getVipLevel()));
                        aVar.b("X-PM-Active", String.valueOf(memberInfo.isActive()));
                    }
                    this.f80c = memberDetail;
                } catch (Exception unused) {
                    this.f80c = null;
                }
            }
        }
        return this.f80c;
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
        int i11;
        MemberInfo memberInfo;
        MemberDetail memberDetail = this.f80c;
        if (memberDetail == null || (memberInfo = memberDetail.getMemberInfo()) == null) {
            i11 = 0;
        } else {
            i11 = memberInfo.getVipLevel();
        }
        if (i11 == 1) {
            return "vip";
        }
        if (i11 != 2) {
            return "non-vip";
        }
        return "svip";
    }

    public void n() {
        com.transsion.member.promotion.j.e(com.transsion.member.promotion.j.f55608a, 0, 1, (Object) null);
    }

    public void p(String str) {
        Intrinsics.h(str, "oldUid");
        a.C0729a.j(E(), Long.parseLong(str), (String) null, (RequestBody) null, 6, (Object) null).f(d.f27513a.c()).subscribe(new c());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v17, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v4, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object q(com.transsion.memberapi.PremiumV2CheckAccessRequestBean r12, kotlin.jvm.functions.Function1 r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.transsion.member.premium.PremiumProvider$checkAccess$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.transsion.member.premium.PremiumProvider$checkAccess$1 r0 = (com.transsion.member.premium.PremiumProvider$checkAccess$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.member.premium.PremiumProvider$checkAccess$1 r0 = new com.transsion.member.premium.PremiumProvider$checkAccess$1
            r0.<init>(r11, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0042
            if (r2 == r4) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            kotlin.ResultKt.b(r14)
            goto L_0x0146
        L_0x002d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0035:
            java.lang.Object r12 = r0.L$0
            r13 = r12
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            kotlin.ResultKt.b(r14)     // Catch:{ all -> 0x003f }
            goto L_0x00fe
        L_0x003f:
            r12 = move-exception
            goto L_0x0105
        L_0x0042:
            kotlin.ResultKt.b(r14)
            com.google.gson.JsonObject r14 = new com.google.gson.JsonObject
            r14.<init>()
            java.lang.String r2 = r12.getSubjectId()
            java.lang.String r5 = "subjectId"
            r14.addProperty((java.lang.String) r5, (java.lang.String) r2)
            java.lang.String r2 = r12.getEntitlementKey()
            if (r2 == 0) goto L_0x005e
            java.lang.String r5 = "entitlementKey"
            r14.addProperty((java.lang.String) r5, (java.lang.String) r2)
        L_0x005e:
            java.lang.String r2 = r12.getEntitlementProperty()
            if (r2 == 0) goto L_0x0069
            java.lang.String r5 = "entitlementProperty"
            r14.addProperty((java.lang.String) r5, (java.lang.String) r2)
        L_0x0069:
            java.lang.Integer r2 = r12.getSe()
            if (r2 == 0) goto L_0x007c
            int r2 = r2.intValue()
            java.lang.String r5 = "se"
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.d(r2)
            r14.addProperty((java.lang.String) r5, (java.lang.Number) r2)
        L_0x007c:
            java.lang.Integer r2 = r12.getEp()
            if (r2 == 0) goto L_0x008f
            int r2 = r2.intValue()
            java.lang.String r5 = "ep"
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.d(r2)
            r14.addProperty((java.lang.String) r5, (java.lang.Number) r2)
        L_0x008f:
            java.util.List r2 = r12.getEps()
            if (r2 == 0) goto L_0x00a2
            com.google.gson.Gson r5 = com.blankj.utilcode.util.o.f()
            com.google.gson.JsonElement r2 = r5.toJsonTree(r2)
            java.lang.String r5 = "eps"
            r14.add(r5, r2)
        L_0x00a2:
            java.lang.Integer r12 = r12.getResolution()
            if (r12 == 0) goto L_0x00b5
            int r12 = r12.intValue()
            java.lang.String r2 = "resolution"
            java.lang.String r12 = java.lang.String.valueOf(r12)
            r14.addProperty((java.lang.String) r2, (java.lang.String) r12)
        L_0x00b5:
            java.lang.String r12 = r14.toString()
            java.lang.String r14 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r12, r14)
            lg.a$a r5 = lg.a.f27369a
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r2 = "PremiumProvider --> checkAccess() --> 请求参数字段 --> jsonString = "
            r14.append(r2)
            r14.append(r12)
            java.lang.String r7 = r14.toString()
            r9 = 4
            r10 = 0
            java.lang.String r6 = "premium_api"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            okhttp3.RequestBody$Companion r14 = okhttp3.RequestBody.Companion
            okhttp3.MediaType$Companion r2 = okhttp3.MediaType.Companion
            java.lang.String r5 = "application/json"
            okhttp3.MediaType r2 = r2.parse(r5)
            okhttp3.RequestBody r12 = r14.create((java.lang.String) r12, (okhttp3.MediaType) r2)
            kotlin.Result$Companion r14 = kotlin.Result.Companion     // Catch:{ all -> 0x003f }
            vm.a r14 = r11.E()     // Catch:{ all -> 0x003f }
            vg.a$a r2 = vg.a.f27554a     // Catch:{ all -> 0x003f }
            java.lang.String r2 = r2.a()     // Catch:{ all -> 0x003f }
            r0.L$0 = r13     // Catch:{ all -> 0x003f }
            r0.label = r4     // Catch:{ all -> 0x003f }
            java.lang.Object r14 = r14.f(r2, r12, r0)     // Catch:{ all -> 0x003f }
            if (r14 != r1) goto L_0x00fe
            return r1
        L_0x00fe:
            com.tn.lib.net.bean.BaseDto r14 = (com.tn.lib.net.bean.BaseDto) r14     // Catch:{ all -> 0x003f }
            java.lang.Object r12 = kotlin.Result.m1constructorimpl(r14)     // Catch:{ all -> 0x003f }
            goto L_0x010f
        L_0x0105:
            kotlin.Result$Companion r14 = kotlin.Result.Companion
            java.lang.Object r12 = kotlin.ResultKt.a(r12)
            java.lang.Object r12 = kotlin.Result.m1constructorimpl(r12)
        L_0x010f:
            java.lang.Throwable r14 = kotlin.Result.m4exceptionOrNullimpl(r12)
            r2 = 0
            if (r14 != 0) goto L_0x0117
            goto L_0x012e
        L_0x0117:
            com.transsion.member.a r12 = com.transsion.member.a.f55325a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "PremiumProvider --> checkMemberRights() ---> getOrElse() --> it = "
            r4.append(r5)
            r4.append(r14)
            java.lang.String r14 = r4.toString()
            r12.b(r14)
            r12 = r2
        L_0x012e:
            com.tn.lib.net.bean.BaseDto r12 = (com.tn.lib.net.bean.BaseDto) r12
            if (r13 == 0) goto L_0x0146
            kotlinx.coroutines.a2 r14 = kotlinx.coroutines.y0.c()
            com.transsion.member.premium.PremiumProvider$checkAccess$8$1 r4 = new com.transsion.member.premium.PremiumProvider$checkAccess$8$1
            r4.<init>(r13, r12, r2)
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r12 = kotlinx.coroutines.i.g(r14, r4, r0)
            if (r12 != r1) goto L_0x0146
            return r1
        L_0x0146:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.premium.PremiumProvider.q(com.transsion.memberapi.PremiumV2CheckAccessRequestBean, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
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
        jsonObject.addProperty("count", (Number) premiumConsumeRequestBean.getCount());
        String jsonElement = jsonObject.toString();
        Intrinsics.g(jsonElement, "toString(...)");
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "premium_api", "PremiumProvider --> consume() --> 请求参数字段 --> jsonString = " + jsonElement, false, 4, (Object) null);
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PremiumProvider$consume$5(this, RequestBody.Companion.create(jsonElement, MediaType.Companion.parse("application/json")), (Continuation<? super PremiumProvider$consume$5>) null), 3, (Object) null);
    }

    public int f() {
        List<EntitlementsBean> entitlements;
        List<PropertiesBean> properties;
        MemberDetail b11 = b();
        int i11 = 3;
        if (!(b11 == null || (entitlements = b11.getEntitlements()) == null)) {
            int i12 = 3;
            for (EntitlementsBean entitlementsBean : entitlements) {
                if (Intrinsics.c(entitlementsBean.getEntitlementKey(), "subject_download") && (properties = entitlementsBean.getProperties()) != null) {
                    for (PropertiesBean propertiesBean : properties) {
                        if (Intrinsics.c(propertiesBean.getKey(), "free_download_count")) {
                            Integer remaining = propertiesBean.getRemaining();
                            if (remaining != null) {
                                i12 = remaining.intValue();
                            } else {
                                i12 = 3;
                            }
                        }
                    }
                }
            }
            i11 = i12;
        }
        if (i11 < 0) {
            return Integer.MAX_VALUE;
        }
        return i11;
    }

    public void g(j jVar) {
        E().p(vg.a.f27554a.a()).f(d.f27513a.c()).subscribe(new b(jVar, this));
    }

    public int i() {
        List<EntitlementsBean> entitlements;
        List<PropertiesBean> properties;
        Integer v11;
        MemberDetail b11 = b();
        int i11 = 3;
        if (!(b11 == null || (entitlements = b11.getEntitlements()) == null)) {
            int i12 = 3;
            for (EntitlementsBean entitlementsBean : entitlements) {
                if (Intrinsics.c(entitlementsBean.getEntitlementKey(), "subject_download") && (properties = entitlementsBean.getProperties()) != null) {
                    for (PropertiesBean propertiesBean : properties) {
                        if (Intrinsics.c(propertiesBean.getKey(), "per_download_resource_count")) {
                            String value = propertiesBean.getValue();
                            if (value == null || (v11 = StringsKt.v(value)) == null) {
                                i12 = 3;
                            } else {
                                i12 = v11.intValue();
                            }
                        }
                    }
                }
            }
            i11 = i12;
        }
        if (i11 < 0) {
            return Integer.MAX_VALUE;
        }
        return i11;
    }

    public int t() {
        List<EntitlementsBean> entitlements;
        List<PropertiesBean> properties;
        Integer v11;
        MemberDetail b11 = b();
        int i11 = 720;
        if (!(b11 == null || (entitlements = b11.getEntitlements()) == null)) {
            int i12 = 720;
            for (EntitlementsBean entitlementsBean : entitlements) {
                if (Intrinsics.c(entitlementsBean.getEntitlementKey(), "subject_stream") && (properties = entitlementsBean.getProperties()) != null) {
                    for (PropertiesBean propertiesBean : properties) {
                        if (Intrinsics.c(propertiesBean.getKey(), "max_resolution")) {
                            String value = propertiesBean.getValue();
                            if (value == null || (v11 = StringsKt.v(value)) == null) {
                                i12 = 720;
                            } else {
                                i12 = v11.intValue();
                            }
                        }
                    }
                }
            }
            i11 = i12;
        }
        if (i11 < 0) {
            return Integer.MAX_VALUE;
        }
        return i11;
    }

    public void v() {
        F().p();
    }

    public int w() {
        List<EntitlementsBean> entitlements;
        List<PropertiesBean> properties;
        Integer v11;
        MemberDetail b11 = b();
        int i11 = 300000;
        if (!(b11 == null || (entitlements = b11.getEntitlements()) == null)) {
            int i12 = 300000;
            for (EntitlementsBean entitlementsBean : entitlements) {
                if (Intrinsics.c(entitlementsBean.getEntitlementKey(), "subject_preview") && (properties = entitlementsBean.getProperties()) != null) {
                    for (PropertiesBean propertiesBean : properties) {
                        if (Intrinsics.c(propertiesBean.getKey(), "preview_seconds")) {
                            String value = propertiesBean.getValue();
                            if (value == null || (v11 = StringsKt.v(value)) == null) {
                                i12 = 300000;
                            } else {
                                i12 = v11.intValue();
                            }
                        }
                    }
                }
            }
            i11 = i12;
        }
        if (i11 < 0) {
            return Integer.MAX_VALUE;
        }
        return i11;
    }

    public int x() {
        List<EntitlementsBean> entitlements;
        List<PropertiesBean> properties;
        Integer v11;
        MemberDetail b11 = b();
        int i11 = 5;
        if (!(b11 == null || (entitlements = b11.getEntitlements()) == null)) {
            int i12 = 5;
            for (EntitlementsBean entitlementsBean : entitlements) {
                if (Intrinsics.c(entitlementsBean.getEntitlementKey(), "subject_preview") && (properties = entitlementsBean.getProperties()) != null) {
                    for (PropertiesBean propertiesBean : properties) {
                        if (Intrinsics.c(propertiesBean.getKey(), "free_hd_preview_count")) {
                            String value = propertiesBean.getValue();
                            if (value == null || (v11 = StringsKt.v(value)) == null) {
                                i12 = 5;
                            } else {
                                i12 = v11.intValue();
                            }
                        }
                    }
                }
            }
            i11 = i12;
        }
        if (i11 < 0) {
            return Integer.MAX_VALUE;
        }
        return i11;
    }
}
