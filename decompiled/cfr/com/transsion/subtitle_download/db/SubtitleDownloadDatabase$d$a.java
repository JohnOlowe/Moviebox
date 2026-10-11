/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.db;

import a4.d;
import androidx.room.RoomDatabase$b;
import com.transsion.subtitle_download.utils.b;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleDownloadDatabase$d$a
extends RoomDatabase$b {
    SubtitleDownloadDatabase$d$a() {
    }

    public void a(d object) {
        Intrinsics.h(object, "db");
        super.a((d)object);
        b b9 = b.a;
        object = object.getPath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubtitleDownloadDataBase --> getInstance() --> buildDatabase() --> onCreate() --> db_name is = ");
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        b9.b((String)object);
    }

    public void e(d d9) {
        Intrinsics.h(d9, "db");
        super.e(d9);
        b.a.b("SubtitleDownloadDataBase --> getInstance() --> buildDatabase() --> onOpen()");
    }
}

