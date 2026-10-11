/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.text.InputFilter;
import android.text.Spanned;

public final class m$a
extends InputFilter.LengthFilter {
    m$a() {
        super(300);
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public CharSequence filter(CharSequence charSequence, int n8, int n9, Spanned spanned, int n10, int n11) {
        if (charSequence != null) {
            charSequence.length();
        }
        if (spanned != null) {
            spanned.length();
        }
        return charSequence;
        catch (Exception exception) {
            return charSequence;
        }
    }
}

