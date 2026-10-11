/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.client;

import android.os.Build;
import com.transsion.transfer.androidasync.http.h;
import com.transsion.transfer.androidasync.http.i;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.k;
import com.transsion.transfer.impl.client.l;
import com.transsion.transfer.impl.e;
import jv.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mv.a;

public final class TransferClient$a {
    private TransferClient$a() {
    }

    public /* synthetic */ TransferClient$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ Unit a(Function0 function0) {
        return TransferClient$a.f(function0);
    }

    public static /* synthetic */ Unit b(Function0 function0) {
        return TransferClient$a.n(function0);
    }

    private static final Unit f(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    private final String h() {
        long l8 = System.currentTimeMillis();
        String string2 = Build.BRAND;
        String string3 = Build.MODEL;
        String string4 = Build.PRODUCT;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(l8);
        stringBuilder.append("&1000&");
        stringBuilder.append(string2);
        String string5 = "&";
        stringBuilder.append(string5);
        stringBuilder.append(string3);
        stringBuilder.append(string5);
        stringBuilder.append(string4);
        return d.b(stringBuilder.toString());
    }

    public static /* synthetic */ void m(TransferClient$a transferClient$a, String string2, String string3, String string4, Function0 function0, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            string4 = transferClient$a.h();
        }
        transferClient$a.l(string2, string3, string4, function0);
    }

    private static final Unit n(Function0 function0) {
        function0.invoke();
        TransferClient.M(null);
        return Unit.a;
    }

    public final h c(String string2, String string3, String string4) {
        Intrinsics.h(string2, "url");
        String string5 = "clientIp";
        Intrinsics.h(string3, string5);
        String string6 = "transferId";
        Intrinsics.h(string4, string6);
        h h9 = new h(string2);
        h9.c(string5, string3);
        h9.c(string6, string4);
        h9.c("transferProtocolVersion", "1");
        h9.y(3000);
        return h9;
    }

    public final i d(String string2, String string3, String string4) {
        Intrinsics.h(string2, "url");
        String string5 = "clientIp";
        Intrinsics.h(string3, string5);
        String string6 = "transferId";
        Intrinsics.h(string4, string6);
        i i8 = new i(string2);
        i8.c(string5, string3);
        i8.c(string6, string4);
        i8.c("transferProtocolVersion", "1");
        i8.y(3000);
        return i8;
    }

    public final void e(Function0 function0) {
        TransferClient.P(null);
        TransferClient.L(null);
        TransferClient.R(null);
        a.a.b();
        e e9 = TransferClient.B();
        if (e9 == null) {
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            e9 = TransferClient.B();
            if (e9 != null) {
                k k8 = new k(function0);
                e9.c(k8);
            }
            TransferClient.M(null);
        }
    }

    public final boolean g() {
        String string2 = TransferClient.E();
        int n8 = 0;
        if (string2 != null) {
            int n9 = string2.length();
            int n10 = 1;
            if (n9 == 0) {
                n9 = n10;
            } else {
                n9 = 0;
                string2 = null;
            }
            if ((n9 ^= n10) == n10 && (string2 = TransferClient.w()) != null) {
                n9 = string2.length();
                if (n9 == 0) {
                    n9 = n10;
                } else {
                    n9 = 0;
                    string2 = null;
                }
                if ((n9 ^= n10) == n10 && (string2 = TransferClient.H()) != null) {
                    n9 = string2.length();
                    if (n9 == 0) {
                        n9 = n10;
                    } else {
                        n9 = 0;
                        string2 = null;
                    }
                    if ((n9 ^= n10) == n10) {
                        n8 = n10;
                    }
                }
            }
        }
        return n8 != 0;
    }

    public final e i() {
        e e9 = TransferClient.B();
        if (e9 == null) {
            synchronized (this) {
                String string2 = TransferClient.E();
                Intrinsics.e(string2);
                String string3 = TransferClient.w();
                Intrinsics.e(string3);
                String string4 = TransferClient.H();
                Intrinsics.e(string4);
                e9 = new TransferClient(string2, string3, string4, null);
                TransferClient.M(e9);
            }
        }
        return e9;
    }

    public final String j() {
        return TransferClient.G();
    }

    public final String k() {
        return TransferClient.H();
    }

    public final void l(String object, String object2, String string2, Function0 function0) {
        Intrinsics.h(object, "serverIpNew");
        Intrinsics.h(object2, "clientIpNew");
        Intrinsics.h(string2, "transferIdNew");
        String string3 = "callback";
        Intrinsics.h(function0, string3);
        TransferClient.P((String)object);
        TransferClient.L((String)object2);
        TransferClient.R(string2);
        object = TransferClient.B();
        if (object == null) {
            function0.invoke();
        } else {
            object = TransferClient.B();
            if (object != null) {
                object2 = new l(function0);
                object.c((Function0)object2);
            }
        }
    }
}

