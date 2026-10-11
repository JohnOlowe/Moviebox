package com.transsion.pushui.activity;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.json.b;
import com.transsion.push.PushConstants;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.ServiceUtils;
import com.transsion.push.utils.StatusBarUtils;
import com.transsion.push.utils.r;
import qk.a;

/* compiled from: source */
public class TransparentActivity extends Activity {
    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            a.b(getApplicationContext());
            Tracker.getInstance().init();
            StatusBarUtils.setStatusBarColor(this, 17170445);
            StatusBarUtils.setStatusBarLightMode(getWindow(), true);
            StatusBarUtils.setNavigationBarColor(this, 17170445);
            StatusBarUtils.setNavigationBarLightMode(this, true);
            if (getIntent().getBooleanExtra(PushConstants.EXTRA_PUSH_NOTI_CLICK, false)) {
                r.f(getApplicationContext(), getIntent());
                finish();
                return;
            }
            String stringExtra = getIntent().getStringExtra("message");
            if (TextUtils.isEmpty(stringExtra)) {
                finish();
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("message", b.b((PushMessage) b.a(stringExtra, PushMessage.class)));
            bundle2.putString(PushConstants.EXTRA_PUSH_SERVICE_TYPE, "message");
            ServiceUtils.startTargetIntentService(a.a(), bundle2);
            finish();
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            objectLogUtils.i("Transparent page exception，e:" + e11.getMessage());
        } catch (Throwable th2) {
            finish();
            throw th2;
        }
    }
}
