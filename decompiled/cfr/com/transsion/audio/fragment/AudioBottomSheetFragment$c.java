/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import bj.a;
import com.transsion.audio.fragment.AudioBottomSheetFragment;
import com.transsion.baseui.widget.RoomSimplePagerTitleView;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class AudioBottomSheetFragment$c
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ AudioBottomSheetFragment a;

    AudioBottomSheetFragment$c(AudioBottomSheetFragment audioBottomSheetFragment) {
        this.a = audioBottomSheetFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        Object object = AudioBottomSheetFragment.t0(this.a);
        if (object != null && (object = ((a)object).e) != null) {
            ((MagicIndicator)object).onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        Object object = AudioBottomSheetFragment.t0(this.a);
        if (object != null && (object = ((a)object).e) != null) {
            ((MagicIndicator)object).onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        int n9;
        super.onPageSelected(n8);
        RoomSimplePagerTitleView[] roomSimplePagerTitleViewArray = AudioBottomSheetFragment.t0(this.a);
        if (roomSimplePagerTitleViewArray != null && (roomSimplePagerTitleViewArray = roomSimplePagerTitleViewArray.e) != null) {
            roomSimplePagerTitleViewArray.onPageSelected(n8);
        }
        AudioBottomSheetFragment.z0(this.a, n8);
        roomSimplePagerTitleViewArray = AudioBottomSheetFragment.x0(this.a);
        if (roomSimplePagerTitleViewArray != null && n8 == (n9 = roomSimplePagerTitleViewArray.length + -1)) {
            Object object = AudioBottomSheetFragment.t0(this.a);
            if (object != null && (object = ((a)object).b) != null) {
                n9 = 0;
                roomSimplePagerTitleViewArray = null;
                ((View)object).setVisibility(0);
            }
        } else {
            Object object = AudioBottomSheetFragment.t0(this.a);
            if (object != null && (object = ((a)object).b) != null) {
                n9 = 8;
                ((View)object).setVisibility(n9);
            }
        }
    }
}

