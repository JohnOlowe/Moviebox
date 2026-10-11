/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.viewmodel.likes;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.room.sub.viewmodel.likes.UgcLikesViewModel$a;
import com.transsion.room.sub.viewmodel.likes.UgcLikesViewModel$getUgcVideoLikesBean$1;
import com.transsion.room.sub.viewmodel.likes.UgcLikesViewModel$postLikeUgcVideo$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import kq.a;
import lg.a$a;
import zg.c;

public final class UgcLikesViewModel
extends b {
    public static final UgcLikesViewModel$a i;
    private static int j;
    private final b0 b;
    private final b0 c;
    private final a d;
    private String e;
    private String f;
    private String g;
    private boolean h;

    static {
        UgcLikesViewModel$a ugcLikesViewModel$a;
        i = ugcLikesViewModel$a = new UgcLikesViewModel$a(null);
        j = 8;
    }

    public UgcLikesViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        this.b = object = new b0();
        this.c = object = new b0();
        this.d = object = (a)zg.c.e.a().h(a.class);
    }

    public static final /* synthetic */ int c() {
        return j;
    }

    public static final /* synthetic */ a d(UgcLikesViewModel ugcLikesViewModel) {
        return ugcLikesViewModel.d;
    }

    public final b0 e() {
        return this.b;
    }

    public final b0 f() {
        return this.c;
    }

    public final void g(String string2, String string3) {
        Intrinsics.h(string2, "page");
        Intrinsics.h(string3, "userId");
        this.f = string2;
        this.g = string3;
        a$a.f(lg.a.a, "UgcLikesViewModel", "Likes getUgcVideoLikesBean", false, 4, null);
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        UgcLikesViewModel$getUgcVideoLikesBean$1 ugcLikesViewModel$getUgcVideoLikesBean$1 = new UgcLikesViewModel$getUgcVideoLikesBean$1(string2, string3, this, null);
        kotlinx.coroutines.i.d(n02, i02, null, ugcLikesViewModel$getUgcVideoLikesBean$1, 2, null);
    }

    public final boolean h() {
        return this.h;
    }

    public final void i(String string2) {
        int n8;
        String string3 = null;
        this.h = false;
        boolean bl = true;
        String string4 = "UgcLikesViewModel";
        if (string2 != null && (n8 = string2.length()) != 0) {
            a$a a$a = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("loadMore: load nextPage=");
            charSequence.append(string2);
            charSequence = charSequence.toString();
            a$a.c(string4, (String)charSequence, bl);
            string2 = string2.toString();
            string3 = String.valueOf(this.g);
            this.g(string2, string3);
            return;
        }
        lg.a.a.x(string4, "loadMore: nextPage is null or empty, cannot load more", bl);
        this.c.n(null);
    }

    public final void j(String string2, boolean bl) {
        Intrinsics.h(string2, "ugcVideoId");
        this.e = string2;
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        UgcLikesViewModel$postLikeUgcVideo$1 ugcLikesViewModel$postLikeUgcVideo$1 = new UgcLikesViewModel$postLikeUgcVideo$1(string2, bl, this, null);
        kotlinx.coroutines.i.d(n02, i02, null, ugcLikesViewModel$postLikeUgcVideo$1, 2, null);
    }

    public final void k() {
        Object object = lg.a.a;
        boolean bl = true;
        ((a$a)object).c("UgcLikesViewModel", "refresh: reset page to 1 and load first page", bl);
        this.f = object = "1";
        this.h = bl;
        object = String.valueOf(object);
        String string2 = String.valueOf(this.g);
        this.g((String)object, string2);
    }
}

