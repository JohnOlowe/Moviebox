/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.media.MediaPlayer;
import com.transsion.publish.adapter.r;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class q
implements MediaPlayer.OnCompletionListener {
    public final /* synthetic */ Ref$ObjectRef a;

    public /* synthetic */ q(Ref$ObjectRef ref$ObjectRef) {
        this.a = ref$ObjectRef;
    }

    public final void onCompletion(MediaPlayer mediaPlayer) {
        r.p(this.a, mediaPlayer);
    }
}

