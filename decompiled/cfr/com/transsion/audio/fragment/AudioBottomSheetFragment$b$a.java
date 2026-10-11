/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import bj.a;
import com.transsion.audio.fragment.AudioBottomSheetFragment;
import com.transsion.baseui.util.f;

public final class AudioBottomSheetFragment$b$a
extends f {
    final /* synthetic */ AudioBottomSheetFragment e;
    final /* synthetic */ int f;

    AudioBottomSheetFragment$b$a(AudioBottomSheetFragment audioBottomSheetFragment, int n8) {
        this.e = audioBottomSheetFragment;
        this.f = n8;
    }

    public void c(View view) {
    }

    public void d(View object) {
        object = AudioBottomSheetFragment.t0(this.e);
        if (object != null && (object = ((a)object).g) != null) {
            int n8 = this.f;
            boolean bl = true;
            ((ViewPager2)object).setCurrentItem(n8, bl);
        }
    }
}

