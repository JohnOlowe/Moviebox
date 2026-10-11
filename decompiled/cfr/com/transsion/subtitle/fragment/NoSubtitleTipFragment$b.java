/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.fragment.NoSubtitleTipFragment;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import fu.d;
import uh.b;
import uh.b$a;

public final class NoSubtitleTipFragment$b
implements TextView.OnEditorActionListener {
    final /* synthetic */ NoSubtitleTipFragment a;

    NoSubtitleTipFragment$b(NoSubtitleTipFragment noSubtitleTipFragment) {
        this.a = noSubtitleTipFragment;
    }

    public boolean onEditorAction(TextView object, int n8, KeyEvent object2) {
        int n9;
        if (n8 != 0 && n8 != (n9 = 3)) {
            return false;
        }
        n8 = 0;
        Object object3 = null;
        if (object != null) {
            object2 = ((TextView)object).getText();
        } else {
            n9 = 0;
            object2 = null;
        }
        boolean bl = true;
        if (object2 != null && (n9 = object2.length()) != 0) {
            if (object != null) {
                KeyboardUtils.e((View)object);
            }
            if ((object = this.a.b0()) != null && (object = ((SubtitleDownloadViewModel)object).n()) != null) {
                object2 = (d)this.a.getMViewBinding();
                if (object2 != null && (object2 = ((d)object2).b) != null && (object2 = ((AppCompatEditText)object2).getText()) != null) {
                    object3 = object2.toString();
                }
                ((b0)object).q(object3);
            }
            if ((object = this.a.b0()) != null && (object = ((SubtitleDownloadViewModel)object).h()) != null) {
                object3 = "DOWNLOAD_SUBTITLE";
                ((b0)object).q(object3);
            }
            return bl;
        }
        object = b.a;
        object3 = Utils.a();
        n9 = R$string.subtitle_search_empty_tips;
        object3 = ((Context)object3).getString(n9);
        ((b$a)object).e((CharSequence)object3);
        return bl;
    }
}

