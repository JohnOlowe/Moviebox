/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.mbwidget.data.MatchStatus;
import com.transsion.mbwidget.data.SportMatch;
import kotlin.jvm.internal.Intrinsics;

public final class d {
    public static final d a;

    static {
        d d9;
        a = d9 = new d();
    }

    private d() {
    }

    public final boolean a(SportMatch object) {
        Intrinsics.h(object, "match");
        MatchStatus matchStatus = object.getStatus();
        MatchStatus matchStatus2 = MatchStatus.UNKNOWN;
        boolean bl = true;
        if (matchStatus != matchStatus2 && (object = object.getStatus()) != (matchStatus = MatchStatus.ENDED)) {
            bl = false;
        }
        return bl;
    }

    public final boolean b(SportMatch object) {
        long l8;
        Intrinsics.h(object, "match");
        MatchStatus matchStatus = ((SportMatch)object).getStatus();
        MatchStatus matchStatus2 = MatchStatus.UNKNOWN;
        boolean bl = false;
        boolean bl2 = true;
        if (matchStatus != matchStatus2) {
            if ((object = ((SportMatch)object).getStatus()) == (matchStatus = MatchStatus.ING)) {
                bl = bl2;
            }
            return bl;
        }
        long l9 = System.currentTimeMillis();
        long l10 = l9 - (l8 = ((SportMatch)object).getMatchTime());
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 >= 0) {
            l8 = ((SportMatch)object).getMatchTime();
            long l12 = 0x6DDD00L;
            long l13 = l9 - (l8 += l12);
            long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
            if (l14 <= 0) {
                bl = bl2;
            }
        }
        return bl;
    }
}

