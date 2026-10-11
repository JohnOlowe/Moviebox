package com.transsion.home.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.cloud.tmc.integration.params.TmcStartParams;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ol.c;

/* compiled from: source */
public final class MovieViewModel extends b {

    /* renamed from: f  reason: collision with root package name */
    public static final a f1812f = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    public static final int f1813g = 8;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f1814b = LazyKt.b(new j());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f1815c = LazyKt.b(new k());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f1816d = LazyKt.b(new l());
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final c f1817e = ((c) zg.c.f2522e.a().h(c.class));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MovieViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final b0 g() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 o() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 p() {
        return new b0();
    }

    public final void h(Integer num, String str) {
        Intrinsics.h(str, "version");
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new MovieViewModel$getFilterItems$1(this, num, str, (Continuation<? super MovieViewModel$getFilterItems$1>) null), 2, (Object) null);
    }

    public final LiveData i() {
        return j();
    }

    public final b0 j() {
        return (b0) this.f1814b.getValue();
    }

    public final void k(int i11, int i12, String str, Map map, boolean z10) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("page", (Number) Integer.valueOf(i11));
        jsonObject.addProperty("perPage", (Number) Integer.valueOf(i12));
        jsonObject.addProperty(TmcStartParams.KEY_CHANNEL_ID, str);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (StringsKt.c0((CharSequence) entry.getValue(), ",", false, 2, (Object) null)) {
                    JsonArray jsonArray = new JsonArray();
                    for (String add : StringsKt.S0((CharSequence) entry.getValue(), new String[]{","}, false, 0, 6, (Object) null)) {
                        jsonArray.add(add);
                    }
                    jsonObject.add((String) entry.getKey(), jsonArray);
                } else {
                    jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new MovieViewModel$getMovieList$2(jsonObject, this, z10, str, map, (Continuation<? super MovieViewModel$getMovieList$2>) null), 2, (Object) null);
    }

    public final LiveData l() {
        return m();
    }

    public final b0 m() {
        return (b0) this.f1815c.getValue();
    }

    public final b0 n() {
        return (b0) this.f1816d.getValue();
    }
}
