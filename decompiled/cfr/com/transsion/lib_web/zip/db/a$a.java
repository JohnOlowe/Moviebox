/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.db;

import androidx.room.g;
import com.transsion.lib_web.zip.db.WebViewCacheConfigData;
import kotlin.jvm.internal.Intrinsics;
import z3.e;

public final class a$a
extends g {
    a$a() {
    }

    protected String b() {
        return "INSERT OR REPLACE INTO `mb_web_res_db` (`scene`,`htmlUrl`,`zipUrl`,`zipMd5`,`sourceType`,`updateTime`) VALUES (?,?,?,?,?,?)";
    }

    protected void f(e e9, WebViewCacheConfigData object) {
        Intrinsics.h(e9, "statement");
        Intrinsics.h(object, "entity");
        String string2 = ((WebViewCacheConfigData)object).getScene();
        int n8 = 1;
        e9.j(n8, string2);
        String string3 = ((WebViewCacheConfigData)object).getHtmlUrl();
        e9.j(2, string3);
        string3 = ((WebViewCacheConfigData)object).getZipUrl();
        e9.j(3, string3);
        string3 = ((WebViewCacheConfigData)object).getZipMd5();
        e9.j(4, string3);
        long l8 = ((WebViewCacheConfigData)object).getSourceType();
        int n9 = 5;
        e9.c(n9, l8);
        object = ((WebViewCacheConfigData)object).getUpdateTime();
        int n10 = 6;
        if (object == null) {
            e9.g(n10);
        } else {
            e9.j(n10, (String)object);
        }
    }
}

