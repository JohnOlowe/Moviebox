/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.subtitle.fragment.NoSubtitleTipFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class NoSubtitleTipFragment$a {
    private NoSubtitleTipFragment$a() {
    }

    public /* synthetic */ NoSubtitleTipFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final NoSubtitleTipFragment a(boolean bl, String object, String object2) {
        Intrinsics.h(object, "name");
        NoSubtitleTipFragment noSubtitleTipFragment = new NoSubtitleTipFragment();
        object = TuplesKt.a("EXTRA_NAME", object);
        Object object3 = bl;
        object3 = TuplesKt.a("KEY_VIDEO_START_CHECK", object3);
        object2 = TuplesKt.a("KEY_PAGE_NAME", object2);
        Pair[] pairArray = new Pair[]{object, object3, object2};
        object3 = d.b(pairArray);
        noSubtitleTipFragment.setArguments((Bundle)object3);
        return noSubtitleTipFragment;
    }
}

