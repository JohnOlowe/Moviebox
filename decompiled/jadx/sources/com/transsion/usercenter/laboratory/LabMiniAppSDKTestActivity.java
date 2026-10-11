package com.transsion.usercenter.laboratory;

import ak.k;
import android.text.Editable;
import android.view.View;
import android.widget.Toast;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.activity.BaseNewActivity;
import fw.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/transsion/usercenter/laboratory/LabMiniAppSDKTestActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lfw/d;", "<init>", "()V", "H0", "()Lfw/d;", "", "i0", "()Ljava/lang/String;", "", "o0", "p0", "n0", "s0", "retryLoadData", "i", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LabMiniAppSDKTestActivity extends BaseNewActivity<d> {

    /* renamed from: i  reason: collision with root package name */
    public static final a f68933i = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void I0(LabMiniAppSDKTestActivity labMiniAppSDKTestActivity, View view) {
        String str;
        String obj;
        Editable text = ((d) labMiniAppSDKTestActivity.getMViewBinding()).f73224c.getText();
        String str2 = "";
        if (text == null || (str = text.toString()) == null) {
            str = str2;
        }
        if (str.length() == 0) {
            Toast.makeText(labMiniAppSDKTestActivity, "appId is empty", 1).show();
            return;
        }
        b bVar = b.f1681a;
        bVar.b().putString("KEY_TEST_MIN_APP_SDK_APP_ID", str);
        Editable text2 = ((d) labMiniAppSDKTestActivity.getMViewBinding()).f73225d.getText();
        if (!(text2 == null || (obj = text2.toString()) == null)) {
            str2 = obj;
        }
        if (str2.length() > 0) {
            bVar.b().putString("KEY_TEST_MIN_APP_SDK_SCENE_ID", str);
        }
        uj.a.f63753a.c(labMiniAppSDKTestActivity, str, str2);
    }

    /* access modifiers changed from: private */
    public static final void J0(LabMiniAppSDKTestActivity labMiniAppSDKTestActivity, View view) {
        String str;
        Editable text = ((d) labMiniAppSDKTestActivity.getMViewBinding()).f73223b.getText();
        if (text == null || (str = text.toString()) == null) {
            str = "";
        }
        if (str.length() == 0) {
            Toast.makeText(labMiniAppSDKTestActivity, "deeplink is empty", 1).show();
            return;
        }
        b.f1681a.b().putString("KEY_TEST_MIN_APP_SDK_DEEPLINK", str);
        k.h(str, (String) null, 1, (Object) null);
    }

    /* renamed from: H0 */
    public d getViewBinding() {
        d c11 = d.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String i0() {
        return "";
    }

    public void o0() {
        b bVar = b.f1681a;
        String str = "";
        String string = bVar.b().getString("KEY_TEST_MIN_APP_SDK_APP_ID", str);
        if (string == null) {
            string = str;
        }
        if (string.length() > 0) {
            ((d) getMViewBinding()).f73224c.setText(string);
        }
        String string2 = bVar.b().getString("KEY_TEST_MIN_APP_SDK_SCENE_ID", str);
        if (string2 == null) {
            string2 = str;
        }
        if (string2.length() > 0) {
            ((d) getMViewBinding()).f73225d.setText(string2);
        }
        String string3 = bVar.b().getString("KEY_TEST_MIN_APP_SDK_DEEPLINK", str);
        if (string3 != null) {
            str = string3;
        }
        if (str.length() > 0) {
            ((d) getMViewBinding()).f73223b.setText(str);
        }
        ((d) getMViewBinding()).f73226e.setOnClickListener(new z(this));
        ((d) getMViewBinding()).f73227f.setOnClickListener(new a0(this));
    }

    public void n0() {
    }

    public void p0() {
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}
