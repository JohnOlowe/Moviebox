/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.b;
import com.transsion.videodetail.R$id;
import com.transsion.videodetail.R$layout;
import com.transsion.videodetail.music.bean.MusicLikedUITypeEnum;
import com.transsion.wrapperad.R$color;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MusicLikedListEmptyView
extends LinearLayoutCompat {
    public MusicLikedListEmptyView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public MusicLikedListEmptyView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        super(context, attributeSet);
        int n8 = R$layout.fragment_liked_music_empty_view_layout;
        View.inflate(context, n8, this);
    }

    public /* synthetic */ MusicLikedListEmptyView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final View getExploreNowView() {
        int n8 = R$id.tvExploreNow;
        Object t8 = this.findViewById(n8);
        Intrinsics.g(t8, "findViewById(...)");
        return t8;
    }

    public final void setMusicLikedUIType(MusicLikedUITypeEnum object) {
        Intrinsics.h(object, "type");
        Object object2 = MusicLikedUITypeEnum.MUSIC_DETAIL;
        if (object == object2) {
            int n8 = R$id.tvExploreNow;
            ((View)this.findViewById(n8)).setVisibility(8);
            n8 = R$id.llEmpty;
            object = (LinearLayout)this.findViewById(n8);
            object2 = this.getContext();
            int n9 = R$color.black_50;
            int n10 = b.getColor((Context)object2, n9);
            ((View)object).setBackgroundColor(n10);
        }
    }
}

