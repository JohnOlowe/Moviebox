package com.transsion.usercenter.setting;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import bg.c;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.laboratory.LabPwdDialog;
import com.transsion.usercenter.laboratory.LaboratoryActivity;
import com.transsion.usercenter.laboratory.MccActivity;
import com.transsion.usercenter.laboratory.developer.AdDeveloperDialog;
import com.transsion.web.api.WebPageIdentity;
import fw.g1;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00128\u0002XD¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0002XD¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/transsion/usercenter/setting/SettingAboutUsActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/g1;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isStatusDark", "()Z", "isTranslucent", "i0", "()Lfw/g1;", "onDestroy", "", "a", "I", "CLICK_COUNT", "b", "CLICK_TIME", "", "c", "J", "lastClickTime", "d", "clickCount", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SettingAboutUsActivity extends BaseActivity<g1> {

    /* renamed from: a  reason: collision with root package name */
    private final int f69439a = 6;

    /* renamed from: b  reason: collision with root package name */
    private final int f69440b = 500;

    /* renamed from: c  reason: collision with root package name */
    private long f69441c;

    /* renamed from: d  reason: collision with root package name */
    private int f69442d;

    /* compiled from: source */
    public static final class a extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SettingAboutUsActivity f69443a;

        a(SettingAboutUsActivity settingAboutUsActivity) {
            this.f69443a = settingAboutUsActivity;
        }

        public void onClick(View view) {
            Intrinsics.h(view, "widget");
            Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", "https://h5-static.aoneroom.com/spa/html/moviebox-privacy-policy.html"), this.f69443a, (c) null, 2, (Object) null);
        }

        public void updateDrawState(TextPaint textPaint) {
            Intrinsics.h(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(androidx.core.content.b.getColor(this.f69443a, R$color.main));
            textPaint.setUnderlineText(false);
            textPaint.clearShadowLayer();
        }
    }

    /* compiled from: source */
    public static final class b extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SettingAboutUsActivity f69444a;

        b(SettingAboutUsActivity settingAboutUsActivity) {
            this.f69444a = settingAboutUsActivity;
        }

        public void onClick(View view) {
            Intrinsics.h(view, "widget");
            Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", "https://h5-static.aoneroom.com/spa/html/moviebox-terms-of-use.html"), this.f69444a, (c) null, 2, (Object) null);
        }

        public void updateDrawState(TextPaint textPaint) {
            Intrinsics.h(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(androidx.core.content.b.getColor(this.f69444a, R$color.main));
            textPaint.setUnderlineText(false);
            textPaint.clearShadowLayer();
        }
    }

    private final void initView() {
        int i11;
        TitleLayout titleLayout = ((g1) getMViewBinding()).f73289c;
        String string = getString(R$string.user_setting_About_us);
        Intrinsics.g(string, "getString(...)");
        titleLayout.setTitleText(string);
        String string2 = getString(R$string.login_sign_up_privacy);
        Intrinsics.g(string2, "getString(...)");
        String string3 = getString(R$string.login_privacy);
        Intrinsics.g(string3, "getString(...)");
        String string4 = getString(R$string.login_user_agreement);
        Intrinsics.g(string4, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        a aVar = new a(this);
        b bVar = new b(this);
        int o02 = StringsKt.o0(string2, string3, 0, false, 6, (Object) null);
        boolean z10 = false;
        if (o02 != -1) {
            i11 = o02;
        } else {
            i11 = 0;
        }
        int o03 = StringsKt.o0(string2, string4, 0, false, 6, (Object) null);
        if (o03 == -1) {
            o03 = 0;
        }
        spannableString.setSpan(aVar, i11, string3.length() + i11, 33);
        spannableString.setSpan(bVar, o03, string4.length() + o03, 33);
        AppCompatTextView appCompatTextView = ((g1) getMViewBinding()).f73290d;
        appCompatTextView.setText(spannableString);
        appCompatTextView.setMovementMethod(LinkMovementMethod.getInstance());
        ((g1) getMViewBinding()).f73291e.setText(com.blankj.utilcode.util.c.h());
        if (System.currentTimeMillis() - com.transsion.baselib.report.launch.b.f1681a.b().getLong("lab_enter_password_time", 0) < TimeUnit.DAYS.toMillis(1)) {
            z10 = true;
        }
        ((g1) getMViewBinding()).f73291e.setOnClickListener(new a(this, z10));
        ((g1) getMViewBinding()).f73288b.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void j0(SettingAboutUsActivity settingAboutUsActivity, boolean z10, View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - settingAboutUsActivity.f69441c < ((long) settingAboutUsActivity.f69440b)) {
            settingAboutUsActivity.f69442d++;
        } else {
            settingAboutUsActivity.f69442d = 0;
        }
        settingAboutUsActivity.f69441c = currentTimeMillis;
        if (settingAboutUsActivity.f69442d != settingAboutUsActivity.f69439a) {
            return;
        }
        if (z10) {
            settingAboutUsActivity.startActivity(new Intent(settingAboutUsActivity, LaboratoryActivity.class));
        } else {
            new LabPwdDialog().r0(new c(settingAboutUsActivity)).k0(settingAboutUsActivity, "labPwd");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit k0(SettingAboutUsActivity settingAboutUsActivity) {
        settingAboutUsActivity.startActivity(new Intent(settingAboutUsActivity, LaboratoryActivity.class));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void l0(SettingAboutUsActivity settingAboutUsActivity, View view) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - settingAboutUsActivity.f69441c < ((long) settingAboutUsActivity.f69440b)) {
            settingAboutUsActivity.f69442d++;
        } else {
            settingAboutUsActivity.f69442d = 0;
        }
        settingAboutUsActivity.f69441c = currentTimeMillis;
        if (settingAboutUsActivity.f69442d == settingAboutUsActivity.f69439a) {
            new AdDeveloperDialog().r0(new d(settingAboutUsActivity)).k0(settingAboutUsActivity, "AdDeveloperDialog");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit m0(SettingAboutUsActivity settingAboutUsActivity) {
        settingAboutUsActivity.startActivity(new Intent(settingAboutUsActivity, MccActivity.class));
        return Unit.f74408a;
    }

    /* renamed from: i0 */
    public g1 getViewBinding() {
        g1 c11 = g1.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        this.f69442d = 0;
    }
}
