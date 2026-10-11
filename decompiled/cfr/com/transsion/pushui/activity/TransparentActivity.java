/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.pushui.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.json.b;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.ServiceUtils;
import com.transsion.push.utils.StatusBarUtils;
import com.transsion.push.utils.r;
import qk.a;

public class TransparentActivity
extends Activity {
    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void onCreate(Bundle object) {
        Throwable throwable2;
        block9: {
            block8: {
                String string2;
                Object object2;
                Object object3 = "message";
                super.onCreate((Bundle)object);
                try {
                    object = ((Context)this).getApplicationContext();
                    a.b((Context)object);
                    object = Tracker.getInstance();
                    ((Tracker)object).init();
                    int n8 = 17170445;
                    StatusBarUtils.setStatusBarColor(this, n8);
                    object2 = this.getWindow();
                    boolean bl = true;
                    StatusBarUtils.setStatusBarLightMode((Window)object2, bl);
                    StatusBarUtils.setNavigationBarColor(this, n8);
                    StatusBarUtils.setNavigationBarLightMode(this, bl);
                    object = this.getIntent();
                    object2 = "extra_noti_click";
                    bl = false;
                    string2 = null;
                    n8 = ((Intent)object).getBooleanExtra((String)object2, false) ? 1 : 0;
                    if (n8 != 0) {
                        object = ((Context)this).getApplicationContext();
                        object3 = this.getIntent();
                        r.f((Context)object, (Intent)object3);
                        this.finish();
                        return;
                    }
                    object = this.getIntent();
                    boolean bl2 = TextUtils.isEmpty((CharSequence)(object = ((Intent)object).getStringExtra((String)object3)));
                    if (bl2) {
                        this.finish();
                        return;
                    }
                    object2 = PushMessage.class;
                    object = b.a((String)object, object2);
                    object = (PushMessage)object;
                    object2 = new Bundle();
                    object = b.b(object);
                    ((BaseBundle)object2).putString((String)object3, (String)object);
                    object = "service_type";
                    ((BaseBundle)object2).putString((String)object, (String)object3);
                    object = a.a();
                    ServiceUtils.startTargetIntentService((Context)object, (Bundle)object2);
                    break block8;
                }
                catch (Throwable throwable2) {
                    break block9;
                }
                catch (Exception exception) {}
                {
                    object3 = PushLogUtils.LOG;
                    object2 = new StringBuilder();
                    string2 = "Transparent page exception\uff0ce:";
                    ((StringBuilder)object2).append(string2);
                    String string3 = exception.getMessage();
                    ((StringBuilder)object2).append(string3);
                    string3 = ((StringBuilder)object2).toString();
                    ((ObjectLogUtils)object3).i(string3);
                }
            }
            this.finish();
            return;
        }
        this.finish();
        throw throwable2;
    }
}

