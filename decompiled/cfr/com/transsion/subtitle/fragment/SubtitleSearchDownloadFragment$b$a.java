/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment;
import fu.f;

public final class SubtitleSearchDownloadFragment$b$a
extends com.transsion.baseui.util.f {
    final /* synthetic */ SubtitleSearchDownloadFragment e;
    final /* synthetic */ int f;

    SubtitleSearchDownloadFragment$b$a(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, int n8) {
        this.e = subtitleSearchDownloadFragment;
        this.f = n8;
    }

    public void c(View view) {
    }

    public void d(View object) {
        object = (f)this.e.getMViewBinding();
        if (object != null && (object = ((f)object).i) != null) {
            int n8 = this.f;
            boolean bl = true;
            ((ViewPager2)object).setCurrentItem(n8, bl);
        }
    }
}

