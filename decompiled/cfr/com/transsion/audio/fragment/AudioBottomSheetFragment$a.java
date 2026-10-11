/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import android.os.Bundle;
import com.transsion.audio.fragment.AudioBottomSheetFragment;
import com.transsion.baselib.db.audio.AudioBean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AudioBottomSheetFragment$a {
    private AudioBottomSheetFragment$a() {
    }

    public /* synthetic */ AudioBottomSheetFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final AudioBottomSheetFragment a(AudioBean audioBean) {
        Intrinsics.h(audioBean, "audioBean");
        AudioBottomSheetFragment audioBottomSheetFragment = new AudioBottomSheetFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("field_item", audioBean);
        audioBottomSheetFragment.setArguments(bundle);
        return audioBottomSheetFragment;
    }
}

