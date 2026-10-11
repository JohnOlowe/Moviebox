package com.transsion.player.longvideo.helper;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.player.longvideo.ui.LongVodUiType;
import fo.a;
import ho.j;
import ho.k;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class g extends d {

    /* renamed from: d  reason: collision with root package name */
    private boolean f56881d;

    /* access modifiers changed from: private */
    public static final void g(g gVar, j jVar, View view) {
        gVar.f56881d = true;
        FrameLayout frameLayout = jVar.f61785h.f61809g;
        Intrinsics.g(frameLayout, "gameContainer");
        c.g(frameLayout);
        AppCompatImageView appCompatImageView = jVar.f61785h.f61812j;
        Intrinsics.g(appCompatImageView, "ivGameClose");
        c.g(appCompatImageView);
    }

    /* access modifiers changed from: private */
    public static final void i(g gVar) {
        k kVar;
        AppCompatImageView appCompatImageView;
        j b11 = gVar.b();
        if (b11 != null && (kVar = b11.f61785h) != null && (appCompatImageView = kVar.f61812j) != null) {
            c.k(appCompatImageView);
        }
    }

    public void c(String str, j jVar) {
        Intrinsics.h(jVar, "viewBinding");
        super.c(str, jVar);
        jVar.f61785h.f61812j.setOnClickListener(new f(this, jVar));
    }

    public final void h(LongVodUiType longVodUiType) {
        a.b a11;
        View e11;
        ViewGroup viewGroup;
        k kVar;
        FrameLayout frameLayout;
        k kVar2;
        FrameLayout frameLayout2;
        k kVar3;
        FrameLayout frameLayout3;
        k kVar4;
        AppCompatImageView appCompatImageView;
        k kVar5;
        FrameLayout frameLayout4;
        Intrinsics.h(longVodUiType, "uiType");
        a.b a12 = a();
        if (a12 != null) {
            a12.d(longVodUiType);
        }
        if (longVodUiType != LongVodUiType.MIDDLE && !this.f56881d && (a11 = a()) != null && (e11 = a11.e()) != null) {
            ViewParent parent = e11.getParent();
            ok.a aVar = null;
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(e11);
            }
            if (e11 instanceof ok.a) {
                aVar = (ok.a) e11;
            }
            if (aVar != null) {
                aVar.setPageStyle("fullscreen");
            }
            j b11 = b();
            if (!(b11 == null || (kVar5 = b11.f61785h) == null || (frameLayout4 = kVar5.f61809g) == null)) {
                c.k(frameLayout4);
            }
            j b12 = b();
            if (!(b12 == null || (kVar4 = b12.f61785h) == null || (appCompatImageView = kVar4.f61812j) == null)) {
                c.g(appCompatImageView);
            }
            j b13 = b();
            if (!(b13 == null || (kVar3 = b13.f61785h) == null || (frameLayout3 = kVar3.f61809g) == null)) {
                frameLayout3.postDelayed(new e(this), 3000);
            }
            j b14 = b();
            if (!(b14 == null || (kVar2 = b14.f61785h) == null || (frameLayout2 = kVar2.f61809g) == null)) {
                frameLayout2.removeAllViews();
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            j b15 = b();
            if (b15 != null && (kVar = b15.f61785h) != null && (frameLayout = kVar.f61809g) != null) {
                frameLayout.addView(e11, layoutParams);
            }
        }
    }
}
