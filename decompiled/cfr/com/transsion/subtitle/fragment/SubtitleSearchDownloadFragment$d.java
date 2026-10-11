/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.text.Editable;
import android.text.TextWatcher;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment;

public final class SubtitleSearchDownloadFragment$d
implements TextWatcher {
    final /* synthetic */ SubtitleSearchDownloadFragment a;

    public SubtitleSearchDownloadFragment$d(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
        this.a = subtitleSearchDownloadFragment;
    }

    public void afterTextChanged(Editable charSequence) {
        SubtitleSearchDownloadFragment subtitleSearchDownloadFragment = this.a;
        charSequence = String.valueOf(charSequence);
        SubtitleSearchDownloadFragment.p0(subtitleSearchDownloadFragment, (String)charSequence);
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

