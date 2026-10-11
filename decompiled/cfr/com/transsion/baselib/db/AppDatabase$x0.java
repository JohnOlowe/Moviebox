/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import ij.a;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$x0
extends c {
    AppDatabase$x0() {
        super(55, 56);
    }

    public void a(d d9) {
        String string2;
        Intrinsics.h(d9, "db");
        CharSequence charSequence = "ugcVideoIsVertical";
        String string3 = "DOWNLOAD_TABLE";
        boolean bl = ij.a.a(d9, string3, (String)charSequence);
        if (!bl) {
            charSequence = "ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoIsVertical INTEGER NOT NULL DEFAULT 0";
            d9.E((String)charSequence);
        }
        if (!(bl = ij.a.a(d9, string3, (String)(charSequence = "originData")))) {
            charSequence = "ALTER TABLE DOWNLOAD_TABLE ADD COLUMN originData TEXT";
            d9.E((String)charSequence);
        }
        charSequence = "uid";
        string3 = "ugc_video_detail_play";
        bl = ij.a.a(d9, string3, (String)charSequence);
        String string4 = "ALTER TABLE ";
        if (!bl) {
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append(string4);
            ((StringBuilder)charSequence).append(string3);
            string2 = " ADD COLUMN uid TEXT";
            ((StringBuilder)charSequence).append(string2);
            charSequence = ((StringBuilder)charSequence).toString();
            d9.E((String)charSequence);
        }
        if (!(bl = ij.a.a(d9, string3, (String)(charSequence = "userName")))) {
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append(string4);
            ((StringBuilder)charSequence).append(string3);
            string2 = " ADD COLUMN userName TEXT";
            ((StringBuilder)charSequence).append(string2);
            charSequence = ((StringBuilder)charSequence).toString();
            d9.E((String)charSequence);
        }
        if (!(bl = ij.a.a(d9, string3, (String)(charSequence = "userAvatar")))) {
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append(string4);
            ((StringBuilder)charSequence).append(string3);
            string2 = " ADD COLUMN userAvatar TEXT";
            ((StringBuilder)charSequence).append(string2);
            charSequence = ((StringBuilder)charSequence).toString();
            d9.E((String)charSequence);
        }
        if (!(bl = ij.a.a(d9, string3, (String)(charSequence = "description")))) {
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append(string4);
            ((StringBuilder)charSequence).append(string3);
            string2 = " ADD COLUMN description TEXT";
            ((StringBuilder)charSequence).append(string2);
            charSequence = ((StringBuilder)charSequence).toString();
            d9.E((String)charSequence);
        }
        if (!(bl = ij.a.a(d9, string3, (String)(charSequence = "videoStyle")))) {
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append(string4);
            ((StringBuilder)charSequence).append(string3);
            string3 = " ADD COLUMN videoStyle TEXT";
            ((StringBuilder)charSequence).append(string3);
            charSequence = ((StringBuilder)charSequence).toString();
            d9.E((String)charSequence);
        }
        d9.E("CREATE TABLE IF NOT EXISTS home_preferences_interval_time (\n    id TEXT NOT NULL,\n    showTime INTEGER NOT NULL,\n    closeTime INTEGER NOT NULL,\n    chooseTime INTEGER NOT NULL,\n    showIntervalSeconds INTEGER NOT NULL,\n    closeIntervalSeconds INTEGER NOT NULL,\n    chooseIntervalSeconds INTEGER NOT NULL,\n    PRIMARY KEY(id)\n)");
    }
}

