/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.config;

import android.text.TextUtils;
import com.transsion.api.gateway.bean.RemoteConfig;
import com.transsion.api.gateway.config.a;
import com.transsion.api.gateway.config.a$a;
import com.transsion.api.gateway.utils.ContextUtils;
import com.transsion.api.gateway.utils.GatewayUtils;
import com.transsion.api.gateway.utils.ObjectLogUtils;
import com.transsion.api.gateway.utils.SafeStringUtils;
import java.util.concurrent.atomic.AtomicBoolean;

public class b {
    private static volatile b INSTANCE;
    public a a;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public b() {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        try {
            this.b();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static b a() {
        Object object = INSTANCE;
        if (object != null) return INSTANCE;
        object = b.class;
        synchronized (object) {
            try {
                b b9 = INSTANCE;
                if (b9 != null) return INSTANCE;
                INSTANCE = b9 = new b();
                return INSTANCE;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b() {
        Object object = this.a;
        if (object != null) {
            return;
        }
        SafeStringUtils.getInstance(ContextUtils.getContext()).getLong("last_config_sync_time");
        object = SafeStringUtils.getInstance(ContextUtils.getContext());
        Object object2 = "gateway_config_v1";
        object = ((SafeStringUtils)object).getString((String)object2);
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl) {
            Exception exception2;
            block5: {
                Object object3;
                block4: {
                    object2 = GatewayUtils.L;
                    object3 = " load from cache";
                    ((ObjectLogUtils)object2).d(object3);
                    object2 = RemoteConfig.class;
                    try {
                        object = com.transsion.json.b.a((String)object, object2);
                        object = (RemoteConfig)object;
                        object3 = new a$a();
                        object2 = new a((a$a)object3);
                        object3 = new a$a((a)object2);
                        object = ((a$a)object3).a((RemoteConfig)object);
                        object2 = new a((a$a)object);
                        int n8 = ((a)object2).d;
                        if (n8 <= 0) break block4;
                        this.a = object2;
                    }
                    catch (Exception exception2) {
                        break block5;
                    }
                }
                object = GatewayUtils.L;
                object2 = new StringBuilder();
                object3 = " load from cache success";
                ((StringBuilder)object2).append((String)object3);
                object3 = this.a;
                object3 = ((a)object3).toString();
                ((StringBuilder)object2).append((String)object3);
                object2 = ((StringBuilder)object2).toString();
                ((ObjectLogUtils)object).d(object2);
                return;
            }
            exception2.printStackTrace();
        }
        GatewayUtils.L.d(" set config");
        object2 = new a$a();
        object = new a((a$a)object2);
        object2 = new a$a((a)object);
        this.a = object = new a((a$a)object2);
    }
}

