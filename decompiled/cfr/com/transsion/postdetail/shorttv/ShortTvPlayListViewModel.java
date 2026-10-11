/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.transsion.baselib.db.video.ShortTvFavoriteState;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.shorttv.ShortTvPlayListViewModel$a;
import com.transsion.postdetail.shorttv.ShortTvPlayListViewModel$favorite$1;
import com.transsion.postdetail.shorttv.ShortTvPlayListViewModel$updateFavorite$1$1;
import com.transsion.postdetail.shorttv.a;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import zg.c;

public final class ShortTvPlayListViewModel
extends b {
    public static final ShortTvPlayListViewModel$a n;
    private final a b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private final b0 h;
    private final b0 i;
    private final b0 j;
    private final b0 k;
    private final b0 l;
    private final HashMap m;

    static {
        ShortTvPlayListViewModel$a shortTvPlayListViewModel$a;
        n = shortTvPlayListViewModel$a = new ShortTvPlayListViewModel$a(null);
    }

    public ShortTvPlayListViewModel(Application hashMap) {
        Intrinsics.h(hashMap, "application");
        super((Application)((Object)hashMap));
        hashMap = (a)zg.c.e.a().h(a.class);
        this.b = hashMap;
        hashMap = new HashMap();
        this.c = hashMap;
        hashMap = new HashMap();
        this.d = hashMap;
        hashMap = new HashMap();
        this.e = hashMap;
        hashMap = new HashMap();
        this.f = hashMap;
        hashMap = new HashMap();
        this.g = hashMap;
        hashMap = new HashMap();
        this.h = hashMap;
        hashMap = new HashMap();
        this.i = hashMap;
        hashMap = new HashMap();
        this.j = hashMap;
        hashMap = new HashMap();
        this.k = hashMap;
        hashMap = new HashMap();
        this.l = hashMap;
        this.m = hashMap = new HashMap();
    }

    public static final /* synthetic */ void c(ShortTvPlayListViewModel shortTvPlayListViewModel, Subject subject) {
        shortTvPlayListViewModel.k(subject);
    }

    private final void k(Subject object) {
        Object object2;
        if (object != null && (object2 = ((Subject)object).getShortTVFavInfo()) != null) {
            ShortTvFavoriteState shortTvFavoriteState = new ShortTvFavoriteState();
            Object object3 = ((ShortTVFavInfo)object2).getFavoriteNum();
            shortTvFavoriteState.setFavoriteNum((String)object3);
            boolean bl = ((ShortTVFavInfo)object2).getHasFavorite();
            shortTvFavoriteState.setHasFavorite(bl);
            object2 = ((ShortTVFavInfo)object2).getFavoriteTime();
            shortTvFavoriteState.setFavoriteTime((String)object2);
            object = ((Subject)object).getSubjectId();
            if (object == null) {
                object = "";
            }
            shortTvFavoriteState.setSubjectId((String)object);
            object3 = u0.a(this);
            object = null;
            ShortTvPlayListViewModel$updateFavorite$1$1 shortTvPlayListViewModel$updateFavorite$1$1 = new ShortTvPlayListViewModel$updateFavorite$1$1(this, shortTvFavoriteState, null);
            int n8 = 3;
            kotlinx.coroutines.i.d((n0)object3, null, null, shortTvPlayListViewModel$updateFavorite$1$1, n8, null);
        }
    }

    public final void d(Subject subject) {
        ShortTVFavInfo shortTVFavInfo;
        if (subject != null && (shortTVFavInfo = subject.getShortTVFavInfo()) != null) {
            boolean bl = shortTVFavInfo.getHasFavorite();
            n0 n02 = u0.a(this);
            ShortTvPlayListViewModel$favorite$1 shortTvPlayListViewModel$favorite$1 = new ShortTvPlayListViewModel$favorite$1(subject, bl, this, shortTVFavInfo, null);
            int n8 = 3;
            subject = null;
            n0 n03 = n02;
            n02 = null;
            kotlinx.coroutines.i.d(n03, null, null, shortTvPlayListViewModel$favorite$1, n8, null);
        }
    }

    public final b0 e() {
        return this.f;
    }

    public final b0 f() {
        return this.g;
    }

    public final a g() {
        return this.b;
    }

    public final b0 h() {
        return this.c;
    }

    public final void i(String string2) {
        Intrinsics.h(string2, "type");
        this.i.q(string2);
    }

    public final void j() {
        this.i.q("ad_cancel");
    }
}

