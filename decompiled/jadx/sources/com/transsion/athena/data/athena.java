package com.transsion.athena.data;

import com.transsion.athena.taaneh.aethna;
import com.transsion.athena.taaneh.anehat;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: source */
public class athena {

    /* renamed from: a  reason: collision with root package name */
    private static int f52000a;

    /* renamed from: b  reason: collision with root package name */
    private static CopyOnWriteArrayList<Integer> f52001b = new CopyOnWriteArrayList<>();

    public static boolean a(int i11) {
        if (!f52001b.contains(Integer.valueOf(i11))) {
            return f52001b.add(Integer.valueOf(i11));
        }
        return false;
    }

    public static void b(int i11) {
        if (f52000a != 0) {
            aethna.a("The host appId has been set 2 times");
        }
        f52000a = i11;
    }

    public static boolean a(long j11) {
        return f52001b.contains(Integer.valueOf(anehat.a(j11)));
    }

    public static CopyOnWriteArrayList<Integer> a() {
        return f52001b;
    }

    public static int b() {
        return f52000a;
    }
}
