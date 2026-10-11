/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;
import kotlin.jvm.internal.Intrinsics;

public final class LinkEditText
extends AppCompatEditText {
    public LinkEditText(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public LinkEditText(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        super(context, attributeSet);
    }
}

