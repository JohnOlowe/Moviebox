package com.transsion.room.sub.viewmodel.likes;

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
public final class UgcLikesViewModel extends b {

    /* renamed from: i  reason: collision with root package name */
    public static final a f60620i = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static int f60621j = 8;

    /* renamed from: b  reason: collision with root package name */
    private final b0 f60622b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private final b0 f60623c = new b0();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final kq.a f60624d = ((kq.a) c.f2522e.a().h(kq.a.class));

    /* renamed from: e  reason: collision with root package name */
    private String f60625e;

    /* renamed from: f  reason: collision with root package name */
    private String f60626f;

    /* renamed from: g  reason: collision with root package name */
    private String f60627g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f60628h;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UgcLikesViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    public final b0 e() {
        return this.f60622b;
    }

    public final b0 f() {
        return this.f60623c;
    }

    public final void g(String str, String str2) {
        Intrinsics.h(str, "page");
        Intrinsics.h(str2, "userId");
        this.f60626f = str;
        this.f60627g = str2;
        a.C0299a.f(lg.a.f27369a, "UgcLikesViewModel", "Likes getUgcVideoLikesBean", false, 4, (Object) null);
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new UgcLikesViewModel$getUgcVideoLikesBean$1(str, str2, this, (Continuation<? super UgcLikesViewModel$getUgcVideoLikesBean$1>) null), 2, (Object) null);
    }

    public final boolean h() {
        return this.f60628h;
    }

    public final void i(String str) {
        this.f60628h = false;
        if (str == null || str.length() == 0) {
            lg.a.f27369a.x("UgcLikesViewModel", "loadMore: nextPage is null or empty, cannot load more", true);
            this.f60623c.n((Object) null);
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        aVar.c("UgcLikesViewModel", "loadMore: load nextPage=" + str, true);
        g(str.toString(), String.valueOf(this.f60627g));
    }

    public final void j(String str, boolean z10) {
        Intrinsics.h(str, "ugcVideoId");
        this.f60625e = str;
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new UgcLikesViewModel$postLikeUgcVideo$1(str, z10, this, (Continuation<? super UgcLikesViewModel$postLikeUgcVideo$1>) null), 2, (Object) null);
    }

    public final void k() {
        lg.a.f27369a.c("UgcLikesViewModel", "refresh: reset page to 1 and load first page", true);
        this.f60626f = "1";
        this.f60628h = true;
        g(String.valueOf("1"), String.valueOf(this.f60627g));
    }
}
