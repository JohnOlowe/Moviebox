/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.text.Editable;
import android.text.TextWatcher;
import com.transsion.moviedetailapi.bean.CommentBean;

public interface i0
extends TextWatcher {
    public void E();

    public void S(Editable var1, CommentBean var2);

    public void afterTextChanged(Editable var1);

    public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4);
}

