/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;

public final class VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1
implements b {
    final /* synthetic */ b a;
    final /* synthetic */ VideoDetailViewModel b;
    final /* synthetic */ String c;

    public VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1(b b9, VideoDetailViewModel videoDetailViewModel, String string2) {
        this.a = b9;
        this.b = videoDetailViewModel;
        this.c = string2;
    }

    public Object a(c object, Continuation object2) {
        b b9 = this.a;
        VideoDetailViewModel videoDetailViewModel = this.b;
        String string2 = this.c;
        VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2 videoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2 = new VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2((c)object, videoDetailViewModel, string2);
        if ((object = b9.a(videoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1$2, (Continuation)object2)) == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }
}

