package com.transsion.videodetail.music.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.b;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.videodetail.R$id;
import com.transsion.videodetail.R$layout;
import com.transsion.videodetail.music.bean.MusicLikedUITypeEnum;
import com.transsion.wrapperad.R$color;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/transsion/videodetail/music/widget/MusicLikedListEmptyView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getExploreNowView", "Landroid/view/View;", "setMusicLikedUIType", "", "type", "Lcom/transsion/videodetail/music/bean/MusicLikedUITypeEnum;", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MusicLikedListEmptyView extends LinearLayoutCompat {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MusicLikedListEmptyView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    public final View getExploreNowView() {
        View findViewById = findViewById(R$id.tvExploreNow);
        Intrinsics.g(findViewById, "findViewById(...)");
        return findViewById;
    }

    public final void setMusicLikedUIType(MusicLikedUITypeEnum musicLikedUITypeEnum) {
        Intrinsics.h(musicLikedUITypeEnum, NativeComponentConstants.KEY_COMPONENT_TYPE);
        if (musicLikedUITypeEnum == MusicLikedUITypeEnum.MUSIC_DETAIL) {
            findViewById(R$id.tvExploreNow).setVisibility(8);
            ((LinearLayout) findViewById(R$id.llEmpty)).setBackgroundColor(b.getColor(getContext(), R$color.black_50));
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MusicLikedListEmptyView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MusicLikedListEmptyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        View.inflate(context, R$layout.fragment_liked_music_empty_view_layout, this);
    }
}
