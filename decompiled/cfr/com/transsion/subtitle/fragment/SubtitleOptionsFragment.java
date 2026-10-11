/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.b0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.transsion.subtitle.fragment.SubtitleBaseFragment;
import com.transsion.subtitle.fragment.SubtitleOptionsFragment$a;
import com.transsion.subtitle.fragment.d;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.subtitle.helper.f;
import com.transsion.subtitle.view.SubtitleOptionsView;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import fu.e;
import fu.i;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleOptionsFragment
extends SubtitleBaseFragment {
    public static final SubtitleOptionsFragment$a m;
    private LocalVideoUiType g;
    private Integer h;
    private f i;
    private SimpleSubtitleView j;
    private SimpleSubtitleView k;
    private ViewGroup l;

    static {
        SubtitleOptionsFragment$a subtitleOptionsFragment$a;
        m = subtitleOptionsFragment$a = new SubtitleOptionsFragment$a(null);
    }

    public static /* synthetic */ void f0(SubtitleOptionsFragment subtitleOptionsFragment, View view) {
        SubtitleOptionsFragment.i0(subtitleOptionsFragment, view);
    }

    public static final /* synthetic */ void g0(SubtitleOptionsFragment subtitleOptionsFragment, LocalVideoUiType localVideoUiType, Integer n8, SimpleSubtitleView simpleSubtitleView, SimpleSubtitleView simpleSubtitleView2, ViewGroup viewGroup, f f9) {
        subtitleOptionsFragment.j0(localVideoUiType, n8, simpleSubtitleView, simpleSubtitleView2, viewGroup, f9);
    }

    private static final void i0(SubtitleOptionsFragment object, View object2) {
        if ((object = ((SubtitleBaseFragment)object).b0()) != null && (object = ((SubtitleDownloadViewModel)object).h()) != null) {
            object2 = "SELECT_SUBTITLE";
            ((b0)object).q(object2);
        }
    }

    private final void j0(LocalVideoUiType localVideoUiType, Integer n8, SimpleSubtitleView simpleSubtitleView, SimpleSubtitleView simpleSubtitleView2, ViewGroup viewGroup, f f9) {
        this.g = localVideoUiType;
        this.h = n8;
        this.j = simpleSubtitleView;
        this.k = simpleSubtitleView2;
        this.l = viewGroup;
        this.i = f9;
    }

    public void d0() {
        Object object = (e)this.getMViewBinding();
        if (object != null && (object = ((e)object).b) != null) {
            ((SubtitleOptionsView)object).removeSubtitleOptions();
        }
    }

    public e h0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = e.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (e)this.getMViewBinding();
        if (object != null && (object = ((e)object).b) != null) {
            LocalVideoUiType localVideoUiType = this.g;
            Integer n8 = this.h;
            SimpleSubtitleView simpleSubtitleView = this.j;
            SimpleSubtitleView simpleSubtitleView2 = this.k;
            ViewGroup viewGroup = this.l;
            String string2 = this.getPageName();
            f f9 = this.i;
            Object object3 = object;
            ((SubtitleOptionsView)object).initOptions(localVideoUiType, n8, simpleSubtitleView, simpleSubtitleView2, viewGroup, string2, f9);
            object2 = fu.i.a((View)object).c;
            object3 = new d(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            ((SubtitleOptionsView)object).addSubtitleOptions();
        }
    }

    public void lazyLoadData() {
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.e0("dialog_subtitle_options");
    }
}

