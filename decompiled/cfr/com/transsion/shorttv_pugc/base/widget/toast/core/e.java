/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Application;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import lt.a;

public class e
extends Toast
implements a {
    private TextView a;

    public e(Application application) {
        super(application);
    }

    public boolean a() {
        return false;
    }

    public TextView b(View object) {
        int n8;
        int n9;
        block4: {
            block7: {
                block6: {
                    block5: {
                        int n10;
                        n9 = object instanceof TextView;
                        n8 = 16908299;
                        if (n9 == 0) break block4;
                        n9 = ((View)object).getId();
                        if (n9 != (n10 = -1)) break block5;
                        ((View)object).setId(n8);
                        break block6;
                    }
                    n9 = ((View)object).getId();
                    if (n9 != n8) break block7;
                }
                return (TextView)object;
            }
            object = new IllegalArgumentException("You must set the ID value of TextView to android.R.id.message");
            throw object;
        }
        Object t8 = ((View)object).findViewById(n8);
        n9 = t8 instanceof TextView;
        if (n9 != 0) {
            return (TextView)((View)object).findViewById(n8);
        }
        object = new IllegalArgumentException("You must include a TextView with an ID value of android.R.id.message");
        throw object;
    }

    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
        TextView textView = this.a;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public void setView(View view) {
        super.setView(view);
        if (view == null) {
            this.a = null;
            return;
        }
        view = this.b(view);
        this.a = view;
    }
}

