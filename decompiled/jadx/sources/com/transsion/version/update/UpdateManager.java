package com.transsion.version.update;

import android.app.Activity;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c;
import com.cloud.tmc.integration.event.EventConstants;
import com.transsion.push.PushConstants;
import com.transsion.upgradesdk.manager.UpgradeSdkManager;
import java.util.HashSet;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class UpdateManager {

    /* renamed from: f  reason: collision with root package name */
    public static final a f69625f = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static volatile UpdateManager f69626g;

    /* renamed from: a  reason: collision with root package name */
    private UpdateVersionRequest f69627a = new UpdateVersionRequest();

    /* renamed from: b  reason: collision with root package name */
    private final String f69628b = "TECNO";

    /* renamed from: c  reason: collision with root package name */
    private final String f69629c = "INFINIX";

    /* renamed from: d  reason: collision with root package name */
    private final String f69630d = "ITEL";

    /* renamed from: e  reason: collision with root package name */
    private final HashSet f69631e = SetsKt.g("TECNO", "INFINIX", "ITEL");

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UpdateManager a() {
            UpdateManager a11 = UpdateManager.f69626g;
            if (a11 == null) {
                synchronized (this) {
                    a11 = new UpdateManager();
                    UpdateManager.f69626g = a11;
                }
            }
            return a11;
        }

        private a() {
        }
    }

    private final boolean f() {
        d dVar = d.f69637a;
        boolean z10 = false;
        int i11 = dVar.b().getInt("key_last_installed_version_v2", 0);
        int f11 = c.f();
        if (i11 != 0 && i11 < f11) {
            z10 = true;
        }
        if (z10) {
            dVar.b().putInt("key_last_installed_version_v2", f11);
        }
        return z10;
    }

    public static /* synthetic */ Object j(UpdateManager updateManager, Activity activity, String str, String str2, String str3, boolean z10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            z10 = false;
        }
        return updateManager.i(activity, str, str2, str3, z10, continuation);
    }

    public final void c() {
        d dVar = d.f69637a;
        int i11 = dVar.b().getInt("key_last_installed_version_v2", 0);
        String string = dVar.b().getString("key_user_clicked_dialog_type", "");
        if (f() && string != null && string.length() > 0) {
            dVar.b().remove("key_user_clicked_dialog_type");
            e.f69645a.b(MapsKt.l(TuplesKt.a(EventConstants.KEY_ACTION, "update_success"), TuplesKt.a("last_version", String.valueOf(i11)), TuplesKt.a("dialog_type", string)));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d() {
        /*
            r9 = this;
            bh.a$a r0 = bh.a.f21717a
            com.tencent.mmkv.MMKV r0 = r0.c()
            if (r0 == 0) goto L_0x0012
            java.lang.String r1 = "phone_brand"
            java.lang.String r2 = android.os.Build.BRAND
            java.lang.String r0 = r0.getString(r1, r2)
            if (r0 != 0) goto L_0x0014
        L_0x0012:
            java.lang.String r0 = android.os.Build.BRAND
        L_0x0014:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            if (r1 == 0) goto L_0x001c
            return r2
        L_0x001c:
            lg.a$a r3 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "brand "
            r1.append(r4)
            r1.append(r0)
            java.lang.String r5 = r1.toString()
            r7 = 4
            r8 = 0
            java.lang.String r4 = "update"
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            kotlin.jvm.internal.Intrinsics.e(r0)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r1)
            java.lang.String r1 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            java.util.HashSet r1 = r9.f69631e
            java.util.Iterator r1 = r1.iterator()
        L_0x004b:
            boolean r3 = r1.hasNext()
            r4 = 0
            if (r3 == 0) goto L_0x0061
            java.lang.Object r3 = r1.next()
            r5 = r3
            java.lang.String r5 = (java.lang.String) r5
            r6 = 2
            boolean r4 = kotlin.text.StringsKt.W(r0, r5, r2, r6, r4)
            if (r4 == 0) goto L_0x004b
            r4 = r3
        L_0x0061:
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L_0x0066
            r2 = 1
        L_0x0066:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.version.update.UpdateManager.d():boolean");
    }

    public final void e(String str) {
        Intrinsics.h(str, PushConstants.PROVIDER_FIELD_APP_KEY);
        if (d()) {
            UpgradeSdkManager.getInstance().init(Utils.a(), str, false);
        }
    }

    public final boolean g() {
        if (d.f69637a.b().getInt("target_version_code", 0) > c.f()) {
            return true;
        }
        return false;
    }

    public final void h(String str) {
        d dVar = d.f69637a;
        dVar.b().putString("showed_target_version_name", str);
        dVar.b().putInt("update_dialog_showed_times", dVar.b().getInt("update_dialog_showed_times", 0) + 1);
        dVar.b().putLong("update_dialog_show_timestamp", System.currentTimeMillis());
        a.C0299a aVar = lg.a.f27369a;
        int i11 = dVar.b().getInt("update_dialog_showed_times", 0);
        a.C0299a.f(aVar, "update", "记录展示版本为 " + str + "已展示次数为 " + i11, false, 4, (Object) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object i(android.app.Activity r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, boolean r14, kotlin.coroutines.Continuation r15) {
        /*
            r9 = this;
            boolean r0 = r15 instanceof com.transsion.version.update.UpdateManager$startCheckUpdate$1
            if (r0 == 0) goto L_0x0014
            r0 = r15
            com.transsion.version.update.UpdateManager$startCheckUpdate$1 r0 = (com.transsion.version.update.UpdateManager$startCheckUpdate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r7 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.version.update.UpdateManager$startCheckUpdate$1 r0 = new com.transsion.version.update.UpdateManager$startCheckUpdate$1
            r0.<init>(r9, r15)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r15 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r7.label
            r8 = 1
            if (r1 == 0) goto L_0x0033
            if (r1 != r8) goto L_0x002b
            kotlin.ResultKt.b(r15)
            goto L_0x0048
        L_0x002b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0033:
            kotlin.ResultKt.b(r15)
            com.transsion.version.update.UpdateVersionRequest r1 = r9.f69627a
            if (r1 == 0) goto L_0x004b
            r7.label = r8
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            java.lang.Object r15 = r1.q(r2, r3, r4, r5, r6, r7)
            if (r15 != r0) goto L_0x0048
            return r0
        L_0x0048:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            goto L_0x004c
        L_0x004b:
            r15 = 0
        L_0x004c:
            r9.c()
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.a(r8)
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r15, r10)
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.a(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.version.update.UpdateManager.i(android.app.Activity, java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
