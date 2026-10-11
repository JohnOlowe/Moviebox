package com.transsion.mbwidget.data;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f55225a = new d();

    private d() {
    }

    public final boolean a(SportMatch sportMatch) {
        Intrinsics.h(sportMatch, "match");
        if (sportMatch.getStatus() == MatchStatus.UNKNOWN || sportMatch.getStatus() == MatchStatus.ENDED) {
            return true;
        }
        return false;
    }

    public final boolean b(SportMatch sportMatch) {
        Intrinsics.h(sportMatch, "match");
        if (sportMatch.getStatus() == MatchStatus.UNKNOWN) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis < sportMatch.getMatchTime() || currentTimeMillis > sportMatch.getMatchTime() + 7200000) {
                return false;
            }
            return true;
        } else if (sportMatch.getStatus() == MatchStatus.ING) {
            return true;
        } else {
            return false;
        }
    }
}
