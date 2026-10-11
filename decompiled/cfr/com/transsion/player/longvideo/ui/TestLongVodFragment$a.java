/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import androidx.activity.u;
import com.transsion.player.longvideo.ui.TestLongVodFragment;
import fo.a;

public final class TestLongVodFragment$a
extends u {
    final /* synthetic */ TestLongVodFragment a;

    TestLongVodFragment$a(TestLongVodFragment testLongVodFragment) {
        this.a = testLongVodFragment;
        super(true);
    }

    public void handleOnBackPressed() {
        a a9 = TestLongVodFragment.b0(this.a);
        if (a9 != null) {
            a9.onBackPressed();
        }
    }
}

