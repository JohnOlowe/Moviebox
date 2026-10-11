/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.activity;

import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.os.d;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.base.activity.BaseNewActivity;
import com.transsion.shorttv.ui.activity.ShortTVFavoriteActivity$a;
import com.transsion.shorttv.ui.fragment.ShortTVFavoriteFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import yr.b;

public final class ShortTVFavoriteActivity
extends BaseNewActivity {
    public String j;
    private final ShortTVFavoriteActivity$a k;

    public ShortTVFavoriteActivity() {
        ShortTVFavoriteActivity$a shortTVFavoriteActivity$a;
        this.k = shortTVFavoriteActivity$a = new ShortTVFavoriteActivity$a(this);
    }

    public String Y() {
        return "";
    }

    public void d0() {
    }

    public void e0() {
        FrameLayout frameLayout = ((l)this.getMViewBinding()).b();
        Intrinsics.g(frameLayout, "getRoot(...)");
        yr.b.a(frameLayout);
        this.l0();
    }

    public void f0() {
        OnBackPressedDispatcher onBackPressedDispatcher = this.getOnBackPressedDispatcher();
        ShortTVFavoriteActivity$a shortTVFavoriteActivity$a = this.k;
        onBackPressedDispatcher.i(this, shortTVFavoriteActivity$a);
    }

    public void i0() {
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void j0() {
        super.j0();
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        ShortTVFavoriteFragment shortTVFavoriteFragment = ShortTVFavoriteFragment.t.a();
        Pair[] pairArray = this.j;
        Object object2 = TuplesKt.a("ops", pairArray);
        pairArray = new Pair[]{object2};
        object2 = d.b(pairArray);
        shortTVFavoriteFragment.setArguments((Bundle)object2);
        int n8 = R$id.flContent;
        ((w)object).t(n8, shortTVFavoriteFragment, "ShortTVFavoriteFragment");
        ((w)object).j();
    }

    public l o0() {
        l l8 = l.c(this.getLayoutInflater());
        Intrinsics.g(l8, "inflate(...)");
        return l8;
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void retryLoadData() {
    }
}

