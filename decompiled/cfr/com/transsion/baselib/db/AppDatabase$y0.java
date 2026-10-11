/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import ij.a;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$y0
extends c {
    AppDatabase$y0() {
        super(56, 57);
    }

    public void a(d d9) {
        String string2;
        Intrinsics.h(d9, "db");
        CharSequence charSequence = "DOWNLOAD_TABLE";
        String string3 = "ugcVideoIsVertical";
        boolean bl = ij.a.a(d9, (String)charSequence, string3);
        if (!bl) {
            charSequence = "ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoIsVertical INTEGER NOT NULL DEFAULT 0";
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
        d9.E("ALTER TABLE download_table ADD COLUMN ugcCateLev1Id INTEGER");
        d9.E("ALTER TABLE download_table ADD COLUMN ugcCateLev2Id INTEGER");
        d9.E("ALTER TABLE download_table ADD COLUMN ugcCateLev3Id INTEGER");
        d9.E("ALTER TABLE download_table ADD COLUMN ugcCateLev4Id INTEGER");
        d9.E("ALTER TABLE ugc_video_detail_play ADD COLUMN cateLev1Id INTEGER");
        d9.E("ALTER TABLE ugc_video_detail_play ADD COLUMN cateLev2Id INTEGER");
        d9.E("ALTER TABLE ugc_video_detail_play ADD COLUMN cateLev3Id INTEGER");
        d9.E("ALTER TABLE ugc_video_detail_play ADD COLUMN cateLev4Id INTEGER");
    }
}

