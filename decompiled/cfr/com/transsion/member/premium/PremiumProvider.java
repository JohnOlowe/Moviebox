/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.a;
import com.transsion.member.c0;
import com.transsion.member.dialog.MemberMiddleStateDialog;
import com.transsion.member.dialog.MemberProDialog;
import com.transsion.member.premium.PremiumHalfScreenDialog;
import com.transsion.member.premium.PremiumProvider$a;
import com.transsion.member.premium.PremiumProvider$b;
import com.transsion.member.premium.PremiumProvider$c;
import com.transsion.member.premium.PremiumProvider$checkAccess$1;
import com.transsion.member.premium.PremiumProvider$checkAccess$8$1;
import com.transsion.member.premium.PremiumProvider$consume$5;
import com.transsion.member.premium.o;
import com.transsion.member.premium.p;
import com.transsion.member.premium.q;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.member.view.MemberLayoutView;
import com.transsion.memberapi.EntitlementsBean;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.PremiumConsumeRequestBean;
import com.transsion.memberapi.PremiumV2CheckAccessRequestBean;
import com.transsion.memberapi.PropertiesBean;
import io.reactivex.rxjava3.core.n;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import sg.d;
import yg.b;
import yg.b$a;
import zg.c;
import zm.f;
import zm.j;

public final class PremiumProvider
implements IPremiumApi {
    private static final PremiumProvider$a e;
    public static final int f;
    private final Lazy a;
    private final Lazy b;
    private volatile MemberDetail c;
    private MemberLayoutView d;

    static {
        PremiumProvider$a premiumProvider$a;
        e = premiumProvider$a = new PremiumProvider$a(null);
        f = 8;
    }

    public PremiumProvider() {
        Object object = new o();
        this.a = object = LazyKt.b((Function0)object);
        object = new p();
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ vm.a A() {
        return PremiumProvider.G();
    }

    public static final /* synthetic */ vm.a B(PremiumProvider premiumProvider) {
        return premiumProvider.E();
    }

    public static final /* synthetic */ MemberDetail C(PremiumProvider premiumProvider) {
        return premiumProvider.c;
    }

    public static final /* synthetic */ void D(PremiumProvider premiumProvider, MemberDetail memberDetail) {
        premiumProvider.c = memberDetail;
    }

    private final vm.a E() {
        return (vm.a)this.a.getValue();
    }

    private final PromotionManager F() {
        return (PromotionManager)this.b.getValue();
    }

    private static final vm.a G() {
        return (vm.a)zg.c.e.a().h(vm.a.class);
    }

    private static final PromotionManager H() {
        PromotionManager promotionManager = new PromotionManager();
        return promotionManager;
    }

    private static final void I(Function0 function0, DialogInterface dialogInterface) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static /* synthetic */ PromotionManager y() {
        return PremiumProvider.H();
    }

    public static /* synthetic */ void z(Function0 function0, DialogInterface dialogInterface) {
        PremiumProvider.I(function0, dialogInterface);
    }

    public void a(Activity activity, MemberSource memberSource, zm.b b9, boolean bl, String string2) {
        Intrinsics.h(string2, "sceneId");
        MemberMiddleStateDialog memberMiddleStateDialog = MemberMiddleStateDialog.h.a(bl);
        memberMiddleStateDialog.p0(b9);
        memberMiddleStateDialog.q0(memberSource);
        memberMiddleStateDialog.r0(string2);
        memberMiddleStateDialog.k0(activity, "MemberMiddleStateDialog");
    }

    public MemberDetail b() {
        Object object = this.c;
        if (object == null) {
            boolean bl;
            object = c0.a.b();
            Object object2 = "a81j4vNmh4ta13ST";
            if ((object = ((MMKV)object).getString((String)object2, null)) != null && (bl = object.length())) {
                block15: {
                    object2 = MemberDetail.class;
                    object = com.blankj.utilcode.util.o.d((String)object, (Class)object2);
                    object = (MemberDetail)object;
                    object2 = ((MemberDetail)object).getMemberInfo();
                    if (object2 == null) break block15;
                    b$a b$a = yg.b.a;
                    String string2 = "X-PM-Level";
                    int n8 = ((MemberInfo)object2).getVipLevel();
                    String string3 = String.valueOf(n8);
                    b$a.b(string2, string3);
                    string2 = "X-PM-Active";
                    bl = ((MemberInfo)object2).isActive();
                    object2 = String.valueOf(bl);
                    b$a.b(string2, (String)object2);
                }
                try {
                    this.c = object;
                }
                catch (Exception exception) {
                    this.c = null;
                }
            } else {
                this.c = null;
            }
        }
        return this.c;
    }

    public boolean c() {
        return true;
    }

    public void d(Context context, String string2, Function0 function0, Function0 function02, Function0 function03, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(string2, "sceneId");
        this.F().t(context, string2, function0, function02, function03, function1);
    }

    public void e(Context context, Function1 function1, Function1 function12) {
        Intrinsics.h(context, "context");
        this.F().y(context, function1, function12);
    }

    public int f() {
        Iterator iterator = this.b();
        int n8 = 3;
        if (iterator != null && (iterator = ((MemberDetail)((Object)iterator)).getEntitlements()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            int n9 = n8;
            while (bl = iterator.hasNext()) {
                String string2;
                Object object = (EntitlementsBean)iterator.next();
                Object object2 = ((EntitlementsBean)object).getEntitlementKey();
                boolean bl2 = Intrinsics.c(object2, string2 = "subject_download");
                if (!bl2 || (object = ((EntitlementsBean)object).getProperties()) == null) continue;
                object = ((Iterable)object).iterator();
                while (bl2 = object.hasNext()) {
                    String string3;
                    object2 = (PropertiesBean)object.next();
                    string2 = ((PropertiesBean)object2).getKey();
                    boolean bl3 = Intrinsics.c(string2, string3 = "free_download_count");
                    if (!bl3) continue;
                    Integer n10 = ((PropertiesBean)object2).getRemaining();
                    if (n10 != null) {
                        n9 = n10;
                        continue;
                    }
                    n9 = n8;
                }
            }
            n8 = n9;
        }
        if (n8 < 0) {
            n8 = -1 >>> 1;
        }
        return n8;
    }

    public void g(j j8) {
        Object object = this.E();
        Object object2 = vg.a.a.a();
        object = object.p((String)object2);
        object2 = sg.d.a.c();
        object = ((io.reactivex.rxjava3.core.j)object).f((n)object2);
        object2 = new PremiumProvider$b(j8, this);
        ((io.reactivex.rxjava3.core.j)object).subscribe((io.reactivex.rxjava3.core.o)object2);
    }

    public void h(Context context, f object, Function0 function0, String object2, String object3, String object4, String object5) {
        Intrinsics.h(context, "context");
        MemberProDialog memberProDialog = new MemberProDialog();
        memberProDialog.F0((f)object);
        object = "";
        if (object2 == null) {
            object2 = object;
        }
        memberProDialog.G0((String)object2);
        if (object3 == null) {
            object3 = object;
        }
        memberProDialog.J0((String)object3);
        if (object4 == null) {
            object4 = object;
        }
        memberProDialog.H0((String)object4);
        if (object5 == null) {
            object5 = object;
        }
        memberProDialog.I0((String)object5);
        object = new q(function0);
        memberProDialog.j0((DialogInterface.OnDismissListener)object);
        memberProDialog.k0(context, "MemberProDialog");
    }

    public int i() {
        Iterator iterator = this.b();
        int n8 = 3;
        if (iterator != null && (iterator = ((MemberDetail)((Object)iterator)).getEntitlements()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            int n9 = n8;
            while (bl = iterator.hasNext()) {
                String string2;
                Object object = (EntitlementsBean)iterator.next();
                Object object2 = ((EntitlementsBean)object).getEntitlementKey();
                boolean bl2 = Intrinsics.c(object2, string2 = "subject_download");
                if (!bl2 || (object = ((EntitlementsBean)object).getProperties()) == null) continue;
                object = ((Iterable)object).iterator();
                while (bl2 = object.hasNext()) {
                    String string3;
                    object2 = (PropertiesBean)object.next();
                    string2 = ((PropertiesBean)object2).getKey();
                    boolean bl3 = Intrinsics.c(string2, string3 = "per_download_resource_count");
                    if (!bl3) continue;
                    Object object3 = ((PropertiesBean)object2).getValue();
                    if (object3 != null && (object3 = StringsKt.v((String)object3)) != null) {
                        n9 = (Integer)object3;
                        continue;
                    }
                    n9 = n8;
                }
            }
            n8 = n9;
        }
        if (n8 < 0) {
            n8 = -1 >>> 1;
        }
        return n8;
    }

    public void j(String object, String string2, String string3, String string4) {
        PremiumHalfScreenDialog premiumHalfScreenDialog = new PremiumHalfScreenDialog();
        premiumHalfScreenDialog.t0((String)object);
        premiumHalfScreenDialog.w0(string2);
        premiumHalfScreenDialog.u0(string3);
        premiumHalfScreenDialog.v0(string4);
        object = com.blankj.utilcode.util.a.b();
        premiumHalfScreenDialog.k0((Context)object, "PremiumHalfScreenDialog");
    }

    public boolean k() {
        return true;
    }

    public void l(Context context, Function1 function1, Function0 function0, Function1 function12) {
        Intrinsics.h(context, "context");
        this.F().A(context, function1, function0, function12);
    }

    public String m() {
        int n8;
        Object object = this.c;
        if (object != null && (object = ((MemberDetail)object).getMemberInfo()) != null) {
            n8 = ((MemberInfo)object).getVipLevel();
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = 1;
        object = n8 != n9 ? (n8 != (n9 = 2) ? "non-vip" : "svip") : "vip";
        return object;
    }

    public void n() {
        com.transsion.member.promotion.j.e(com.transsion.member.promotion.j.a, 0L, 1, null);
    }

    public Integer o() {
        return 30;
    }

    public void p(String object) {
        Intrinsics.h(object, "oldUid");
        vm.a a9 = this.E();
        long l8 = Long.parseLong((String)object);
        object = vm.a$a.j(a9, l8, null, null, 6, null);
        Object object2 = sg.d.a.c();
        object = ((io.reactivex.rxjava3.core.j)object).f((n)object2);
        object2 = new PremiumProvider$c();
        ((io.reactivex.rxjava3.core.j)object).subscribe((io.reactivex.rxjava3.core.o)object2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object q(PremiumV2CheckAccessRequestBean var1_1, Function1 var2_3, Continuation var3_4) {
        block18: {
            block17: {
                var4_5 = var3_4 instanceof PremiumProvider$checkAccess$1;
                if (!var4_5) ** GOTO lbl-1000
                var5_6 = var3_4;
                var5_6 = (PremiumProvider$checkAccess$1)var3_4;
                var6_7 = var5_6.label;
                var7_8 = -1 << -1;
                var8_9 = var6_7 & var7_8;
                if (var8_9 != 0) {
                    var5_6.label = var6_7 -= var7_8;
                } else lbl-1000:
                // 2 sources

                {
                    var5_6 = new PremiumProvider$checkAccess$1(this, (Continuation)var3_4);
                }
                var3_4 = var5_6.result;
                var9_10 = IntrinsicsKt.f();
                var7_8 = var5_6.label;
                var8_9 = 2;
                var10_11 = 1;
                if (var7_8 != 0) {
                    if (var7_8 != var10_11) {
                        if (var7_8 == var8_9) {
                            ResultKt.b(var3_4);
                            return Unit.a;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    var2_3 = var1_1 = var5_6.L$0;
                    var2_3 = (Function1)var1_1;
                    try {
                        ResultKt.b(var3_4);
                        break block17;
                    }
                    finally {
                        break block18;
                    }
                }
                ResultKt.b(var3_4);
                var3_4 = new JsonObject();
                var11_12 = var1_1.getSubjectId();
                var12_13 = "subjectId";
                var3_4.addProperty((String)var12_13, (String)var11_12);
                var11_12 = var1_1.getEntitlementKey();
                if (var11_12 != null) {
                    var12_13 = "entitlementKey";
                    var3_4.addProperty((String)var12_13, (String)var11_12);
                }
                if ((var11_12 = var1_1.getEntitlementProperty()) != null) {
                    var12_13 = "entitlementProperty";
                    var3_4.addProperty((String)var12_13, (String)var11_12);
                }
                if ((var11_12 = var1_1.getSe()) != null) {
                    var7_8 = var11_12.intValue();
                    var12_13 = "se";
                    var11_12 = Boxing.d(var7_8);
                    var3_4.addProperty((String)var12_13, (Number)var11_12);
                }
                if ((var11_12 = var1_1.getEp()) != null) {
                    var7_8 = var11_12.intValue();
                    var12_13 = "ep";
                    var11_12 = Boxing.d(var7_8);
                    var3_4.addProperty((String)var12_13, (Number)var11_12);
                }
                if ((var11_12 = var1_1.getEps()) != null) {
                    var11_12 = com.blankj.utilcode.util.o.f().toJsonTree(var11_12);
                    var12_13 = "eps";
                    var3_4.add((String)var12_13, (JsonElement)var11_12);
                }
                if ((var1_1 = var1_1.getResolution()) != null) {
                    var13_14 = var1_1.intValue();
                    var11_12 = "resolution";
                    var1_1 = String.valueOf(var13_14);
                    var3_4.addProperty((String)var11_12, (String)var1_1);
                }
                var1_1 = var3_4.toString();
                Intrinsics.g(var1_1, "toString(...)");
                var12_13 = lg.a.a;
                var3_4 = new StringBuilder();
                var3_4.append("PremiumProvider --> checkAccess() --> \u8bf7\u6c42\u53c2\u6570\u5b57\u6bb5 --> jsonString = ");
                var3_4.append((String)var1_1);
                var14_15 = var3_4.toString();
                var15_16 = 4;
                var16_17 = "premium_api";
                a$a.f((a$a)var12_13, var16_17, var14_15, false, var15_16, null);
                var3_4 = RequestBody.Companion;
                var11_12 = MediaType.Companion;
                var12_13 = "application/json";
                var11_12 = var11_12.parse((String)var12_13);
                var1_1 = var3_4.create((String)var1_1, (MediaType)var11_12);
                try {
                    var3_4 = Result.Companion;
                    var3_4 = this.E();
                    var11_12 = vg.a.a;
                    var11_12 = var11_12.a();
                    var5_6.L$0 = var2_3;
                    var5_6.label = var10_11;
                    var3_4 = var3_4.f((String)var11_12, (RequestBody)var1_1, var5_6);
                    if (var3_4 != var9_10) break block17;
                    return var9_10;
                }
                catch (Throwable var1_2) {}
            }
            var3_4 = (BaseDto)var3_4;
            return Result.constructor-impl(var3_4);
        }
        var3_4 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var3_4 = Result.exceptionOrNull-impl(var1_1);
        var7_8 = 0;
        var11_12 = null;
        if (var3_4 != null) {
            var1_1 = com.transsion.member.a.a;
            var17_18 = new StringBuilder();
            var12_13 = "PremiumProvider --> checkMemberRights() ---> getOrElse() --> it = ";
            var17_18.append((String)var12_13);
            var17_18.append(var3_4);
            var3_4 = var17_18.toString();
            var1_1.b((String)var3_4);
            var13_14 = 0;
            var1_1 = null;
        }
        var1_1 = (BaseDto)var1_1;
        if (var2_3 == null) return Unit.a;
        var3_4 = y0.c();
        var17_18 = new PremiumProvider$checkAccess$8$1((Function1)var2_3, (BaseDto)var1_1, null);
        var5_6.L$0 = null;
        var5_6.label = var8_9;
        var1_1 = i.g((CoroutineContext)var3_4, (Function2)var17_18, var5_6);
        if (var1_1 != var9_10) return Unit.a;
        return var9_10;
    }

    public View r(Context context, int n8, Function0 function0, Function0 function02, MemberSource memberSource, Function2 function2, String string2, String string3, String string4, String string5) {
        MemberLayoutView memberLayoutView;
        int n9;
        PremiumProvider premiumProvider = this;
        Object object = context;
        int n10 = n8;
        Function0 function03 = function02;
        Intrinsics.h(context, "context");
        Object object2 = this.d;
        if (object2 != null) {
            if (object2 != null) {
                object2 = ((View)object2).getContext();
            } else {
                n9 = 0;
                object2 = null;
            }
            if (object2 != object) {
                object2 = premiumProvider.d;
                if (object2 != null) {
                    ((MemberLayoutView)object2).onDestroy();
                }
                premiumProvider.d = null;
            }
        }
        object2 = premiumProvider.d;
        String string6 = "";
        if (object2 != null) {
            if (object2 == null || n10 != (n9 = ((MemberLayoutView)object2).getScreenState())) {
                object2 = premiumProvider.d;
                if (object2 != null) {
                    ((MemberLayoutView)object2).setScreenState(n8);
                }
                if ((object2 = premiumProvider.d) != null) {
                    ((MemberLayoutView)object2).updateViewWithScreenState();
                }
            }
            if ((object2 = premiumProvider.d) != null) {
                ((MemberLayoutView)object2).resetControllerFirstShowDlg();
            }
            if ((object2 = premiumProvider.d) != null) {
                ((MemberLayoutView)object2).setOnClose(function0);
            }
            if ((object2 = premiumProvider.d) != null) {
                ((MemberLayoutView)object2).setOnPurchaseSucceed(function03);
            }
            if ((object2 = premiumProvider.d) != null) {
                object = string2 == null ? string6 : string2;
                ((MemberLayoutView)object2).setPageName((String)object);
            }
            if ((object2 = premiumProvider.d) != null) {
                ((MemberLayoutView)object2).updateZeroTreasureState();
            }
            if ((object2 = premiumProvider.d) != null) {
                object = string3 == null ? string6 : string3;
                ((MemberLayoutView)object2).setTraceId((String)object);
            }
            if ((object2 = premiumProvider.d) != null) {
                object = string4 == null ? string6 : string4;
                ((MemberLayoutView)object2).setSceneId((String)object);
            }
            if ((object2 = premiumProvider.d) != null) {
                if (string5 != null) {
                    string6 = string5;
                }
                ((MemberLayoutView)object2).setSubjectId(string6);
            }
            return premiumProvider.d;
        }
        int n11 = 6;
        object2 = memberLayoutView;
        object = context;
        memberLayoutView = new MemberLayoutView(context, null, 0, n11, null);
        memberLayoutView.setScreenState(n8);
        object2 = string2 == null ? string6 : string2;
        memberLayoutView.setPageName((String)object2);
        object2 = string3 == null ? string6 : string3;
        memberLayoutView.setTraceId((String)object2);
        object2 = string4 == null ? string6 : string4;
        memberLayoutView.setSceneId((String)object2);
        if (string5 != null) {
            string6 = string5;
        }
        memberLayoutView.setSubjectId(string6);
        object2 = memberSource;
        object = function2;
        memberLayoutView.init(function0, function03, memberSource, function2);
        premiumProvider.d = memberLayoutView;
        return memberLayoutView;
    }

    public void s(PremiumConsumeRequestBean object) {
        String string2;
        Intrinsics.h(object, "requestBean");
        Object object2 = new JsonObject();
        Object object3 = ((PremiumConsumeRequestBean)object).getEntitlementKey();
        if (object3 != null) {
            object3 = "entitlementKey";
            string2 = ((PremiumConsumeRequestBean)object).getEntitlementKey();
            ((JsonObject)object2).addProperty((String)object3, string2);
        }
        if ((object3 = ((PremiumConsumeRequestBean)object).getEntitlementProperty()) != null) {
            string2 = "entitlementProperty";
            ((JsonObject)object2).addProperty(string2, (String)object3);
        }
        if ((object3 = ((PremiumConsumeRequestBean)object).getSubjectId()) != null) {
            string2 = "subjectId";
            ((JsonObject)object2).addProperty(string2, (String)object3);
        }
        object = ((PremiumConsumeRequestBean)object).getCount();
        ((JsonObject)object2).addProperty("count", (Number)object);
        object = ((JsonElement)object2).toString();
        Intrinsics.g(object, "toString(...)");
        object3 = lg.a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("PremiumProvider --> consume() --> \u8bf7\u6c42\u53c2\u6570\u5b57\u6bb5 --> jsonString = ");
        ((StringBuilder)object2).append((String)object);
        String string3 = ((StringBuilder)object2).toString();
        a$a.f((a$a)object3, "premium_api", string3, false, 4, null);
        object2 = RequestBody.Companion;
        object3 = MediaType.Companion.parse("application/json");
        object = ((RequestBody$Companion)object2).create((String)object, (MediaType)object3);
        object3 = o0.a(y0.b());
        PremiumProvider$consume$5 premiumProvider$consume$5 = new PremiumProvider$consume$5(this, (RequestBody)object, null);
        i.d((n0)object3, null, null, premiumProvider$consume$5, 3, null);
    }

    public int t() {
        Iterator iterator = this.b();
        int n8 = 720;
        if (iterator != null && (iterator = ((MemberDetail)((Object)iterator)).getEntitlements()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            int n9 = n8;
            while (bl = iterator.hasNext()) {
                String string2;
                Object object = (EntitlementsBean)iterator.next();
                Object object2 = ((EntitlementsBean)object).getEntitlementKey();
                boolean bl2 = Intrinsics.c(object2, string2 = "subject_stream");
                if (!bl2 || (object = ((EntitlementsBean)object).getProperties()) == null) continue;
                object = ((Iterable)object).iterator();
                while (bl2 = object.hasNext()) {
                    String string3;
                    object2 = (PropertiesBean)object.next();
                    string2 = ((PropertiesBean)object2).getKey();
                    boolean bl3 = Intrinsics.c(string2, string3 = "max_resolution");
                    if (!bl3) continue;
                    Object object3 = ((PropertiesBean)object2).getValue();
                    if (object3 != null && (object3 = StringsKt.v((String)object3)) != null) {
                        n9 = (Integer)object3;
                        continue;
                    }
                    n9 = n8;
                }
            }
            n8 = n9;
        }
        if (n8 < 0) {
            n8 = -1 >>> 1;
        }
        return n8;
    }

    public boolean u() {
        return true;
    }

    public void v() {
        this.F().p();
    }

    public int w() {
        Iterator iterator = this.b();
        int n8 = 300000;
        if (iterator != null && (iterator = ((MemberDetail)((Object)iterator)).getEntitlements()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            int n9 = n8;
            while (bl = iterator.hasNext()) {
                String string2;
                Object object = (EntitlementsBean)iterator.next();
                Object object2 = ((EntitlementsBean)object).getEntitlementKey();
                boolean bl2 = Intrinsics.c(object2, string2 = "subject_preview");
                if (!bl2 || (object = ((EntitlementsBean)object).getProperties()) == null) continue;
                object = ((Iterable)object).iterator();
                while (bl2 = object.hasNext()) {
                    String string3;
                    object2 = (PropertiesBean)object.next();
                    string2 = ((PropertiesBean)object2).getKey();
                    boolean bl3 = Intrinsics.c(string2, string3 = "preview_seconds");
                    if (!bl3) continue;
                    Object object3 = ((PropertiesBean)object2).getValue();
                    if (object3 != null && (object3 = StringsKt.v((String)object3)) != null) {
                        n9 = (Integer)object3;
                        continue;
                    }
                    n9 = n8;
                }
            }
            n8 = n9;
        }
        if (n8 < 0) {
            n8 = -1 >>> 1;
        }
        return n8;
    }

    public int x() {
        Iterator iterator = this.b();
        int n8 = 5;
        if (iterator != null && (iterator = ((MemberDetail)((Object)iterator)).getEntitlements()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            int n9 = n8;
            while (bl = iterator.hasNext()) {
                String string2;
                Object object = (EntitlementsBean)iterator.next();
                Object object2 = ((EntitlementsBean)object).getEntitlementKey();
                boolean bl2 = Intrinsics.c(object2, string2 = "subject_preview");
                if (!bl2 || (object = ((EntitlementsBean)object).getProperties()) == null) continue;
                object = ((Iterable)object).iterator();
                while (bl2 = object.hasNext()) {
                    String string3;
                    object2 = (PropertiesBean)object.next();
                    string2 = ((PropertiesBean)object2).getKey();
                    boolean bl3 = Intrinsics.c(string2, string3 = "free_hd_preview_count");
                    if (!bl3) continue;
                    Object object3 = ((PropertiesBean)object2).getValue();
                    if (object3 != null && (object3 = StringsKt.v((String)object3)) != null) {
                        n9 = (Integer)object3;
                        continue;
                    }
                    n9 = n8;
                }
            }
            n8 = n9;
        }
        if (n8 < 0) {
            n8 = -1 >>> 1;
        }
        return n8;
    }
}

