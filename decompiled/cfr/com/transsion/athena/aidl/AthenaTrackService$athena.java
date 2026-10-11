/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.aidl;

import com.transsion.athena.aidl.AthenaTrackService;
import com.transsion.athena.athena$athena;
import com.transsion.athena.data.TrackData;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.AthenaAnalytics;

class AthenaTrackService$athena
extends athena$athena {
    AthenaTrackService$athena(AthenaTrackService athenaTrackService) {
    }

    public void a(String string2, TrackData trackData, long l8) {
        Long l9 = l8;
        Object[] objectArray = new Object[]{l9, string2};
        aethna.a("AthenaTrackService receive appId : %d, eventName : %s", objectArray);
        AthenaAnalytics.L(l8).h0(string2, trackData, l8);
    }
}

