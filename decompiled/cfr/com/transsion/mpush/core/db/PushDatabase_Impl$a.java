/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.db;

import androidx.room.d0;
import androidx.room.d0$a;
import androidx.room.util.o;
import androidx.room.util.o$a;
import com.transsion.mpush.core.db.PushDatabase_Impl;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import z3.a;
import z3.b;

class PushDatabase_Impl$a
extends d0 {
    final /* synthetic */ PushDatabase_Impl d;

    PushDatabase_Impl$a(PushDatabase_Impl pushDatabase_Impl, int n8, String string2, String string3) {
        this.d = pushDatabase_Impl;
        super(n8, string2, string3);
    }

    public void a(b b9) {
        a.a(b9, "CREATE TABLE IF NOT EXISTS `msg_standard` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `message_id` TEXT, `title` TEXT, `desc` TEXT, `deep_link` TEXT, `image_list` TEXT, `push_time` TEXT, `source` TEXT, `style` TEXT, `type` TEXT, `receive_time` INTEGER NOT NULL, `msg_status` INTEGER NOT NULL, `show_time` INTEGER NOT NULL, `force_show` INTEGER NOT NULL, `has_screen_on` INTEGER NOT NULL, `extra_map` TEXT, `built_in` INTEGER NOT NULL, `permanent_msg_status` INTEGER NOT NULL)");
        a.a(b9, "CREATE TABLE IF NOT EXISTS `permanent_push_message` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `deeplink` TEXT, `subject_id` TEXT, `image` TEXT, `title` TEXT)");
        a.a(b9, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        a.a(b9, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '6879119c203ebc050de023191e9ef136')");
    }

    public void b(b b9) {
        a.a(b9, "DROP TABLE IF EXISTS `msg_standard`");
        a.a(b9, "DROP TABLE IF EXISTS `permanent_push_message`");
    }

    public void f(b b9) {
    }

    public void g(b b9) {
        PushDatabase_Impl.l0(this.d, b9);
    }

    public void h(b b9) {
    }

    public void i(b b9) {
        androidx.room.util.b.b(b9);
    }

    public d0$a j(b b9) {
        Serializable serializable;
        Object object = b9;
        Object object2 = new HashMap(18);
        boolean bl = true;
        HashSet hashSet = serializable;
        serializable = new o$a("id", "INTEGER", bl, 1, null, 1);
        hashSet = "id";
        object2.put(hashSet, serializable);
        Object object3 = serializable;
        serializable = new o$a("message_id", "TEXT", false, 0, null, 1);
        object2.put("message_id", serializable);
        int n8 = 1;
        serializable = new o$a("title", "TEXT", false, 0, null, n8);
        object3 = "title";
        object2.put(object3, serializable);
        serializable = new o$a("desc", "TEXT", false, 0, null, n8);
        object2.put("desc", serializable);
        n8 = 0;
        int n9 = 1;
        Object object4 = serializable;
        serializable = new o$a("deep_link", "TEXT", false, 0, null, n9);
        object2.put("deep_link", serializable);
        object4 = serializable;
        serializable = new o$a("image_list", "TEXT", false, 0, null, n9);
        object2.put("image_list", serializable);
        object4 = serializable;
        serializable = new o$a("push_time", "TEXT", false, 0, null, n9);
        object2.put("push_time", serializable);
        object4 = serializable;
        serializable = new o$a("source", "TEXT", false, 0, null, n9);
        object2.put("source", serializable);
        object4 = serializable;
        serializable = new o$a("style", "TEXT", false, 0, null, n9);
        object2.put("style", serializable);
        object4 = serializable;
        serializable = new o$a("type", "TEXT", false, 0, null, n9);
        object2.put("type", serializable);
        boolean bl2 = true;
        object4 = serializable;
        serializable = new o$a("receive_time", "INTEGER", bl2, 0, null, n9);
        object2.put("receive_time", serializable);
        object4 = serializable;
        serializable = new o$a("msg_status", "INTEGER", bl2, 0, null, n9);
        object2.put("msg_status", serializable);
        object4 = serializable;
        serializable = new o$a("show_time", "INTEGER", bl2, 0, null, n9);
        object2.put("show_time", serializable);
        object4 = serializable;
        serializable = new o$a("force_show", "INTEGER", bl2, 0, null, n9);
        object2.put("force_show", serializable);
        object4 = serializable;
        serializable = new o$a("has_screen_on", "INTEGER", bl2, 0, null, n9);
        object2.put("has_screen_on", serializable);
        String string2 = null;
        object4 = serializable;
        serializable = new o$a("extra_map", "TEXT", false, 0, null, n9);
        object2.put("extra_map", serializable);
        bl2 = true;
        object4 = serializable;
        serializable = new o$a("built_in", "INTEGER", bl2, 0, null, n9);
        object2.put("built_in", serializable);
        object4 = serializable;
        serializable = new o$a("permanent_msg_status", "INTEGER", bl2, 0, null, n9);
        object2.put("permanent_msg_status", serializable);
        serializable = new HashSet(0);
        object4 = new HashSet(0);
        String string3 = "msg_standard";
        Object object5 = new o(string3, (Map)object2, (Set)((Object)serializable), (Set)object4);
        object2 = o.b(b9, string3);
        boolean n10 = ((o)object5).equals(object2);
        object4 = "\n Found:\n";
        if (!n10) {
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append("msg_standard(com.transsion.mpush.api.LocalPushMessage).\n Expected:\n");
            ((StringBuilder)serializable).append(object5);
            ((StringBuilder)serializable).append((String)object4);
            ((StringBuilder)serializable).append(object2);
            object2 = ((StringBuilder)serializable).toString();
            object = new d0$a(false, (String)object2);
            return object;
        }
        int n11 = 5;
        object2 = new HashMap(n11);
        n9 = 0;
        int n12 = 1;
        object5 = serializable;
        serializable = new o$a("id", "INTEGER", true, 1, null, n12);
        object2.put(hashSet, serializable);
        int n13 = 1;
        String string4 = "deeplink";
        String string5 = "TEXT";
        serializable = new o$a(string4, string5, false, 0, null, n13);
        object2.put("deeplink", serializable);
        n8 = 0;
        object5 = serializable;
        serializable = new o$a("subject_id", "TEXT", false, 0, null, n12);
        object2.put("subject_id", serializable);
        object5 = serializable;
        serializable = new o$a("image", "TEXT", false, 0, null, n12);
        object2.put("image", serializable);
        string3 = "title";
        string2 = "TEXT";
        object5 = serializable;
        serializable = new o$a(string3, string2, false, 0, null, n12);
        object2.put(object3, serializable);
        serializable = new HashSet(0);
        hashSet = new HashSet(0);
        object5 = "permanent_push_message";
        object3 = new o((String)object5, (Map)object2, (Set)((Object)serializable), hashSet);
        object = o.b(b9, (String)object5);
        boolean bl3 = ((o)object3).equals(object);
        if (!bl3) {
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append("permanent_push_message(com.transsion.mpush.api.PermanentPushMessage).\n Expected:\n");
            ((StringBuilder)serializable).append(object3);
            ((StringBuilder)serializable).append((String)object4);
            ((StringBuilder)serializable).append(object);
            object = ((StringBuilder)serializable).toString();
            object2 = new d0$a(false, (String)object);
            return object2;
        }
        object = new d0$a(true, null);
        return object;
    }
}

