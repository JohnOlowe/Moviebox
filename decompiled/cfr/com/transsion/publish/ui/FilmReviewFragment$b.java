/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.graphics.Typeface;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tn.lib.widget.toast.core.h;
import com.transsion.publish.R$string;
import com.transsion.publish.ui.FilmReviewFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class FilmReviewFragment$b
implements TextWatcher {
    final /* synthetic */ FilmReviewFragment a;
    final /* synthetic */ Ref$ObjectRef b;
    final /* synthetic */ Ref$ObjectRef c;

    FilmReviewFragment$b(FilmReviewFragment filmReviewFragment, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2) {
        this.a = filmReviewFragment;
        this.b = ref$ObjectRef;
        this.c = ref$ObjectRef2;
    }

    public void afterTextChanged(Editable charSequence) {
        Object object;
        int n8;
        int n9;
        Object object2;
        Object object3;
        int n10;
        Object object4 = null;
        if (charSequence != null) {
            n10 = charSequence.length();
        } else {
            n10 = 0;
            object3 = null;
        }
        if (n10 > 0) {
            object2 = this.a;
            n9 = FilmReviewFragment.access$isBold$p((FilmReviewFragment)object2);
            if (n9 == 0) {
                object2 = (hp.h)this.a.getMViewBinding();
                n8 = 1;
                if (object2 != null && (object2 = ((hp.h)object2).d) != null) {
                    Typeface typeface = (Typeface)this.b.element;
                    ((TextView)object2).setTypeface(typeface, n8);
                }
                if ((object2 = (hp.h)this.a.getMViewBinding()) != null && (object2 = ((hp.h)object2).d) != null) {
                    ((View)object2).invalidate();
                }
                object2 = this.a;
                FilmReviewFragment.access$setBold$p((FilmReviewFragment)object2, n8 != 0);
            }
        } else {
            FilmReviewFragment.access$setBold$p(this.a, false);
            object2 = (hp.h)this.a.getMViewBinding();
            if (object2 != null && (object2 = ((hp.h)object2).d) != null) {
                object = (Typeface)this.c.element;
                ((TextView)object2).setTypeface((Typeface)object, 0);
            }
            if ((object2 = (hp.h)this.a.getMViewBinding()) != null && (object2 = ((hp.h)object2).d) != null) {
                ((View)object2).invalidate();
            }
        }
        if (n10 >= (n9 = FilmReviewFragment.access$getTITLE_MAX$p((FilmReviewFragment)(object2 = this.a)) + -20) && n10 <= (n9 = FilmReviewFragment.access$getTITLE_MAX$p((FilmReviewFragment)(object2 = this.a)))) {
            object2 = (hp.h)this.a.getMViewBinding();
            if (object2 != null && (object2 = ((hp.h)object2).w) != null) {
                ((View)object2).setVisibility(0);
            }
            if ((object2 = (hp.h)this.a.getMViewBinding()) != null && (object2 = ((hp.h)object2).w) != null) {
                n8 = FilmReviewFragment.access$getTITLE_MAX$p(this.a) - n10;
                object = String.valueOf(n8);
                ((TextView)object2).setText((CharSequence)object);
            }
        } else {
            object2 = (hp.h)this.a.getMViewBinding();
            if (object2 != null && (object2 = ((hp.h)object2).w) != null) {
                n8 = 8;
                ((View)object2).setVisibility(n8);
            }
        }
        if (n10 > (n9 = FilmReviewFragment.access$getTITLE_MAX$p((FilmReviewFragment)(object2 = this.a)))) {
            object3 = h.a;
            n9 = R$string.post_title_length_max;
            ((h)object3).k(n9);
            n10 = TextUtils.isEmpty(charSequence) ? 1 : 0;
            if (n10 == 0) {
                if (charSequence != null) {
                    n10 = charSequence.length();
                    object3 = n10;
                } else {
                    n10 = 0;
                    object3 = null;
                }
                Intrinsics.e(object3);
                n10 = (Integer)object3;
                object2 = this.a;
                n9 = FilmReviewFragment.access$getTITLE_MAX$p((FilmReviewFragment)object2);
                if (n10 > n9) {
                    object3 = this.a;
                    n10 = FilmReviewFragment.access$getTITLE_MAX$p((FilmReviewFragment)object3);
                    charSequence = ((Object)charSequence.subSequence(0, n10)).toString();
                    object4 = (hp.h)this.a.getMViewBinding();
                    if (object4 != null && (object4 = ((hp.h)object4).d) != null) {
                        ((TextView)object4).setText(charSequence);
                    }
                    if ((object4 = (hp.h)this.a.getMViewBinding()) != null && (object4 = ((hp.h)object4).d) != null) {
                        int n11 = ((String)charSequence).length();
                        ((EditText)object4).setSelection(n11);
                    }
                }
            }
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

