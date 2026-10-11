package com.transsion.baseui.music;

import android.text.TextUtils;
import com.blankj.utilcode.util.o;
import com.transsion.baselib.report.launch.b;
import hj.i;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class MusicReport {

    /* renamed from: a  reason: collision with root package name */
    public static final MusicReport f52668a = new MusicReport();

    private MusicReport() {
    }

    /* access modifiers changed from: private */
    public final List b() {
        String string = b.f1681a.b().getString("music_play_duration", "");
        if (TextUtils.isEmpty(string)) {
            return new ArrayList();
        }
        Type type = new MusicReport$getLocalHistoryList$personListType$1().getType();
        Intrinsics.g(type, "getType(...)");
        Object e11 = o.e(string, type);
        Intrinsics.e(e11);
        return (List) e11;
    }

    public final void c() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            List<n> b11 = f52668a.b();
            if (!b11.isEmpty()) {
                for (n nVar : b11) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("subject_id", String.valueOf(nVar.h()));
                    linkedHashMap.put("trace_id", String.valueOf(nVar.d()));
                    linkedHashMap.put("ops", String.valueOf(nVar.e()));
                    linkedHashMap.put("play_duration", String.valueOf(nVar.f()));
                    linkedHashMap.put("total_duration", String.valueOf(nVar.i()));
                    linkedHashMap.put("video_bitrate", String.valueOf(nVar.j()));
                    linkedHashMap.put("audio_bitrate", String.valueOf(nVar.a()));
                    linkedHashMap.put("float_play_duration", String.valueOf(nVar.b()));
                    linkedHashMap.put("in_bg_play_duration", String.valueOf(nVar.c()));
                    i.f61672a.H("music_play", "music_play", nVar.f(), linkedHashMap);
                    com.transsion.player.mediasession.i iVar = com.transsion.player.mediasession.i.f57297a;
                    iVar.a("MusicReport --> report() --> 上报播放时长 = " + linkedHashMap);
                    b.f1681a.b().remove("music_play_duration");
                }
                obj = Result.m1constructorimpl(Unit.f74408a);
                Throwable r02 = Result.m4exceptionOrNullimpl(obj);
                if (r02 != null) {
                    com.transsion.player.mediasession.i iVar2 = com.transsion.player.mediasession.i.f57297a;
                    iVar2.b("MusicReport --> report() --> it = " + r02);
                }
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public final void d(n nVar) {
        Intrinsics.h(nVar, "musicPlayDurationBean");
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new MusicReport$saveLocal$1(nVar, (Continuation<? super MusicReport$saveLocal$1>) null), 3, (Object) null);
    }
}
