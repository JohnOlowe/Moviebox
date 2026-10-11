/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.adapter;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.widget.TextView;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.transsion.baseui.widget.c;
import dk.a;
import kotlin.jvm.internal.Intrinsics;

public final class b$a
extends CustomTarget {
    final /* synthetic */ TextView a;
    final /* synthetic */ String b;

    b$a(TextView textView, String string2) {
        this.a = textView;
        this.b = string2;
    }

    public void a(Drawable object, Transition object2) {
        Intrinsics.h(object, "resource");
        int n8 = dk.a.b(12);
        ((Drawable)object).setBounds(0, 0, n8, n8);
        n8 = dk.a.b(4);
        TextView textView = this.a;
        c c9 = new c((Drawable)object, textView, 0, n8);
        object = this.b;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("\u200b");
        ((StringBuilder)object2).append((String)object);
        object = ((StringBuilder)object2).toString();
        object2 = new SpannableString((CharSequence)object);
        ((SpannableString)object2).setSpan(c9, 0, 1, 17);
        this.a.setText((CharSequence)object2);
    }

    public void onLoadCleared(Drawable object) {
        boolean bl;
        if (object != null && (bl = object instanceof Animatable) && (bl = (object = (Animatable)object).isRunning())) {
            object.stop();
        }
    }
}

