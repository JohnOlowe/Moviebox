package com.transsion.transfer.androidasync.util;

import java.io.Closeable;

/* compiled from: source */
public class d {
    public static void a(Closeable... closeableArr) {
        if (closeableArr != null) {
            for (Closeable closeable : closeableArr) {
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }
}
