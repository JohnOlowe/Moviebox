/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.w;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$style;
import com.transsion.postdetail.comment.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ro.a;

public final class g
extends w {
    private m a;
    private a b;

    private g(Context object) {
        int n8 = R$style.CommentEditInputDialogTheme;
        super((Context)object, n8);
        int bl = R$layout.dialog_comment_input_edit;
        this.setContentView(bl);
        boolean bl2 = true;
        this.setCancelable(bl2);
        object = this.getWindow();
        if (object != null) {
            n8 = 80;
            ((Window)object).setGravity(n8);
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            if (layoutParams != null) {
                int n9 = layoutParams.width;
                int n10 = -1;
                if (n9 != n10) {
                    layoutParams.width = n10;
                }
                if ((n9 = layoutParams.height) != (n10 = -2)) {
                    layoutParams.height = n10;
                }
                ((Window)object).setAttributes(layoutParams);
                n8 = 4;
                ((Window)object).setSoftInputMode(n8);
            }
        }
        this.a = object = new m(null, this, null, true, 5, null);
    }

    public /* synthetic */ g(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private final void i() {
        m m8 = this.a;
        if (m8 != null) {
            a a9 = this.b;
            m8.k(a9);
        }
        if ((m8 = this.a) != null) {
            m8.B();
        }
    }

    private final void m() {
        m m8 = this.a;
        if (m8 != null) {
            m8.z();
        }
    }

    public final void f() {
        m m8 = this.a;
        if (m8 != null) {
            m8.g();
        }
    }

    public final a g() {
        return this.b;
    }

    public final m h() {
        return this.a;
    }

    public final void j(Editable editable) {
        a a9 = this.b;
        if (a9 != null) {
            a9.g(editable);
        }
    }

    public final void k(a a9) {
        this.b = a9;
    }

    public final void l() {
        m m8 = this.a;
        if (m8 != null) {
            m8.y();
        }
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    protected void onStart() {
        super.onStart();
        this.i();
    }

    protected void onStop() {
        super.onStop();
        this.m();
    }
}

