package com.transsion.shorttv_pugc;

import ao.e;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.shorttv_pugc.ShorttvModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class a {
    public static final e a(ShorttvModel.UGCVideo uGCVideo) {
        Intrinsics.h(uGCVideo, "<this>");
        String playUrl = uGCVideo.getPlayUrl();
        String playUrl2 = uGCVideo.getPlayUrl();
        if (playUrl2 == null) {
            playUrl2 = "";
        }
        return new e(playUrl, playUrl2, uGCVideo.videoUGCPosition(), (PlayMimeType) null, (MediaItem) null, 24, (DefaultConstructorMarker) null);
    }
}
