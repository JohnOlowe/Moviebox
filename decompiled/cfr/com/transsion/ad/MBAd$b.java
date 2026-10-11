/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad;

import com.transsion.ad.MBAd$a;
import com.transsion.ad.strategy.AppManager$AppEnum;
import hi.a;
import kotlin.jvm.internal.Intrinsics;

public final class MBAd$b {
    private String a;
    private boolean b;
    private boolean c;
    private AppManager$AppEnum d;
    private String e;
    private String f;
    private String g;
    private boolean h;
    private a i;
    private boolean j;
    private boolean k;
    private boolean l;

    public MBAd$b() {
        AppManager$AppEnum appManager$AppEnum;
        String string2;
        this.a = string2 = "";
        this.d = appManager$AppEnum = AppManager$AppEnum.APP_MOVIE_BOX;
        this.e = string2;
        this.f = string2;
        this.g = string2;
    }

    public final MBAd$a a() {
        Object object = this.a;
        int n8 = object.length();
        if (n8 != 0) {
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
            object = new MBAd$a(string2, bl, bl2, appManager$AppEnum, string3, string4, string5, bl3, a9, bl4, bl5, bl6);
            return object;
        }
        object = new IllegalArgumentException("HiSavana App ID must not be empty");
        throw object;
    }

    public final MBAd$b b(String string2) {
        Intrinsics.h(string2, "adConfigHost");
        this.g = string2;
        return this;
    }

    public final MBAd$b c(String string2) {
        Intrinsics.h(string2, "adConfigUrl");
        this.f = string2;
        return this;
    }

    public final MBAd$b d(boolean bl) {
        this.b = bl;
        return this;
    }

    public final MBAd$b e(AppManager$AppEnum appManager$AppEnum) {
        Intrinsics.h((Object)appManager$AppEnum, "appEnum");
        this.d = appManager$AppEnum;
        return this;
    }

    public final MBAd$b f(a a9) {
        this.i = a9;
        return this;
    }

    public final MBAd$b g(String string2) {
        Intrinsics.h(string2, "hisavanaAppId");
        this.a = string2;
        return this;
    }

    public final MBAd$b h(String string2) {
        Intrinsics.h(string2, "hotSceneId");
        this.e = string2;
        return this;
    }

    public final MBAd$b i(boolean bl) {
        this.c = bl;
        return this;
    }

    public final MBAd$b j(boolean bl) {
        this.h = bl;
        return this;
    }

    public final MBAd$b k(boolean bl) {
        this.j = bl;
        return this;
    }

    public final MBAd$b l(boolean bl) {
        this.l = bl;
        return this;
    }

    public final MBAd$b m(boolean bl) {
        this.k = bl;
        return this;
    }
}

