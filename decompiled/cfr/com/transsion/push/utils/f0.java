/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.text.TextUtils;
import com.transsion.push.bean.ConfigInfo$Apps;
import com.transsion.push.bean.ConfigInfo$Whitelist;
import com.transsion.push.config.PushRepository;

public class f0 {
    public static boolean a(String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            return false;
        }
        Object object = PushRepository.getInstance().getWhiteList();
        if (object != null && (object = ((ConfigInfo$Whitelist)object).apps) != null) {
            boolean bl2;
            object = object.iterator();
            while (bl2 = object.hasNext()) {
                Object object2 = (ConfigInfo$Apps)object.next();
                if (object2 == null || !(bl2 = string2.equals(object2 = ((ConfigInfo$Apps)object2).pkg))) continue;
                return true;
            }
        }
        return false;
    }

    public static int b() {
        int n8;
        ConfigInfo$Whitelist configInfo$Whitelist = PushRepository.getInstance().getWhiteList();
        if (configInfo$Whitelist != null && (n8 = configInfo$Whitelist.version) > 0) {
            return n8;
        }
        return 0;
    }
}

