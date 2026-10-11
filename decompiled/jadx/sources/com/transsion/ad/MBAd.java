package com.transsion.ad;

import androidx.compose.animation.core.j0;
import androidx.compose.foundation.e;
import com.transsion.ad.strategy.AppManager;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class MBAd {

    /* renamed from: a  reason: collision with root package name */
    public static final MBAd f51109a = new MBAd();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReference f51110b = new AtomicReference((Object) null);

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f51111a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f51112b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f51113c;

        /* renamed from: d  reason: collision with root package name */
        private final AppManager.AppEnum f51114d;

        /* renamed from: e  reason: collision with root package name */
        private final String f51115e;

        /* renamed from: f  reason: collision with root package name */
        private final String f51116f;

        /* renamed from: g  reason: collision with root package name */
        private final String f51117g;

        /* renamed from: h  reason: collision with root package name */
        private final boolean f51118h;

        /* renamed from: i  reason: collision with root package name */
        private final hi.a f51119i;

        /* renamed from: j  reason: collision with root package name */
        private final boolean f51120j;

        /* renamed from: k  reason: collision with root package name */
        private final boolean f51121k;

        /* renamed from: l  reason: collision with root package name */
        private final boolean f51122l;

        public a(String str, boolean z10, boolean z11, AppManager.AppEnum appEnum, String str2, String str3, String str4, boolean z12, hi.a aVar, boolean z13, boolean z14, boolean z15) {
            Intrinsics.h(str, "hisavanaAppId");
            Intrinsics.h(appEnum, "appEnum");
            Intrinsics.h(str2, "hotSceneId");
            Intrinsics.h(str3, "adConfigUrl");
            Intrinsics.h(str4, "adConfigHost");
            this.f51111a = str;
            this.f51112b = z10;
            this.f51113c = z11;
            this.f51114d = appEnum;
            this.f51115e = str2;
            this.f51116f = str3;
            this.f51117g = str4;
            this.f51118h = z12;
            this.f51119i = aVar;
            this.f51120j = z13;
            this.f51121k = z14;
            this.f51122l = z15;
        }

        public final String a() {
            return this.f51117g;
        }

        public final String b() {
            return this.f51116f;
        }

        public final boolean c() {
            return this.f51112b;
        }

        public final AppManager.AppEnum d() {
            return this.f51114d;
        }

        public final hi.a e() {
            return this.f51119i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.c(this.f51111a, aVar.f51111a) && this.f51112b == aVar.f51112b && this.f51113c == aVar.f51113c && this.f51114d == aVar.f51114d && Intrinsics.c(this.f51115e, aVar.f51115e) && Intrinsics.c(this.f51116f, aVar.f51116f) && Intrinsics.c(this.f51117g, aVar.f51117g) && this.f51118h == aVar.f51118h && Intrinsics.c(this.f51119i, aVar.f51119i) && this.f51120j == aVar.f51120j && this.f51121k == aVar.f51121k && this.f51122l == aVar.f51122l) {
                return true;
            }
            return false;
        }

        public final String f() {
            return this.f51111a;
        }

        public final String g() {
            return this.f51115e;
        }

        public final boolean h() {
            return this.f51118h;
        }

        public int hashCode() {
            int i11;
            int hashCode = ((((((((((((((this.f51111a.hashCode() * 31) + e.a(this.f51112b)) * 31) + e.a(this.f51113c)) * 31) + this.f51114d.hashCode()) * 31) + this.f51115e.hashCode()) * 31) + this.f51116f.hashCode()) * 31) + this.f51117g.hashCode()) * 31) + e.a(this.f51118h)) * 31;
            hi.a aVar = this.f51119i;
            if (aVar == null) {
                i11 = 0;
            } else {
                i11 = aVar.hashCode();
            }
            return ((((((hashCode + i11) * 31) + e.a(this.f51120j)) * 31) + e.a(this.f51121k)) * 31) + e.a(this.f51122l);
        }

        public final boolean i() {
            return this.f51120j;
        }

        public final boolean j() {
            return this.f51122l;
        }

        public final boolean k() {
            return this.f51121k;
        }

        public final boolean l() {
            return this.f51113c;
        }

        public final String m() {
            String str = this.f51111a;
            boolean z10 = this.f51112b;
            boolean z11 = this.f51113c;
            String value = this.f51114d.getValue();
            String str2 = this.f51115e;
            String str3 = this.f51116f;
            boolean z12 = this.f51118h;
            hi.a aVar = this.f51119i;
            boolean z13 = this.f51120j;
            boolean z14 = this.f51121k;
            boolean z15 = this.f51122l;
            return StringsKt.n("\n                AdInitParams {\n                    hisavanaAppId = " + str + "\n                    adTestDevice = " + z10 + "\n                    isDebug = " + z11 + "\n                    appEnum = " + value + "\n                    hotSceneId = " + str2 + "\n                    adConfigUrl = " + str3 + "\n                    mediaDisposeAppForeground = " + z12 + "\n                    businessBridge = " + aVar + "\n                    mediaDisposeH5Url = " + z13 + "\n                    skipHiSdkInitDelay = " + z14 + "\n                    openPsActivateAd = " + z15 + "\n                }\n            ");
        }

        public String toString() {
            String str = this.f51111a;
            boolean z10 = this.f51112b;
            boolean z11 = this.f51113c;
            AppManager.AppEnum appEnum = this.f51114d;
            String str2 = this.f51115e;
            String str3 = this.f51116f;
            String str4 = this.f51117g;
            boolean z12 = this.f51118h;
            hi.a aVar = this.f51119i;
            boolean z13 = this.f51120j;
            boolean z14 = this.f51121k;
            boolean z15 = this.f51122l;
            return "AdInitParams(hisavanaAppId=" + str + ", adTestDevice=" + z10 + ", isDebug=" + z11 + ", appEnum=" + appEnum + ", hotSceneId=" + str2 + ", adConfigUrl=" + str3 + ", adConfigHost=" + str4 + ", mediaDisposeAppForeground=" + z12 + ", businessBridge=" + aVar + ", mediaDisposeH5Url=" + z13 + ", skipHiSdkInitDelay=" + z14 + ", openPsActivateAd=" + z15 + ")";
        }
    }

    /* compiled from: source */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private String f51123a = "";

        /* renamed from: b  reason: collision with root package name */
        private boolean f51124b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f51125c;

        /* renamed from: d  reason: collision with root package name */
        private AppManager.AppEnum f51126d = AppManager.AppEnum.APP_MOVIE_BOX;

        /* renamed from: e  reason: collision with root package name */
        private String f51127e = "";

        /* renamed from: f  reason: collision with root package name */
        private String f51128f = "";

        /* renamed from: g  reason: collision with root package name */
        private String f51129g = "";

        /* renamed from: h  reason: collision with root package name */
        private boolean f51130h;

        /* renamed from: i  reason: collision with root package name */
        private hi.a f51131i;

        /* renamed from: j  reason: collision with root package name */
        private boolean f51132j;

        /* renamed from: k  reason: collision with root package name */
        private boolean f51133k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f51134l;

        public final a a() {
            if (this.f51123a.length() != 0) {
                return new a(this.f51123a, this.f51124b, this.f51125c, this.f51126d, this.f51127e, this.f51128f, this.f51129g, this.f51130h, this.f51131i, this.f51132j, this.f51133k, this.f51134l);
            }
            throw new IllegalArgumentException("HiSavana App ID must not be empty");
        }

        public final b b(String str) {
            Intrinsics.h(str, "adConfigHost");
            this.f51129g = str;
            return this;
        }

        public final b c(String str) {
            Intrinsics.h(str, "adConfigUrl");
            this.f51128f = str;
            return this;
        }

        public final b d(boolean z10) {
            this.f51124b = z10;
            return this;
        }

        public final b e(AppManager.AppEnum appEnum) {
            Intrinsics.h(appEnum, "appEnum");
            this.f51126d = appEnum;
            return this;
        }

        public final b f(hi.a aVar) {
            this.f51131i = aVar;
            return this;
        }

        public final b g(String str) {
            Intrinsics.h(str, "hisavanaAppId");
            this.f51123a = str;
            return this;
        }

        public final b h(String str) {
            Intrinsics.h(str, "hotSceneId");
            this.f51127e = str;
            return this;
        }

        public final b i(boolean z10) {
            this.f51125c = z10;
            return this;
        }

        public final b j(boolean z10) {
            this.f51130h = z10;
            return this;
        }

        public final b k(boolean z10) {
            this.f51132j = z10;
            return this;
        }

        public final b l(boolean z10) {
            this.f51134l = z10;
            return this;
        }

        public final b m(boolean z10) {
            this.f51133k = z10;
            return this;
        }
    }

    private MBAd() {
    }

    /* access modifiers changed from: private */
    public final String d() {
        String simpleName = MBAd.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final a c() {
        return (a) f51110b.get();
    }

    public final Object e(a aVar, Continuation continuation) {
        if (!j0.a(f51110b, (Object) null, aVar)) {
            oi.a aVar2 = oi.a.f62864a;
            String d11 = d();
            oi.a.c(aVar2, d11 + " --> initAd() --> 广告SDK，已经初始化", 6, false, 4, (Object) null);
            return Unit.f74408a;
        }
        Object g11 = i.g(y0.b(), new MBAd$initAd$2(aVar, (Continuation<? super MBAd$initAd$2>) null), continuation);
        if (g11 == IntrinsicsKt.f()) {
            return g11;
        }
        return Unit.f74408a;
    }

    public final Object f(String str, Continuation continuation) {
        Object g11 = i.g(y0.b(), new MBAd$initNonAd$2(str, (Continuation<? super MBAd$initNonAd$2>) null), continuation);
        if (g11 == IntrinsicsKt.f()) {
            return g11;
        }
        return Unit.f74408a;
    }

    public final boolean g() {
        a c11 = c();
        if (c11 != null) {
            return c11.l();
        }
        return false;
    }
}
