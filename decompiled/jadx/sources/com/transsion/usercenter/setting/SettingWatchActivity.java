package com.transsion.usercenter.setting;

import ak.t;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baselib.report.l;
import com.transsion.baselib.utils.PlayMode;
import com.transsion.baseui.activity.BaseActivity;
import fw.l1;
import jg.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0005R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/transsion/usercenter/setting/SettingWatchActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/l1;", "Lcom/tn/lib/widget/dialog/TRDialogListener;", "<init>", "()V", "", "isStream", "", "updateMode", "(Z)V", "restartApp", "editTipsDialog", "getViewBinding", "()Lfw/l1;", "isStatusDark", "()Z", "isTranslucent", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "Lcom/tn/lib/widget/dialog/TRDialog;", "dialog", "onLeftButtonClick", "(Lcom/tn/lib/widget/dialog/TRDialog;)V", "onRightButtonClick", "onBackPressed", "isStreamMode", "Z", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SettingWatchActivity extends BaseActivity<l1> implements TRDialogListener {
    private final boolean isStreamMode = t.f50110a.b();

    private final void editTipsDialog() {
        try {
            TRDialog.a aVar = new TRDialog.a();
            String string = getString(R$string.back_edit_tips);
            Intrinsics.g(string, "getString(...)");
            TRDialog.a g11 = aVar.g(string);
            String string2 = getString(com.transsion.usercenter.R$string.profile_back_edit_yes);
            Intrinsics.g(string2, "getString(...)");
            TRDialog.a e11 = g11.e(string2);
            String string3 = getString(com.transsion.usercenter.R$string.profile_back_edit_no);
            Intrinsics.g(string3, "getString(...)");
            e11.j(string3).d(b.getColor(this, R$color.text_01)).i(b.getColor(this, R$color.text_01)).h(R$drawable.libui_sub_btn2_normal).c(R$drawable.libui_sub_btn2_normal).f(this).a().c0(this, "edit_tips");
        } catch (Exception unused) {
            finish();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initView$lambda$0(SettingWatchActivity settingWatchActivity, View view) {
        Intrinsics.h(view, "it");
        settingWatchActivity.updateMode(true);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initView$lambda$1(SettingWatchActivity settingWatchActivity, View view) {
        Intrinsics.h(view, "it");
        settingWatchActivity.updateMode(false);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initView$lambda$2(SettingWatchActivity settingWatchActivity, View view) {
        Intrinsics.h(view, "it");
        settingWatchActivity.restartApp();
        return Unit.f74408a;
    }

    private final void restartApp() {
        PlayMode playMode;
        t tVar = t.f50110a;
        if (((l1) getMViewBinding()).f73389g.isSelected()) {
            playMode = PlayMode.STREAM;
        } else {
            playMode = PlayMode.DOWNLOAD;
        }
        tVar.c(playMode);
        l.f1671a.l();
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(ASTNode.DEOP);
        }
        startActivity(launchIntentForPackage);
        Process.killProcess(Process.myPid());
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    private final void updateMode(boolean z10) {
        float f11;
        boolean z11;
        AppCompatTextView appCompatTextView = ((l1) getMViewBinding()).f73388f;
        if (z10 == this.isStreamMode) {
            f11 = 0.5f;
        } else {
            f11 = 1.0f;
        }
        appCompatTextView.setAlpha(f11);
        AppCompatTextView appCompatTextView2 = ((l1) getMViewBinding()).f73388f;
        if (z10 != this.isStreamMode) {
            z11 = true;
        } else {
            z11 = false;
        }
        appCompatTextView2.setEnabled(z11);
        ((l1) getMViewBinding()).f73389g.setSelected(z10);
        ((l1) getMViewBinding()).f73385c.setSelected(!z10);
    }

    public void initView(Bundle bundle) {
        super.initView(bundle);
        TitleLayout titleLayout = ((l1) getMViewBinding()).f73392j;
        Intrinsics.g(titleLayout, "titleLayout");
        c.e(titleLayout);
        ((l1) getMViewBinding()).f73392j.setTitleText(com.transsion.baseui.R$string.watch_options);
        AppCompatTextView appCompatTextView = ((l1) getMViewBinding()).f73391i;
        Intrinsics.g(appCompatTextView, "streamTv");
        c.c(appCompatTextView, 0, new x(this), 1, (Object) null);
        AppCompatTextView appCompatTextView2 = ((l1) getMViewBinding()).f73387e;
        Intrinsics.g(appCompatTextView2, "downloadTv");
        c.c(appCompatTextView2, 0, new y(this), 1, (Object) null);
        AppCompatTextView appCompatTextView3 = ((l1) getMViewBinding()).f73388f;
        Intrinsics.g(appCompatTextView3, "restartTV");
        c.c(appCompatTextView3, 0, new z(this), 1, (Object) null);
        updateMode(this.isStreamMode);
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void onBackPressed() {
        if (((l1) getMViewBinding()).f73389g.isSelected() == this.isStreamMode) {
            super.onBackPressed();
        } else {
            editTipsDialog();
        }
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
        finish();
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public l1 getViewBinding() {
        l1 c11 = l1.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }
}
