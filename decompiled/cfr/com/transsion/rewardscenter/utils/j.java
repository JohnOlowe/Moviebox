/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

public final class j
implements Function1 {
    public final /* synthetic */ String a;

    public /* synthetic */ j(String string2) {
        this.a = string2;
    }

    public final Object invoke(Object object) {
        String string2 = this.a;
        object = (JSONObject)object;
        return RewardsCenterApiHelper.b(string2, (JSONObject)object);
    }
}

