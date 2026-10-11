/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.transsion.videodetail.R$layout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MusicLikedListLoadingView
extends LinearLayoutCompat {
    public MusicLikedListLoadingView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public MusicLikedListLoadingView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        super(context, attributeSet);
        int n8 = R$layout.fragment_liked_music_loading_view_layout;
        View.inflate(context, n8, this);
    }

    public /* synthetic */ MusicLikedListLoadingView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }
}

