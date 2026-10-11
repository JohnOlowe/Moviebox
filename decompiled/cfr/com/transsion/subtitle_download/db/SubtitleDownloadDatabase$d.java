/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.db;

import android.content.Context;
import androidx.room.RoomDatabase$a;
import androidx.room.RoomDatabase$b;
import androidx.room.q;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$b;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$c;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class SubtitleDownloadDatabase$d {
    private SubtitleDownloadDatabase$d() {
    }

    public /* synthetic */ SubtitleDownloadDatabase$d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final SubtitleDownloadDatabase a(Context object) {
        object = ((Context)object).getApplicationContext();
        Intrinsics.g(object, "getApplicationContext(...)");
        object = q.a((Context)object, SubtitleDownloadDatabase.class, "oneroom-subtitle-db").c();
        Object object2 = SubtitleDownloadDatabase.h0();
        SubtitleDownloadDatabase$b subtitleDownloadDatabase$b = SubtitleDownloadDatabase.i0();
        SubtitleDownloadDatabase$c subtitleDownloadDatabase$c = SubtitleDownloadDatabase.j0();
        c[] cArray = new c[]{object2, subtitleDownloadDatabase$b, subtitleDownloadDatabase$c};
        object = ((RoomDatabase$a)object).b(cArray);
        object2 = new SubtitleDownloadDatabase$d$a();
        return (SubtitleDownloadDatabase)((RoomDatabase$a)object).a((RoomDatabase$b)object2).d();
    }

    public final SubtitleDownloadDatabase b(Context object) {
        Object object2;
        block9: {
            Intrinsics.h(object, "context");
            object2 = SubtitleDownloadDatabase.g0();
            if (object2 == null) {
                synchronized (this) {
                    Throwable throwable2;
                    block8: {
                        block7: {
                            try {
                                object2 = SubtitleDownloadDatabase.g0();
                                if (object2 != null) break block7;
                            }
                            catch (Throwable throwable2) {
                                break block8;
                            }
                            object2 = SubtitleDownloadDatabase.p;
                            object = super.a((Context)object);
                            SubtitleDownloadDatabase.k0((SubtitleDownloadDatabase)object);
                            object2 = object;
                        }
                        break block9;
                    }
                    throw throwable2;
                }
            }
        }
        return object2;
    }
}

