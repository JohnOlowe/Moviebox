/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

public final class i
implements Function1 {
    public final Object invoke(Object object) {
        return RewardsCenterApiHelper.g((JSONObject)object);
    }
}

