package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Application;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import lt.a;

/* compiled from: source */
public class e extends Toast implements a {

    /* renamed from: a  reason: collision with root package name */
    private TextView f66170a;

    public e(Application application) {
        super(application);
    }

    public boolean a() {
        return false;
    }

    public TextView b(View view) {
        if (view instanceof TextView) {
            if (view.getId() == -1) {
                view.setId(16908299);
            } else if (view.getId() != 16908299) {
                throw new IllegalArgumentException("You must set the ID value of TextView to android.R.id.message");
            }
            return (TextView) view;
        } else if (view.findViewById(16908299) instanceof TextView) {
            return (TextView) view.findViewById(16908299);
        } else {
            throw new IllegalArgumentException("You must include a TextView with an ID value of android.R.id.message");
        }
    }

    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
        TextView textView = this.f66170a;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setView(View view) {
        super.setView(view);
        if (view == null) {
            this.f66170a = null;
        } else {
            this.f66170a = b(view);
        }
    }
}
