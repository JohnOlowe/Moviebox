/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.db;

import androidx.room.e;
import com.transsion.lib_web.zip.db.WebViewCacheConfigData;
import kotlin.jvm.internal.Intrinsics;

public final class a$c
extends e {
    a$c() {
    }

    protected String b() {
        return "UPDATE OR ABORT `mb_web_res_db` SET `scene` = ?,`htmlUrl` = ?,`zipUrl` = ?,`zipMd5` = ?,`sourceType` = ?,`updateTime` = ? WHERE `scene` = ?";
    }

    protected void d(z3.e e9, WebViewCacheConfigData object) {
        Intrinsics.h(e9, "statement");
        Intrinsics.h(object, "entity");
        String string2 = ((WebViewCacheConfigData)object).getScene();
        e9.j(1, string2);
        String string3 = ((WebViewCacheConfigData)object).getHtmlUrl();
        e9.j(2, string3);
        string3 = ((WebViewCacheConfigData)object).getZipUrl();
        e9.j(3, string3);
        string3 = ((WebViewCacheConfigData)object).getZipMd5();
        e9.j(4, string3);
        int n8 = ((WebViewCacheConfigData)object).getSourceType();
        long l8 = n8;
        int n9 = 5;
        e9.c(n9, l8);
        string2 = ((WebViewCacheConfigData)object).getUpdateTime();
        int n10 = 6;
        if (string2 == null) {
            e9.g(n10);
        } else {
            e9.j(n10, string2);
        }
        object = ((WebViewCacheConfigData)object).getScene();
        e9.j(7, (String)object);
    }
}

