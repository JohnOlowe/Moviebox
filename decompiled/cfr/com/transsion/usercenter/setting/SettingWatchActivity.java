/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import ak.t;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.tn.lib.widget.dialog.TRBaseDialog;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialog$a;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baselib.report.l;
import com.transsion.baselib.utils.PlayMode;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.x;
import com.transsion.usercenter.setting.y;
import com.transsion.usercenter.setting.z;
import fw.l1;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class SettingWatchActivity
extends BaseActivity
implements TRDialogListener {
    private final boolean isStreamMode;

    public SettingWatchActivity() {
        boolean bl;
        this.isStreamMode = bl = t.a.b();
    }

    public static /* synthetic */ Unit e0(SettingWatchActivity settingWatchActivity, View view) {
        return SettingWatchActivity.initView$lambda$2(settingWatchActivity, view);
    }

    private final void editTipsDialog() {
        Object object = "getString(...)";
        Object object2 = new TRDialog$a();
        int n8 = com.tn.lib.widget.R$string.back_edit_tips;
        String string2 = this.getString(n8);
        Intrinsics.g(string2, (String)object);
        object2 = ((TRDialog$a)object2).g(string2);
        n8 = R$string.profile_back_edit_yes;
        string2 = this.getString(n8);
        Intrinsics.g(string2, (String)object);
        object2 = ((TRDialog$a)object2).e(string2);
        n8 = R$string.profile_back_edit_no;
        string2 = this.getString(n8);
        Intrinsics.g(string2, (String)object);
        object = ((TRDialog$a)object2).j(string2);
        int n9 = R$color.text_01;
        n9 = b.getColor(this, n9);
        object = ((TRDialog$a)object).d(n9);
        n9 = R$color.text_01;
        n9 = b.getColor(this, n9);
        object = ((TRDialog$a)object).i(n9);
        n9 = R$drawable.libui_sub_btn2_normal;
        object = ((TRDialog$a)object).h(n9);
        n9 = R$drawable.libui_sub_btn2_normal;
        object = ((TRDialog$a)object).c(n9);
        object = ((TRDialog$a)object).f(this);
        object = ((TRDialog$a)object).a();
        object2 = "edit_tips";
        try {
            ((TRBaseDialog)object).c0(this, (String)object2);
        }
        catch (Exception exception) {
            this.finish();
        }
    }

    public static /* synthetic */ Unit f0(SettingWatchActivity settingWatchActivity, View view) {
        return SettingWatchActivity.initView$lambda$1(settingWatchActivity, view);
    }

    public static /* synthetic */ Unit g0(SettingWatchActivity settingWatchActivity, View view) {
        return SettingWatchActivity.initView$lambda$0(settingWatchActivity, view);
    }

    private static final Unit initView$lambda$0(SettingWatchActivity settingWatchActivity, View view) {
        Intrinsics.h(view, "it");
        settingWatchActivity.updateMode(true);
        return Unit.a;
    }

    private static final Unit initView$lambda$1(SettingWatchActivity settingWatchActivity, View view) {
        Intrinsics.h(view, "it");
        settingWatchActivity.updateMode(false);
        return Unit.a;
    }

    private static final Unit initView$lambda$2(SettingWatchActivity settingWatchActivity, View view) {
        Intrinsics.h(view, "it");
        settingWatchActivity.restartApp();
        return Unit.a;
    }

    private final void restartApp() {
        Object object = t.a;
        Object object2 = ((l1)this.getMViewBinding()).g;
        int n8 = object2.isSelected();
        object2 = n8 != 0 ? PlayMode.STREAM : PlayMode.DOWNLOAD;
        ((t)object).c((PlayMode)((Object)object2));
        l.a.l();
        object = ((Context)this).getPackageManager();
        object2 = ((Context)this).getPackageName();
        object = ((PackageManager)object).getLaunchIntentForPackage((String)object2);
        if (object != null) {
            n8 = 0x10000000;
            ((Intent)object).addFlags(n8);
        }
        ((Context)this).startActivity((Intent)object);
        Process.killProcess(Process.myPid());
        System.exit(0);
        object = new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        throw object;
    }

    /*
     * WARNING - void declaration
     */
    private final void updateMode(boolean bl) {
        void var3_10;
        float f9;
        View view = ((l1)this.getMViewBinding()).f;
        boolean bl2 = this.isStreamMode;
        if (bl == bl2) {
            int n8 = 0x3F000000;
            f9 = 0.5f;
        } else {
            int n9 = 1065353216;
            f9 = 1.0f;
        }
        view.setAlpha(f9);
        view = ((l1)this.getMViewBinding()).f;
        boolean bl3 = this.isStreamMode;
        boolean bl4 = true;
        float f10 = Float.MIN_VALUE;
        if (bl != bl3) {
            boolean bl5 = bl4;
            f9 = f10;
        } else {
            boolean bl6 = false;
            f9 = 0.0f;
        }
        view.setEnabled((boolean)var3_10);
        ((View)((l1)this.getMViewBinding()).g).setSelected(bl);
        view = ((l1)this.getMViewBinding()).c;
        view.setSelected(bl ^= bl4);
    }

    public l1 getViewBinding() {
        l1 l12 = l1.c(this.getLayoutInflater());
        Intrinsics.g(l12, "inflate(...)");
        return l12;
    }

    public void initView(Bundle object) {
        super.initView((Bundle)object);
        object = ((l1)this.getMViewBinding()).j;
        Intrinsics.g(object, "titleLayout");
        c.e((View)object);
        object = ((l1)this.getMViewBinding()).j;
        int n8 = com.transsion.baseui.R$string.watch_options;
        ((TitleLayout)object).setTitleText(n8);
        AppCompatTextView appCompatTextView = ((l1)this.getMViewBinding()).i;
        Intrinsics.g(appCompatTextView, "streamTv");
        Function1 function1 = new x(this);
        int n9 = 1;
        long l8 = 0L;
        c.c(appCompatTextView, l8, function1, n9, null);
        appCompatTextView = ((l1)this.getMViewBinding()).e;
        Intrinsics.g(appCompatTextView, "downloadTv");
        function1 = new y(this);
        c.c(appCompatTextView, l8, function1, n9, null);
        appCompatTextView = ((l1)this.getMViewBinding()).f;
        Intrinsics.g(appCompatTextView, "restartTV");
        function1 = new z(this);
        c.c(appCompatTextView, l8, function1, n9, null);
        boolean bl = this.isStreamMode;
        this.updateMode(bl);
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void onBackPressed() {
        boolean bl;
        AppCompatImageView appCompatImageView = ((l1)this.getMViewBinding()).g;
        boolean bl2 = appCompatImageView.isSelected();
        if (bl2 == (bl = this.isStreamMode)) {
            super.onBackPressed();
        } else {
            this.editTipsDialog();
        }
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
        this.finish();
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }
}

