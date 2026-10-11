/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.widget.SeekBar;
import com.transsion.postdetail.ui.fragment.PostAudioDetailFragment;
import kotlin.jvm.internal.Ref$LongRef;

public final class PostAudioDetailFragment$b
implements SeekBar.OnSeekBarChangeListener {
    final /* synthetic */ Ref$LongRef a;
    final /* synthetic */ PostAudioDetailFragment b;

    PostAudioDetailFragment$b(Ref$LongRef ref$LongRef, PostAudioDetailFragment postAudioDetailFragment) {
        this.a = ref$LongRef;
        this.b = postAudioDetailFragment;
    }

    public void onProgressChanged(SeekBar seekBar, int n8, boolean bl) {
        if (bl) {
            float f9 = n8;
            n8 = 100;
            float f10 = n8;
            f9 /= f10;
            Ref$LongRef ref$LongRef = this.a;
            PostAudioDetailFragment postAudioDetailFragment = this.b;
            long l8 = PostAudioDetailFragment.i1(postAudioDetailFragment);
            int n9 = 1000;
            long l9 = n9;
            float f11 = (float)(l8 * l9) * f9;
            ref$LongRef.element = l8 = (long)f11;
        }
    }

    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    public void onStopTrackingTouch(SeekBar object) {
        object = PostAudioDetailFragment.h1(this.b);
        if (object != null) {
            Ref$LongRef ref$LongRef = this.a;
            long l8 = ref$LongRef.element;
            object.seekTo(l8);
        }
    }
}

