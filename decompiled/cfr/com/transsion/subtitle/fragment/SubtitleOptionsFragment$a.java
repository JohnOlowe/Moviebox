/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.core.os.d;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.transsion.subtitle.fragment.SubtitleOptionsFragment;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.subtitle.helper.f;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SubtitleOptionsFragment$a {
    private SubtitleOptionsFragment$a() {
    }

    public /* synthetic */ SubtitleOptionsFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SubtitleOptionsFragment a(LocalVideoUiType object, Integer pairArray, SimpleSubtitleView simpleSubtitleView, SimpleSubtitleView simpleSubtitleView2, ViewGroup viewGroup, f f9, String string2) {
        SubtitleOptionsFragment subtitleOptionsFragment = new SubtitleOptionsFragment();
        SubtitleOptionsFragment.g0(subtitleOptionsFragment, object, (Integer)pairArray, simpleSubtitleView, simpleSubtitleView2, viewGroup, f9);
        object = TuplesKt.a("KEY_PAGE_NAME", string2);
        pairArray = new Pair[]{object};
        object = d.b(pairArray);
        subtitleOptionsFragment.setArguments((Bundle)object);
        return subtitleOptionsFragment;
    }
}

