/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import com.transsion.member.a;
import com.transsion.memberapi.MigrateVipAssetsData;

public final class PremiumProvider$c
extends sg.a {
    PremiumProvider$c() {
    }

    public void a(String string2, String string3) {
        a a9 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("migrateVipAssets failed ");
        stringBuilder.append(string2);
        stringBuilder.append(", ");
        stringBuilder.append(string3);
        string2 = stringBuilder.toString();
        a9.b(string2);
    }

    public void e(MigrateVipAssetsData object) {
        super.c(object);
        a a9 = a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("migrateVipAssets onSuccess:");
        stringBuilder.append(object);
        object = stringBuilder.toString();
        a9.b((String)object);
    }
}

