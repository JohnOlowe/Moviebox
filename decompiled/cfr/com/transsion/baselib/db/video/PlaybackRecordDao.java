/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.PlaybackRecordTable;
import kotlin.coroutines.Continuation;

public interface PlaybackRecordDao {
    public Object a(String var1, int var2, int var3, Continuation var4);

    public Object b(PlaybackRecordTable var1, Continuation var2);

    public Object c(PlaybackRecordTable var1, Continuation var2);

    public Object d(PlaybackRecordTable var1, Continuation var2);
}

