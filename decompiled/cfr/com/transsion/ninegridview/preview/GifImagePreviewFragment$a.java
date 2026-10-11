/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.os.Bundle;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.preview.GifImagePreviewFragment;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class GifImagePreviewFragment$a {
    private GifImagePreviewFragment$a() {
    }

    public /* synthetic */ GifImagePreviewFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final GifImagePreviewFragment a(Boolean bl, Image object, int n8) {
        GifImagePreviewFragment gifImagePreviewFragment = new GifImagePreviewFragment();
        Bundle bundle = new Bundle();
        String string2 = "image_list";
        bundle.putSerializable(string2, (Serializable)object);
        object = "CURRENT_ITEM";
        bundle.putInt((String)object, n8);
        if (bl != null) {
            object = "IS_BUILTIN";
            boolean bl2 = bl;
            bundle.putBoolean((String)object, bl2);
        }
        gifImagePreviewFragment.setArguments(bundle);
        return gifImagePreviewFragment;
    }
}

