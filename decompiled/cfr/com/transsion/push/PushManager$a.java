/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import com.transsion.gslb.GslbSdk$InitListener;
import com.transsion.push.PushManager;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.ServiceUtils;
import java.util.Map;

class PushManager$a
implements GslbSdk$InitListener {
    final /* synthetic */ Context a;
    final /* synthetic */ PushManager b;

    PushManager$a(PushManager pushManager, Context context) {
        this.b = pushManager;
        this.a = context;
    }

    public void onInitFail() {
        PushLogUtils.LOG.g("gslb sdk init fail");
    }

    public void onInitSuccess(Map object) {
        PushLogUtils.LOG.g("gslb sdk init success");
        object = new Bundle();
        ((BaseBundle)object).putString("service_type", "force_update");
        ServiceUtils.startJobThread(this.a.getApplicationContext(), (Bundle)object);
        PushLogUtils.LOG.g("gslb success, force update info to server");
    }
}

