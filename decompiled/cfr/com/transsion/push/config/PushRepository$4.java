/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.config;

import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.IClientIdListener;
import com.transsion.push.bean.ConfigInfo;
import com.transsion.push.bean.ConfigInfo$Config;
import com.transsion.push.bean.ConfigInfo$Whitelist;
import com.transsion.push.config.PushRepository;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.z;

class PushRepository$4
implements Runnable {
    final /* synthetic */ PushRepository this$0;
    final /* synthetic */ IClientIdListener val$listener;

    PushRepository$4(PushRepository pushRepository, IClientIdListener iClientIdListener) {
        this.this$0 = pushRepository;
        this.val$listener = iClientIdListener;
    }

    public void run() {
        Object object = PushRepository.a(this.this$0).f();
        if (object == null) {
            object = this.val$listener;
            String string2 = "get client id fail";
            if (object != null) {
                object.onFail(string2);
            }
            PushLogUtils.LOG.g(string2);
            return;
        }
        Object object2 = PushLogUtils.LOG;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("get config response data: ");
        String string3 = ((ConfigInfo)object).toString();
        ((StringBuilder)object3).append(string3);
        object3 = ((StringBuilder)object3).toString();
        ((ObjectLogUtils)object2).g(object3);
        object2 = this.this$0;
        object3 = ((ConfigInfo)object).nextWithApp;
        ((PushRepository)object2).putSpValue("push_is_next_with_app", object3);
        object2 = this.this$0;
        object3 = ((ConfigInfo)object).nextWithDetail;
        ((PushRepository)object2).putSpValue("push_is_report_detail", object3);
        object2 = this.this$0;
        object3 = "push_client_id";
        string3 = ((ConfigInfo)object).clientId;
        ((PushRepository)object2).putSpValue((String)object3, string3);
        object2 = ((ConfigInfo)object).destroyAppIds;
        int n8 = ((ConfigInfo)object).syncInfoInterval;
        z.f((String[])object2, n8);
        boolean bl = ((ConfigInfo)object).configRefresh;
        if (bl && (object2 = ((ConfigInfo)object).config) != null && (n8 = ((ConfigInfo$Config)object2).version) > 0) {
            this.this$0.saveConfig((ConfigInfo$Config)object2);
            object2 = this.this$0;
            n8 = ((ConfigInfo)object).config.destroy;
            object3 = n8;
            string3 = "push_self_destroying";
            ((PushRepository)object2).putSpValue(string3, object3);
        }
        if ((bl = ((ConfigInfo)object).whitelistRefresh) && (object2 = ((ConfigInfo)object).whitelist) != null && (n8 = ((ConfigInfo$Whitelist)object2).version) > 0) {
            object3 = this.this$0;
            ((PushRepository)object3).saveWhiteList((ConfigInfo$Whitelist)object2);
        }
        if ((object2 = this.val$listener) != null) {
            object = ((ConfigInfo)object).clientId;
            object2.onSuccess((String)object);
        }
    }
}

