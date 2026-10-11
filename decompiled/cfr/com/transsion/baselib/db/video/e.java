/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.baselib.db.video.h;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class e
implements Function1 {
    public final /* synthetic */ h a;
    public final /* synthetic */ PlaybackRecordTable b;

    public /* synthetic */ e(h h9, PlaybackRecordTable playbackRecordTable) {
        this.a = h9;
        this.b = playbackRecordTable;
    }

    public final Object invoke(Object object) {
        h h9 = this.a;
        PlaybackRecordTable playbackRecordTable = this.b;
        object = (b)object;
        return h.f(h9, playbackRecordTable, (b)object);
    }
}

