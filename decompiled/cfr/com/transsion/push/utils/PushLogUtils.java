/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import com.transsion.core.log.ObjectLogUtils;
import com.transsion.core.log.ObjectLogUtils$a;

public class PushLogUtils {
    public static ObjectLogUtils LOG;
    public static final String TAG = "PUSH_";

    static {
        ObjectLogUtils$a objectLogUtils$a = new ObjectLogUtils$a();
        LOG = objectLogUtils$a.p(TAG).q(false).n(false).m();
    }
}

