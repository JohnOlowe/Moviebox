package com.transsion.transfer.wifi.connect;

import android.net.Network;
import java.net.InetAddress;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public interface b {
    void a(Network network);

    void b(int i11);

    void c(InetAddress inetAddress);

    void d(int i11);

    void e(String str);

    void onStart();

    /* compiled from: source */
    public static final class a {
        public static void b(b bVar, Network network) {
            Intrinsics.h(network, "network");
        }

        public static void c(b bVar, String str) {
            Intrinsics.h(str, "ip");
        }

        public static void d(b bVar) {
        }

        public static void a(b bVar, int i11) {
        }

        public static void e(b bVar, InetAddress inetAddress) {
        }
    }
}
