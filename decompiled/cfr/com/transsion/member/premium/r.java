/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import com.transsion.member.premium.PremiumProvider;
import com.transsion.memberapi.IPremiumApi;

public abstract class r {
    public static final IPremiumApi a() {
        PremiumProvider premiumProvider = new PremiumProvider();
        return premiumProvider;
    }
}

