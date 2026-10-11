package com.transsion.postdetail.comment;

import android.text.Editable;
import android.text.TextWatcher;
import com.transsion.moviedetailapi.bean.CommentBean;

/* compiled from: source */
public interface i0 extends TextWatcher {
    void E();

    void S(Editable editable, CommentBean commentBean);

    void afterTextChanged(Editable editable);

    void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13);

    /* compiled from: source */
    public static final class a {
        public static void a(i0 i0Var, Editable editable) {
        }

        public static void b(i0 i0Var, CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
