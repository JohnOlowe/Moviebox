/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncServer;
import java.nio.channels.SelectionKey;

class AsyncServer$9
implements Runnable {
    final /* synthetic */ AsyncServer this$0;

    AsyncServer$9(AsyncServer asyncServer) {
        this.this$0 = asyncServer;
    }

    public void run() {
        Object object = AsyncServer.e(this.this$0);
        if (object == null) {
            return;
        }
        object = new Object();
        ((StringBuilder)object).append("Key Count: ");
        Object object2 = AsyncServer.e(this.this$0).h();
        int n8 = object2.size();
        ((StringBuilder)object).append(n8);
        object = AsyncServer.e(this.this$0).h().iterator();
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            object2 = (SelectionKey)object.next();
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "Key: ";
            stringBuilder.append(string2);
            stringBuilder.append(object2);
        }
    }
}

