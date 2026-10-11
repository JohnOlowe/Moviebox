/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import com.transsion.transfer.androidasync.http.b0;
import com.transsion.transfer.impl.PingPongHelper;
import com.transsion.transfer.impl.PingPongHelper$a;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.TransferClient$a;
import com.transsion.transfer.impl.client.m;
import com.transsion.transfer.impl.client.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class TransferClient$g
implements PingPongHelper$a {
    final /* synthetic */ TransferClient a;

    TransferClient$g(TransferClient transferClient) {
        this.a = transferClient;
    }

    public static /* synthetic */ Unit b(TransferClient transferClient, boolean bl, String string2) {
        return TransferClient$g.c(transferClient, bl, string2);
    }

    private static final Unit c(TransferClient object, boolean bl, String object2) {
        String string2 = "error";
        Intrinsics.h(object2, string2);
        if (!bl) {
            TransferClient.t.j();
            bl = false;
            TransferClient.Q((TransferClient)object, null);
            TransferClient.D((TransferClient)object).M();
            object2 = TransferClient.z((TransferClient)object);
            ((o)object2).q();
            TransferClient.O((TransferClient)object, null);
        } else {
            object = TransferClient.t;
            ((TransferClient$a)object).j();
        }
        return Unit.a;
    }

    public void a(String object, b0 object2) {
        Intrinsics.h(object, "remoteIp");
        Intrinsics.h(object2, "socket");
        TransferClient.t.j();
        boolean bl = TransferClient.y(this.a);
        String string2 = TransferClient.F(this.a);
        String string3 = TransferClient.x(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "client detach socket has closed, disconnectByUser:";
        stringBuilder.append(string4);
        stringBuilder.append(bl);
        stringBuilder.append(", serverIp: ");
        stringBuilder.append(string2);
        stringBuilder.append(", clientIp: ");
        stringBuilder.append(string3);
        stringBuilder.append(", start auto connect");
        object2.close();
        object = TransferClient.C(this.a);
        if (object != null) {
            ((PingPongHelper)object).o();
        }
        object = this.a;
        object2 = null;
        TransferClient.N((TransferClient)object, null);
        object = this.a;
        bl = TransferClient.y((TransferClient)object);
        if (!bl) {
            object = this.a;
            object2 = new m((TransferClient)object);
            TransferClient.v((TransferClient)object, (Function2)object2);
        }
    }
}

