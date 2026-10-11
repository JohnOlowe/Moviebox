/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.db;

import androidx.room.RoomDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$a;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$b;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$c;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d;
import mu.a;

public abstract class SubtitleDownloadDatabase
extends RoomDatabase {
    public static final SubtitleDownloadDatabase$d p;
    private static volatile SubtitleDownloadDatabase q;
    private static final SubtitleDownloadDatabase$a r;
    private static final SubtitleDownloadDatabase$b s;
    private static final SubtitleDownloadDatabase$c t;

    static {
        Object object = new SubtitleDownloadDatabase$d(null);
        p = object;
        r = object = new SubtitleDownloadDatabase$a();
        s = object = new SubtitleDownloadDatabase$b();
        t = object = new SubtitleDownloadDatabase$c();
    }

    public static final /* synthetic */ SubtitleDownloadDatabase g0() {
        return q;
    }

    public static final /* synthetic */ SubtitleDownloadDatabase$a h0() {
        return r;
    }

    public static final /* synthetic */ SubtitleDownloadDatabase$b i0() {
        return s;
    }

    public static final /* synthetic */ SubtitleDownloadDatabase$c j0() {
        return t;
    }

    public static final /* synthetic */ void k0(SubtitleDownloadDatabase subtitleDownloadDatabase) {
        q = subtitleDownloadDatabase;
    }

    public abstract a l0();
}

