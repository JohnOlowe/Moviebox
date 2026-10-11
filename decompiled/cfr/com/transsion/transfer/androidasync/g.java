/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.future.y;
import java.net.InetAddress;

public final class g
implements y {
    public final Object then(Object object) {
        return AsyncServer.c((InetAddress[])object);
    }
}

