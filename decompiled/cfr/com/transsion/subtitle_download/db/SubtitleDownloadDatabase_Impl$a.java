/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.db;

import androidx.room.d0;
import androidx.room.d0$a;
import androidx.room.util.o;
import androidx.room.util.o$a;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase_Impl;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import z3.a;
import z3.b;

class SubtitleDownloadDatabase_Impl$a
extends d0 {
    final /* synthetic */ SubtitleDownloadDatabase_Impl d;

    SubtitleDownloadDatabase_Impl$a(SubtitleDownloadDatabase_Impl subtitleDownloadDatabase_Impl, int n8, String string2, String string3) {
        this.d = subtitleDownloadDatabase_Impl;
        super(n8, string2, string3);
    }

    public void a(b b9) {
        a.a(b9, "CREATE TABLE IF NOT EXISTS `st_download_table` (`id` TEXT NOT NULL, `resourceStreamType` INTEGER NOT NULL, `resourceId` TEXT NOT NULL, `lan` TEXT, `lanName` TEXT, `url` TEXT, `size` INTEGER, `delay` INTEGER, `downloads` INTEGER, `type` INTEGER NOT NULL, `postId` TEXT, `subtitleName` TEXT, `subjectId` TEXT, `ep` INTEGER NOT NULL, `se` INTEGER NOT NULL, `resolution` INTEGER NOT NULL, `subjectName` TEXT, `status` INTEGER NOT NULL, `fileCharsetName` TEXT, `path` TEXT, `zipPath` TEXT NOT NULL, `taskId` TEXT, `failCount` INTEGER NOT NULL, `ugcVideoId` TEXT, `ugcVideoCollectionId` TEXT, `ops` TEXT, PRIMARY KEY(`id`, `resourceStreamType`))");
        a.a(b9, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        a.a(b9, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b69203d51150b93b225b86bfd78bf875')");
    }

    public void b(b b9) {
        a.a(b9, "DROP TABLE IF EXISTS `st_download_table`");
    }

    public void f(b b9) {
    }

    public void g(b b9) {
        SubtitleDownloadDatabase_Impl.m0(this.d, b9);
    }

    public void h(b b9) {
    }

    public void i(b b9) {
        androidx.room.util.b.b(b9);
    }

    public d0$a j(b object) {
        int n8 = 26;
        Object object2 = new HashMap(n8);
        boolean bl = true;
        boolean bl2 = true;
        Serializable serializable = new o$a("id", "TEXT", bl, bl2 ? 1 : 0, null, 1);
        object2.put("id", serializable);
        int n9 = 1;
        HashSet hashSet = serializable;
        serializable = new o$a("resourceStreamType", "INTEGER", bl2, 2, null, n9);
        object2.put("resourceStreamType", serializable);
        hashSet = serializable;
        serializable = new o$a("resourceId", "TEXT", bl2, 0, null, n9);
        object2.put("resourceId", serializable);
        hashSet = serializable;
        serializable = new o$a("lan", "TEXT", false, 0, null, n9);
        object2.put("lan", serializable);
        hashSet = serializable;
        serializable = new o$a("lanName", "TEXT", false, 0, null, n9);
        object2.put("lanName", serializable);
        hashSet = serializable;
        serializable = new o$a("url", "TEXT", false, 0, null, n9);
        object2.put("url", serializable);
        hashSet = serializable;
        serializable = new o$a("size", "INTEGER", false, 0, null, n9);
        object2.put("size", serializable);
        hashSet = serializable;
        serializable = new o$a("delay", "INTEGER", false, 0, null, n9);
        object2.put("delay", serializable);
        hashSet = serializable;
        serializable = new o$a("downloads", "INTEGER", false, 0, null, n9);
        object2.put("downloads", serializable);
        hashSet = serializable;
        serializable = new o$a("type", "INTEGER", true, 0, null, n9);
        object2.put("type", serializable);
        hashSet = serializable;
        serializable = new o$a("postId", "TEXT", false, 0, null, n9);
        object2.put("postId", serializable);
        hashSet = serializable;
        serializable = new o$a("subtitleName", "TEXT", false, 0, null, n9);
        object2.put("subtitleName", serializable);
        hashSet = serializable;
        serializable = new o$a("subjectId", "TEXT", false, 0, null, n9);
        object2.put("subjectId", serializable);
        bl2 = true;
        hashSet = serializable;
        serializable = new o$a("ep", "INTEGER", bl2, 0, null, n9);
        object2.put("ep", serializable);
        hashSet = serializable;
        serializable = new o$a("se", "INTEGER", bl2, 0, null, n9);
        object2.put("se", serializable);
        hashSet = serializable;
        serializable = new o$a("resolution", "INTEGER", bl2, 0, null, n9);
        object2.put("resolution", serializable);
        hashSet = serializable;
        serializable = new o$a("subjectName", "TEXT", false, 0, null, n9);
        object2.put("subjectName", serializable);
        hashSet = serializable;
        serializable = new o$a("status", "INTEGER", true, 0, null, n9);
        object2.put("status", serializable);
        hashSet = serializable;
        serializable = new o$a("fileCharsetName", "TEXT", false, 0, null, n9);
        object2.put("fileCharsetName", serializable);
        hashSet = serializable;
        serializable = new o$a("path", "TEXT", false, 0, null, n9);
        object2.put("path", serializable);
        hashSet = serializable;
        serializable = new o$a("zipPath", "TEXT", true, 0, null, n9);
        object2.put("zipPath", serializable);
        hashSet = serializable;
        serializable = new o$a("taskId", "TEXT", false, 0, null, n9);
        object2.put("taskId", serializable);
        hashSet = serializable;
        serializable = new o$a("failCount", "INTEGER", true, 0, null, n9);
        object2.put("failCount", serializable);
        bl2 = false;
        hashSet = serializable;
        serializable = new o$a("ugcVideoId", "TEXT", false, 0, null, n9);
        object2.put("ugcVideoId", serializable);
        hashSet = serializable;
        serializable = new o$a("ugcVideoCollectionId", "TEXT", false, 0, null, n9);
        object2.put("ugcVideoCollectionId", serializable);
        hashSet = serializable;
        serializable = new o$a("ops", "TEXT", false, 0, null, n9);
        object2.put("ops", serializable);
        serializable = new HashSet(0);
        hashSet = new HashSet(0);
        String string2 = "st_download_table";
        o o8 = new o(string2, (Map)object2, (Set)((Object)serializable), hashSet);
        object = o.b((b)object, string2);
        boolean bl3 = o8.equals(object);
        if (!bl3) {
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append("st_download_table(com.transsion.subtitle_download.db.SubtitleDownloadTable).\n Expected:\n");
            ((StringBuilder)serializable).append(o8);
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

