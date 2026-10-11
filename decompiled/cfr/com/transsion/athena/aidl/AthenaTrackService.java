/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.transsion.athena.aidl.AthenaTrackService$athena;
import com.transsion.athena.athena$athena;
import com.transsion.athena.taaneh.aethna;

public class AthenaTrackService
extends Service {
    private final athena$athena a;

    public AthenaTrackService() {
        AthenaTrackService$athena athenaTrackService$athena = new AthenaTrackService$athena(this);
        this.a = athenaTrackService$athena;
    }

    public IBinder onBind(Intent intent) {
        aethna.a("AthenaTrackService onBind");
        return this.a;
    }

    public boolean onUnbind(Intent intent) {
        aethna.a("AthenaTrackService onUnbind");
        return super.onUnbind(intent);
    }
}

