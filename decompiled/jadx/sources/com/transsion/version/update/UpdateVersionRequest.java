package com.transsion.version.update;

import android.app.Activity;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.integration.event.EventConstants;
import com.transsion.push.PushConstants;
import com.transsion.version.update.dialog.UpdateDialog;
import com.transsion.web.api.WebConstants;
import fx.h;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import zg.c;

/* compiled from: source */
public final class UpdateVersionRequest {

    /* renamed from: a  reason: collision with root package name */
    private final String f69632a = "update";

    /* renamed from: b  reason: collision with root package name */
    private n0 f69633b = o0.a(y0.b());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f69634c = LazyKt.b(new g());

    /* renamed from: d  reason: collision with root package name */
    private RemoteVersionInfo f69635d;

    private final boolean f(NoticeConfig noticeConfig) {
        int i11;
        long j11;
        String str;
        boolean z10;
        if (noticeConfig != null) {
            i11 = noticeConfig.getNotifyTimes();
        } else {
            i11 = 3;
        }
        if (noticeConfig != null) {
            j11 = (long) noticeConfig.getNotifyInterval();
        } else {
            j11 = 24;
        }
        if (noticeConfig == null || (str = noticeConfig.getUpdateVersionName()) == null) {
            str = "";
        }
        d dVar = d.f69637a;
        String string = dVar.b().getString("showed_target_version_name", "");
        boolean z11 = false;
        int i12 = dVar.b().getInt("update_dialog_showed_times", 0);
        a.C0299a aVar = a.f27369a;
        String str2 = " 已展示次数 ";
        a.C0299a.f(aVar, this.f69632a, "checkShowUpdateDialog 之前已展示版本 " + string + "   计划版本 " + str + " 已展示次数 " + i12, false, 4, (Object) null);
        if (!Intrinsics.c(string, str)) {
            dVar.b().putInt("update_dialog_showed_times", 0);
            i12 = 0;
        }
        long j12 = (long) 60;
        if (j11 * j12 * j12 * ((long) 1000) < System.currentTimeMillis() - dVar.b().getLong("update_dialog_show_timestamp", 0)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i12 < i11 && z10) {
            z11 = true;
        }
        a.C0299a.f(aVar, this.f69632a, "checkShowUpdateDialog 检查结果为 " + z11 + str2 + i12 + " 提醒次数 " + i11 + " 间隔时长为 " + j11 + " 小时 间隔时长是否合格 " + z10, false, 4, (Object) null);
        return z11;
    }

    /* access modifiers changed from: private */
    public static final a g() {
        return (a) c.f2522e.a().h(a.class);
    }

    private final boolean i() {
        d dVar = d.f69637a;
        boolean z10 = dVar.b().getBoolean("NEW_USER_FIRST_LAUNCH", true);
        if (z10) {
            dVar.b().putBoolean("NEW_USER_FIRST_LAUNCH", false);
        }
        return z10;
    }

    private final void j(String str, RemoteVersionInfo remoteVersionInfo) {
        Boolean bool;
        Boolean bool2;
        NoticeConfig noticeConfig;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(EventConstants.KEY_ACTION, "check");
        String str2 = null;
        if (remoteVersionInfo != null) {
            bool = Boolean.valueOf(remoteVersionInfo.getHasUpdate());
        } else {
            bool = null;
        }
        linkedHashMap.put("check_result", String.valueOf(bool));
        if (remoteVersionInfo != null) {
            bool2 = Boolean.valueOf(remoteVersionInfo.getForceUpdate());
        } else {
            bool2 = null;
        }
        linkedHashMap.put(PushConstants.PUSH_SERVICE_TYPE_FORCE_UPDATE, String.valueOf(bool2));
        if (!(remoteVersionInfo == null || (noticeConfig = remoteVersionInfo.getNoticeConfig()) == null)) {
            str2 = noticeConfig.getUpdateVersionName();
        }
        linkedHashMap.put("target_version_name", String.valueOf(str2));
        linkedHashMap.put(WebConstants.PAGE_FROM, str);
        e.f69645a.b(linkedHashMap);
    }

    private final void k(Activity activity, RemoteVersionInfo remoteVersionInfo, String str, boolean z10, String str2) {
        boolean z11;
        if (activity instanceof FragmentActivity) {
            UpdateDialog a11 = UpdateDialog.f69639h.a(remoteVersionInfo, z10, new i(str, remoteVersionInfo));
            if (Build.VERSION.SDK_INT >= 24) {
                z11 = ((FragmentActivity) activity).isInPictureInPictureMode();
            } else {
                z11 = false;
            }
            if (!z11) {
                FragmentActivity fragmentActivity = (FragmentActivity) activity;
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                String simpleName = UpdateDialog.class.getSimpleName();
                if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && !supportFragmentManager.T0() && !a11.isAdded() && supportFragmentManager.k0(simpleName) == null) {
                    a11.k0(activity, simpleName);
                }
            }
        } else {
            h a12 = h.f73661g.a(activity, remoteVersionInfo, z10, new j(str, remoteVersionInfo));
            if (!activity.isInPictureInPictureMode()) {
                a12.g(activity);
            }
        }
        e.f69645a.c(str, z10, "mb", str2);
    }

    static /* synthetic */ void l(UpdateVersionRequest updateVersionRequest, Activity activity, RemoteVersionInfo remoteVersionInfo, String str, boolean z10, String str2, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str2 = "";
        }
        updateVersionRequest.k(activity, remoteVersionInfo, str, z10, str2);
    }

    /* access modifiers changed from: private */
    public static final Unit m(String str, RemoteVersionInfo remoteVersionInfo, boolean z10) {
        e.f69645a.a(str, z10, "mb");
        if (z10) {
            new hx.a().a(str, Utils.a(), remoteVersionInfo);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit n(String str, RemoteVersionInfo remoteVersionInfo, boolean z10) {
        e.f69645a.a(str, z10, "mb");
        if (z10) {
            new hx.a().a(str, Utils.a(), remoteVersionInfo);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void o(Activity activity, String str, RemoteVersionInfo remoteVersionInfo, boolean z10) {
        String str2;
        if (UpdateManager.f69625f.a().d()) {
            NoticeConfig noticeConfig = remoteVersionInfo.getNoticeConfig();
            if (noticeConfig == null || (str2 = noticeConfig.getUpdateVersionName()) == null) {
                str2 = "";
            }
            gx.a.f73758a.a(str, z10, activity, str2, new h(this, activity, remoteVersionInfo, str, z10));
            return;
        }
        l(this, activity, remoteVersionInfo, str, z10, (String) null, 16, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit p(UpdateVersionRequest updateVersionRequest, Activity activity, RemoteVersionInfo remoteVersionInfo, String str, boolean z10, String str2) {
        Intrinsics.h(str2, "errorMsg");
        updateVersionRequest.k(activity, remoteVersionInfo, str, z10, str2);
        return Unit.f74408a;
    }

    public final a h() {
        return (a) this.f69634c.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0069 A[Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006e A[Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0097 A[Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b2 A[Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c9 A[ADDED_TO_REGION, Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object q(android.app.Activity r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, boolean r18, kotlin.coroutines.Continuation r19) {
        /*
            r13 = this;
            r8 = r13
            r0 = r19
            boolean r1 = r0 instanceof com.transsion.version.update.UpdateVersionRequest$startCheckUpdate$1
            if (r1 == 0) goto L_0x0016
            r1 = r0
            com.transsion.version.update.UpdateVersionRequest$startCheckUpdate$1 r1 = (com.transsion.version.update.UpdateVersionRequest$startCheckUpdate$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0016
            int r2 = r2 - r3
            r1.label = r2
            goto L_0x001b
        L_0x0016:
            com.transsion.version.update.UpdateVersionRequest$startCheckUpdate$1 r1 = new com.transsion.version.update.UpdateVersionRequest$startCheckUpdate$1
            r1.<init>(r13, r0)
        L_0x001b:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r3 = r1.label
            r9 = 0
            r10 = 1
            if (r3 == 0) goto L_0x0045
            if (r3 != r10) goto L_0x003d
            boolean r2 = r1.Z$0
            java.lang.Object r3 = r1.L$1
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r1 = r1.L$0
            android.app.Activity r1 = (android.app.Activity) r1
            kotlin.ResultKt.b(r0)     // Catch:{ Exception -> 0x003a }
            r6 = r2
            r4 = r3
            r3 = r1
            goto L_0x0065
        L_0x003a:
            r0 = move-exception
            goto L_0x0110
        L_0x003d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0045:
            kotlin.ResultKt.b(r0)
            com.transsion.version.update.a r0 = r13.h()     // Catch:{ Exception -> 0x003a }
            java.lang.String r3 = ""
            r4 = r14
            r1.L$0 = r4     // Catch:{ Exception -> 0x003a }
            r5 = r15
            r1.L$1 = r5     // Catch:{ Exception -> 0x003a }
            r6 = r18
            r1.Z$0 = r6     // Catch:{ Exception -> 0x003a }
            r1.label = r10     // Catch:{ Exception -> 0x003a }
            r7 = r16
            java.lang.Object r0 = r0.a(r7, r3, r1)     // Catch:{ Exception -> 0x003a }
            if (r0 != r2) goto L_0x0063
            return r2
        L_0x0063:
            r3 = r4
            r4 = r5
        L_0x0065:
            com.tn.lib.net.bean.BaseDto r0 = (com.tn.lib.net.bean.BaseDto) r0     // Catch:{ Exception -> 0x003a }
            if (r0 == 0) goto L_0x006e
            java.lang.String r1 = r0.getCode()     // Catch:{ Exception -> 0x003a }
            goto L_0x006f
        L_0x006e:
            r1 = 0
        L_0x006f:
            java.lang.String r2 = "0"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)     // Catch:{ Exception -> 0x003a }
            if (r1 == 0) goto L_0x0113
            java.lang.Object r1 = r0.getData()     // Catch:{ Exception -> 0x003a }
            if (r1 == 0) goto L_0x0113
            java.lang.Object r0 = r0.getData()     // Catch:{ Exception -> 0x003a }
            r5 = r0
            com.transsion.version.update.RemoteVersionInfo r5 = (com.transsion.version.update.RemoteVersionInfo) r5     // Catch:{ Exception -> 0x003a }
            r8.f69635d = r5     // Catch:{ Exception -> 0x003a }
            r13.j(r4, r5)     // Catch:{ Exception -> 0x003a }
            if (r5 == 0) goto L_0x0113
            boolean r0 = r5.getHasUpdate()     // Catch:{ Exception -> 0x003a }
            if (r0 != r10) goto L_0x0113
            com.transsion.version.update.NoticeConfig r0 = r5.getNoticeConfig()     // Catch:{ Exception -> 0x003a }
            if (r0 == 0) goto L_0x00a6
            int r0 = r0.getUpdateVersionCode()     // Catch:{ Exception -> 0x003a }
            com.transsion.version.update.d r1 = com.transsion.version.update.d.f69637a     // Catch:{ Exception -> 0x003a }
            com.tencent.mmkv.MMKV r1 = r1.b()     // Catch:{ Exception -> 0x003a }
            java.lang.String r2 = "target_version_code"
            r1.putInt(r2, r0)     // Catch:{ Exception -> 0x003a }
        L_0x00a6:
            boolean r0 = r5.getForceUpdate()     // Catch:{ Exception -> 0x003a }
            if (r0 != 0) goto L_0x00c9
            boolean r1 = r13.i()     // Catch:{ Exception -> 0x003a }
            if (r1 == 0) goto L_0x00c9
            lg.a$a r0 = lg.a.f27369a     // Catch:{ Exception -> 0x003a }
            java.lang.String r1 = r8.f69632a     // Catch:{ Exception -> 0x003a }
            java.lang.String r2 = "新用户首次启动不展示 非强制 更新弹窗"
            r3 = 4
            r4 = 0
            r5 = 0
            r14 = r0
            r15 = r1
            r16 = r2
            r17 = r5
            r18 = r3
            r19 = r4
            lg.a.C0299a.f(r14, r15, r16, r17, r18, r19)     // Catch:{ Exception -> 0x003a }
            goto L_0x010b
        L_0x00c9:
            if (r0 != 0) goto L_0x00d7
            if (r6 != 0) goto L_0x00d7
            com.transsion.version.update.NoticeConfig r0 = r5.getNoticeConfig()     // Catch:{ Exception -> 0x003a }
            boolean r0 = r13.f(r0)     // Catch:{ Exception -> 0x003a }
            if (r0 == 0) goto L_0x010b
        L_0x00d7:
            lg.a$a r0 = lg.a.f27369a     // Catch:{ Exception -> 0x003a }
            java.lang.String r1 = r8.f69632a     // Catch:{ Exception -> 0x003a }
            java.lang.String r2 = "start 展示 更新弹窗"
            r7 = 4
            r11 = 0
            r12 = 0
            r14 = r0
            r15 = r1
            r16 = r2
            r17 = r12
            r18 = r7
            r19 = r11
            lg.a.C0299a.f(r14, r15, r16, r17, r18, r19)     // Catch:{ Exception -> 0x003a }
            kotlinx.coroutines.n0 r0 = r8.f69633b     // Catch:{ Exception -> 0x003a }
            kotlinx.coroutines.a2 r11 = kotlinx.coroutines.y0.c()     // Catch:{ Exception -> 0x003a }
            com.transsion.version.update.UpdateVersionRequest$startCheckUpdate$3 r12 = new com.transsion.version.update.UpdateVersionRequest$startCheckUpdate$3     // Catch:{ Exception -> 0x003a }
            r7 = 0
            r1 = r12
            r2 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x003a }
            r1 = 2
            r2 = 0
            r3 = 0
            r14 = r0
            r15 = r11
            r16 = r3
            r17 = r12
            r18 = r1
            r19 = r2
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r14, r15, r16, r17, r18, r19)     // Catch:{ Exception -> 0x003a }
        L_0x010b:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.a(r10)     // Catch:{ Exception -> 0x003a }
            return r0
        L_0x0110:
            r0.printStackTrace()
        L_0x0113:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.a(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.version.update.UpdateVersionRequest.q(android.app.Activity, java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
