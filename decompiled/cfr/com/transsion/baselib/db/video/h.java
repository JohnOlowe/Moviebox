/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.RoomDatabase;
import androidx.room.util.k;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordDao$DefaultImpls;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.baselib.db.video.e;
import com.transsion.baselib.db.video.f;
import com.transsion.baselib.db.video.g;
import com.transsion.baselib.db.video.h$a;
import com.transsion.baselib.db.video.h$b;
import com.transsion.baselib.db.video.h$c;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import z3.b;

public final class h
implements PlaybackRecordDao {
    private final RoomDatabase a;
    private final androidx.room.g b;
    private final androidx.room.e c;
    private final androidx.room.e d;

    public h(RoomDatabase object) {
        this.a = object;
        this.b = object = new h$a(this);
        this.c = object = new h$b(this);
        this.d = object = new h$c(this);
    }

    public static /* synthetic */ PlaybackRecordTable e(String string2, int n8, int n9, b b9) {
        return h.i(string2, n8, n9, b9);
    }

    public static /* synthetic */ Unit f(h h9, PlaybackRecordTable playbackRecordTable, b b9) {
        return h9.k(playbackRecordTable, b9);
    }

    public static /* synthetic */ Unit g(h h9, PlaybackRecordTable playbackRecordTable, b b9) {
        return h9.j(playbackRecordTable, b9);
    }

    public static List h() {
        return Collections.emptyList();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ PlaybackRecordTable i(String string2, int n8, int n9, b b9) {
        Throwable throwable2;
        z3.e e9;
        block7: {
            boolean bl;
            String string3;
            block6: {
                string3 = string2;
                e9 = b9.D0("SELECT * FROM playback_record_table WHERE subjectId = ? AND se = ? AND ep = ? LIMIT 1");
                bl = true;
                if (string2 == null) {
                    try {
                        e9.g(bl ? 1 : 0);
                        break block6;
                    }
                    catch (Throwable throwable2) {
                        break block7;
                    }
                }
                e9.j(bl ? 1 : 0, string2);
            }
            int n10 = 2;
            int n11 = n8;
            long l8 = n8;
            e9.c(n10, l8);
            n10 = 3;
            n11 = n9;
            l8 = n9;
            e9.c(n10, l8);
            string3 = "subjectId";
            n10 = k.d(e9, string3);
            String string4 = "se";
            n11 = k.d(e9, string4);
            String string5 = "ep";
            int n12 = k.d(e9, string5);
            String string6 = "lastAdStartTimeStamp";
            int n13 = k.d(e9, string6);
            String string7 = "lastAdEndTimeStamp";
            int n14 = k.d(e9, string7);
            String string8 = "rewardUnlock";
            int n15 = k.d(e9, string8);
            boolean bl2 = e9.A0();
            Object object = null;
            if (bl2) {
                bl2 = e9.isNull(n10);
                if (!bl2) {
                    object = e9.n0(n10);
                }
                String string9 = object;
                long l9 = e9.getLong(n11);
                int n16 = (int)l9;
                l8 = e9.getLong(n12);
                int n17 = (int)l8;
                long l10 = e9.getLong(n13);
                long l11 = e9.getLong(n14);
                l8 = e9.getLong(n15);
                n10 = (int)l8;
                if (n10 == 0) {
                    bl = false;
                }
                object = new PlaybackRecordTable(string9, n16, n17, l10, l11, bl);
            }
            e9.close();
            return object;
        }
        e9.close();
        throw throwable2;
    }

    private /* synthetic */ Unit j(PlaybackRecordTable playbackRecordTable, b b9) {
        this.b.d(b9, playbackRecordTable);
        return Unit.a;
    }

    private /* synthetic */ Unit k(PlaybackRecordTable playbackRecordTable, b b9) {
        this.d.c(b9, playbackRecordTable);
        return Unit.a;
    }

    public Object a(String string2, int n8, int n9, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        f f9 = new f(string2, n8, n9);
        return androidx.room.util.b.f(roomDatabase, true, false, f9, continuation);
    }

    public Object b(PlaybackRecordTable playbackRecordTable, Continuation continuation) {
        return PlaybackRecordDao$DefaultImpls.a(this, playbackRecordTable, continuation);
    }

    public Object c(PlaybackRecordTable playbackRecordTable, Continuation continuation) {
        playbackRecordTable.getClass();
        RoomDatabase roomDatabase = this.a;
        g g9 = new g(this, playbackRecordTable);
        return androidx.room.util.b.f(roomDatabase, false, true, g9, continuation);
    }

    public Object d(PlaybackRecordTable playbackRecordTable, Continuation continuation) {
        playbackRecordTable.getClass();
        RoomDatabase roomDatabase = this.a;
        e e9 = new e(this, playbackRecordTable);
        return androidx.room.util.b.f(roomDatabase, false, true, e9, continuation);
    }
}

