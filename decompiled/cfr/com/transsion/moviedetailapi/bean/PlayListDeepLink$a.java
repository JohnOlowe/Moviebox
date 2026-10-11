/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.net.Uri;
import com.transsion.moviedetailapi.bean.PlayListDeepLink;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class PlayListDeepLink$a {
    private PlayListDeepLink$a() {
    }

    public /* synthetic */ PlayListDeepLink$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final PlayListDeepLink a(String object) {
        if (object == null) {
            return null;
        }
        object = Uri.parse((String)object);
        String string2 = ((Uri)object).getQueryParameter("type");
        String string3 = ((Uri)object).getQueryParameter("category");
        String string4 = ((Uri)object).getQueryParameter("recType");
        object = ((Uri)object).getQueryParameter("label");
        PlayListDeepLink playListDeepLink = new PlayListDeepLink(string2, string3, string4, (String)object);
        return playListDeepLink;
    }
}

