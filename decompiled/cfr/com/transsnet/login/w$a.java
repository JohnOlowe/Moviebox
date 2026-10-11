/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.core.content.b;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsnet.login.R$color;
import kotlin.jvm.internal.Intrinsics;

public final class w$a
extends ClickableSpan {
    final /* synthetic */ Context a;

    w$a(Context context) {
        this.a = context;
    }

    public void onClick(View object) {
        Intrinsics.h(object, "widget");
        Navigator navigator = TheRouter.c("/web/web").K("url", "https://h5-static.aoneroom.com/spa/html/moviebox-privacy-policy.html");
        object = ((View)object).getContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
    }

    public void updateDrawState(TextPaint textPaint) {
        Intrinsics.h(textPaint, "ds");
        super.updateDrawState(textPaint);
        Context context = this.a;
        int n8 = R$color.login_color_policy_link;
        int n9 = b.getColor(context, n8);
        textPaint.setColor(n9);
        textPaint.setUnderlineText(true);
        textPaint.clearShadowLayer();
    }
}

