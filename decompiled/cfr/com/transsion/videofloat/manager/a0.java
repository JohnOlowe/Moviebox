/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.transsion.player.orplayer.g;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class a0 {
    public static final a0 a;
    private static final Map b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a = linkedHashMap;
        b = linkedHashMap = new LinkedHashMap();
    }

    private a0() {
    }

    public final void a(String string2, g g9) {
        Intrinsics.h(string2, "tag");
        Intrinsics.h(g9, "player");
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("PlayerView-----addPlayerView,");
        charSequence.append(string2);
        charSequence = charSequence.toString();
        String[] stringArray = new String[]{charSequence};
        a$a.r(a$a, "VideoFloat", stringArray, false, 4, null);
        b.put(string2, g9);
    }

    public final g b(String object) {
        boolean bl;
        Intrinsics.h(object, "tag");
        Object object2 = b;
        g g9 = (g)object2.remove(object);
        if (g9 == null && !(bl = object2.isEmpty())) {
            object2 = object2.entrySet().iterator();
            while (bl = object2.hasNext()) {
                Object object3 = (Map.Entry)object2.next();
                String string2 = (String)object3.getKey();
                object3 = (g)object3.getValue();
                a$a a$a = lg.a.a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PlayerView---player null clear. release, tag:");
                stringBuilder.append((String)object);
                stringBuilder.append(", curTag:");
                stringBuilder.append(string2);
                string2 = stringBuilder.toString();
                boolean bl2 = true;
                String string3 = "VideoFloat";
                a$a.x(string3, string2, bl2);
                object3.release();
            }
            object = b;
            object.clear();
        }
        return g9;
    }

    public final boolean c(g object) {
        boolean bl;
        Object object2 = ((Iterable)b.values()).iterator();
        while (bl = object2.hasNext()) {
            Object object3 = (g)object2.next();
            boolean bl2 = Intrinsics.c(object3, object);
            String string2 = "VideoFloat";
            boolean bl3 = true;
            if (bl2) {
                object2 = lg.a.a;
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("hasPlayerCache\uff0ctrue player:");
                ((StringBuilder)object3).append(object);
                object = ((StringBuilder)object3).toString();
                ((a$a)object2).c(string2, (String)object, bl3);
                return bl3;
            }
            a$a a$a = lg.a.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("hasPlayerCache\uff0cfalse player:");
            stringBuilder.append(object);
            String string3 = ", cachePayer:";
            stringBuilder.append(string3);
            stringBuilder.append(object3);
            object3 = stringBuilder.toString();
            a$a.c(string2, (String)object3, bl3);
        }
        return false;
    }

    public final void d() {
        b.clear();
    }

    public final void e(String string2) {
        Intrinsics.h(string2, "tag");
        a$a.f(lg.a.a, "VideoFloat", "PlayerView-----removePlayerView", false, 4, null);
        b.remove(string2);
    }
}

