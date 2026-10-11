/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.Protocol$1;
import com.transsion.transfer.androidasync.http.Protocol$2;
import com.transsion.transfer.androidasync.http.x;
import java.util.Hashtable;
import java.util.Locale;

public class Protocol
extends Enum {
    private static final /* synthetic */ Protocol[] $VALUES;
    public static final /* enum */ Protocol HTTP_1_0;
    public static final /* enum */ Protocol HTTP_1_1;
    public static final /* enum */ Protocol HTTP_2;
    public static final /* enum */ Protocol SPDY_3;
    private static final Hashtable protocols;
    private final String protocol;

    private static /* synthetic */ Protocol[] $values() {
        Protocol protocol = HTTP_1_0;
        protocol = HTTP_1_1;
        protocol = SPDY_3;
        protocol = HTTP_2;
        Protocol[] protocolArray = new Protocol[]{protocol, protocol, protocol, protocol};
        return protocolArray;
    }

    static {
        Hashtable<Object, Protocol> hashtable;
        Protocol protocol;
        Object object;
        HTTP_1_0 = object = new Protocol("HTTP_1_0", 0, "http/1.0");
        HTTP_1_1 = protocol = new Protocol("HTTP_1_1", 1, "http/1.1");
        Protocol$1 protocol$1 = new Protocol$1("SPDY_3", 2, "spdy/3.1", null);
        SPDY_3 = protocol$1;
        Protocol$2 protocol$2 = new Protocol$2("HTTP_2", 3, "h2-13", null);
        HTTP_2 = protocol$2;
        $VALUES = Protocol.$values();
        protocols = hashtable = new Hashtable<Object, Protocol>();
        String string2 = object.toString();
        hashtable.put(string2, (Protocol)((Object)object));
        object = protocol.toString();
        hashtable.put(object, protocol);
        object = protocol$1.toString();
        hashtable.put(object, protocol$1);
        object = protocol$2.toString();
        hashtable.put(object, protocol$2);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Protocol() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.protocol = var3_2;
    }

    /*
     * WARNING - void declaration
     */
    /* synthetic */ Protocol(String string2, x x8) {
        this((String)var1_-1, (int)x8, (String)var3_2);
        void var3_2;
        void var1_-1;
    }

    public static Protocol get(String string2) {
        if (string2 == null) {
            return null;
        }
        Hashtable hashtable = protocols;
        Locale locale = Locale.US;
        string2 = string2.toLowerCase(locale);
        return (Protocol)((Object)hashtable.get(string2));
    }

    public static Protocol valueOf(String string2) {
        return Enum.valueOf(Protocol.class, string2);
    }

    public static Protocol[] values() {
        return (Protocol[])$VALUES.clone();
    }

    public boolean needsSpdyConnection() {
        return false;
    }

    public String toString() {
        return this.protocol;
    }
}

