package com.transsion.videofloat.manager;

import com.transsion.player.orplayer.g;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    public static final a0 f70040a = new a0();

    /* renamed from: b  reason: collision with root package name */
    private static final Map f70041b = new LinkedHashMap();

    private a0() {
    }

    public final void a(String str, g gVar) {
        Intrinsics.h(str, "tag");
        Intrinsics.h(gVar, "player");
        a.C0299a aVar = a.f27369a;
        a.C0299a.r(aVar, "VideoFloat", new String[]{"PlayerView-----addPlayerView," + str}, false, 4, (Object) null);
        f70041b.put(str, gVar);
    }

    public final g b(String str) {
        Intrinsics.h(str, "tag");
        Map map = f70041b;
        g gVar = (g) map.remove(str);
        if (gVar == null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                a.C0299a aVar = a.f27369a;
                aVar.x("VideoFloat", "PlayerView---player null clear. release, tag:" + str + ", curTag:" + ((String) entry.getKey()), true);
                ((g) entry.getValue()).release();
            }
            f70041b.clear();
        }
        return gVar;
    }

    public final boolean c(g gVar) {
        for (g gVar2 : f70041b.values()) {
            if (Intrinsics.c(gVar2, gVar)) {
                a.C0299a aVar = a.f27369a;
                aVar.c("VideoFloat", "hasPlayerCache，true player:" + gVar, true);
                return true;
            }
            a.C0299a aVar2 = a.f27369a;
            aVar2.c("VideoFloat", "hasPlayerCache，false player:" + gVar + ", cachePayer:" + gVar2, true);
        }
        return false;
    }

    public final void d() {
        f70041b.clear();
    }

    public final void e(String str) {
        Intrinsics.h(str, "tag");
        a.C0299a.f(a.f27369a, "VideoFloat", "PlayerView-----removePlayerView", false, 4, (Object) null);
        f70041b.remove(str);
    }
}
