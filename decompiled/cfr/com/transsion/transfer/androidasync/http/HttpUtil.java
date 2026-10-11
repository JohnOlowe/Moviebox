/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.a;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.http.BodyDecoderException;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.HttpUtil$EndEmitter;
import com.transsion.transfer.androidasync.http.Protocol;
import com.transsion.transfer.androidasync.http.filter.ChunkedInputFilter;
import com.transsion.transfer.androidasync.p;
import cv.b;
import cv.c;
import cv.f;
import cv.h;
import ev.d;

public class HttpUtil {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static long a(Headers object) {
        String string2 = "Content-Length";
        object = ((Headers)object).c(string2);
        long l8 = -1;
        if (object == null) {
            return l8;
        }
        try {
            return Long.parseLong((String)object);
        }
        catch (NumberFormatException numberFormatException) {
            return l8;
        }
    }

    public static cv.a b(p object, a object2, Headers headers) {
        object = headers.c("Content-Type");
        if (object != null) {
            String string2;
            int n8;
            int n9;
            object2 = ((String)object).split(";");
            int n10 = 0;
            headers = null;
            for (n9 = 0; n9 < (n8 = ((String[])object2).length); ++n9) {
                object2[n9] = string2 = object2[n9].trim();
            }
            n9 = ((String[])object2).length;
            while (n10 < n9) {
                String string3 = "application/x-www-form-urlencoded";
                string2 = object2[n10];
                boolean bl = string3.equals(string2);
                if (bl) {
                    object = new h();
                    return object;
                }
                string3 = "application/json";
                bl = string3.equals(string2);
                if (bl) {
                    object = new b();
                    return object;
                }
                string3 = "text/plain";
                bl = string3.equals(string2);
                if (bl) {
                    object = new f();
                    return object;
                }
                if (string2 != null && (n8 = (int)(string2.startsWith(string3 = "multipart/") ? 1 : 0)) != 0) {
                    object2 = new c((String)object);
                    return object2;
                }
                ++n10;
            }
        }
        return null;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static p c(p var0, Protocol var1_1, Headers var2_2, boolean var3_3) {
        block14: {
            var4_4 = -1;
            var1_1 = "Content-Length";
            try {
                var1_1 = var2_2.c((String)var1_1);
                if (var1_1 == null) break block14;
            }
            catch (NumberFormatException v0) {}
            var6_5 = Long.parseLong((String)var1_1);
        }
        var6_5 = var4_4;
        var8_6 = var4_4 == var6_5 ? 0 : (var4_4 < var6_5 ? -1 : 1);
        var9_7 = null;
        if (var8_6 != false) {
            var10_8 = 0L;
            cfr_temp_0 = var6_5 - var10_8;
            var8_6 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
            if (var8_6 < 0) {
                var1_1 = var0.a();
                var2_2 = new BodyDecoderException("not using chunked encoding, and no content-length found.");
                var1_1 = HttpUtil$EndEmitter.P((AsyncServer)var1_1, (Exception)var2_2);
                var1_1.N(var0);
                return var1_1;
            }
            if (var8_6 == false) {
                var1_1 = HttpUtil$EndEmitter.P(var0.a(), null);
                var1_1.N(var0);
                return var1_1;
            }
            var1_1 = new ev.b(var6_5);
            var1_1.N(var0);
lbl30:
            // 2 sources

            while (true) {
                var0 = var1_1;
                break;
            }
        } else {
            var12_9 = "chunked";
            var1_1 = var2_2.c("Transfer-Encoding");
            var8_6 = (long)var12_9.equalsIgnoreCase((String)var1_1);
            if (var8_6 != false) {
                var1_1 = new ChunkedInputFilter();
                var1_1.N(var0);
                ** continue;
            }
            if (var3_3) {
                var1_1 = HttpUtil$EndEmitter.P(var0.a(), null);
                var1_1.N(var0);
                return var1_1;
            }
        }
        var1_1 = "Content-Encoding";
        var13_10 = var2_2.c((String)var1_1);
        var9_7 = "gzip";
        var3_3 = var9_7.equals(var13_10);
        if (var3_3) {
            var1_1 = new ev.c();
            var1_1.N(var0);
lbl51:
            // 2 sources

            while (true) {
                var0 = var1_1;
                break;
            }
        } else {
            var13_10 = "deflate";
            var8_6 = (long)var13_10.equals(var1_1 = var2_2.c((String)var1_1));
            if (var8_6 != false) {
                var1_1 = new d();
                var1_1.N(var0);
                ** continue;
            }
        }
        return var0;
    }

    public static boolean d(Protocol protocol, Headers object) {
        String string2 = "Connection";
        if ((object = ((Headers)object).c(string2)) == null) {
            boolean bl;
            object = Protocol.HTTP_1_1;
            if (protocol == object) {
                bl = true;
            } else {
                bl = false;
                protocol = null;
            }
            return bl;
        }
        return "keep-alive".equalsIgnoreCase((String)object);
    }

    public static boolean e(String object, Headers object2) {
        String string2 = "Connection";
        if ((object2 = ((Headers)object2).c(string2)) == null) {
            boolean bl;
            if ((object = Protocol.get(object)) == (object2 = Protocol.HTTP_1_1)) {
                bl = true;
            } else {
                bl = false;
                object = null;
            }
            return bl;
        }
        return "keep-alive".equalsIgnoreCase((String)object2);
    }
}

