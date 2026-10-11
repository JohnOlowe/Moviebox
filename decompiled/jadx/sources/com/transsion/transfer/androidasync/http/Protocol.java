package com.transsion.transfer.androidasync.http;

import java.util.Hashtable;
import java.util.Locale;

/* compiled from: source */
public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1", (int) null) {
        public boolean needsSpdyConnection() {
            return true;
        }
    },
    HTTP_2("h2-13", (int) null) {
        public boolean needsSpdyConnection() {
            return true;
        }
    };
    
    private static final Hashtable<String, Protocol> protocols = null;
    private final String protocol;

    static {
        Protocol protocol2;
        Protocol protocol3;
        AnonymousClass1 r22;
        AnonymousClass2 r32;
        Hashtable<String, Protocol> hashtable = new Hashtable<>();
        protocols = hashtable;
        hashtable.put(protocol2.toString(), protocol2);
        hashtable.put(protocol3.toString(), protocol3);
        hashtable.put(r22.toString(), r22);
        hashtable.put(r32.toString(), r32);
    }

    public static Protocol get(String str) {
        if (str == null) {
            return null;
        }
        return protocols.get(str.toLowerCase(Locale.US));
    }

    public boolean needsSpdyConnection() {
        return false;
    }

    public String toString() {
        return this.protocol;
    }

    private Protocol(String str) {
        this.protocol = str;
    }
}
