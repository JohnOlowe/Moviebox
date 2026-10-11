/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad;

import androidx.compose.foundation.e;
import com.transsion.ad.strategy.AppManager$AppEnum;
import hi.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class MBAd$a {
    private final String a;
    private final boolean b;
    private final boolean c;
    private final AppManager$AppEnum d;
    private final String e;
    private final String f;
    private final String g;
    private final boolean h;
    private final a i;
    private final boolean j;
    private final boolean k;
    private final boolean l;

    public MBAd$a(String string2, boolean bl, boolean bl2, AppManager$AppEnum appManager$AppEnum, String string3, String string4, String string5, boolean bl3, a a9, boolean bl4, boolean bl5, boolean bl6) {
        Intrinsics.h(string2, "hisavanaAppId");
        Intrinsics.h((Object)appManager$AppEnum, "appEnum");
        Intrinsics.h(string3, "hotSceneId");
        Intrinsics.h(string4, "adConfigUrl");
        Intrinsics.h(string5, "adConfigHost");
        this.a = string2;
        this.b = bl;
        this.c = bl2;
        this.d = appManager$AppEnum;
        this.e = string3;
        this.f = string4;
        this.g = string5;
        this.h = bl3;
        this.i = a9;
        this.j = bl4;
        this.k = bl5;
        this.l = bl6;
    }

    public final String a() {
        return this.g;
    }

    public final String b() {
        return this.f;
    }

    public final boolean c() {
        return this.b;
    }

    public final AppManager$AppEnum d() {
        return this.d;
    }

    public final a e() {
        return this.i;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MBAd$a;
        if (!bl2) {
            return false;
        }
        object = (MBAd$a)object;
        Object object2 = this.a;
        Object object3 = ((MBAd$a)object).a;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.b;
        boolean bl3 = ((MBAd$a)object).b;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.c;
        bl3 = ((MBAd$a)object).c;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.d;
        object3 = ((MBAd$a)object).d;
        if (object2 != object3) {
            return false;
        }
        object2 = this.e;
        object3 = ((MBAd$a)object).e;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.f;
        object3 = ((MBAd$a)object).f;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.g;
        object3 = ((MBAd$a)object).g;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.h;
        bl3 = ((MBAd$a)object).h;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.i;
        object3 = ((MBAd$a)object).i;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.j;
        bl3 = ((MBAd$a)object).j;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.k;
        bl3 = ((MBAd$a)object).k;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.l;
        boolean bl4 = ((MBAd$a)object).l;
        if (bl2 != bl4) {
            return false;
        }
        return bl;
    }

    public final String f() {
        return this.a;
    }

    public final String g() {
        return this.e;
    }

    public final boolean h() {
        return this.h;
    }

    public int hashCode() {
        String string2 = this.a;
        int n8 = string2.hashCode() * 31;
        int n9 = androidx.compose.foundation.e.a(this.b);
        n8 = (n8 + n9) * 31;
        n9 = androidx.compose.foundation.e.a(this.c);
        n8 = (n8 + n9) * 31;
        n9 = ((Object)((Object)this.d)).hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.e.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.f.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.g.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = androidx.compose.foundation.e.a(this.h);
        n8 = (n8 + n9) * 31;
        a a9 = this.i;
        if (a9 == null) {
            n9 = 0;
            a9 = null;
        } else {
            n9 = a9.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = androidx.compose.foundation.e.a(this.j);
        n8 = (n8 + n9) * 31;
        n9 = androidx.compose.foundation.e.a(this.k);
        n8 = (n8 + n9) * 31;
        n9 = androidx.compose.foundation.e.a(this.l);
        return n8 + n9;
    }

    public final boolean i() {
        return this.j;
    }

    public final boolean j() {
        return this.l;
    }

    public final boolean k() {
        return this.k;
    }

    public final boolean l() {
        return this.c;
    }

    public final String m() {
        String string2 = this.a;
        boolean bl = this.b;
        boolean bl2 = this.c;
        String string3 = this.d.getValue();
        String string4 = this.e;
        String string5 = this.f;
        boolean bl3 = this.h;
        a a9 = this.i;
        boolean bl4 = this.j;
        boolean bl5 = this.k;
        boolean bl6 = this.l;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n                AdInitParams {\n                    hisavanaAppId = ");
        stringBuilder.append(string2);
        stringBuilder.append("\n                    adTestDevice = ");
        stringBuilder.append(bl);
        stringBuilder.append("\n                    isDebug = ");
        stringBuilder.append(bl2);
        stringBuilder.append("\n                    appEnum = ");
        stringBuilder.append(string3);
        stringBuilder.append("\n                    hotSceneId = ");
        stringBuilder.append(string4);
        stringBuilder.append("\n                    adConfigUrl = ");
        stringBuilder.append(string5);
        stringBuilder.append("\n                    mediaDisposeAppForeground = ");
        stringBuilder.append(bl3);
        stringBuilder.append("\n                    businessBridge = ");
        stringBuilder.append(a9);
        stringBuilder.append("\n                    mediaDisposeH5Url = ");
        stringBuilder.append(bl4);
        stringBuilder.append("\n                    skipHiSdkInitDelay = ");
        stringBuilder.append(bl5);
        stringBuilder.append("\n                    openPsActivateAd = ");
        stringBuilder.append(bl6);
        stringBuilder.append("\n                }\n            ");
        return StringsKt.n(stringBuilder.toString());
    }

    public String toString() {
        String string2 = this.a;
        boolean bl = this.b;
        boolean bl2 = this.c;
        AppManager$AppEnum appManager$AppEnum = this.d;
        String string3 = this.e;
        String string4 = this.f;
        String string5 = this.g;
        boolean bl3 = this.h;
        a a9 = this.i;
        boolean bl4 = this.j;
        boolean bl5 = this.k;
        boolean bl6 = this.l;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AdInitParams(hisavanaAppId=");
        stringBuilder.append(string2);
        stringBuilder.append(", adTestDevice=");
        stringBuilder.append(bl);
        stringBuilder.append(", isDebug=");
        stringBuilder.append(bl2);
        stringBuilder.append(", appEnum=");
        stringBuilder.append((Object)appManager$AppEnum);
        stringBuilder.append(", hotSceneId=");
        stringBuilder.append(string3);
        stringBuilder.append(", adConfigUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(", adConfigHost=");
        stringBuilder.append(string5);
        stringBuilder.append(", mediaDisposeAppForeground=");
        stringBuilder.append(bl3);
        stringBuilder.append(", businessBridge=");
        stringBuilder.append(a9);
        stringBuilder.append(", mediaDisposeH5Url=");
        stringBuilder.append(bl4);
        stringBuilder.append(", skipHiSdkInitDelay=");
        stringBuilder.append(bl5);
        stringBuilder.append(", openPsActivateAd=");
        stringBuilder.append(bl6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

