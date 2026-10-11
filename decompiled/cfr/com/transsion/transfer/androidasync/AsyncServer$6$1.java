/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncServer$6;
import com.transsion.transfer.androidasync.future.w;
import java.net.InetAddress;

class AsyncServer$6$1
implements Runnable {
    final /* synthetic */ AsyncServer$6 this$1;
    final /* synthetic */ InetAddress[] val$result;

    AsyncServer$6$1(AsyncServer$6 var1_1, InetAddress[] inetAddressArray) {
        this.this$1 = var1_1;
        this.val$result = inetAddressArray;
    }

    public void run() {
        w w8 = this.this$1.val$ret;
        InetAddress[] inetAddressArray = this.val$result;
        w8.H(null, inetAddressArray);
    }
}

