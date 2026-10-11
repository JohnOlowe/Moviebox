/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message.detail;

import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import com.cloud.tmc.miniutils.util.e;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.message.detail.CustomURLSpan;
import fw.e1;
import kotlin.jvm.internal.Intrinsics;
import oh.f;
import rw.b;
import rw.b$a;

public final class MessageDetailActivity
extends BaseActivity {
    public String a;
    public String b;
    public String c;

    /*
     * WARNING - void declaration
     */
    private final void initView() {
        void var2_10;
        void var2_4;
        View view = ((e1)this.getMViewBinding()).c;
        String object = this.c;
        if (object == null) {
            String string2 = "";
        }
        ((TitleLayout)view).setTitleText((String)var2_4);
        view = ((e1)this.getMViewBinding()).e;
        b$a b$a = rw.b.a;
        CharSequence charSequence = this.b;
        if (charSequence == null) {
            charSequence = "0";
        }
        String string3 = b$a.a(this, (String)charSequence);
        ((TextView)view).setText(string3);
        view = ((e1)this.getMViewBinding()).d;
        String string4 = this.a;
        if (string4 == null) {
            return;
        }
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 24;
        int n10 = 0;
        if (n8 >= n9) {
            Spanned spanned = e.a(string4, 0);
        } else {
            Spanned spanned = Html.fromHtml(string4);
        }
        charSequence = new SpannableString((CharSequence)var2_10);
        int n11 = ((SpannableString)charSequence).length();
        URLSpan[] uRLSpanArray = ((SpannableString)charSequence).getSpans(0, n11, URLSpan.class);
        String string5 = "getSpans(...)";
        Intrinsics.g(uRLSpanArray, string5);
        n9 = uRLSpanArray.length;
        while (n10 < n9) {
            URLSpan uRLSpan = uRLSpanArray[n10];
            int n12 = ((SpannableString)charSequence).getSpanStart(uRLSpan);
            int n13 = ((SpannableString)charSequence).getSpanEnd(uRLSpan);
            ((SpannableString)charSequence).removeSpan(uRLSpan);
            int n14 = -1;
            if (n12 != n14 && n13 != n14) {
                String string6 = uRLSpan.getURL();
                String string7 = "getURL(...)";
                Intrinsics.g(string6, string7);
                CustomURLSpan customURLSpan = new CustomURLSpan(string6);
                int n15 = 33;
                ((SpannableString)charSequence).setSpan(customURLSpan, n12, n13, n15);
            }
            ++n10;
        }
        ((TextView)view).setText(charSequence);
        f f9 = new f(null);
        ((TextView)view).setMovementMethod(f9);
    }

    public e1 e0() {
        e1 e12 = e1.c(this.getLayoutInflater());
        Intrinsics.g(e12, "inflate(...)");
        return e12;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
        this.initView();
    }
}

