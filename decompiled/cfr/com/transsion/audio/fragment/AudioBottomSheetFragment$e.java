/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import aj.a;
import com.transsion.audio.adapter.c;
import com.transsion.audio.adapter.dialog.ClearTipsDialog;
import com.transsion.audio.fragment.AudioBottomSheetFragment;
import com.transsion.audio.viewmodel.HistoryListManager;

public final class AudioBottomSheetFragment$e
implements a {
    final /* synthetic */ ClearTipsDialog a;
    final /* synthetic */ AudioBottomSheetFragment b;

    AudioBottomSheetFragment$e(ClearTipsDialog clearTipsDialog, AudioBottomSheetFragment audioBottomSheetFragment) {
        this.a = clearTipsDialog;
        this.b = audioBottomSheetFragment;
    }

    public void a() {
        c c9 = AudioBottomSheetFragment.s0(this.b);
        if (c9 != null) {
            c9.n1(null);
        }
        HistoryListManager.e.b().n();
        this.b.dismissAllowingStateLoss();
    }

    public void b() {
        this.a.dismissAllowingStateLoss();
    }
}

