/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import android.content.Context;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.db.ShortTvAdUnlockDao;
import com.transsion.shorttv.db.ShortTvDatabase;
import com.transsion.shorttv.db.ShortTvDatabase$b;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$a;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$favorite$1;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$getEpisodeList$1;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$getShortTvInfo$1;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$saveAdUnlockedEps$1;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$startDownloadResource$1;
import com.transsion.shorttv.viewmodel.a;
import com.transsion.shorttv.viewmodel.b;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import js.d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import zg.c;

public final class ShortTvDownloadViewModel
extends t0 {
    public static final ShortTvDownloadViewModel$a k;
    private final Lazy a;
    private final Lazy b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private final b0 h;
    private final b0 i;
    private final b0 j;

    static {
        ShortTvDownloadViewModel$a shortTvDownloadViewModel$a;
        k = shortTvDownloadViewModel$a = new ShortTvDownloadViewModel$a(null);
    }

    public ShortTvDownloadViewModel() {
        Object object = new a();
        this.a = object = LazyKt.b((Function0)object);
        object = new b(this);
        this.b = object = LazyKt.b((Function0)object);
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        this.f = object = new b0();
        this.g = object = new b0();
        this.h = object = new b0();
        this.i = object = new b0();
        this.j = object = new b0();
    }

    public static /* synthetic */ ShortTvAdUnlockDao b(ShortTvDownloadViewModel shortTvDownloadViewModel) {
        return ShortTvDownloadViewModel.f(shortTvDownloadViewModel);
    }

    public static /* synthetic */ os.a c() {
        return ShortTvDownloadViewModel.u();
    }

    public static final /* synthetic */ ShortTvAdUnlockDao d(ShortTvDownloadViewModel shortTvDownloadViewModel) {
        return shortTvDownloadViewModel.h();
    }

    public static final /* synthetic */ os.a e(ShortTvDownloadViewModel shortTvDownloadViewModel) {
        return shortTvDownloadViewModel.k();
    }

    private static final ShortTvAdUnlockDao f(ShortTvDownloadViewModel object) {
        boolean bl;
        object = Result.Companion;
        object = ShortTvDatabase.p;
        Object object2 = Utils.a();
        Object object3 = "getApp(...)";
        Intrinsics.g(object2, (String)object3);
        object = ((ShortTvDatabase$b)object).b((Context)object2);
        object = ((ShortTvDatabase)object).j0();
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 != null) {
            object3 = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("adUnlockDao init failed: ");
            charSequence.append(object2);
            String string2 = charSequence.toString();
            int n8 = 4;
            charSequence = "ShortTvDownload";
            a$a.l((a$a)object3, (String)charSequence, string2, false, n8, null);
        }
        if (bl = Result.isFailure-impl(object)) {
            object = null;
        }
        return (ShortTvAdUnlockDao)object;
    }

    private final ShortTvAdUnlockDao h() {
        return (ShortTvAdUnlockDao)this.b.getValue();
    }

    private final os.a k() {
        return (os.a)this.a.getValue();
    }

    public static /* synthetic */ void o(ShortTvDownloadViewModel shortTvDownloadViewModel, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        shortTvDownloadViewModel.n(string2, bl);
    }

    private static final os.a u() {
        return (os.a)zg.c.e.a().h(os.a.class);
    }

    public final void g(Subject subject) {
        ShortTVFavInfo shortTVFavInfo;
        if (subject != null && (shortTVFavInfo = subject.getShortTVFavInfo()) != null) {
            boolean bl = shortTVFavInfo.getHasFavorite();
            n0 n02 = u0.a(this);
            ShortTvDownloadViewModel$favorite$1 shortTvDownloadViewModel$favorite$1 = new ShortTvDownloadViewModel$favorite$1(subject, bl, this, shortTVFavInfo, null);
            int n8 = 3;
            subject = null;
            n0 n03 = n02;
            n02 = null;
            kotlinx.coroutines.i.d(n03, null, null, shortTvDownloadViewModel$favorite$1, n8, null);
        }
    }

    public final void i(String string2, int n8, int n9) {
        Intrinsics.h(string2, "subjectId");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        ShortTvDownloadViewModel$getEpisodeList$1 shortTvDownloadViewModel$getEpisodeList$1 = new ShortTvDownloadViewModel$getEpisodeList$1(this, string2, n8, n9, null);
        kotlinx.coroutines.i.d(n02, i02, null, shortTvDownloadViewModel$getEpisodeList$1, 2, null);
    }

    public final b0 j() {
        return this.j;
    }

    public final b0 l() {
        return this.h;
    }

    public final b0 m() {
        return this.g;
    }

    public final void n(String string2, boolean bl) {
        Intrinsics.h(string2, "subjectId");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        ShortTvDownloadViewModel$getShortTvInfo$1 shortTvDownloadViewModel$getShortTvInfo$1 = new ShortTvDownloadViewModel$getShortTvInfo$1(string2, this, bl, null);
        kotlinx.coroutines.i.d(n02, i02, null, shortTvDownloadViewModel$getShortTvInfo$1, 2, null);
    }

    public final b0 p() {
        return this.i;
    }

    public final b0 q() {
        return this.c;
    }

    public final b0 r() {
        return this.d;
    }

    public final void s(int n8) {
        Subject subject = (Subject)this.i.f();
        if (subject != null) {
            subject.setPaid(n8);
        }
        this.i.n(subject);
    }

    public final void t(String string2) {
        Intrinsics.h(string2, "subjectId");
        a$a a$a = lg.a.a;
        Set set = (Subject)this.i.f();
        set = set != null ? ((Subject)((Object)set)).getAdUnlockedEps() : null;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("will saveAdUnlockedEps, eps: ");
        charSequence.append(set);
        set = charSequence.toString();
        String[] stringArray = new String[]{set};
        int n8 = 4;
        charSequence = "ShortTvDownload";
        a$a.r(a$a, (String)charSequence, stringArray, false, n8, null);
        set = (Subject)this.i.f();
        if (set != null && (set = ((Subject)((Object)set)).getAdUnlockedEps()) != null) {
            boolean bl = set.isEmpty();
            if (bl) {
                return;
            }
            n0 n02 = u0.a(this);
            ShortTvDownloadViewModel$saveAdUnlockedEps$1 shortTvDownloadViewModel$saveAdUnlockedEps$1 = new ShortTvDownloadViewModel$saveAdUnlockedEps$1(string2, set, this, null);
            int n9 = 3;
            kotlinx.coroutines.i.d(n02, null, null, shortTvDownloadViewModel$saveAdUnlockedEps$1, n9, null);
        }
    }

    public final void v(d object) {
        int n8;
        Intrinsics.h(object, "item");
        LinkedHashMap<Integer, Object> linkedHashMap = (LinkedHashMap<Integer, Object>)this.c.f();
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<Integer, Object>();
        }
        if ((n8 = ((d)object).d()) != 0) {
            int n9 = ((d)object).b();
            object = n9;
            linkedHashMap.remove(object);
        } else {
            n8 = ((d)object).b();
            Integer n10 = n8;
            linkedHashMap.put(n10, object);
        }
        this.c.q(linkedHashMap);
    }

    public final void w(String string2, List list2) {
        boolean bl;
        Collection collection = list2;
        collection = list2;
        if (collection != null && !(bl = collection.isEmpty())) {
            n0 n02 = u0.a(this);
            i0 i02 = y0.b();
            bl = false;
            collection = null;
            ShortTvDownloadViewModel$startDownloadResource$1 shortTvDownloadViewModel$startDownloadResource$1 = new ShortTvDownloadViewModel$startDownloadResource$1(list2, this, string2, null);
            int n8 = 2;
            kotlinx.coroutines.i.d(n02, i02, null, shortTvDownloadViewModel$startDownloadResource$1, n8, null);
        }
    }
}

