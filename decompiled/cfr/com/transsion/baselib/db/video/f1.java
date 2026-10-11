/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.RoomDatabase;
import androidx.room.g;
import com.transsion.baselib.db.video.e1;
import com.transsion.baselib.db.video.f1$a;
import java.util.Collections;
import java.util.List;

public final class f1
implements e1 {
    private final RoomDatabase a;
    private final g b;

    public f1(RoomDatabase object) {
        this.a = object;
        this.b = object = new f1$a(this);
    }

    public static List a() {
        return Collections.emptyList();
    }
}

