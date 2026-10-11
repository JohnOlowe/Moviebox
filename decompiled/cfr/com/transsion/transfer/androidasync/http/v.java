/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.a;
import bv.d;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.http.Protocol;
import com.transsion.transfer.androidasync.http.g$a;
import com.transsion.transfer.androidasync.http.g$c;
import com.transsion.transfer.androidasync.http.g$f;
import com.transsion.transfer.androidasync.http.v$b;
import com.transsion.transfer.androidasync.n;
import com.transsion.transfer.androidasync.s;
import com.transsion.transfer.androidasync.v$a;

public class v
extends com.transsion.transfer.androidasync.http.a0 {
    static boolean i(int n8) {
        int n9 = 100;
        n8 = (n8 < n9 || n8 > (n9 = 199)) && n8 != (n9 = 204) && n8 != (n9 = 304) ? 0 : 1;
        return n8 != 0;
    }

    public void c(g$f object) {
        Protocol protocol;
        Object object2 = Protocol.get(((g$a)object).e);
        if (object2 != null && object2 != (protocol = Protocol.HTTP_1_0) && object2 != (protocol = Protocol.HTTP_1_1)) {
            return;
        }
        object2 = ((g$c)object).g.H();
        boolean bl = object2 instanceof ev.a;
        if (bl) {
            object = ((g$c)object).g.H();
            object.d();
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean f(g$c var1_1) {
        var2_2 /* !! */  = Protocol.get(var1_1.e);
        if (var2_2 /* !! */  != null && var2_2 /* !! */  != (var3_3 = Protocol.HTTP_1_0) && var2_2 /* !! */  != (var3_3 = Protocol.HTTP_1_1)) {
            return super.f(var1_1);
        }
        var2_2 /* !! */  = var1_1.b;
        var3_3 = var2_2 /* !! */ .e();
        if (var3_3 != null) {
            var4_4 = var3_3.length();
            if (var4_4 >= 0) {
                var5_5 = var2_2 /* !! */ .h();
                var6_6 = var3_3.length();
                var7_7 = String.valueOf(var6_6);
                var8_8 = "Content-Length";
                var5_5.f(var8_8, (String)var7_7);
                var5_5 = var1_1.g;
                var7_7 = var1_1.f;
                var5_5.f((s)var7_7);
            } else {
                var7_7 = "close";
                var5_5 = var2_2 /* !! */ .h().c("Connection");
                var4_4 = (int)var7_7.equals(var5_5);
                if (var4_4 != 0) {
                    var5_5 = var1_1.g;
                    var7_7 = var1_1.f;
                    var5_5.f((s)var7_7);
                } else {
                    var2_2 /* !! */ .h().f("Transfer-Encoding", "Chunked");
                    var5_5 = var1_1.g;
                    var8_9 = var1_1.f;
                    var7_7 = new ev.a(var8_9);
                    var5_5.f((s)var7_7);
                }
            }
        }
        var5_5 = var2_2 /* !! */ .n().toString();
        var5_5 = var2_2 /* !! */ .h().g((String)var5_5);
        var7_7 = var5_5.getBytes();
        var9_10 = true;
        if (var3_3 == null || (var10_11 = var3_3.length()) < 0) ** GOTO lbl-1000
        var11_12 = var3_3.length();
        var10_11 = ((Object)var7_7).length;
        if ((var11_12 += var10_11) < (var10_11 = 1024)) {
            var12_13 = var1_1.g.H();
            var3_3 = new n((s)var12_13);
            var3_3.g(var9_10);
            var1_1.g.f((s)var3_3);
            var12_13 = var3_3;
        } else lbl-1000:
        // 2 sources

        {
            var3_3 = var1_1.f;
            var10_11 = 0;
            var12_13 = null;
        }
        var13_14 = new StringBuilder();
        var13_14.append("\n");
        var13_14.append((String)var5_5);
        var5_5 = var13_14.toString();
        var2_2 /* !! */ .u((String)var5_5);
        var2_2 /* !! */  = var1_1.h;
        var5_5 = new com.transsion.transfer.androidasync.http.v$a(this, (a)var2_2 /* !! */ , (n)var12_13);
        a0.h((s)var3_3, (byte[])var7_7, (a)var5_5);
        var2_2 /* !! */  = new v$b(this, var1_1);
        var3_3 = new com.transsion.transfer.androidasync.v();
        var1_1.f.t((d)var3_3);
        var3_3.a((v$a)var2_2 /* !! */ );
        return var9_10;
    }
}

