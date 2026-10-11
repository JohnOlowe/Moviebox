/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import android.view.MotionEvent;
import android.view.View;
import com.transsion.baseui.music.MusicFloatManager;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class b
implements View.OnTouchListener {
    public final /* synthetic */ MusicFloatManager a;
    public final /* synthetic */ Ref$ObjectRef b;

    public /* synthetic */ b(MusicFloatManager musicFloatManager, Ref$ObjectRef ref$ObjectRef) {
        this.a = musicFloatManager;
        this.b = ref$ObjectRef;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        MusicFloatManager musicFloatManager = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        return MusicFloatManager.a(musicFloatManager, ref$ObjectRef, view, motionEvent);
    }
}

