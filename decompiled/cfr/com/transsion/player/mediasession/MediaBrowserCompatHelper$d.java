/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.support.v4.media.MediaBrowserCompat$n;
import com.transsion.player.mediasession.i;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MediaBrowserCompatHelper$d
extends MediaBrowserCompat$n {
    MediaBrowserCompatHelper$d() {
    }

    public void a(String string2, List list2) {
        Intrinsics.h(string2, "parentId");
        Intrinsics.h(list2, "children");
        super.a(string2, list2);
        i i8 = i.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("mediaSource --> subscriptionCallback --> onChildrenLoaded() --> parentId = ");
        stringBuilder.append(string2);
        stringBuilder.append(" -- children = ");
        stringBuilder.append(list2);
        string2 = stringBuilder.toString();
        i8.a(string2);
    }
}

