/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.db;

import androidx.room.e;
import com.transsion.lib_web.zip.db.WebViewCacheConfigData;
import kotlin.jvm.internal.Intrinsics;

public final class a$b
extends e {
    a$b() {
    }

    protected String b() {
        return "DELETE FROM `mb_web_res_db` WHERE `scene` = ?";
    }

    protected void d(z3.e e9, WebViewCacheConfigData object) {
        Intrinsics.h(e9, "statement");
        Intrinsics.h(object, "entity");
        object = ((WebViewCacheConfigData)object).getScene();
        e9.j(1, (String)object);
    }
}

