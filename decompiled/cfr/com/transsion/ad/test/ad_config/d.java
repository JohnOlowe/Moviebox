/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import android.content.Intent;
import java.io.Serializable;

public abstract class d {
    public static /* bridge */ /* synthetic */ Serializable a(Intent intent, String string2, Class clazz) {
        return intent.getSerializableExtra(string2, clazz);
    }
}

