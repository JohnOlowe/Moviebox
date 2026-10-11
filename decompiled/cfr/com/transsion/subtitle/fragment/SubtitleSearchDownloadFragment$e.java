/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment;
import com.transsion.subtitle.fragment.SubtitleSearchResultListFragment;
import uh.b;
import uh.b$a;

public final class SubtitleSearchDownloadFragment$e
implements TextView.OnEditorActionListener {
    final /* synthetic */ SubtitleSearchDownloadFragment a;

    SubtitleSearchDownloadFragment$e(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
        this.a = subtitleSearchDownloadFragment;
    }

    public boolean onEditorAction(TextView object, int n8, KeyEvent keyEvent) {
        Object object2;
        int n9;
        if (n8 != 0 && n8 != (n9 = 3)) {
            return false;
        }
        if (object != null) {
            object2 = ((TextView)object).getText();
        } else {
            n8 = 0;
            object2 = null;
        }
        n9 = 1;
        if (object2 != null && (n8 = object2.length()) != 0) {
            object2 = SubtitleSearchDownloadFragment.j0(this.a);
            int n10 = SubtitleSearchDownloadFragment.l0(this.a);
            Object object3 = n10;
            if ((object2 = (SubtitleSearchResultListFragment)object2.get(object3)) != null) {
                object3 = SubtitleSearchDownloadFragment.k0(this.a);
                ((SubtitleSearchResultListFragment)object2).Q0((String)object3);
            }
            if (object != null) {
                KeyboardUtils.e((View)object);
            }
            return n9;
        }
        object = b.a;
        object2 = Utils.a();
        int n11 = R$string.subtitle_search_empty_tips;
        object2 = ((Context)object2).getString(n11);
        ((b$a)object).e((CharSequence)object2);
        return n9;
    }
}

