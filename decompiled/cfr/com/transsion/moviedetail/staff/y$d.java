/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import lz.h;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;

final class y$d
implements h {
    final /* synthetic */ JsonObject a;

    y$d(JsonObject jsonObject) {
        this.a = jsonObject;
    }

    public final RequestBody a(JsonObject object) {
        Intrinsics.h(object, "it");
        object = RequestBody.Companion;
        String string2 = this.a.toString();
        Intrinsics.g(string2, "toString(...)");
        MediaType mediaType = MediaType.Companion.parse("application/json");
        return ((RequestBody$Companion)object).create(string2, mediaType);
    }
}

