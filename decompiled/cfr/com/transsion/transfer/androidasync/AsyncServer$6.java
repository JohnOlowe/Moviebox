/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.AsyncServer$6$1;
import com.transsion.transfer.androidasync.AsyncServer$6$2;
import com.transsion.transfer.androidasync.HostnameResolutionException;
import com.transsion.transfer.androidasync.future.w;
import java.net.InetAddress;
import java.util.Arrays;

class AsyncServer$6
implements Runnable {
    final /* synthetic */ AsyncServer this$0;
    final /* synthetic */ String val$host;
    final /* synthetic */ w val$ret;

    AsyncServer$6(AsyncServer asyncServer, String string2, w w8) {
        this.this$0 = asyncServer;
        this.val$host = string2;
        this.val$ret = w8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        Exception exception2;
        block3: {
            Object object;
            InetAddress[] inetAddressArray;
            try {
                int n8;
                inetAddressArray = this.val$host;
                inetAddressArray = InetAddress.getAllByName((String)inetAddressArray);
                object = AsyncServer.g();
                Arrays.sort(inetAddressArray, object);
                if (inetAddressArray != null && (n8 = inetAddressArray.length) != 0) {
                    object = this.this$0;
                    AsyncServer$6$1 asyncServer$6$1 = new AsyncServer$6$1(this, inetAddressArray);
                    ((AsyncServer)object).D(asyncServer$6$1);
                    return;
                }
            }
            catch (Exception exception2) {
                break block3;
            }
            object = "no addresses for host";
            inetAddressArray = new HostnameResolutionException((String)object);
            throw inetAddressArray;
        }
        AsyncServer asyncServer = this.this$0;
        AsyncServer$6$2 asyncServer$6$2 = new AsyncServer$6$2(this, exception2);
        asyncServer.D(asyncServer$6$2);
    }
}

