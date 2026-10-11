package com.transsion.home.adapter;

import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.core.content.b;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.i;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.f;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.home.R$string;
import gl.j;
import j00.c;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* compiled from: source */
public final class d extends j00.a {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final j f53385b;

    public d(j jVar) {
        this.f53385b = jVar;
    }

    public int a() {
        return 2;
    }

    public c b(Context context) {
        Intrinsics.h(context, "context");
        GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator(context);
        gradientLinePagerIndicator.setMode(2);
        gradientLinePagerIndicator.setLineHeight((float) i.e(3.0f));
        gradientLinePagerIndicator.setLineWidth((float) i.e(24.0f));
        gradientLinePagerIndicator.setRoundRadius((float) i.e(1.5f));
        gradientLinePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
        gradientLinePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
        int color = b.getColor(context, R$color.transparent);
        gradientLinePagerIndicator.setColors(color, color, color);
        return gradientLinePagerIndicator;
    }

    public j00.d c(Context context, int i11) {
        String str;
        Intrinsics.h(context, "context");
        CustomPagerTitleView customPagerTitleView = new CustomPagerTitleView(context, 17, a0.a(10.0f));
        if (i11 == 0) {
            str = context.getResources().getString(R$string.music_tab_discover);
        } else if (i11 != 1) {
            str = "default";
        } else {
            str = context.getResources().getString(R$string.music_tab_liked_music);
        }
        customPagerTitleView.setText(str);
        customPagerTitleView.setTextSize(18.0f);
        customPagerTitleView.setOnClickListener(new a(this, i11));
        return customPagerTitleView;
    }

    /* compiled from: source */
    public static final class a extends f {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ d f53386e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f53387f;

        a(d dVar, int i11) {
            this.f53386e = dVar;
            this.f53387f = i11;
        }

        public void d(View view) {
            MagicIndicator magicIndicator;
            ViewPager2 viewPager2;
            j h11 = this.f53386e.f53385b;
            if (!(h11 == null || (viewPager2 = h11.f61444k) == null)) {
                viewPager2.setCurrentItem(this.f53387f, true);
            }
            j h12 = this.f53386e.f53385b;
            if (h12 != null && (magicIndicator = h12.f61441h) != null) {
                magicIndicator.onPageScrolled(this.f53387f, 0.0f, 0);
            }
        }

        public void c(View view) {
        }
    }
}
