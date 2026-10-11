/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.fragment.NoSubtitleTipFragment$a;
import com.transsion.subtitle.fragment.NoSubtitleTipFragment$b;
import com.transsion.subtitle.fragment.SubtitleBaseFragment;
import com.transsion.subtitle.fragment.b;
import com.transsion.subtitle.fragment.c;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import fu.d;
import kotlin.jvm.internal.Intrinsics;
import uh.b$a;

public final class NoSubtitleTipFragment
extends SubtitleBaseFragment {
    public static final NoSubtitleTipFragment$a j;
    private boolean g;
    private String h;
    private boolean i = true;

    static {
        NoSubtitleTipFragment$a noSubtitleTipFragment$a;
        j = noSubtitleTipFragment$a = new NoSubtitleTipFragment$a(null);
    }

    public static /* synthetic */ void f0(NoSubtitleTipFragment noSubtitleTipFragment, View view) {
        NoSubtitleTipFragment.j0(noSubtitleTipFragment, view);
    }

    public static /* synthetic */ void g0(NoSubtitleTipFragment noSubtitleTipFragment, View view) {
        NoSubtitleTipFragment.i0(noSubtitleTipFragment, view);
    }

    private static final void i0(NoSubtitleTipFragment noSubtitleTipFragment, View object) {
        boolean bl;
        object = (d)noSubtitleTipFragment.getMViewBinding();
        if (object != null && (object = ((d)object).d) != null) {
            boolean bl2 = noSubtitleTipFragment.g ^ true;
            ((ImageView)object).setSelected(bl2);
        }
        noSubtitleTipFragment.g = bl = noSubtitleTipFragment.g ^ true;
    }

    private static final void j0(NoSubtitleTipFragment object, View object2) {
        int n8;
        Object object3 = (d)((BaseFragment)object).getMViewBinding();
        String string2 = null;
        if (object3 != null && (object3 = ((d)object3).b) != null) {
            object3 = ((AppCompatEditText)object3).getText();
        } else {
            n8 = 0;
            object3 = null;
        }
        if (object3 != null && (n8 = object3.length()) != 0) {
            if (object2 != null) {
                KeyboardUtils.e((View)object2);
            }
            if ((object2 = ((SubtitleBaseFragment)object).b0()) != null && (object2 = ((SubtitleDownloadViewModel)object2).n()) != null) {
                object3 = (d)((BaseFragment)object).getMViewBinding();
                if (object3 != null && (object3 = ((d)object3).b) != null && (object3 = ((AppCompatEditText)object3).getText()) != null) {
                    string2 = object3.toString();
                }
                ((b0)object2).q(string2);
            }
            if ((object = ((SubtitleBaseFragment)object).b0()) != null && (object = ((SubtitleDownloadViewModel)object).h()) != null) {
                object2 = "DOWNLOAD_SUBTITLE";
                ((b0)object).q(object2);
            }
            return;
        }
        object = uh.b.a;
        object2 = Utils.a();
        n8 = R$string.subtitle_search_empty_tips;
        object2 = ((Context)object2).getString(n8);
        ((b$a)object).e((CharSequence)object2);
    }

    public d h0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = d.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = this.getArguments();
        if (object != null) {
            boolean bl;
            String string2 = "";
            this.h = object2 = ((BaseBundle)object).getString("EXTRA_NAME", string2);
            object2 = "KEY_VIDEO_START_CHECK";
            boolean bl2 = true;
            this.i = bl = ((BaseBundle)object).getBoolean((String)object2, bl2);
        }
        if ((object = (d)this.getMViewBinding()) != null && (object = ((d)object).b) != null) {
            object2 = this.h;
            ((TextView)object).setText((CharSequence)object2);
        }
        if ((object = (d)this.getMViewBinding()) != null && (object = ((d)object).e) != null) {
            int n8 = this.i;
            if (n8 != 0) {
                n8 = 0;
                object2 = null;
            } else {
                n8 = 8;
            }
            ((View)object).setVisibility(n8);
        }
        if ((object = (d)this.getMViewBinding()) != null && (object = ((d)object).e) != null) {
            object2 = new b(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (d)this.getMViewBinding()) != null && (object = ((d)object).f) != null) {
            object2 = new c(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (d)this.getMViewBinding()) != null && (object = ((d)object).b) != null) {
            object2 = new NoSubtitleTipFragment$b(this);
            ((TextView)object).setOnEditorActionListener((TextView.OnEditorActionListener)object2);
        }
    }

    public void lazyLoadData() {
    }

    public void onDestroy() {
        super.onDestroy();
        boolean bl = this.g;
        if (bl && (bl = this.i)) {
            MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
            String string2 = "no_subtitle_tip_again";
            mMKV.putBoolean(string2, false);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.e0("dialog_no_subtitle");
    }
}

