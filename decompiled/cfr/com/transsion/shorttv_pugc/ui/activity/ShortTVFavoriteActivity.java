/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.activity;

import android.widget.FrameLayout;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv_pugc.base.activity.BaseNewActivity;
import com.transsion.shorttv_pugc.ui.activity.ShortTVFavoriteActivity$a;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVFavoriteFragment;
import ct.b;
import kotlin.jvm.internal.Intrinsics;
import ms.l;

public final class ShortTVFavoriteActivity
extends BaseNewActivity {
    private final ShortTVFavoriteActivity$a j;

    public ShortTVFavoriteActivity() {
        ShortTVFavoriteActivity$a shortTVFavoriteActivity$a;
        this.j = shortTVFavoriteActivity$a = new ShortTVFavoriteActivity$a(this);
    }

    public String Y() {
        return "";
    }

    public void d0() {
    }

    public void e0() {
        FrameLayout frameLayout = ((l)this.getMViewBinding()).b();
        Intrinsics.g(frameLayout, "getRoot(...)");
        ct.b.a(frameLayout);
        this.l0();
    }

    public void f0() {
        OnBackPressedDispatcher onBackPressedDispatcher = this.getOnBackPressedDispatcher();
        ShortTVFavoriteActivity$a shortTVFavoriteActivity$a = this.j;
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
        ShortTVFavoriteFragment shortTVFavoriteFragment = ShortTVFavoriteFragment.s.a();
        int n8 = R$id.flContent;
        ((w)object).t(n8, shortTVFavoriteFragment, "ShortTVFavoriteFragment");
        ((w)object).j();
    }

    public l o0() {
        l l8 = l.c(this.getLayoutInflater());
        Intrinsics.g(l8, "inflate(...)");
        return l8;
    }

    public void retryLoadData() {
    }
}

