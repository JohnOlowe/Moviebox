package com.transsion.baselib.report;

import ak.g;
import ak.o;
import ak.t;
import ak.u;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.transsion.baselib.report.launch.b;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.HashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class j implements hj.j {

    /* renamed from: a  reason: collision with root package name */
    private HashSet f52577a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private final String f52578b = "ext";

    /* renamed from: c  reason: collision with root package name */
    private ILoginApi f52579c;

    /* renamed from: d  reason: collision with root package name */
    private IMemberApi f52580d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f52581e = LazyKt.b(new i());

    public j() {
        this.f52577a.add(AppStartDotState.APP_START);
        this.f52577a.add("app_stop");
        this.f52577a.add("download_click");
    }

    private final IPremiumApi d() {
        return (IPremiumApi) this.f52581e.getValue();
    }

    /* access modifiers changed from: private */
    public static final IPremiumApi e() {
        return (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
    }

    public Bundle a(String str, Bundle bundle) {
        boolean z10;
        String m11;
        MemberDetail b11;
        boolean z11;
        String str2;
        Integer daysLeft;
        UserInfo i11;
        Intrinsics.h(str, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.h(bundle, "bundle");
        bundle.putString("play_mode", String.valueOf(t.f50110a.b()));
        bundle.putString("content_mode", String.valueOf(g.f50097a.b()));
        b bVar = b.f1681a;
        int i12 = 0;
        bundle.putString("family_mode", String.valueOf(bVar.b().getBoolean("k_is_family_mode", false)));
        o oVar = o.f50104a;
        bundle.putString("kids_mode", String.valueOf(oVar.i()));
        String d11 = oVar.d();
        if (d11 == null) {
            d11 = "";
        }
        bundle.putString("kid_id", d11);
        String[] strArr = Build.SUPPORTED_64_BIT_ABIS;
        Intrinsics.g(strArr, "SUPPORTED_64_BIT_ABIS");
        if (strArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        bundle.putString("cpu_64", String.valueOf(!z10));
        u uVar = u.f50111a;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        bundle.putString("s_a_m", String.valueOf(uVar.a(a11)));
        bundle.putString("s_env", String.valueOf(bVar.b().getInt("s_env", -1)));
        String string = bVar.b().getString("build_tag", "");
        if (string == null) {
            string = "";
        }
        bundle.putString("build_tag", string);
        yg.b.f27678a.a(bundle);
        if (this.f52579c == null) {
            synchronized (this) {
                try {
                    if (this.f52579c == null) {
                        this.f52579c = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
                    }
                    Unit unit = Unit.f74408a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (this.f52580d == null) {
            synchronized (this) {
                try {
                    if (this.f52580d == null) {
                        this.f52580d = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
                    }
                    Unit unit2 = Unit.f74408a;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        ILoginApi iLoginApi = this.f52579c;
        if (!(iLoginApi == null || (i11 = iLoginApi.i()) == null)) {
            bundle.putString("myuserid", String.valueOf(i11.getUserId()));
        }
        IMemberApi iMemberApi = this.f52580d;
        if (!(iMemberApi == null || (b11 = iMemberApi.b()) == null)) {
            MemberInfo memberInfo = b11.getMemberInfo();
            if (memberInfo != null) {
                z11 = memberInfo.isActive();
            } else {
                z11 = false;
            }
            bundle.putBoolean("is_member", z11);
            MemberInfo memberInfo2 = b11.getMemberInfo();
            if (!(memberInfo2 == null || (daysLeft = memberInfo2.getDaysLeft()) == null)) {
                i12 = daysLeft.intValue();
            }
            bundle.putString("trial_days", String.valueOf(i12));
            MemberInfo memberInfo3 = b11.getMemberInfo();
            if (memberInfo3 != null) {
                str2 = memberInfo3.getExpiryDate();
            } else {
                str2 = null;
            }
            bundle.putString("expiry_date", str2);
        }
        IPremiumApi d12 = d();
        if (!(d12 == null || (m11 = d12.m()) == null)) {
            bundle.putString("membership_status", m11);
        }
        if (this.f52577a.contains(str)) {
            String string2 = bundle.getString(this.f52578b);
            String string3 = bundle.getString("net_state");
            a.f27369a.c("report", "event " + str + " netState:" + string3 + " " + string2, true);
        }
        return bundle;
    }

    public void b(String str, String str2, Map map) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.h(map, "map");
        wj.b.f64003a.d(str, str2, map);
    }

    public Pair getAccount() {
        UserInfo userInfo;
        ILoginApi iLoginApi = this.f52579c;
        if (iLoginApi != null) {
            userInfo = iLoginApi.i();
        } else {
            userInfo = null;
        }
        if (userInfo != null) {
            return new Pair(Short.valueOf((short) userInfo.getUserType()), String.valueOf(userInfo.getUserId()));
        }
        return null;
    }
}
