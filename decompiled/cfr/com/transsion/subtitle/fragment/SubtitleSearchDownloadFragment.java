/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.fragment.SubtitleBaseFragment;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment$a;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment$b;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment$c;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment$d;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment$e;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment$f;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment$g;
import com.transsion.subtitle.fragment.SubtitleSearchResultListFragment;
import com.transsion.subtitle.fragment.e;
import com.transsion.subtitle.fragment.f;
import com.transsion.subtitle.fragment.g;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import j00.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import uh.b;
import uh.b$a;

public final class SubtitleSearchDownloadFragment
extends SubtitleBaseFragment {
    public static final SubtitleSearchDownloadFragment$a p;
    private CommonNavigator g;
    private FragmentStateAdapter h;
    private int i;
    private String j;
    private DownloadBean k;
    private final Map l;
    private Function1 m;
    private boolean n;
    private String o;

    static {
        SubtitleSearchDownloadFragment$a subtitleSearchDownloadFragment$a;
        p = subtitleSearchDownloadFragment$a = new SubtitleSearchDownloadFragment$a(null);
    }

    public SubtitleSearchDownloadFragment() {
        LinkedHashMap linkedHashMap;
        this.l = linkedHashMap = new LinkedHashMap();
        this.o = "";
    }

    public static /* synthetic */ Unit f0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, List list2) {
        return SubtitleSearchDownloadFragment.w0(subtitleSearchDownloadFragment, list2);
    }

    public static /* synthetic */ void g0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, View view) {
        SubtitleSearchDownloadFragment.u0(subtitleSearchDownloadFragment, view);
    }

    public static /* synthetic */ void h0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, View view) {
        SubtitleSearchDownloadFragment.v0(subtitleSearchDownloadFragment, view);
    }

    public static final /* synthetic */ DownloadBean i0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
        return subtitleSearchDownloadFragment.k;
    }

    private final void initViewModel() {
        Object object = this.getParentFragment();
        if (object != null) {
            Object object2 = lg.a.a;
            Object object3 = this.getTAG();
            Intrinsics.g(object3, "<get-TAG>(...)");
            int n8 = 4;
            Object object4 = "initViewModel ";
            a$a.f((a$a)object2, (String)object3, (String)object4, false, n8, null);
            object2 = this.b0();
            if (object2 != null && (object2 = ((SubtitleDownloadViewModel)object2).j()) != null) {
                object3 = new g(this);
                object4 = new SubtitleSearchDownloadFragment$g((Function1)object3);
                ((LiveData)object2).j((u)object, (c0)object4);
            }
            if ((object = this.b0()) != null) {
                ((SubtitleDownloadViewModel)object).i();
            }
        }
    }

    public static final /* synthetic */ Map j0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
        return subtitleSearchDownloadFragment.l;
    }

    public static final /* synthetic */ String k0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
        return subtitleSearchDownloadFragment.j;
    }

    public static final /* synthetic */ int l0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
        return subtitleSearchDownloadFragment.i;
    }

    public static final /* synthetic */ Function1 m0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
        return subtitleSearchDownloadFragment.m;
    }

    public static final /* synthetic */ boolean n0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
        return subtitleSearchDownloadFragment.n;
    }

    public static final /* synthetic */ void o0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, DownloadBean downloadBean) {
        subtitleSearchDownloadFragment.y0(downloadBean);
    }

    public static final /* synthetic */ void p0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, String string2) {
        subtitleSearchDownloadFragment.j = string2;
    }

    public static final /* synthetic */ void q0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, int n8) {
        subtitleSearchDownloadFragment.i = n8;
    }

    private final void r0(List object) {
        Object object2 = this.getContext();
        if (object2 == null) {
            return;
        }
        CommonNavigator commonNavigator = new CommonNavigator((Context)object2);
        int n8 = 1;
        commonNavigator.setFollowTouch(n8 != 0);
        object2 = new SubtitleSearchDownloadFragment$b((List)object, this);
        commonNavigator.setAdapter((a)object2);
        this.g = commonNavigator;
        object = (fu.f)this.getMViewBinding();
        if (object != null && (object = ((fu.f)object).e) != null) {
            object2 = this.g;
            ((MagicIndicator)object).setNavigator((h00.a)object2);
        }
        this.t0();
        object = (fu.f)this.getMViewBinding();
        if (object != null && (object = ((fu.f)object).i) != null) {
            object2 = new SubtitleSearchDownloadFragment$c(this);
            ((ViewPager2)object).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object2);
        }
        if ((object = (fu.f)this.getMViewBinding()) != null && (object = ((fu.f)object).i) != null) {
            n8 = this.i;
            commonNavigator = null;
            ((ViewPager2)object).setCurrentItem(n8, false);
        }
    }

    private final void t0() {
        int n8;
        ViewGroup viewGroup = this.g;
        int n9 = 0;
        if (viewGroup != null && (viewGroup = ((CommonNavigator)viewGroup).getTitleContainer()) != null) {
            n8 = viewGroup.getChildCount();
        } else {
            n8 = 0;
            viewGroup = null;
        }
        if (n8 > 0) {
            while (n9 < n8) {
                View view = this.g;
                if (view != null && (view = ((CommonNavigator)view).getTitleContainer()) != null && (view = ((ViewGroup)view).getChildAt(n9)) != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    int n10 = layoutParams instanceof LinearLayout.LayoutParams;
                    layoutParams = n10 != 0 ? (LinearLayout.LayoutParams)layoutParams : null;
                    n10 = 1106247680;
                    float f9 = 30.0f;
                    if (layoutParams == null) {
                        int n11 = -2;
                        int n12 = a0.a(f9);
                        layoutParams = new LinearLayout.LayoutParams(n11, n12);
                    }
                    ((LinearLayout.LayoutParams)layoutParams).height = n10 = a0.a(f9);
                    if (n9 == 0) {
                        f9 = 16.0f;
                        n10 = a0.a(f9);
                        ((ViewGroup.MarginLayoutParams)layoutParams).setMarginStart(n10);
                    }
                    f9 = 8.0f;
                    n10 = a0.a(f9);
                    ((ViewGroup.MarginLayoutParams)layoutParams).setMarginEnd(n10);
                    view.setLayoutParams(layoutParams);
                }
                ++n9;
            }
        }
    }

    private static final void u0(SubtitleSearchDownloadFragment object, View object2) {
        object2 = ((SubtitleBaseFragment)object).b0();
        if (object2 != null && (object2 = ((SubtitleDownloadViewModel)object2).h()) != null) {
            object = ((SubtitleSearchDownloadFragment)object).o;
            ((b0)object2).q(object);
        }
    }

    private static final void v0(SubtitleSearchDownloadFragment object, View object2) {
        int n8;
        Object object3 = ((SubtitleSearchDownloadFragment)object).j;
        if (object3 != null && (n8 = object3.length()) != 0) {
            object3 = ((SubtitleSearchDownloadFragment)object).l;
            int n9 = ((SubtitleSearchDownloadFragment)object).i;
            Integer n10 = n9;
            if ((object3 = (SubtitleSearchResultListFragment)object3.get(n10)) != null) {
                object = ((SubtitleSearchDownloadFragment)object).j;
                ((SubtitleSearchResultListFragment)object3).Q0((String)object);
            }
            if (object2 != null) {
                KeyboardUtils.e((View)object2);
            }
            return;
        }
        object = b.a;
        object2 = Utils.a();
        n8 = R$string.subtitle_search_empty_tips;
        object2 = ((Context)object2).getString(n8);
        ((b$a)object).e((CharSequence)object2);
    }

    private static final Unit w0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, List collection) {
        ArrayList arrayList = lg.a.a;
        String string2 = subtitleSearchDownloadFragment.getTAG();
        Intrinsics.g(string2, "<get-TAG>(...)");
        int n8 = collection.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("get languages list success, size = ");
        stringBuilder.append(n8);
        stringBuilder.append(" ");
        String string3 = stringBuilder.toString();
        a$a.f((a$a)((Object)arrayList), string2, string3, false, 4, null);
        arrayList = new ArrayList();
        Intrinsics.e(collection);
        collection = collection;
        arrayList.addAll(collection);
        com.transsion.subtitle.helper.e.d(arrayList);
        subtitleSearchDownloadFragment.x0(arrayList);
        return Unit.a;
    }

    private final void x0(List list2) {
        Object object = new SubtitleSearchDownloadFragment$f(this, list2);
        this.h = object;
        object = (fu.f)this.getMViewBinding();
        if (object != null && (object = ((fu.f)object).i) != null) {
            FragmentStateAdapter fragmentStateAdapter = this.h;
            ((ViewPager2)object).setAdapter(fragmentStateAdapter);
        }
        this.r0(list2);
    }

    private final void y0(DownloadBean downloadBean) {
        this.k = downloadBean;
    }

    public void initView(View object, Bundle object2) {
        Object object3;
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        int n8 = this.c0();
        if (n8 != 0) {
            float f9 = 12.0f;
            n8 = a0.a(f9);
            float f10 = 5.0f;
            int n9 = a0.a(f10);
            object3 = (fu.f)this.getMViewBinding();
            if (object3 != null && (object3 = ((fu.f)object3).b) != null) {
                int n10 = n8 * 3;
                ((View)object3).setPadding(n10, n9, n8, n9);
            }
        }
        this.initViewModel();
        object = this.getArguments();
        if (object != null) {
            object2 = "EXTRA_NAME";
            object3 = "";
            this.j = object = ((BaseBundle)object).getString((String)object2, (String)object3);
        }
        if ((object = this.j) != null && (n8 = object.length()) != 0 && (object = (fu.f)this.getMViewBinding()) != null && (object = ((fu.f)object).b) != null) {
            object2 = this.j;
            ((TextView)object).setText((CharSequence)object2);
        }
        if ((object = (fu.f)this.getMViewBinding()) != null && (object = ((fu.f)object).c) != null) {
            object2 = new e(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (fu.f)this.getMViewBinding()) != null && (object = ((fu.f)object).b) != null) {
            object2 = new SubtitleSearchDownloadFragment$d(this);
            ((TextView)object).addTextChangedListener((TextWatcher)object2);
        }
        if ((object = (fu.f)this.getMViewBinding()) != null && (object = ((fu.f)object).g) != null) {
            object2 = new f(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (fu.f)this.getMViewBinding()) != null && (object = ((fu.f)object).b) != null) {
            object2 = new SubtitleSearchDownloadFragment$e(this);
            ((TextView)object).setOnEditorActionListener((TextView.OnEditorActionListener)object2);
        }
    }

    public void lazyLoadData() {
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.e0("dialog_subtitle_search");
    }

    public fu.f s0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = fu.f.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final void z0(Function1 function1, String string2) {
        Intrinsics.h(string2, "type");
        this.m = function1;
        this.o = string2;
    }
}

