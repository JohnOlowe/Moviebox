/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.View;
import android.widget.TextView;
import com.tencent.mmkv.MMKV;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.laboratory.LabPwdDialog;
import com.transsion.usercenter.laboratory.LaboratoryActivity;
import com.transsion.usercenter.laboratory.MccActivity;
import com.transsion.usercenter.laboratory.developer.AdDeveloperDialog;
import com.transsion.usercenter.setting.SettingAboutUsActivity$a;
import com.transsion.usercenter.setting.SettingAboutUsActivity$b;
import com.transsion.usercenter.setting.a;
import com.transsion.usercenter.setting.b;
import com.transsion.usercenter.setting.c;
import com.transsion.usercenter.setting.d;
import fw.g1;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class SettingAboutUsActivity
extends BaseActivity {
    private final int a;
    private final int b;
    private long c;
    private int d;

    public SettingAboutUsActivity() {
        this.a = 6;
        this.b = 500;
    }

    public static /* synthetic */ void e0(SettingAboutUsActivity settingAboutUsActivity, boolean bl, View view) {
        SettingAboutUsActivity.j0(settingAboutUsActivity, bl, view);
    }

    public static /* synthetic */ void f0(SettingAboutUsActivity settingAboutUsActivity, View view) {
        SettingAboutUsActivity.l0(settingAboutUsActivity, view);
    }

    public static /* synthetic */ Unit g0(SettingAboutUsActivity settingAboutUsActivity) {
        return SettingAboutUsActivity.k0(settingAboutUsActivity);
    }

    public static /* synthetic */ Unit h0(SettingAboutUsActivity settingAboutUsActivity) {
        return SettingAboutUsActivity.m0(settingAboutUsActivity);
    }

    private final void initView() {
        Object object = ((g1)this.getMViewBinding()).c;
        int n8 = R$string.user_setting_About_us;
        Object object2 = this.getString(n8);
        CharSequence charSequence = "getString(...)";
        Intrinsics.g(object2, (String)charSequence);
        ((TitleLayout)object).setTitleText((String)object2);
        int n9 = R$string.login_sign_up_privacy;
        object = this.getString(n9);
        Intrinsics.g(object, (String)charSequence);
        n8 = R$string.login_privacy;
        object2 = this.getString(n8);
        Intrinsics.g(object2, (String)charSequence);
        int n10 = R$string.login_user_agreement;
        String string2 = this.getString(n10);
        Intrinsics.g(string2, (String)charSequence);
        charSequence = new SpannableString((CharSequence)object);
        SettingAboutUsActivity$a settingAboutUsActivity$a = new SettingAboutUsActivity$a(this);
        SettingAboutUsActivity$b settingAboutUsActivity$b = new SettingAboutUsActivity$b(this);
        int n11 = 6;
        n10 = StringsKt.o0((CharSequence)object, (String)object2, 0, false, n11, null);
        boolean bl = false;
        int n12 = -1;
        int n13 = n10 != n12 ? n10 : 0;
        n11 = 6;
        n9 = StringsKt.o0((CharSequence)object, string2, 0, false, n11, null);
        if (n9 == n12) {
            n9 = 0;
            object = null;
        }
        n8 = ((String)object2).length() + n13;
        n10 = 33;
        ((SpannableString)charSequence).setSpan(settingAboutUsActivity$a, n13, n8, n10);
        n8 = string2.length() + n9;
        ((SpannableString)charSequence).setSpan(settingAboutUsActivity$b, n9, n8, n10);
        object = ((g1)this.getMViewBinding()).d;
        ((TextView)object).setText(charSequence);
        object2 = LinkMovementMethod.getInstance();
        ((TextView)object).setMovementMethod((MovementMethod)object2);
        object = ((g1)this.getMViewBinding()).e;
        object2 = com.blankj.utilcode.util.c.h();
        ((TextView)object).setText((CharSequence)object2);
        object = com.transsion.baselib.report.launch.b.a.b();
        object2 = "lab_enter_password_time";
        long l8 = ((MMKV)object).getLong((String)object2, 0L);
        long l9 = System.currentTimeMillis() - l8;
        object = TimeUnit.DAYS;
        long l10 = 1L;
        l8 = ((TimeUnit)((Object)object)).toMillis(l10);
        n9 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (n9 < 0) {
            bl = true;
        }
        object = ((g1)this.getMViewBinding()).e;
        object2 = new a(this, bl);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = ((g1)this.getMViewBinding()).b;
        object2 = new b(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    private static final void j0(SettingAboutUsActivity settingAboutUsActivity, boolean bl, View object) {
        long l8 = System.currentTimeMillis();
        long l9 = settingAboutUsActivity.c;
        long l10 = settingAboutUsActivity.b;
        long l11 = (l9 = l8 - l9) - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 < 0) {
            l12 = settingAboutUsActivity.d + 1;
            settingAboutUsActivity.d = (int)l12;
        } else {
            l12 = 0;
            object = null;
            settingAboutUsActivity.d = 0;
        }
        settingAboutUsActivity.c = l8;
        l12 = settingAboutUsActivity.d;
        int n8 = settingAboutUsActivity.a;
        if (l12 == n8) {
            if (bl) {
                object = LaboratoryActivity.class;
                Intent intent = new Intent(settingAboutUsActivity, (Class<?>)object);
                ((Context)settingAboutUsActivity).startActivity(intent);
            } else {
                LabPwdDialog labPwdDialog = new LabPwdDialog();
                object = new c(settingAboutUsActivity);
                labPwdDialog = labPwdDialog.r0((Function0)object);
                object = "labPwd";
                labPwdDialog.k0(settingAboutUsActivity, (String)object);
            }
        }
    }

    private static final Unit k0(SettingAboutUsActivity settingAboutUsActivity) {
        Intent intent = new Intent(settingAboutUsActivity, LaboratoryActivity.class);
        ((Context)settingAboutUsActivity).startActivity(intent);
        return Unit.a;
    }

    private static final void l0(SettingAboutUsActivity settingAboutUsActivity, View object) {
        long l8 = System.currentTimeMillis();
        long l9 = settingAboutUsActivity.c;
        long l10 = settingAboutUsActivity.b;
        long l11 = (l9 = l8 - l9) - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 < 0) {
            l12 = settingAboutUsActivity.d + 1;
            settingAboutUsActivity.d = (int)l12;
        } else {
            l12 = 0;
            object = null;
            settingAboutUsActivity.d = 0;
        }
        settingAboutUsActivity.c = l8;
        l12 = settingAboutUsActivity.d;
        int n8 = settingAboutUsActivity.a;
        if (l12 == n8) {
            object = new AdDeveloperDialog();
            Object object2 = new d(settingAboutUsActivity);
            object = ((AdDeveloperDialog)object).r0((Function0)object2);
            object2 = "AdDeveloperDialog";
            ((BaseDialog)object).k0(settingAboutUsActivity, (String)object2);
        }
    }

    private static final Unit m0(SettingAboutUsActivity settingAboutUsActivity) {
        Intent intent = new Intent(settingAboutUsActivity, MccActivity.class);
        ((Context)settingAboutUsActivity).startActivity(intent);
        return Unit.a;
    }

    public g1 i0() {
        g1 g12 = g1.c(this.getLayoutInflater());
        Intrinsics.g(g12, "inflate(...)");
        return g12;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.initView();
    }

    protected void onDestroy() {
        super.onDestroy();
        this.d = 0;
    }
}

