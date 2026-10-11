/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;

class AsyncServer$5
implements Comparator {
    AsyncServer$5() {
    }

    public int compare(InetAddress inetAddress, InetAddress inetAddress2) {
        boolean bl;
        boolean bl2 = inetAddress instanceof Inet4Address;
        if (bl2 && (bl = inetAddress2 instanceof Inet4Address)) {
            return 0;
        }
        boolean bl3 = inetAddress instanceof Inet6Address;
        if (bl3 && (bl3 = inetAddress2 instanceof Inet6Address)) {
            return 0;
        }
        if (bl2 && (bl3 = inetAddress2 instanceof Inet6Address)) {
            return -1;
        }
        return 1;
    }
}

