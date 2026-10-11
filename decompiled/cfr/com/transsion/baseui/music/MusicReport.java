/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import android.text.TextUtils;
import com.blankj.utilcode.util.o;
import com.google.common.reflect.TypeToken;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.music.MusicReport$getLocalHistoryList$personListType$1;
import com.transsion.baseui.music.MusicReport$saveLocal$1;
import com.transsion.baseui.music.n;
import com.transsion.player.mediasession.i;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class MusicReport {
    public static final MusicReport a;

    static {
        MusicReport musicReport;
        a = musicReport = new MusicReport();
    }

    private MusicReport() {
    }

    public static final /* synthetic */ List a(MusicReport musicReport) {
        return musicReport.b();
    }

    private final List b() {
        Object object = b.a.b();
        Object object2 = "music_play_duration";
        String string2 = "";
        boolean bl = TextUtils.isEmpty((CharSequence)(object = ((MMKV)object).getString((String)object2, string2)));
        if (bl) {
            object = new ArrayList();
        } else {
            object2 = new MusicReport$getLocalHistoryList$personListType$1();
            object2 = ((TypeToken)object2).getType();
            string2 = "getType(...)";
            Intrinsics.g(object2, string2);
            object = o.e(object, (Type)object2);
            Intrinsics.e(object);
            object = (List)object;
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c() {
        String string2;
        Object object;
        Object object2;
        Object object3;
        block6: {
            Throwable throwable2;
            block5: {
                try {
                    object3 = Result.Companion;
                    object3 = a;
                    object3 = super.b();
                    boolean bl = object3.isEmpty();
                    if (bl) {
                        return;
                    }
                    object3 = (Iterable)object3;
                    object3 = object3.iterator();
                    while (bl = object3.hasNext()) {
                        object2 = object3.next();
                        object2 = (n)object2;
                        LinkedHashMap<StringBuilder, String> linkedHashMap = new LinkedHashMap<StringBuilder, String>();
                        object = "subject_id";
                        string2 = ((n)object2).h();
                        string2 = String.valueOf(string2);
                        linkedHashMap.put((StringBuilder)object, string2);
                        object = "trace_id";
                        string2 = ((n)object2).d();
                        string2 = String.valueOf(string2);
                        linkedHashMap.put((StringBuilder)object, string2);
                        object = "ops";
                        string2 = ((n)object2).e();
                        string2 = String.valueOf(string2);
                        linkedHashMap.put((StringBuilder)object, string2);
                        object = "play_duration";
                        long l8 = ((n)object2).f();
                        string2 = String.valueOf(l8);
                        linkedHashMap.put((StringBuilder)object, string2);
                        object = "total_duration";
                        l8 = ((n)object2).i();
                        string2 = String.valueOf(l8);
                        linkedHashMap.put((StringBuilder)object, string2);
                        object = "video_bitrate";
                        int n8 = ((n)object2).j();
                        string2 = String.valueOf(n8);
                        linkedHashMap.put((StringBuilder)object, string2);
                        object = "audio_bitrate";
                        n8 = ((n)object2).a();
                        string2 = String.valueOf(n8);
                        linkedHashMap.put((StringBuilder)object, string2);
                        object = "float_play_duration";
                        l8 = ((n)object2).b();
                        string2 = String.valueOf(l8);
                        linkedHashMap.put((StringBuilder)object, string2);
                        object = "in_bg_play_duration";
                        l8 = ((n)object2).c();
                        string2 = String.valueOf(l8);
                        linkedHashMap.put((StringBuilder)object, string2);
                        object = hj.i.a;
                        string2 = "music_play";
                        String string3 = "music_play";
                        long l9 = ((n)object2).f();
                        ((hj.i)object).H(string2, string3, l9, linkedHashMap);
                        object2 = i.a;
                        object = new StringBuilder();
                        string2 = "MusicReport --> report() --> \u4e0a\u62a5\u64ad\u653e\u65f6\u957f = ";
                        ((StringBuilder)object).append(string2);
                        ((StringBuilder)object).append(linkedHashMap);
                        object = ((StringBuilder)object).toString();
                        ((i)object2).a((String)object);
                        object2 = b.a;
                        object2 = ((b)object2).b();
                        object = "music_play_duration";
                        ((MMKV)object2).remove((String)object);
                    }
                }
                catch (Throwable throwable2) {
                    break block5;
                }
                object3 = Unit.a;
                object3 = Result.constructor-impl(object3);
                break block6;
            }
            object2 = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object3 = Result.exceptionOrNull-impl(object3);
        if (object3 == null) {
            return;
        }
        object2 = i.a;
        object = new StringBuilder();
        string2 = "MusicReport --> report() --> it = ";
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(object3);
        object3 = ((StringBuilder)object).toString();
        ((i)object2).b((String)object3);
    }

    public final void d(n n8) {
        Intrinsics.h(n8, "musicPlayDurationBean");
        n0 n02 = o0.a(y0.b());
        MusicReport$saveLocal$1 musicReport$saveLocal$1 = new MusicReport$saveLocal$1(n8, null);
        kotlinx.coroutines.i.d(n02, null, null, musicReport$saveLocal$1, 3, null);
    }
}

