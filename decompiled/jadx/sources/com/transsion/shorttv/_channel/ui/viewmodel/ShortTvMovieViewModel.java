package com.transsion.shorttv._channel.ui.viewmodel;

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
import zg.c;

/* compiled from: source */
public final class ShortTvMovieViewModel extends b {

    /* renamed from: f  reason: collision with root package name */
    public static final a f64844f = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f64845b = LazyKt.b(new c());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f64846c = LazyKt.b(new d());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f64847d = LazyKt.b(new e());
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final nr.a f64848e = ((nr.a) c.f2522e.a().h(nr.a.class));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvMovieViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final b0 g() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 n() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 o() {
        return new b0();
    }

    public final void h(String str) {
        Intrinsics.h(str, "version");
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new ShortTvMovieViewModel$getFilterItems$1(this, str, (Continuation<? super ShortTvMovieViewModel$getFilterItems$1>) null), 2, (Object) null);
    }

    public final LiveData i() {
        return j();
    }

    public final b0 j() {
        return (b0) this.f64845b.getValue();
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
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new ShortTvMovieViewModel$getMovieList$2(jsonObject, this, z10, str, map, (Continuation<? super ShortTvMovieViewModel$getMovieList$2>) null), 2, (Object) null);
    }

    public final LiveData l() {
        return m();
    }

    public final b0 m() {
        return (b0) this.f64846c.getValue();
    }
}
