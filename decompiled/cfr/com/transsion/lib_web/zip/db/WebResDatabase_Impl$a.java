/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.db;

import androidx.room.d0;
import androidx.room.d0$a;
import androidx.room.util.o;
import androidx.room.util.o$a;
import androidx.room.util.o$b;
import com.transsion.lib_web.zip.db.WebResDatabase_Impl;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import z3.a;
import z3.b;

public final class WebResDatabase_Impl$a
extends d0 {
    final /* synthetic */ WebResDatabase_Impl d;

    WebResDatabase_Impl$a(WebResDatabase_Impl webResDatabase_Impl) {
        this.d = webResDatabase_Impl;
        super(1, "8fb9548e62ef8b007d7fa7c9d6d00479", "a675d4e34806d9830871c01a4db0b4d7");
    }

    public void a(b b9) {
        Intrinsics.h(b9, "connection");
        a.a(b9, "CREATE TABLE IF NOT EXISTS `mb_web_res_db` (`scene` TEXT NOT NULL, `htmlUrl` TEXT NOT NULL, `zipUrl` TEXT NOT NULL, `zipMd5` TEXT NOT NULL, `sourceType` INTEGER NOT NULL, `updateTime` TEXT, PRIMARY KEY(`scene`))");
        a.a(b9, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        a.a(b9, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8fb9548e62ef8b007d7fa7c9d6d00479')");
    }

    public void b(b b9) {
        Intrinsics.h(b9, "connection");
        a.a(b9, "DROP TABLE IF EXISTS `mb_web_res_db`");
    }

    public void f(b b9) {
        Intrinsics.h(b9, "connection");
    }

    public void g(b b9) {
        Intrinsics.h(b9, "connection");
        WebResDatabase_Impl.i0(this.d, b9);
    }

    public void h(b b9) {
        Intrinsics.h(b9, "connection");
    }

    public void i(b b9) {
        Intrinsics.h(b9, "connection");
        androidx.room.util.b.b(b9);
    }

    public d0$a j(b b9) {
        o$a o$a;
        Object object = b9;
        Intrinsics.h(b9, "connection");
        Object object2 = new LinkedHashMap();
        boolean bl = true;
        int n8 = 1;
        Serializable serializable = o$a;
        o$a = new o$a("scene", "TEXT", bl, n8, null, 1);
        object2.put("scene", o$a);
        int n9 = 1;
        String string2 = "htmlUrl";
        String string3 = "TEXT";
        boolean bl2 = true;
        serializable = new o$a(string2, string3, bl2, 0, null, n9);
        object2.put("htmlUrl", serializable);
        o$a = null;
        int n10 = 1;
        boolean bl3 = true;
        Object object3 = serializable;
        serializable = new o$a("zipUrl", "TEXT", bl3, 0, null, n10);
        object2.put("zipUrl", serializable);
        object3 = serializable;
        serializable = new o$a("zipMd5", "TEXT", bl3, 0, null, n10);
        object2.put("zipMd5", serializable);
        object3 = serializable;
        serializable = new o$a("sourceType", "INTEGER", bl3, 0, null, n10);
        object2.put("sourceType", serializable);
        String string4 = "TEXT";
        bl3 = false;
        object3 = serializable;
        serializable = new o$a("updateTime", string4, false, 0, null, n10);
        object2.put("updateTime", serializable);
        serializable = new LinkedHashSet();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String string5 = "mb_web_res_db";
        object3 = new o(string5, (Map)object2, (Set)((Object)serializable), linkedHashSet);
        object2 = o.e;
        object = ((o$b)object2).b(b9, string5);
        boolean bl4 = ((o)object3).equals(object);
        if (!bl4) {
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append("mb_web_res_db(com.transsion.lib_web.zip.db.WebViewCacheConfigData).\n Expected:\n");
            ((StringBuilder)serializable).append(object3);
            ((StringBuilder)serializable).append("\n Found:\n");
            ((StringBuilder)serializable).append(object);
            object = ((StringBuilder)serializable).toString();
            object2 = new d0$a(false, (String)object);
            return object2;
        }
        object = new d0$a(true, null);
        return object;
    }
}

