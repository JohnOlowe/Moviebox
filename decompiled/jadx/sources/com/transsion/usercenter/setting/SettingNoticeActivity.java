package com.transsion.usercenter.setting;

import android.os.Bundle;
import android.view.View;
import com.tn.lib.view.TitleLayout;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils;
import com.transsion.usercenter.R$string;
import fw.j1;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/transsion/usercenter/setting/SettingNoticeActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/j1;", "<init>", "()V", "", "g0", "f0", "()Lfw/j1;", "", "isStatusDark", "()Z", "isTranslucent", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "a", "Z", "showNotice", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SettingNoticeActivity extends BaseActivity<j1> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f69467a = true;

    private final void g0() {
        this.f69467a = b.f1681a.b().getBoolean("k_is_show_ongoing_tool_notice", true);
        ((j1) getMViewBinding()).f73344b.setChecked(this.f69467a);
        ((j1) getMViewBinding()).f73344b.setOnClickListener(new v(this));
    }

    /* access modifiers changed from: private */
    public static final void h0(SettingNoticeActivity settingNoticeActivity, View view) {
        if (settingNoticeActivity.f69467a) {
            ToolbarNotificationUtils.f59710a.y();
            b.f1681a.b().putBoolean("k_is_show_ongoing_tool_notice", false);
        } else {
            b.f1681a.b().putBoolean("k_is_show_ongoing_tool_notice", true);
            ToolbarNotificationUtils.f59710a.G();
        }
        settingNoticeActivity.f69467a = !settingNoticeActivity.f69467a;
        ((j1) settingNoticeActivity.getMViewBinding()).f73344b.setChecked(settingNoticeActivity.f69467a);
    }

    /* renamed from: f0 */
    public j1 getViewBinding() {
        j1 c11 = j1.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(Bundle bundle) {
        super.initView(bundle);
        TitleLayout titleLayout = ((j1) getMViewBinding()).f73345c;
        Intrinsics.g(titleLayout, "toolBar");
        c.e(titleLayout);
        ((j1) getMViewBinding()).f73345c.setTitleText(R$string.user_setting);
        g0();
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }
}
