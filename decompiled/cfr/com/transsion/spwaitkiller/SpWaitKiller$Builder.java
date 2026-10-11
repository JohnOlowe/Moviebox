/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller;

import android.content.Context;
import com.transsion.spwaitkiller.HiddenApiExempter;
import com.transsion.spwaitkiller.SpWaitKiller;
import com.transsion.spwaitkiller.UnExpectExceptionCatcher;
import kotlin.jvm.internal.Intrinsics;

public final class SpWaitKiller$Builder {
    private Context context;
    private HiddenApiExempter hiddenApiExempter;
    private boolean neverProcessWorkOnMainThread;
    private boolean neverWaitingFinishQueue;
    private UnExpectExceptionCatcher unExpectExceptionCatcher;

    public SpWaitKiller$Builder(Context context) {
        boolean bl;
        Intrinsics.h(context, "context");
        this.context = context;
        this.neverWaitingFinishQueue = bl = true;
        this.neverProcessWorkOnMainThread = bl;
    }

    public final SpWaitKiller build() {
        SpWaitKiller spWaitKiller = new SpWaitKiller(this);
        return spWaitKiller;
    }

    public final Context getContext() {
        return this.context;
    }

    public final HiddenApiExempter getHiddenApiExempter() {
        return this.hiddenApiExempter;
    }

    public final boolean getNeverProcessWorkOnMainThread() {
        return this.neverProcessWorkOnMainThread;
    }

    public final boolean getNeverWaitingFinishQueue() {
        return this.neverWaitingFinishQueue;
    }

    public final UnExpectExceptionCatcher getUnExpectExceptionCatcher() {
        return this.unExpectExceptionCatcher;
    }

    public final SpWaitKiller$Builder hiddenApiExempter(HiddenApiExempter hiddenApiExempter) {
        this.hiddenApiExempter = hiddenApiExempter;
        return this;
    }

    public final SpWaitKiller$Builder neverProcessWorkOnMainThread(boolean bl) {
        this.neverProcessWorkOnMainThread = bl;
        return this;
    }

    public final SpWaitKiller$Builder neverWaitingFinishQueue(boolean bl) {
        this.neverWaitingFinishQueue = bl;
        return this;
    }

    public final void setContext(Context context) {
        Intrinsics.h(context, "<set-?>");
        this.context = context;
    }

    public final void setHiddenApiExempter(HiddenApiExempter hiddenApiExempter) {
        this.hiddenApiExempter = hiddenApiExempter;
    }

    public final void setNeverProcessWorkOnMainThread(boolean bl) {
        this.neverProcessWorkOnMainThread = bl;
    }

    public final void setNeverWaitingFinishQueue(boolean bl) {
        this.neverWaitingFinishQueue = bl;
    }

    public final void setUnExpectExceptionCatcher(UnExpectExceptionCatcher unExpectExceptionCatcher) {
        this.unExpectExceptionCatcher = unExpectExceptionCatcher;
    }

    public final SpWaitKiller$Builder unExpectExceptionCatcher(UnExpectExceptionCatcher unExpectExceptionCatcher) {
        this.unExpectExceptionCatcher = unExpectExceptionCatcher;
        return this;
    }
}

