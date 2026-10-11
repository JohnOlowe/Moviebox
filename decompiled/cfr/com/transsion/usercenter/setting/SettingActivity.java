/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import ak.x;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.laboratory.LaboratoryActivity;
import com.transsion.usercenter.profile.ProfileViewModel;
import com.transsion.usercenter.profile.bean.FissionState;
import com.transsion.usercenter.profile.bean.ProfileInfo;
import com.transsion.usercenter.setting.SettingAboutUsActivity;
import com.transsion.usercenter.setting.SettingActivity$a;
import com.transsion.usercenter.setting.SettingActivity$b;
import com.transsion.usercenter.setting.SettingActivity$c;
import com.transsion.usercenter.setting.SettingActivity$checkUpdateByUser$1;
import com.transsion.usercenter.setting.SettingActivity$clickFamilyMode$1;
import com.transsion.usercenter.setting.SettingActivity$special$$inlined$viewModels$default$2;
import com.transsion.usercenter.setting.SettingActivity$special$$inlined$viewModels$default$3;
import com.transsion.usercenter.setting.adapter.d;
import com.transsion.usercenter.setting.b0;
import com.transsion.usercenter.setting.bean.UserSettingType;
import com.transsion.usercenter.setting.dialog.LocaleLanguageListDialog;
import com.transsion.usercenter.setting.e;
import com.transsion.usercenter.setting.f;
import com.transsion.usercenter.setting.g;
import com.transsion.usercenter.setting.h;
import com.transsion.usercenter.setting.k;
import com.transsion.usercenter.setting.l;
import com.transsion.usercenter.setting.m;
import com.transsion.usercenter.setting.n;
import com.transsion.usercenter.setting.o;
import com.transsion.usercenter.setting.p;
import com.transsion.usercenter.setting.q;
import com.transsion.usercenter.setting.r;
import com.transsion.usercenter.setting.s;
import com.transsion.usercenter.setting.t;
import com.transsion.usercenter.setting.u;
import com.transsion.usercenterapi.UpdateResultEvent;
import com.transsion.version.update.UpdateManager;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import com.transsnet.downloader.dialog.DownloadConfirmDialog$a;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import cx.b;
import dz.a;
import dz.a$a;
import fw.h1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import uh.b$a;

public final class SettingActivity
extends BaseActivity
implements a {
    public static final SettingActivity$a t;
    private d a;
    private b0 b;
    private List c;
    private ck.h d;
    private boolean e;
    private final Lazy f;
    private boolean g;
    private boolean h;
    private final Lazy i;
    private final Lazy j;
    private final Lazy k;
    private final Lazy l;
    private final Lazy m;
    private boolean n;
    private final Lazy o;
    private final vw.b p;
    private final Lazy q;
    private final Lazy r;
    private final Lazy s;

    static {
        SettingActivity$a settingActivity$a;
        t = settingActivity$a = new SettingActivity$a(null);
    }

    public SettingActivity() {
        vw.b b9;
        Object object = new ArrayList();
        this.c = object;
        super(this);
        KClass kClass = Reflection.b(ProfileViewModel.class);
        Object object2 = new SettingActivity$special$$inlined$viewModels$default$2(this);
        SettingActivity$special$$inlined$viewModels$default$3 settingActivity$special$$inlined$viewModels$default$3 = new SettingActivity$special$$inlined$viewModels$default$3(null, this);
        Object object3 = new ViewModelLazy(kClass, (Function0)object2, (Function0)object, settingActivity$special$$inlined$viewModels$default$3);
        this.f = object3;
        this.h = true;
        object = new e();
        this.i = object = LazyKt.b((Function0)object);
        object = new m();
        this.j = object = LazyKt.b((Function0)object);
        object = new n();
        this.k = object = LazyKt.b((Function0)object);
        object = new o();
        this.l = object = LazyKt.b((Function0)object);
        object = new p(this);
        this.m = object = LazyKt.b((Function0)object);
        object = new q(this);
        this.o = object = LazyKt.b((Function0)object);
        int n8 = com.transsion.baseui.R$string.download_in_background;
        object2 = UserSettingType.DOWNLOAD_SWITCH;
        int n9 = R$color.white_6;
        Integer n10 = n9;
        object3 = b9;
        this.p = b9 = new vw.b(n8, (UserSettingType)((Object)object2), null, n10, 3, null, false, false, false, false, 996, null);
        object = new r(this);
        this.q = object = LazyKt.b((Function0)object);
        object = new s(this);
        this.r = object = LazyKt.b((Function0)object);
        object = new t();
        this.s = object = LazyKt.b((Function0)object);
    }

    private final void A0() {
        boolean bl = this.g;
        if (bl) {
            this.g = false;
            this.n = bl = com.transsnet.downloader.util.d.a.j(this);
            this.p.p(bl);
            Object object = this.p;
            this.t1((vw.b)object);
            object = new uy.a();
            FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            String string2 = uy.a.class.getName();
            String string3 = "getName(...)";
            Intrinsics.g(string2, string3);
            long l8 = 0L;
            flowEventBus.postEvent(string2, object, l8);
        }
    }

    private final void B0(UserInfo object) {
        ProfileViewModel profileViewModel = this.R0();
        object = object != null ? ((UserInfo)object).getUserId() : null;
        profileViewModel.k((String)object);
    }

    private final void C0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        SettingActivity$checkUpdateByUser$1 settingActivity$checkUpdateByUser$1 = new SettingActivity$checkUpdateByUser$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, settingActivity$checkUpdateByUser$1, 3, null);
    }

    private final void D0() {
        Object object = com.transsion.baselib.report.launch.b.a;
        MMKV mMKV = ((com.transsion.baselib.report.launch.b)object).b();
        String string2 = "k_UGC_VIDEO_AUTO_PLAY";
        boolean bl = mMKV.getBoolean(string2, false) ^ true;
        this.K0().p(bl);
        ((com.transsion.baselib.report.launch.b)object).b().putBoolean(string2, bl);
        object = this.K0();
        this.t1((vw.b)object);
    }

    private final void E0() {
        this.g = true;
        boolean bl = this.n;
        if (bl) {
            com.transsnet.downloader.util.d d9 = com.transsnet.downloader.util.d.a;
            d9.k(this);
        } else {
            com.transsnet.downloader.util.d d10 = com.transsnet.downloader.util.d.a;
            String string2 = this.getPageName();
            int n8 = 4;
            com.transsnet.downloader.util.d.m(d10, this, string2, null, n8, null);
        }
    }

    private final t1 F0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        SettingActivity$clickFamilyMode$1 settingActivity$clickFamilyMode$1 = new SettingActivity$clickFamilyMode$1(this, null);
        return kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, settingActivity$clickFamilyMode$1, 3, null);
    }

    private final void G0() {
        boolean bl;
        this.h = bl = this.h ^ true;
        Object object = this.T0();
        boolean bl2 = this.h;
        ((vw.b)object).p(bl2);
        object = com.transsion.baselib.report.launch.b.a.b();
        boolean bl3 = this.h;
        ((MMKV)object).putBoolean("k_pip_enable", bl3);
        object = this.T0();
        this.t1((vw.b)object);
    }

    private final void H0() {
        block5: {
            Object object = this.d;
            if (object == null) break block5;
            boolean bl = ((Dialog)object).isShowing();
            boolean bl2 = true;
            if (bl != bl2) break block5;
            object = this.d;
            if (object == null) break block5;
            try {
                ((ck.h)object).dismiss();
            }
            catch (Exception exception) {
                object = exception.getMessage();
                CharSequence charSequence = new StringBuilder();
                String string2 = "e ";
                charSequence.append(string2);
                charSequence.append((String)object);
                object = charSequence.toString();
                charSequence = "error";
                Log.e((String)charSequence, (String)object);
            }
        }
    }

    private static final vw.b I0(SettingActivity object) {
        int n8 = com.transsion.baseui.R$string.family_mode;
        UserSettingType userSettingType = UserSettingType.FAMILY_MODE;
        int n9 = R$color.white_6;
        int n10 = com.transsion.baseui.R$string.family_mode_tips;
        String string2 = ((Context)object).getString(n10);
        Integer n11 = n9;
        object = new vw.b(n8, userSettingType, string2, n11, 3, null, false, false, false, false, 992, null);
        return object;
    }

    private static final vw.b J0() {
        int n8 = R$string.user_setting_invitation_code;
        UserSettingType userSettingType = UserSettingType.INVITATION;
        Integer n9 = R$color.white_6;
        vw.b b9 = new vw.b(n8, userSettingType, null, n9, 0, null, false, false, false, false, 1012, null);
        return b9;
    }

    private final vw.b K0() {
        return (vw.b)this.q.getValue();
    }

    private final vw.b L0() {
        return (vw.b)this.o.getValue();
    }

    private final vw.b M0() {
        return (vw.b)this.l.getValue();
    }

    private final String N0(long l8) {
        int n8;
        double d9 = l8;
        double d10 = 1024.0;
        long l9 = 0L;
        double d11 = 0.0;
        double d12 = (d9 /= d10) - d11;
        double d13 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
        if (d13 < 0) {
            l8 = l9;
            d9 = d11;
        }
        String string2 = " GB";
        String[] stringArray = new String[]{" KB", " MB", string2};
        for (int i8 = 0; i8 < (n8 = 3); ++i8) {
            String string3 = stringArray[i8];
            double d14 = d9 == d10 ? 0 : (d9 > d10 ? 1 : -1);
            if (d14 >= 0) {
                d9 /= d10;
                continue;
            }
            int n9 = MathKt.c(d9);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n9);
            stringBuilder.append(string3);
            return stringBuilder.toString();
        }
        int n10 = MathKt.c(d9);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n10);
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    private final vw.b O0() {
        return (vw.b)this.s.getValue();
    }

    private final ILoginApi P0() {
        return (ILoginApi)this.i.getValue();
    }

    private final vw.b Q0() {
        return (vw.b)this.j.getValue();
    }

    private final ProfileViewModel R0() {
        return (ProfileViewModel)this.f.getValue();
    }

    private final DownloadConfirmDialog S0() {
        return (DownloadConfirmDialog)this.m.getValue();
    }

    private final vw.b T0() {
        return (vw.b)this.r.getValue();
    }

    private final vw.b U0() {
        return (vw.b)this.k.getValue();
    }

    private final void W0() {
        Navigator.x(TheRouter.c("/profile/setting_privacy_data"), this, null, 2, null);
    }

    private final void X0() {
        Navigator.x(TheRouter.c("/profile/watch_option"), this, null, 2, null);
    }

    private static final vw.b Y0() {
        int n8 = R$string.privacy_settings;
        UserSettingType userSettingType = UserSettingType.PRIVACY_DATA_SETTING;
        Integer n9 = R$drawable.bg_radius_bottom_6_color_white_6p;
        vw.b b9 = new vw.b(n8, userSettingType, null, n9, 0, null, false, false, false, false, 1012, null);
        return b9;
    }

    private final void Z0() {
        boolean bl = com.transsion.baselib.report.launch.b.a.b().getBoolean("k_UGC_VIDEO_AUTO_PLAY", false);
        this.K0().p(bl);
    }

    private final void a1() {
        boolean bl;
        this.n = bl = com.transsnet.downloader.util.d.a.j(this);
        this.p.p(bl);
    }

    private final void b1() {
        CharSequence charSequence = new StringBuilder();
        Object object = com.blankj.utilcode.util.c.h();
        int n8 = com.blankj.utilcode.util.c.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append("-");
        stringBuilder.append(n8);
        object = stringBuilder.toString();
        charSequence.append((String)object);
        object = this.P0();
        n8 = 0;
        CharSequence charSequence2 = null;
        object = object != null && (object = object.i()) != null ? ((UserInfo)object).getUserId() : null;
        stringBuilder = new StringBuilder();
        String string2 = " | ";
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        charSequence.append((String)object);
        object = Build.VERSION.RELEASE;
        stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        charSequence.append((String)object);
        object = Build.MODEL;
        stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        charSequence.append((String)object);
        object = nh.m.a.c();
        if (object != null) {
            charSequence2 = ((Enum)object).name();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append((String)charSequence2);
        object = ((StringBuilder)object).toString();
        charSequence.append((String)object);
        object = com.transsion.transfer.wifi.util.c.a;
        charSequence2 = ((com.transsion.transfer.wifi.util.c)object).c(this);
        stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append((String)charSequence2);
        charSequence2 = stringBuilder.toString();
        charSequence.append((String)charSequence2);
        object = ((com.transsion.transfer.wifi.util.c)object).b();
        charSequence2 = new StringBuilder();
        ((StringBuilder)charSequence2).append(string2);
        ((StringBuilder)charSequence2).append((String)object);
        object = ((StringBuilder)charSequence2).toString();
        charSequence.append((String)object);
        object = ((h1)this.getMViewBinding()).c;
        charSequence = charSequence.toString();
        ((TextView)object).setText(charSequence);
    }

    private final void c1() {
        Object object = com.transsion.baselib.report.launch.b.a;
        Object object2 = ((com.transsion.baselib.report.launch.b)object).b();
        Object object3 = "k_is_family_mode_badge";
        boolean bl = ((MMKV)object2).getBoolean((String)object3, true);
        this.L0().o(bl);
        Map map2 = null;
        if (bl) {
            ((com.transsion.baselib.report.launch.b)object).b().putBoolean((String)object3, false);
            object2 = new b();
            object3 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            String string2 = b.class.getName();
            String string3 = "getName(...)";
            Intrinsics.g(string2, string3);
            long l8 = 0L;
            ((FlowEventBus)object3).postEvent(string2, object2, l8);
        }
        object2 = this.L0();
        boolean bl2 = ((com.transsion.baselib.report.launch.b)object).b().getBoolean("k_is_family_mode", false);
        ((vw.b)object2).p(bl2);
        object = hj.i.a;
        object2 = this.getPageName();
        map2 = MapsKt.f(TuplesKt.a("opt_type", "family_mode_switch"));
        ((hj.i)object).D((String)object2, map2);
    }

    private final void d1() {
        boolean bl;
        this.h = bl = com.transsion.baselib.report.launch.b.a.b().getBoolean("k_pip_enable", true);
        vw.b b9 = this.T0();
        boolean bl2 = this.h;
        b9.p(bl2);
    }

    public static /* synthetic */ Unit e0(SettingActivity settingActivity, String string2) {
        return SettingActivity.j1(settingActivity, string2);
    }

    private static final void e1(SettingActivity settingActivity, View object) {
        object = settingActivity.P0();
        if (object != null) {
            object.j(settingActivity);
        }
    }

    public static /* synthetic */ void f0(SettingActivity settingActivity, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SettingActivity.g1(settingActivity, baseQuickAdapter, view, n8);
    }

    private static final Unit f1(SettingActivity object, UpdateResultEvent object2) {
        Object object3 = "it";
        Intrinsics.h(object2, (String)object3);
        boolean n8 = ((UpdateResultEvent)object2).getHasUpdate();
        if (n8) {
            block4: {
                boolean bl;
                object2 = ((Iterable)((SettingActivity)object).c).iterator();
                while (bl = object2.hasNext()) {
                    UserSettingType userSettingType;
                    object3 = object2.next();
                    Object object4 = object3;
                    object4 = ((vw.b)object3).j();
                    if (object4 != (userSettingType = UserSettingType.UPDATE)) continue;
                    break block4;
                }
                bl = false;
                object3 = null;
            }
            object3 = (vw.b)object3;
            if (object3 != null) {
                int n9 = R$string.text_diff_new_version_ready;
                object2 = ((Context)object).getString(n9);
                ((vw.b)object3).q((String)object2);
            }
            if ((object = ((SettingActivity)object).a) != null) {
                boolean bl = false;
                object2 = null;
                ((RecyclerView$Adapter)object).notifyItemChanged(0);
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ vw.b g0() {
        return SettingActivity.Y0();
    }

    private static final void g1(SettingActivity object, BaseQuickAdapter object2, View object3, int n8) {
        Object object4;
        Intrinsics.h(object2, "adapter");
        String string2 = "<unused var>";
        Intrinsics.h(object3, string2);
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        boolean bl = object2 instanceof vw.b;
        if (!bl) {
            return;
        }
        if ((object2 = ((vw.b)object2).j()) == null) {
            object4 = -1;
        } else {
            object3 = SettingActivity$b.a;
            object4 = ((Enum)object2).ordinal();
            object4 = object3[object4];
        }
        object3 = "/web/web";
        String string3 = "https://h5-static.aoneroom.com/spa/html/moviebox-privacy-policy.html";
        string2 = "url";
        int n9 = 2;
        switch (object4) {
            default: {
                break;
            }
            case 15: {
                ((SettingActivity)object).W0();
                break;
            }
            case 14: {
                ((SettingActivity)object).X0();
                break;
            }
            case 13: {
                ((SettingActivity)object).D0();
                break;
            }
            case 12: {
                ((SettingActivity)object).G0();
                break;
            }
            case 11: {
                ((SettingActivity)object).E0();
                break;
            }
            case 10: {
                ((SettingActivity)object).F0();
                break;
            }
            case 9: {
                object2 = TheRouter.c("/profile/setting_notice");
                Navigator.x((Navigator)object2, (Context)object, null, n9, null);
                break;
            }
            case 8: {
                object3 = LaboratoryActivity.class;
                object2 = new Intent((Context)object, (Class<?>)object3);
                ((Context)object).startActivity((Intent)object2);
                break;
            }
            case 7: {
                object2 = TheRouter.c("/fission/invitation_code");
                Navigator navigator = ((Navigator)object2).K(string2, string3);
                int n10 = 4;
                int n11 = 4097;
                Navigator.w(navigator, (Context)object, n11, null, n10, null);
                break;
            }
            case 6: {
                ((SettingActivity)object).q1();
                break;
            }
            case 5: {
                ((SettingActivity)object).r1();
                break;
            }
            case 4: {
                object2 = TheRouter.c((String)object3);
                object3 = "https://h5-static.aoneroom.com/spa/html/moviebox-terms-of-use.html";
                object2 = ((Navigator)object2).K(string2, (String)object3);
                Navigator.x((Navigator)object2, (Context)object, null, n9, null);
                break;
            }
            case 3: {
                object2 = TheRouter.c((String)object3).K(string2, string3);
                Navigator.x((Navigator)object2, (Context)object, null, n9, null);
                break;
            }
            case 2: {
                object3 = SettingAboutUsActivity.class;
                object2 = new Intent((Context)object, (Class<?>)object3);
                ((Context)object).startActivity((Intent)object2);
                break;
            }
            case 1: {
                object2 = nh.m.a;
                object4 = ((nh.m)object2).e();
                if (object4 == 0) {
                    object = uh.b.a;
                    object4 = R$string.base_net_err;
                    ((b$a)object).d((int)object4);
                    return;
                }
                ((SettingActivity)object).showLoading();
                super.C0();
            }
        }
    }

    public static /* synthetic */ Unit h0(Boolean bl) {
        return SettingActivity.k1(bl);
    }

    private final void h1() {
        Object object = new v0(this);
        object = (b0)((v0)object).a(b0.class);
        Object object2 = ((b0)object).f();
        Object object3 = new u(this);
        SettingActivity$c settingActivity$c = new SettingActivity$c((Function1)object3);
        ((LiveData)object2).j(this, settingActivity$c);
        object2 = ((b0)object).g();
        object3 = new f(this);
        settingActivity$c = new SettingActivity$c((Function1)object3);
        ((LiveData)object2).j(this, settingActivity$c);
        object2 = ((b0)object).h();
        object3 = new g();
        settingActivity$c = new SettingActivity$c((Function1)object3);
        ((LiveData)object2).j(this, settingActivity$c);
        this.b = object;
        object = this.R0().p();
        object2 = new h(this);
        object3 = new SettingActivity$c((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
    }

    public static /* synthetic */ Unit i0(SettingActivity settingActivity, boolean bl) {
        return SettingActivity.s1(settingActivity, bl);
    }

    private static final Unit i1(SettingActivity object, Long object2) {
        Object object3 = ((SettingActivity)object).c;
        int n8 = 1;
        object3 = (vw.b)object3.get(n8);
        Intrinsics.e(object2);
        long l8 = (Long)object2;
        object2 = ((SettingActivity)object).N0(l8);
        ((vw.b)object3).m((String)object2);
        object2 = null;
        ((vw.b)object3).n(false);
        object = ((SettingActivity)object).a;
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyItemChanged(n8);
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void initData() {
        int n8;
        Object object;
        vw.b b9;
        SettingActivity settingActivity = this;
        Object object2 = this.c;
        int n9 = R$string.user_setting_title_app;
        int n10 = 0;
        UserSettingType userSettingType = null;
        Object object3 = null;
        boolean bl = false;
        Object object4 = b9;
        b9 = new vw.b(n9, null, null, null, 2, null, false, false, false, false, 1006, null);
        object2.add(b9);
        object2 = this.c;
        n9 = R$string.notifications;
        UserSettingType userSettingType2 = UserSettingType.NOTIFICATION;
        int n11 = R$drawable.bg_radius_top_6_color_white_6p;
        Integer n12 = n11;
        int n13 = 0;
        Integer n14 = null;
        object4 = b9;
        b9 = new vw.b(n9, userSettingType2, null, n12, 0, null, false, false, false, false, 756, null);
        object2.add(b9);
        object2 = this.c;
        n9 = R$string.language;
        UserSettingType userSettingType3 = UserSettingType.LANGUAGE;
        n12 = R$color.white_6;
        int n15 = 1012;
        object4 = b9;
        b9 = new vw.b(n9, userSettingType3, null, n12, 0, null, false, false, false, false, n15, null);
        object2.add(b9);
        object2 = ak.g.a;
        n11 = ((ak.g)object2).b() ? 1 : 0;
        if (n11 != 0) {
            object4 = this.c;
            object = this.K0();
            object4.add(object);
        }
        if ((n8 = ((ak.g)object2).b()) == 0) {
            object2 = settingActivity.c;
            n9 = com.transsion.baseui.R$string.watch_options;
            UserSettingType userSettingType4 = UserSettingType.WATCH_OPTION;
            object4 = ak.t.a;
            n11 = ((ak.t)object4).b() ? 1 : 0;
            if (n11 != 0) {
                n11 = com.transsion.baseui.R$string.streaming_txt;
                object4 = settingActivity.getString(n11);
            } else {
                n11 = R$string.feedback_download;
                object4 = settingActivity.getString(n11);
            }
            object3 = object4;
            n11 = R$color.white_6;
            n12 = n11;
            n15 = 980;
            userSettingType = null;
            n13 = 0;
            n14 = null;
            bl = false;
            object4 = b9;
            b9 = new vw.b(n9, userSettingType4, null, n12, 0, (String)object3, false, false, false, false, n15, null);
            object2.add(b9);
        }
        object2 = settingActivity.c;
        object4 = this.L0();
        object2.add(object4);
        object2 = settingActivity.c;
        object4 = settingActivity.p;
        object2.add(object4);
        object2 = settingActivity.c;
        object4 = this.T0();
        object2.add(object4);
        object2 = settingActivity.c;
        object4 = this.O0();
        object2.add(object4);
        object2 = settingActivity.c;
        n9 = R$string.user_setting_title_more;
        n15 = 1006;
        n10 = 0;
        userSettingType = null;
        n12 = null;
        n13 = 2;
        object3 = null;
        bl = false;
        object4 = b9;
        b9 = new vw.b(n9, null, null, null, n13, null, false, false, false, false, n15, null);
        object2.add(b9);
        object2 = settingActivity.c;
        n9 = R$string.user_setting_update;
        UserSettingType userSettingType5 = UserSettingType.UPDATE;
        object4 = UpdateManager.f.a();
        n11 = ((UpdateManager)object4).g() ? 1 : 0;
        if (n11 != 0) {
            n11 = R$string.text_diff_new_version_ready;
            object4 = settingActivity.getString(n11);
        } else {
            object4 = "";
        }
        object3 = object4;
        n11 = R$drawable.bg_radius_top_6_color_white_6p;
        n12 = n11;
        n15 = 660;
        userSettingType = null;
        n13 = 0;
        n14 = null;
        bl = true;
        object4 = b9;
        b9 = new vw.b(n9, userSettingType5, null, n12, 0, (String)object3, bl, false, false, false, n15, null);
        object2.add(b9);
        object2 = this.getIntent();
        object4 = "fissionState";
        object2 = (FissionState)((Intent)object2).getSerializableExtra((String)object4);
        n11 = 1;
        if (object2 != null && (n9 = (int)(((FissionState)object2).isNew() ? 1 : 0)) == n11 && ((object2 = ((FissionState)object2).getBoundInviteCode()) == null || (n8 = object2.length()) == 0)) {
            object2 = settingActivity.c;
            object = this.M0();
            object2.add(object);
        }
        object2 = settingActivity.c;
        n10 = R$string.user_setting_About_us;
        userSettingType = UserSettingType.ABOUT_US;
        n14 = R$color.white_6;
        object = b9;
        object4 = b9;
        b9 = new vw.b(n10, userSettingType, null, n14, 0, null, false, false, false, false, 1012, null);
        object2.add(b9);
        object2 = settingActivity.c;
        n9 = R$string.login_privacy;
        UserSettingType userSettingType6 = UserSettingType.PRIVACY_POLICY;
        n12 = R$color.white_6;
        n15 = 1012;
        userSettingType = null;
        n13 = 0;
        n14 = null;
        object3 = null;
        bl = false;
        object4 = b9;
        b9 = new vw.b(n9, userSettingType6, null, n12, 0, null, false, false, false, false, n15, null);
        object2.add(b9);
        object2 = this.P0();
        n11 = 0;
        object4 = null;
        if (object2 == null || (n8 = (int)(object2.a() ? 1 : 0)) != (n9 = 1)) {
            n9 = 0;
            object = null;
        }
        object2 = settingActivity.c;
        vw.b b10 = this.U0();
        object2.add(b10);
        object2 = this.P0();
        if (object2 != null) {
            object2.g(settingActivity);
        }
        if (n9 != 0) {
            object2 = this.U0();
            object4 = R$color.white_6;
            ((vw.b)object2).l((Integer)object4);
            object2 = ((h1)this.getMViewBinding()).b;
            n11 = 8;
            ((View)object2).setVisibility(n11);
            object2 = settingActivity.c;
            object4 = this.Q0();
            object2.add(object4);
        } else {
            object2 = this.U0();
            n9 = R$drawable.bg_radius_bottom_6_color_white_6p;
            object = n9;
            ((vw.b)object2).l((Integer)object);
            object2 = ((h1)this.getMViewBinding()).b;
            ((View)object2).setVisibility(0);
        }
        object2 = settingActivity.a;
        if (object2 != null) {
            object4 = settingActivity.c;
            ((BaseQuickAdapter)object2).q1((List)object4);
        }
    }

    public static /* synthetic */ vw.b j0(SettingActivity settingActivity) {
        return SettingActivity.p1(settingActivity);
    }

    private static final Unit j1(SettingActivity settingActivity, String string2) {
        settingActivity.H0();
        return Unit.a;
    }

    public static /* synthetic */ Unit k0(SettingActivity settingActivity, Long l8) {
        return SettingActivity.i1(settingActivity, l8);
    }

    private static final Unit k1(Boolean object) {
        object = uh.b.a;
        int n8 = R$string.user_setting_clear_cache_success;
        ((b$a)object).d(n8);
        return Unit.a;
    }

    public static /* synthetic */ ILoginApi l0() {
        return SettingActivity.m1();
    }

    private static final Unit l1(SettingActivity object, ProfileInfo object2) {
        int n8;
        int n9;
        int n10;
        if (object2 != null) {
            object2 = ((ProfileInfo)object2).getFissionState();
        } else {
            n10 = 0;
            object2 = null;
        }
        Object object3 = ((SettingActivity)object).P0();
        if (object3 != null && (n9 = object3.a()) == (n8 = 1) && object2 != null && (n9 = ((FissionState)object2).isNew()) == n8 && ((object2 = ((FissionState)object2).getBoundInviteCode()) == null || (n10 = object2.length()) == 0) && (n10 = (object2 = ((SettingActivity)object).c).size()) > n8 && (n10 = (int)(Intrinsics.c(object2 = ((SettingActivity)object).c.get(n8), object3 = ((SettingActivity)object).M0()) ? 1 : 0)) == 0) {
            object2 = ((SettingActivity)object).c;
            object3 = ((SettingActivity)object).M0();
            object2.add(n8, object3);
            object = ((SettingActivity)object).a;
            if (object != null) {
                ((RecyclerView$Adapter)object).notifyItemInserted(n8);
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit m0(SettingActivity settingActivity, ProfileInfo profileInfo) {
        return SettingActivity.l1(settingActivity, profileInfo);
    }

    private static final ILoginApi m1() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ void n0(SettingActivity settingActivity, View view) {
        SettingActivity.e1(settingActivity, view);
    }

    private static final vw.b n1() {
        int n8 = R$string.logout;
        UserSettingType userSettingType = UserSettingType.LOGOUT;
        Integer n9 = R$drawable.bg_radius_bottom_6_color_white_6p;
        vw.b b9 = new vw.b(n8, userSettingType, null, n9, 0, null, false, false, false, false, 1012, null);
        return b9;
    }

    public static /* synthetic */ Unit o0(SettingActivity settingActivity, UpdateResultEvent updateResultEvent) {
        return SettingActivity.f1(settingActivity, updateResultEvent);
    }

    private static final DownloadConfirmDialog o1(SettingActivity settingActivity) {
        DownloadConfirmDialog$a downloadConfirmDialog$a = DownloadConfirmDialog.i;
        int n8 = R$string.logout_tips;
        String string2 = settingActivity.getString(n8);
        return DownloadConfirmDialog$a.b(downloadConfirmDialog$a, null, null, string2, null, 11, null);
    }

    public static /* synthetic */ vw.b p0() {
        return SettingActivity.n1();
    }

    private static final vw.b p1(SettingActivity settingActivity) {
        int n8 = R$string.auto_activate_miniplayer;
        int n9 = R$string.auto_activate_miniplayer_tips;
        String string2 = settingActivity.getString(n9);
        UserSettingType userSettingType = UserSettingType.PIP_SWITCH;
        int n10 = R$color.white_6;
        Integer n11 = n10;
        vw.b b9 = new vw.b(n8, userSettingType, string2, n11, 3, null, false, false, false, false, 992, null);
        return b9;
    }

    public static /* synthetic */ vw.b q0() {
        return SettingActivity.u1();
    }

    private final void q1() {
        LocaleLanguageListDialog localeLanguageListDialog = new LocaleLanguageListDialog();
        localeLanguageListDialog.k0(this, "LocaleLanguageListDialog");
    }

    public static /* synthetic */ vw.b r0() {
        return SettingActivity.J0();
    }

    private final void r1() {
        DownloadConfirmDialog downloadConfirmDialog = this.S0();
        l l8 = new l(this);
        downloadConfirmDialog.s0(l8);
        this.S0().k0(this, "LogoutDialog");
    }

    public static /* synthetic */ DownloadConfirmDialog s0(SettingActivity settingActivity) {
        return SettingActivity.o1(settingActivity);
    }

    private static final Unit s1(SettingActivity object, boolean bl) {
        if (bl && (object = ((SettingActivity)object).P0()) != null) {
            object.d();
        }
        return Unit.a;
    }

    private final void showLoading() {
        ck.h h9 = this.d;
        if (h9 == null) {
            this.d = h9 = new ck.h(this);
        }
        if ((h9 = this.d) != null) {
            h9.show();
        }
    }

    public static /* synthetic */ vw.b t0(SettingActivity settingActivity) {
        return SettingActivity.I0(settingActivity);
    }

    private final void t1(vw.b b9) {
        int n8;
        Object object = this.c;
        int n9 = object.indexOf(b9);
        if (n9 != (n8 = -1) && (object = this.a) != null) {
            String string2 = "switch";
            ((RecyclerView$Adapter)object).notifyItemChanged(n9, string2);
        }
    }

    public static /* synthetic */ vw.b u0(SettingActivity settingActivity) {
        return SettingActivity.z0(settingActivity);
    }

    private static final vw.b u1() {
        int n8 = R$string.login_user_agreement;
        UserSettingType userSettingType = UserSettingType.USER_AGREEMENT;
        Integer n9 = R$drawable.bg_radius_bottom_6_color_white_6p;
        vw.b b9 = new vw.b(n8, userSettingType, null, n9, 0, null, false, false, false, false, 1012, null);
        return b9;
    }

    public static final /* synthetic */ void v0(SettingActivity settingActivity) {
        settingActivity.H0();
    }

    public static final /* synthetic */ vw.b w0(SettingActivity settingActivity) {
        return settingActivity.L0();
    }

    public static final /* synthetic */ void x0(SettingActivity settingActivity) {
        settingActivity.showLoading();
    }

    public static final /* synthetic */ void y0(SettingActivity settingActivity, vw.b b9) {
        settingActivity.t1(b9);
    }

    private static final vw.b z0(SettingActivity settingActivity) {
        int n8 = R$string.autoplay;
        int n9 = R$string.autoplay_tips;
        String string2 = settingActivity.getString(n9);
        UserSettingType userSettingType = UserSettingType.AUTOPLAY;
        int n10 = R$color.white_6;
        Integer n11 = n10;
        vw.b b9 = new vw.b(n8, userSettingType, string2, n11, 3, null, false, false, false, false, 992, null);
        return b9;
    }

    public h1 V0() {
        h1 h12 = h1.c(this.getLayoutInflater());
        Intrinsics.g(h12, "inflate(...)");
        return h12;
    }

    public String getPageName() {
        return "setting";
    }

    public final void initView() {
        Object object = ((h1)this.getMViewBinding()).e;
        Intrinsics.g(object, "toolBar");
        jg.c.e((View)object);
        this.b1();
        int n8 = 1;
        object = new d(null, n8, null);
        Class<FlowEventBus> clazz = new Class<FlowEventBus>(this);
        ((BaseQuickAdapter)object).w1((p6.d)((Object)clazz));
        this.a = object;
        object = ((h1)this.getMViewBinding()).d;
        clazz = this.a;
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)((Object)clazz));
        clazz = new Class<FlowEventBus>((Context)this, n8, false);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)((Object)clazz));
        object = ((h1)this.getMViewBinding()).e;
        int n9 = R$string.user_setting;
        ((TitleLayout)object).setTitleText(n9);
        object = ((h1)this.getMViewBinding()).b;
        clazz = new Class<FlowEventBus>(this);
        ((View)object).setOnClickListener((View.OnClickListener)((Object)clazz));
        k k8 = new k(this);
        object = AppScopeVMlProvider.INSTANCE;
        clazz = FlowEventBus.class;
        Object object2 = object = ((AppScopeVMlProvider)object).getApplicationScopeViewModel(clazz);
        object2 = (FlowEventBus)object;
        String string2 = UpdateResultEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object2).observeEvent(this, string2, lifecycle$State, a22, false, k8);
        this.a1();
        this.d1();
        this.c1();
        object = ak.g.a;
        boolean bl = ((ak.g)object).b();
        if (bl) {
            this.Z0();
        }
    }

    public boolean isStatusDark() {
        x x8;
        boolean bl = this.e;
        boolean bl2 = false;
        if (bl && !(bl = (x8 = x.a).a())) {
            bl2 = true;
        }
        return bl2;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onActivityResult(int n8, int n9, Intent intent) {
        super.onActivityResult(n8, n9, intent);
        int n10 = 4097;
        if (n8 == n10 && n9 == (n8 = -1)) {
            List list2 = this.c;
            Object object = this.M0();
            n8 = list2.indexOf(object);
            if (n8 >= 0) {
                object = this.c;
                object.remove(n8);
            }
            if ((object = this.a) != null) {
                ((RecyclerView$Adapter)object).notifyItemRemoved(n8);
            }
        }
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.initView();
        this.initData();
        this.h1();
    }

    protected void onDestroy() {
        super.onDestroy();
        ILoginApi iLoginApi = this.P0();
        if (iLoginApi != null) {
            iLoginApi.p(this);
        }
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        Object object = ((h1)this.getMViewBinding()).b;
        int n8 = 8;
        ((View)object).setVisibility(n8);
        object = this.a;
        if (object != null) {
            vw.b b9 = this.Q0();
            ((BaseQuickAdapter)object).p(b9);
        }
        this.B0(userInfo);
    }

    public void onLogout() {
        ((h1)this.getMViewBinding()).b.setVisibility(0);
        Object object = this.c;
        vw.b b9 = this.Q0();
        object.remove(b9);
        object = this.c;
        b9 = this.M0();
        object.remove(b9);
        object = this.a;
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
        this.onBackPressed();
    }

    public void onResume() {
        super.onResume();
        this.A0();
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a$a.c(this, userInfo);
    }
}

