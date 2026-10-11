/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.cloud.hisavana.sdk.common.activity.c;
import com.transsion.wrapperad.install.a;
import com.transsion.wrapperad.install.appinfo.AppChangeInfo;
import kotlin.jvm.internal.Intrinsics;

public final class AppLaunchProxyActivity
extends AppCompatActivity {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void R(Context object, String object2) {
        Exception exception2;
        Object object3;
        block3: {
            Intrinsics.h(object, "context");
            object3 = "packageName";
            Intrinsics.h(object2, (String)object3);
            try {
                object3 = ((Context)object).getPackageManager();
                object3 = ((PackageManager)object3).getLaunchIntentForPackage((String)object2);
                if (object3 != null) {
                    int n8 = 0x10000000;
                    ((Intent)object3).addFlags(n8);
                    ((Context)object).startActivity((Intent)object3);
                    return;
                }
            }
            catch (Exception exception2) {
                break block3;
            }
            object = a.a;
            object3 = new StringBuilder();
            String string2 = "AppLaunchProxyActivity --> \u5e94\u7528\u672a\u5b89\u88c5 --> packageName = ";
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append((String)object2);
            object2 = ((StringBuilder)object3).toString();
            ((a)object).a((String)object2);
            return;
        }
        object2 = a.a;
        object3 = new StringBuilder();
        String string3 = "AppLaunchProxyActivity --> e = ";
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append(exception2);
        String string4 = ((StringBuilder)object3).toString();
        ((a)object2).a(string4);
    }

    protected void onCreate(Bundle object) {
        Object object2;
        super.onCreate((Bundle)object);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        CharSequence charSequence = "appInfo";
        if (n8 >= n9) {
            object = this.getIntent();
            object2 = AppChangeInfo.class;
            object = (AppChangeInfo)c.a((Intent)object, (String)charSequence, object2);
        } else {
            object = (AppChangeInfo)this.getIntent().getParcelableExtra((String)charSequence);
        }
        object2 = a.a;
        charSequence = new StringBuilder();
        String string2 = "AppLaunchProxyActivity --> onCreate() --> appInfo = ";
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(object);
        charSequence = ((StringBuilder)charSequence).toString();
        ((a)object2).a((String)charSequence);
        if (object == null || (object = ((AppChangeInfo)object).getPackageName()) == null) {
            object = "";
        }
        this.R(this, (String)object);
        this.finish();
    }
}

