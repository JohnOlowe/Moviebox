/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.base.infras_config.InfraInitManager$b$a;
import com.transsion.base.infras_config.model.ConfigInitData;
import gj.b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import lz.h;

final class InfraInitManager$b
implements h {
    final /* synthetic */ long a;

    InfraInitManager$b(long l8) {
        this.a = l8;
    }

    public final ConfigInitData a(BaseDto object) {
        Object object2 = "response";
        Intrinsics.h(object, (String)object2);
        object = (ConfigInitData)((BaseDto)object).getData();
        if (object != null) {
            int n8;
            Object object3;
            int n9;
            object2 = ((ConfigInitData)object).getCode();
            int n10 = -1;
            if (object2 == null) {
                n9 = n10;
            } else {
                object3 = InfraInitManager$b$a.a;
                n9 = ((Enum)object2).ordinal();
                n9 = object3[n9];
            }
            if (n9 != n10 && n9 != (n10 = 1) && n9 != (n10 = 2)) {
                n10 = 3;
                if (n9 != n10) {
                    object = new NoWhenBranchMatchedException();
                    throw object;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("init failed, code=");
                object = ((ConfigInitData)object).getCode();
                stringBuilder.append(object);
                object = stringBuilder.toString();
                object2 = new IllegalStateException((String)object);
                throw object2;
            }
            long l8 = System.currentTimeMillis();
            b.a.j((ConfigInitData)object, l8);
            long l9 = this.a;
            l8 -= l9;
            object3 = lg.a.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("initRx() success, code=");
            Object object4 = ((ConfigInitData)object).getCode();
            stringBuilder.append(object4);
            stringBuilder.append(", items=");
            object4 = ((ConfigInitData)object).getItems();
            if (object4 != null) {
                n8 = object4.size();
            } else {
                n8 = 0;
                object4 = null;
            }
            stringBuilder.append(n8);
            stringBuilder.append(", version=");
            object4 = ((ConfigInitData)object).getVersion();
            stringBuilder.append((String)object4);
            stringBuilder.append(", cost=");
            stringBuilder.append(l8);
            stringBuilder.append("ms");
            object4 = stringBuilder.toString();
            a$a.f((a$a)object3, "InfraInitManager", (String)object4, false, 4, null);
            return object;
        }
        object = new IllegalStateException("init response data is null");
        throw object;
    }
}

