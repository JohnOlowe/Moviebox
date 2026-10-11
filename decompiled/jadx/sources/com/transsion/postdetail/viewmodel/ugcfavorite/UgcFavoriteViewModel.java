package com.transsion.postdetail.viewmodel.ugcfavorite;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import zg.c;

/* compiled from: source */
public final class UgcFavoriteViewModel extends b {

    /* renamed from: h  reason: collision with root package name */
    public static final a f59152h = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static int f59153i = 10;

    /* renamed from: b  reason: collision with root package name */
    private final b0 f59154b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private final b0 f59155c = new b0();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final jq.a f59156d = ((jq.a) c.f2522e.a().h(jq.a.class));

    /* renamed from: e  reason: collision with root package name */
    private String f59157e;

    /* renamed from: f  reason: collision with root package name */
    private String f59158f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f59159g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UgcFavoriteViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    public final b0 e() {
        return this.f59154b;
    }

    public final void f(String str, String str2) {
        Intrinsics.h(str, "page");
        Intrinsics.h(str2, "userId");
        this.f59157e = str;
        this.f59158f = str2;
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new UgcFavoriteViewModel$getUgcVideoFavoriteList$1(this, str, str2, (Continuation<? super UgcFavoriteViewModel$getUgcVideoFavoriteList$1>) null), 2, (Object) null);
    }

    public final boolean g() {
        return this.f59159g;
    }

    public final void h(String str) {
        this.f59159g = false;
        if (str == null || str.length() == 0) {
            lg.a.f27369a.x("UgcFavoriteViewModel", "loadMore: nextPage is null or empty, cannot load more", true);
            this.f59154b.n((Object) null);
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        aVar.c("UgcFavoriteViewModel", "loadMore: load nextPage=" + str, true);
        f(str.toString(), String.valueOf(this.f59158f));
    }

    public final void i() {
        lg.a.f27369a.c("UgcFavoriteViewModel", "refresh: reset page to 1 and load first page", true);
        this.f59157e = "1";
        this.f59159g = true;
        f(String.valueOf("1"), String.valueOf(this.f59158f));
    }
}
