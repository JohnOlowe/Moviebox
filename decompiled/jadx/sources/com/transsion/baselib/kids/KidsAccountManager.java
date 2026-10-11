package com.transsion.baselib.kids;

import ak.o;
import com.google.android.gms.common.Scopes;
import com.google.gson.Gson;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.transsion.baselib.report.launch.b;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import sm.f;

/* compiled from: source */
public final class KidsAccountManager {

    /* renamed from: a  reason: collision with root package name */
    public static final KidsAccountManager f52538a = new KidsAccountManager();

    /* renamed from: b  reason: collision with root package name */
    private static final Gson f52539b = new Gson();

    /* compiled from: source */
    public static final class a {

        /* renamed from: b  reason: collision with root package name */
        public static final C0667a f52540b = new C0667a((DefaultConstructorMarker) null);

        /* renamed from: a  reason: collision with root package name */
        private final int f52541a;

        /* renamed from: com.transsion.baselib.kids.KidsAccountManager$a$a  reason: collision with other inner class name */
        /* compiled from: source */
        public static final class C0667a {
            public /* synthetic */ C0667a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0667a() {
            }
        }

        public a(int i11) {
            this.f52541a = i11;
        }
    }

    private KidsAccountManager() {
    }

    private final String a() {
        String str;
        UserInfo i11;
        ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
        if (iLoginApi == null || (i11 = iLoginApi.i()) == null) {
            str = null;
        } else {
            str = i11.getUserId();
        }
        if (str == null || str.length() == 0) {
            return "visitor";
        }
        return str;
    }

    private final boolean h(String str) {
        long j11;
        String value;
        Long x10;
        long h11 = b.f1681a.b().h(str, 0);
        if (h11 == 0) {
            return false;
        }
        ConfigBean c11 = f.f2508c.a().c("pk_kids_dialog_suppress_duration", false);
        if (c11 == null || (value = c11.getValue()) == null || (x10 = StringsKt.x(value)) == null) {
            j11 = 604800000;
        } else {
            j11 = x10.longValue();
        }
        if (System.currentTimeMillis() - h11 < j11) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void n(KidsAccountManager kidsAccountManager, KidsProfile kidsProfile, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        kidsAccountManager.m(kidsProfile, z10);
    }

    public final void b() {
        b.f1681a.b().M("kids_profile");
        MMKV I = MMKV.I("kv_search_list");
        Intrinsics.g(I, "mmkvWithID(...)");
        I.M("kv_kids_search_work");
        I.M("kv_kids_search_group");
        a.C0299a.f(lg.a.f27369a, "KidsAccountManager", "deleteKidsProfile: profile and search history cleared", false, 4, (Object) null);
        a aVar = new a(2);
        String name = a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
    }

    public final void c(KidsProfile kidsProfile) {
        Intrinsics.h(kidsProfile, Scopes.PROFILE);
        a.C0299a.f(lg.a.f27369a, "KidsAccountManager", "enter kids mode.", false, 4, (Object) null);
        o.f50104a.a(kidsProfile.getKidsId());
    }

    public final void d() {
        a.C0299a.f(lg.a.f27369a, "KidsAccountManager", "exit kids mode.", false, 4, (Object) null);
        o.f50104a.b();
    }

    public final String e() {
        String d11 = o.f50104a.d();
        if (d11 != null) {
            return d11;
        }
        KidsProfile f11 = f();
        if (f11 != null) {
            return f11.getKidsId();
        }
        return null;
    }

    public final KidsProfile f() {
        String k11 = b.f1681a.b().k("kids_profile");
        if (k11 == null) {
            return null;
        }
        return (KidsProfile) f52539b.fromJson(k11, KidsProfile.class);
    }

    public final boolean g() {
        String a11 = a();
        return h("kids_create_dialog_dismiss_" + a11);
    }

    public final boolean i() {
        KidsProfile f11 = f();
        boolean z10 = false;
        if (f11 == null) {
            return false;
        }
        String pinHash = f11.getPinHash();
        if (pinHash == null || pinHash.length() == 0) {
            z10 = true;
        }
        return !z10;
    }

    public final boolean j() {
        String a11 = a();
        return h("kids_switch_dialog_dismiss_" + a11);
    }

    public final void k() {
        String a11 = a();
        b.f1681a.b().t("kids_create_dialog_dismiss_" + a11, System.currentTimeMillis());
    }

    public final void l() {
        String a11 = a();
        b.f1681a.b().t("kids_switch_dialog_dismiss_" + a11, System.currentTimeMillis());
    }

    public final void m(KidsProfile kidsProfile, boolean z10) {
        Intrinsics.h(kidsProfile, Scopes.PROFILE);
        b.f1681a.b().v("kids_profile", f52539b.toJson((Object) kidsProfile));
        if (z10) {
            a aVar = new a(1);
            String name = a.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0083 A[Catch:{ Exception -> 0x002e }] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.transsion.baselib.kids.KidsAccountManager$shouldShowAutoPopup$1
            if (r0 == 0) goto L_0x0014
            r0 = r11
            com.transsion.baselib.kids.KidsAccountManager$shouldShowAutoPopup$1 r0 = (com.transsion.baselib.kids.KidsAccountManager$shouldShowAutoPopup$1) r0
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
            com.transsion.baselib.kids.KidsAccountManager$shouldShowAutoPopup$1 r0 = new com.transsion.baselib.kids.KidsAccountManager$shouldShowAutoPopup$1
            r0.<init>(r10, r11)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r11 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            java.lang.String r7 = "USER_CONSUME_EDUCATION"
            r8 = 0
            r9 = 1
            if (r1 == 0) goto L_0x0039
            if (r1 != r9) goto L_0x0031
            kotlin.ResultKt.b(r11)     // Catch:{ Exception -> 0x002e }
            goto L_0x007b
        L_0x002e:
            r11 = move-exception
            goto L_0x00cf
        L_0x0031:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0039:
            kotlin.ResultKt.b(r11)
            bh.b$a r11 = bh.b.f21719a     // Catch:{ Exception -> 0x002e }
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch:{ Exception -> 0x002e }
            r1.<init>()     // Catch:{ Exception -> 0x002e }
            com.transsion.baselib.kids.ConsumeJudgeRequest r2 = new com.transsion.baselib.kids.ConsumeJudgeRequest     // Catch:{ Exception -> 0x002e }
            java.util.List r3 = kotlin.collections.CollectionsKt.e(r7)     // Catch:{ Exception -> 0x002e }
            r2.<init>(r3)     // Catch:{ Exception -> 0x002e }
            java.lang.String r1 = r1.toJson((java.lang.Object) r2)     // Catch:{ Exception -> 0x002e }
            java.lang.String r2 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)     // Catch:{ Exception -> 0x002e }
            okhttp3.RequestBody r3 = r11.a(r1)     // Catch:{ Exception -> 0x002e }
            if (r3 != 0) goto L_0x0060
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.a(r8)     // Catch:{ Exception -> 0x002e }
            return r11
        L_0x0060:
            zg.c$a r11 = zg.c.f2522e     // Catch:{ Exception -> 0x002e }
            zg.c r11 = r11.a()     // Catch:{ Exception -> 0x002e }
            java.lang.Class<com.transsion.baselib.kids.a> r1 = com.transsion.baselib.kids.a.class
            java.lang.Object r11 = r11.h(r1)     // Catch:{ Exception -> 0x002e }
            r1 = r11
            com.transsion.baselib.kids.a r1 = (com.transsion.baselib.kids.a) r1     // Catch:{ Exception -> 0x002e }
            r4.label = r9     // Catch:{ Exception -> 0x002e }
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r11 = com.transsion.baselib.kids.a.C0668a.a(r1, r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x002e }
            if (r11 != r0) goto L_0x007b
            return r0
        L_0x007b:
            com.transsion.baselib.kids.ConsumeJudgeResponse r11 = (com.transsion.baselib.kids.ConsumeJudgeResponse) r11     // Catch:{ Exception -> 0x002e }
            java.util.List r11 = r11.getList()     // Catch:{ Exception -> 0x002e }
            if (r11 == 0) goto L_0x00b1
            java.lang.Iterable r11 = (java.lang.Iterable) r11     // Catch:{ Exception -> 0x002e }
            java.util.Iterator r11 = r11.iterator()     // Catch:{ Exception -> 0x002e }
        L_0x0089:
            boolean r0 = r11.hasNext()     // Catch:{ Exception -> 0x002e }
            if (r0 == 0) goto L_0x00a1
            java.lang.Object r0 = r11.next()     // Catch:{ Exception -> 0x002e }
            r1 = r0
            com.transsion.baselib.kids.ConsumeJudgeItem r1 = (com.transsion.baselib.kids.ConsumeJudgeItem) r1     // Catch:{ Exception -> 0x002e }
            java.lang.String r1 = r1.getConsumeType()     // Catch:{ Exception -> 0x002e }
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r7)     // Catch:{ Exception -> 0x002e }
            if (r1 == 0) goto L_0x0089
            goto L_0x00a2
        L_0x00a1:
            r0 = 0
        L_0x00a2:
            com.transsion.baselib.kids.ConsumeJudgeItem r0 = (com.transsion.baselib.kids.ConsumeJudgeItem) r0     // Catch:{ Exception -> 0x002e }
            if (r0 == 0) goto L_0x00b1
            java.lang.Boolean r11 = r0.isConsume()     // Catch:{ Exception -> 0x002e }
            if (r11 == 0) goto L_0x00b1
            boolean r11 = r11.booleanValue()     // Catch:{ Exception -> 0x002e }
            goto L_0x00b2
        L_0x00b1:
            r11 = r8
        L_0x00b2:
            lg.a$a r0 = lg.a.f27369a     // Catch:{ Exception -> 0x002e }
            java.lang.String r1 = "KidsAccountManager"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002e }
            r2.<init>()     // Catch:{ Exception -> 0x002e }
            java.lang.String r3 = "shouldShowAutoPopup response result: "
            r2.append(r3)     // Catch:{ Exception -> 0x002e }
            r2.append(r11)     // Catch:{ Exception -> 0x002e }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002e }
            r4 = 4
            r5 = 0
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)     // Catch:{ Exception -> 0x002e }
            r8 = r11
            goto L_0x00eb
        L_0x00cf:
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r11 = r11.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "shouldShowAutoPopup error: "
            r1.append(r2)
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            java.lang.String r1 = "KidsAccountManager"
            r0.i(r1, r11, r9)
        L_0x00eb:
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.a(r8)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.kids.KidsAccountManager.o(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void p(String str) {
        Intrinsics.h(str, "pinHash");
        KidsProfile f11 = f();
        if (f11 != null) {
            b.f1681a.b().v("kids_profile", f52539b.toJson((Object) KidsProfile.copy$default(f11, (String) null, (String) null, 0, (Integer) null, (String) null, str, (String) null, (List) null, (Integer) null, 479, (Object) null)));
        }
    }

    public final boolean q(String str) {
        Intrinsics.h(str, "inputPin");
        KidsProfile f11 = f();
        if (f11 == null) {
            return false;
        }
        return Intrinsics.c(f11.getPinHash(), str);
    }
}
