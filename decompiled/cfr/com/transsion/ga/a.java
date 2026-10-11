/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ga;

import com.transsion.athena.data.TrackData;
import com.transsion.ga.AthenaAnalytics;

public final class a
implements Runnable {
    public final /* synthetic */ AthenaAnalytics a;
    public final /* synthetic */ String b;
    public final /* synthetic */ TrackData c;
    public final /* synthetic */ long d;

    public /* synthetic */ a(AthenaAnalytics athenaAnalytics, String string2, TrackData trackData, long l8) {
        this.a = athenaAnalytics;
        this.b = string2;
        this.c = trackData;
        this.d = l8;
    }

    public final void run() {
        AthenaAnalytics athenaAnalytics = this.a;
        String string2 = this.b;
        TrackData trackData = this.c;
        long l8 = this.d;
        AthenaAnalytics.b(athenaAnalytics, string2, trackData, l8);
    }
}

