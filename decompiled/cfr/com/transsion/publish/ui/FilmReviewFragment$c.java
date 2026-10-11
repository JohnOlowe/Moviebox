/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.util.Linkify;
import android.widget.EditText;
import android.widget.TextView;
import com.tn.lib.widget.R$color;
import com.transsion.publish.ui.FilmReviewActivity;
import com.transsion.publish.ui.FilmReviewFragment;
import com.transsion.publish.view.operation.OperationBarView;
import hp.h;
import kotlin.jvm.internal.Intrinsics;

public final class FilmReviewFragment$c
implements TextWatcher {
    final /* synthetic */ FilmReviewFragment a;

    FilmReviewFragment$c(FilmReviewFragment filmReviewFragment) {
        this.a = filmReviewFragment;
    }

    public void afterTextChanged(Editable object) {
        int n8;
        Integer n9;
        int n10;
        int n11 = 0;
        String string2 = null;
        if (object != null) {
            n10 = object.length();
            n9 = n10;
        } else {
            n10 = 0;
            n9 = null;
        }
        Object object2 = (h)this.a.getMViewBinding();
        if (object2 != null && (object2 = ((h)object2).c) != null) {
            n8 = 1;
            Linkify.addLinks((TextView)object2, n8);
        }
        int n12 = 0;
        object2 = null;
        if (n9 != null) {
            Object object3 = this.a.getActivity();
            Intrinsics.f(object3, "null cannot be cast to non-null type com.transsion.publish.ui.FilmReviewActivity");
            object3 = (FilmReviewActivity)object3;
            FilmReviewFragment filmReviewFragment = this.a;
            int n13 = filmReviewFragment.isPostEnable();
            ((FilmReviewActivity)object3).m0(n13 != 0);
            n8 = n9;
            n13 = 995;
            if (n8 >= n13) {
                object3 = (h)this.a.getMViewBinding();
                if (object3 != null && (object3 = ((h)object3).m) != null) {
                    n13 = R$color.error_50;
                    ((OperationBarView)object3).setInputLimitColor(n13);
                }
            } else {
                object3 = (h)this.a.getMViewBinding();
                if (object3 != null && (object3 = ((h)object3).m) != null) {
                    n13 = R$color.white_80;
                    ((OperationBarView)object3).setInputLimitColor(n13);
                }
            }
            if ((n8 = n9.intValue()) >= (n13 = FilmReviewFragment.access$getDESC_MAX$p(filmReviewFragment = this.a))) {
                n10 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
                if (n10 == 0) {
                    if (object != null) {
                        n10 = object.length();
                        n9 = n10;
                    } else {
                        n10 = 0;
                        n9 = null;
                    }
                    Intrinsics.e(n9);
                    n10 = n9;
                    object3 = this.a;
                    n8 = FilmReviewFragment.access$getDESC_MAX$p((FilmReviewFragment)object3);
                    if (n10 > n8) {
                        if (object != null) {
                            n11 = FilmReviewFragment.access$getDESC_MAX$p(this.a);
                            object = object.subSequence(0, n11);
                            string2 = object.toString();
                        }
                        if ((object = (h)this.a.getMViewBinding()) != null && (object = ((h)object).c) != null) {
                            ((TextView)object).setText(string2);
                        }
                        if (string2 != null && (object = (h)this.a.getMViewBinding()) != null && (object = ((h)object).c) != null) {
                            n10 = string2.length();
                            ((EditText)object).setSelection(n10);
                        }
                        if ((object = (h)this.a.getMViewBinding()) != null && (object = ((h)object).m) != null) {
                            if (string2 != null) {
                                n12 = string2.length();
                            }
                            ((OperationBarView)object).updateInputNum(n12);
                        }
                    }
                }
                return;
            }
        }
        if ((object = (h)this.a.getMViewBinding()) != null && (object = ((h)object).m) != null) {
            if (n9 != null) {
                n12 = n9;
            }
            ((OperationBarView)object).updateInputNum(n12);
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

