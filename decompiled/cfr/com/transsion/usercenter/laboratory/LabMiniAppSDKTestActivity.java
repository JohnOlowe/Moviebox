/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.usercenter.laboratory.LabMiniAppSDKTestActivity$a;
import com.transsion.usercenter.laboratory.a0;
import com.transsion.usercenter.laboratory.z;
import fw.d;
import kotlin.jvm.internal.Intrinsics;
import uj.a;

public final class LabMiniAppSDKTestActivity
extends BaseNewActivity {
    public static final LabMiniAppSDKTestActivity$a i;

    static {
        LabMiniAppSDKTestActivity$a labMiniAppSDKTestActivity$a;
        i = labMiniAppSDKTestActivity$a = new LabMiniAppSDKTestActivity$a(null);
    }

    public static /* synthetic */ void F0(LabMiniAppSDKTestActivity labMiniAppSDKTestActivity, View view) {
        LabMiniAppSDKTestActivity.J0(labMiniAppSDKTestActivity, view);
    }

    public static /* synthetic */ void G0(LabMiniAppSDKTestActivity labMiniAppSDKTestActivity, View view) {
        LabMiniAppSDKTestActivity.I0(labMiniAppSDKTestActivity, view);
    }

    private static final void I0(LabMiniAppSDKTestActivity labMiniAppSDKTestActivity, View object) {
        int n8;
        int n9;
        object = ((d)labMiniAppSDKTestActivity.getMViewBinding()).c.getText();
        Object object2 = "";
        if (object == null || (object = object.toString()) == null) {
            object = object2;
        }
        if ((n9 = object.length()) == 0) {
            Toast.makeText((Context)labMiniAppSDKTestActivity, "appId is empty", 1).show();
            return;
        }
        Object object3 = b.a;
        Object object4 = ((b)object3).b();
        String string2 = "KEY_TEST_MIN_APP_SDK_APP_ID";
        ((MMKV)object4).putString(string2, (String)object);
        object4 = ((d)labMiniAppSDKTestActivity.getMViewBinding()).d.getText();
        if (object4 != null && (object4 = object4.toString()) != null) {
            object2 = object4;
        }
        if ((n8 = object2.length()) > 0) {
            object3 = ((b)object3).b();
            object4 = "KEY_TEST_MIN_APP_SDK_SCENE_ID";
            ((MMKV)object3).putString((String)object4, (String)object);
        }
        a.a.c(labMiniAppSDKTestActivity, (String)object, (String)object2);
    }

    private static final void J0(LabMiniAppSDKTestActivity labMiniAppSDKTestActivity, View object) {
        object = ((d)labMiniAppSDKTestActivity.getMViewBinding()).b.getText();
        if (object == null || (object = object.toString()) == null) {
            object = "";
        }
        int n8 = object.length();
        int n9 = 1;
        if (n8 == 0) {
            Toast.makeText((Context)labMiniAppSDKTestActivity, "deeplink is empty", n9).show();
            return;
        }
        b.a.b().putString("KEY_TEST_MIN_APP_SDK_DEEPLINK", (String)object);
        k.h((String)object, null, n9, null);
    }

    public d H0() {
        d d9 = d.c(this.getLayoutInflater());
        Intrinsics.g(d9, "inflate(...)");
        return d9;
    }

    public String i0() {
        return "";
    }

    public void n0() {
    }

    public void o0() {
        int n8;
        Object object = b.a;
        Object object2 = ((b)object).b();
        Object object3 = "KEY_TEST_MIN_APP_SDK_APP_ID";
        Object object4 = "";
        if ((object2 = ((MMKV)object2).getString((String)object3, (String)object4)) == null) {
            object2 = object4;
        }
        if ((n8 = object2.length()) > 0) {
            object3 = ((d)this.getMViewBinding()).c;
            ((TextView)object3).setText((CharSequence)object2);
        }
        object2 = ((b)object).b();
        object3 = "KEY_TEST_MIN_APP_SDK_SCENE_ID";
        if ((object2 = ((MMKV)object2).getString((String)object3, (String)object4)) == null) {
            object2 = object4;
        }
        if ((n8 = object2.length()) > 0) {
            object3 = ((d)this.getMViewBinding()).d;
            ((TextView)object3).setText((CharSequence)object2);
        }
        object = ((b)object).b();
        object2 = "KEY_TEST_MIN_APP_SDK_DEEPLINK";
        if ((object = ((MMKV)object).getString((String)object2, (String)object4)) != null) {
            object4 = object;
        }
        int n9 = object4.length();
        if (n9 > 0) {
            object = ((d)this.getMViewBinding()).b;
            ((TextView)object).setText((CharSequence)object4);
        }
        object = ((d)this.getMViewBinding()).e;
        object2 = new z(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = ((d)this.getMViewBinding()).f;
        object2 = new a0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public void p0() {
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}

