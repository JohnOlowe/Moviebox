/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment;

import android.app.Activity;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.u;
import com.blankj.utilcode.util.KeyboardUtils;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.search.R$id;
import com.transsion.search.R$string;
import com.transsion.search.SearchManager;
import com.transsion.search.activity.SearchManagerActivity;
import com.transsion.search.fragment.BaseSearchMainFragment;
import com.transsion.search.fragment.SearchSubjectFragment$a;
import com.transsion.search.fragment.SearchSubjectFragment$b;
import com.transsion.search.fragment.SearchSubjectFragment$c;
import com.transsion.search.fragment.SearchSubjectFragment$d;
import com.transsion.search.fragment.SearchSubjectFragment$e;
import com.transsion.search.fragment.SearchSubjectFragment$f;
import com.transsion.search.fragment.hot.SearchHotFragment;
import com.transsion.search.fragment.hot.SearchHotFragment$a;
import com.transsion.search.fragment.result.SearchResultFragment;
import com.transsion.search.fragment.suggest.SearchSuggestFragment;
import com.transsion.search.fragment.suggest.SearchSuggestFragment$b;
import com.transsion.search.speech.f;
import com.transsion.search_pugc.speech.SpeechRecognizerView;
import hj.b;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import nh.m;
import nh.n;
import qq.c;
import qq.c$a;
import rq.i;
import tq.a;
import tq.d;
import tq.e;
import tq.g;
import uh.b$a;

public final class SearchSubjectFragment
extends BaseFragment {
    public static final SearchSubjectFragment$a l;
    private int a = 1;
    private String b = "";
    private String c;
    private int d;
    private boolean e;
    private Fragment f;
    private SearchHotFragment g;
    private SearchSuggestFragment h;
    private SearchResultFragment i;
    private boolean j;
    private boolean k;

    static {
        SearchSubjectFragment$a searchSubjectFragment$a;
        l = searchSubjectFragment$a = new SearchSubjectFragment$a(null);
    }

    private static final void A0(SearchSubjectFragment object) {
        Object object2 = (i)((BaseFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((i)object2).b) != null) {
            ((View)object2).requestFocus();
        }
        if ((object = (i)((BaseFragment)object).getMViewBinding()) != null && (object = ((i)object).b) != null) {
            KeyboardUtils.i((View)object);
        }
    }

    private final boolean B0() {
        this.x0();
        return true;
    }

    private final void C0(boolean bl) {
        Object object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).b) != null) {
            boolean bl2 = ((View)object).hasFocus();
            if (!bl2) {
                ((View)object).requestFocus();
            }
            if (bl) {
                tq.b b9 = new tq.b(this, (EditText)object);
                ((View)object).post(b9);
            }
        }
    }

    private static final void D0(SearchSubjectFragment searchSubjectFragment, EditText editText) {
        boolean bl = searchSubjectFragment.isAdded();
        if (bl && (bl = editText.hasFocus())) {
            KeyboardUtils.i(editText);
        }
    }

    private final void F0(Fragment object) {
        Object object2;
        boolean bl;
        if (object != null && !(bl = Intrinsics.c(object2 = this.f, object)) && (bl = this.isAdded()) && !(bl = this.isDetached()) && !(bl = this.isRemoving())) {
            Fragment fragment;
            boolean bl2;
            this.f = object;
            object2 = this.getChildFragmentManager().p();
            BaseSearchMainFragment baseSearchMainFragment = this.g;
            if (baseSearchMainFragment != null && !(bl2 = Intrinsics.c(fragment = this.f, baseSearchMainFragment))) {
                ((w)object2).p(baseSearchMainFragment);
            }
            if ((baseSearchMainFragment = this.h) != null && !(bl2 = Intrinsics.c(fragment = this.f, baseSearchMainFragment))) {
                ((w)object2).p(baseSearchMainFragment);
            }
            if ((baseSearchMainFragment = this.i) != null && !(bl2 = Intrinsics.c(fragment = this.f, baseSearchMainFragment))) {
                ((w)object2).p(baseSearchMainFragment);
            }
            ((w)object2).y((Fragment)object);
            ((w)object2).l();
            object2 = this.i;
            boolean bl3 = Intrinsics.c(object, object2);
            if (bl3) {
                object = (i)this.getMViewBinding();
                if (object != null && (object = ((i)object).b) != null) {
                    ((View)object).clearFocus();
                    KeyboardUtils.e((View)object);
                }
            } else {
                bl3 = false;
                object = null;
                this.C0(false);
            }
        }
    }

    private final void G0(boolean bl) {
        Object object;
        Object object2;
        Object object3 = (i)this.getMViewBinding();
        if (object3 != null && (object3 = ((i)object3).b) != null) {
            object2 = new tq.c(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object3 = (i)this.getMViewBinding()) != null && (object3 = ((i)object3).j) != null) {
            object2 = new d(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object3 = (i)this.getMViewBinding()) != null && (object3 = ((i)object3).b) != null) {
            object2 = new SearchSubjectFragment$e(this);
            ((TextView)object3).addTextChangedListener((TextWatcher)object2);
        }
        if ((object3 = (i)this.getMViewBinding()) != null && (object3 = ((i)object3).b) != null) {
            object2 = new SearchSubjectFragment$f(this);
            ((TextView)object3).setOnEditorActionListener((TextView.OnEditorActionListener)object2);
        }
        if ((object3 = (i)this.getMViewBinding()) != null && (object3 = ((i)object3).b) != null) {
            object2 = new e(this);
            ((View)object3).setOnFocusChangeListener((View.OnFocusChangeListener)object2);
        }
        if ((object3 = (i)this.getMViewBinding()) != null && (object3 = ((i)object3).g) != null) {
            object2 = new tq.f(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object3 = (i)this.getMViewBinding()) != null && (object3 = ((i)object3).d) != null) {
            object2 = new g(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        boolean bl2 = true;
        if (!bl) {
            this.C0(bl2);
        }
        if ((object = this.getLogViewConfig()) != null) {
            ((b)object).k(bl2);
        }
        object = new tq.h(this);
        this.s0(this, (Function0)object);
    }

    private static final void H0(SearchSubjectFragment object, View view) {
        if ((object = (i)((BaseFragment)object).getMViewBinding()) != null && (object = ((i)object).j) != null) {
            jg.c.k((View)object);
        }
    }

    private static final void I0(SearchSubjectFragment searchSubjectFragment, View view) {
        searchSubjectFragment.E0("input");
    }

    private static final void J0(SearchSubjectFragment object, View object2, boolean n8) {
        int n9 = 16;
        if (n8 != 0) {
            int n10;
            Object object3 = (i)((BaseFragment)object).getMViewBinding();
            if (object3 != null && (object3 = ((i)object3).j) != null) {
                jg.c.k((View)object3);
            }
            if ((object3 = (i)((BaseFragment)object).getMViewBinding()) != null && (object3 = ((i)object3).g) != null) {
                jg.c.g((View)object3);
            }
            if ((object3 = (i)((BaseFragment)object).getMViewBinding()) != null && (object3 = ((i)object3).b) != null && (object3 = ((View)object3).getLayoutParams()) != null && (n10 = object3 instanceof RelativeLayout.LayoutParams) != 0) {
                object3 = (RelativeLayout.LayoutParams)object3;
                n10 = R$id.tv_search;
                ((RelativeLayout.LayoutParams)object3).addRule(n9, n10);
            }
            if ((n9 = (object2 = ((SearchSubjectFragment)object).f) instanceof SearchResultFragment) != 0) {
                object2 = (i)((BaseFragment)object).getMViewBinding();
                if (object2 != null && (object2 = ((i)object2).b) != null) {
                    object2 = ((EditText)object2).getText();
                } else {
                    n9 = 0;
                    object2 = null;
                }
                if (object2 != null) {
                    n8 = object2.length();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                if (n8 > 0) {
                    if (object2 == null || (object2 = object2.toString()) == null) {
                        object2 = "";
                    }
                    super.P0((String)object2);
                } else {
                    object2 = ((SearchSubjectFragment)object).g;
                    super.F0((Fragment)object2);
                }
            }
        } else {
            Object object4 = (i)((BaseFragment)object).getMViewBinding();
            if (object4 != null && (object4 = ((i)object4).j) != null) {
                jg.c.g((View)object4);
            }
            if ((object4 = (i)((BaseFragment)object).getMViewBinding()) != null && (object4 = ((i)object4).g) != null) {
                jg.c.k((View)object4);
            }
            if ((object = (i)((BaseFragment)object).getMViewBinding()) != null && (object = ((i)object).b) != null && (object = ((View)object).getLayoutParams()) != null && (n8 = object instanceof RelativeLayout.LayoutParams) != 0) {
                object = (RelativeLayout.LayoutParams)object;
                n8 = R$id.search_edit_clear;
                ((RelativeLayout.LayoutParams)object).addRule(n9, n8);
            }
        }
    }

    private static final void K0(SearchSubjectFragment object, View object2) {
        if ((object = (i)((BaseFragment)object).getMViewBinding()) != null && (object = ((i)object).b) != null) {
            object2 = "";
            ((TextView)object).setText((CharSequence)object2);
        }
    }

    private static final void L0(SearchSubjectFragment searchSubjectFragment, View view) {
        searchSubjectFragment.x0();
    }

    private static final boolean M0(SearchSubjectFragment searchSubjectFragment) {
        return searchSubjectFragment.B0();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void O0(String object) {
        Throwable throwable2;
        Object object2;
        block5: {
            block4: {
                block3: {
                    object2 = (i)this.getMViewBinding();
                    if (object2 != null && (object2 = ((i)object2).b) != null) {
                        ((TextView)object2).setText((CharSequence)object);
                    }
                    try {
                        object2 = Result.Companion;
                        object2 = this.getMViewBinding();
                        object2 = (i)object2;
                        if (object2 == null || (object2 = ((i)object2).b) == null) break block3;
                        int n8 = ((String)object).length();
                        ((EditText)object2).setSelection(n8);
                        object = Unit.a;
                        break block4;
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                boolean bl = false;
                object = null;
            }
            Result.constructor-impl(object);
            return;
        }
        object2 = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    private final void P0(String object) {
        int n8 = object.length();
        if (n8 == 0) {
            object = this.g;
            this.F0((Fragment)object);
            return;
        }
        Object object2 = m.a;
        n8 = ((m)object2).e() ? 1 : 0;
        if (n8 == 0) {
            SearchManagerActivity.m.a("showLinkageSearchFragment --> currently no network does not use linkage");
            return;
        }
        n8 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
        if (n8 == 0 && (object2 = this.h) != null) {
            ((SearchSuggestFragment)object2).n0((String)object);
        }
        object = this.h;
        this.F0((Fragment)object);
    }

    public static /* synthetic */ void a0(SearchSubjectFragment searchSubjectFragment, View view) {
        SearchSubjectFragment.K0(searchSubjectFragment, view);
    }

    public static /* synthetic */ void b0(SearchSubjectFragment searchSubjectFragment, View view) {
        SearchSubjectFragment.L0(searchSubjectFragment, view);
    }

    public static /* synthetic */ Unit c0(SearchSubjectFragment searchSubjectFragment, String string2) {
        return SearchSubjectFragment.z0(searchSubjectFragment, string2);
    }

    public static /* synthetic */ void d0(SearchSubjectFragment searchSubjectFragment, EditText editText) {
        SearchSubjectFragment.D0(searchSubjectFragment, editText);
    }

    public static /* synthetic */ void e0(SearchSubjectFragment searchSubjectFragment, View view, boolean bl) {
        SearchSubjectFragment.J0(searchSubjectFragment, view, bl);
    }

    public static /* synthetic */ void f0(SearchSubjectFragment searchSubjectFragment) {
        SearchSubjectFragment.A0(searchSubjectFragment);
    }

    public static /* synthetic */ void g0(SearchSubjectFragment searchSubjectFragment, View view) {
        SearchSubjectFragment.I0(searchSubjectFragment, view);
    }

    public static /* synthetic */ void h0(SearchSubjectFragment searchSubjectFragment, View view) {
        SearchSubjectFragment.H0(searchSubjectFragment, view);
    }

    public static /* synthetic */ boolean i0(SearchSubjectFragment searchSubjectFragment) {
        return SearchSubjectFragment.M0(searchSubjectFragment);
    }

    public static final /* synthetic */ Fragment j0(SearchSubjectFragment searchSubjectFragment) {
        return searchSubjectFragment.f;
    }

    public static final /* synthetic */ boolean k0(SearchSubjectFragment searchSubjectFragment) {
        return searchSubjectFragment.j;
    }

    public static final /* synthetic */ String l0(SearchSubjectFragment searchSubjectFragment) {
        return searchSubjectFragment.b;
    }

    public static final /* synthetic */ void m0(SearchSubjectFragment searchSubjectFragment, boolean bl) {
        searchSubjectFragment.j = bl;
    }

    public static final /* synthetic */ void n0(SearchSubjectFragment searchSubjectFragment, String string2) {
        searchSubjectFragment.b = string2;
    }

    public static final /* synthetic */ void o0(SearchSubjectFragment searchSubjectFragment, boolean bl) {
        searchSubjectFragment.k = bl;
    }

    public static final /* synthetic */ void p0(SearchSubjectFragment searchSubjectFragment, String string2) {
        searchSubjectFragment.O0(string2);
    }

    public static final /* synthetic */ void q0(SearchSubjectFragment searchSubjectFragment, String string2) {
        searchSubjectFragment.P0(string2);
    }

    private final void r0() {
        Object object = this.g;
        if (object == null) {
            object = this.getChildFragmentManager();
            Intrinsics.g(object, "getChildFragmentManager(...)");
            object = ((FragmentManager)object).p();
            Intrinsics.g(object, "beginTransaction()");
            Object object2 = SearchHotFragment.Companion;
            String string2 = this.c;
            object2 = ((SearchHotFragment$a)object2).a(string2);
            int n8 = R$id.search_fragment_container;
            ((w)object).b(n8, (Fragment)object2);
            this.g = object2;
            ((w)object).j();
        }
    }

    private final androidx.activity.u s0(u u8, Function0 function0) {
        SearchSubjectFragment$b searchSubjectFragment$b = new SearchSubjectFragment$b(function0, this);
        this.requireActivity().getOnBackPressedDispatcher().i(u8, searchSubjectFragment$b);
        return searchSubjectFragment$b;
    }

    private final void t0() {
        Object object = this.h;
        if (object == null) {
            object = this.getChildFragmentManager();
            Intrinsics.g(object, "getChildFragmentManager(...)");
            object = ((FragmentManager)object).p();
            Intrinsics.g(object, "beginTransaction()");
            Object object2 = SearchSuggestFragment.g.a();
            int n8 = R$id.search_fragment_container;
            ((w)object).b(n8, (Fragment)object2);
            this.h = object2;
            ((w)object).j();
            object = this.h;
            if (object != null) {
                object2 = new SearchSubjectFragment$c(this);
                ((SearchSuggestFragment)object).o0((SearchSuggestFragment$b)object2);
            }
        }
    }

    private final void u0() {
        Object object = this.i;
        if (object == null) {
            object = this.getChildFragmentManager();
            Intrinsics.g(object, "getChildFragmentManager(...)");
            object = ((FragmentManager)object).p();
            Intrinsics.g(object, "beginTransaction()");
            SearchResultFragment searchResultFragment = new SearchResultFragment();
            int n8 = R$id.search_fragment_container;
            ((w)object).b(n8, searchResultFragment);
            this.i = searchResultFragment;
            ((w)object).l();
        }
    }

    private final void x0() {
        Object object = this.f;
        boolean bl = object instanceof SearchHotFragment;
        if (bl) {
            object = this.getActivity();
            if (object != null) {
                ((Activity)object).finish();
            }
        } else {
            bl = this.k;
            if (bl && !(bl = object instanceof SearchSuggestFragment)) {
                boolean bl2 = object instanceof SearchResultFragment;
                if (bl2) {
                    object = this.h;
                    this.F0((Fragment)object);
                }
            } else {
                boolean bl3 = false;
                this.k = false;
                object = (i)this.getMViewBinding();
                if (object != null && (object = ((i)object).b) != null) {
                    String string2 = "";
                    ((TextView)object).setText(string2);
                }
            }
        }
    }

    private final void y0() {
        int n8;
        String string2;
        Object object = this.getArguments();
        if (object != null) {
            string2 = "hot_search_word";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.c = object;
        if (object != null && (n8 = object.length()) > 0 && (object = (i)this.getMViewBinding()) != null && (object = ((i)object).b) != null) {
            string2 = this.c;
            ((TextView)object).setHint(string2);
        }
    }

    private static final Unit z0(SearchSubjectFragment object, String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        String string3 = " --> mViewBinding?.sRView?.setCallback{} --> onResult = ";
        Object object2 = SearchSubjectFragment.class;
        if (bl) {
            Object object3 = (i)((BaseFragment)object).getMViewBinding();
            if (object3 != null && (object3 = ((i)object3).b) != null) {
                tq.i i8 = new tq.i((SearchSubjectFragment)object);
                long l8 = 500L;
                ((View)object3).postDelayed(i8, l8);
            }
            object = com.transsion.search.speech.f.a;
            object3 = ((Class)object2).getSimpleName();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(" --> \u62c9\u8d77\u952e\u76d8");
            string2 = ((StringBuilder)object2).toString();
            ((f)object).b(string2);
        } else {
            String string4 = string2 == null ? "" : string2;
            ((SearchSubjectFragment)object).O0(string4);
            ((SearchSubjectFragment)object).E0("voice");
            object = com.transsion.search.speech.f.a;
            string4 = ((Class)object2).getSimpleName();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(string4);
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(" --> \u9690\u85cf\u952e\u76d8");
            string2 = ((StringBuilder)object2).toString();
            ((f)object).b(string2);
        }
        return Unit.a;
    }

    public final void E0(String object) {
        int n8;
        String string2;
        CharSequence charSequence;
        int n9;
        int n10;
        Object object2 = m.a;
        boolean n92 = ((m)object2).e();
        if (!n92) {
            object2 = uh.b.a;
            n10 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object2).d(n10);
        }
        if ((n9 = (object2 = this.b).length()) == 0 && (object2 = (i)this.getMViewBinding()) != null && (object2 = ((i)object2).b) != null && (n10 = (int)(Intrinsics.c(charSequence = ((TextView)object2).getHint(), string2 = this.c) ? 1 : 0)) != 0) {
            this.b = object = String.valueOf(this.c);
            this.j = true;
            object = String.valueOf(this.c);
            ((TextView)object2).setText((CharSequence)object);
            int n11 = ((EditText)object2).getText().length();
            ((EditText)object2).setSelection(n11);
            object = "hint";
        }
        if ((n8 = (object2 = this.b).length()) == 0) {
            object = com.tn.lib.widget.toast.core.h.a;
            ((h)object).e(16);
            int n12 = R$string.tips_movie;
            object2 = this.getString(n12);
            ((h)object).l((CharSequence)object2);
            return;
        }
        object2 = this.g;
        if (object2 != null) {
            charSequence = this.b;
            ((SearchHotFragment)object2).addHistoryWord((String)charSequence);
        }
        if ((object2 = this.i) != null) {
            charSequence = this.b;
            ((SearchResultFragment)object2).v0((String)charSequence, (String)object);
        }
        object = this.i;
        this.F0((Fragment)object);
    }

    public final void N0() {
        int n8;
        Object object = qq.c.a;
        Object object2 = ((c$a)object).a();
        if (object2 != null && (n8 = object2.isEmpty()) == 0) {
            object2 = ((c$a)object).a();
            if (object2 != null) {
                n8 = object2.size();
            } else {
                n8 = 0;
                object2 = null;
            }
            object = ((c$a)object).a();
            if (object != null) {
                int n9;
                int n10 = this.d;
                this.d = n9 = n10 + 1;
                object = (String)CollectionsKt.l0((List)object, n10 %= n8);
            } else {
                object = null;
            }
            if (object != null && (n8 = object.length()) != 0) {
                this.c = object;
            }
            if ((object = (i)this.getMViewBinding()) != null && (object = ((i)object).b) != null) {
                object2 = this.c;
                ((TextView)object).setHint((CharSequence)object2);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void initData(View object, Bundle object2) {
        void var6_8;
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.initData((View)object, (Bundle)object2);
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "keyword"))) == null) {
            object = "";
        }
        object2 = this.getArguments();
        boolean bl = false;
        string2 = null;
        if (object2 != null) {
            String string3 = "back_exit";
            boolean n8 = ((BaseBundle)object2).getBoolean(string3);
        } else {
            boolean bl2 = false;
            object2 = null;
        }
        this.e = var6_8;
        int n8 = object.length();
        if (n8 > 0) {
            bl = true;
        }
        this.G0(bl);
        int n9 = object.length();
        if (n9 > 0) {
            this.b = object;
            object = (i)this.getMViewBinding();
            if (object != null && (object = ((i)object).b) != null) {
                object2 = this.b;
                ((TextView)object).setText((CharSequence)object2);
            }
            if ((object = (i)this.getMViewBinding()) != null && (object = ((i)object).g) != null) {
                jg.c.k((View)object);
            }
            object = "deeplink";
            this.E0((String)object);
        }
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        BaseSearchMainFragment.Companion.b();
        this.y0();
        object = new SearchSubjectFragment$d(this);
        this.setNetListener((n)object);
        object = (i)this.getMViewBinding();
        if (object != null && (object = ((i)object).f) != null) {
            object2 = new a(this);
            ((SpeechRecognizerView)object).setCallback((Function1)object2);
        }
        this.r0();
        this.t0();
        this.u0();
        object = this.g;
        this.F0((Fragment)object);
    }

    public void lazyLoadData() {
    }

    public void onDestroy() {
        super.onDestroy();
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.setNetListener(null);
        this.setMViewBinding(null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void v0(String string2, String object, Function1 function1) {
        boolean bl;
        Object object2;
        block7: {
            Intrinsics.h(string2, "keyWord");
            Intrinsics.h(function1, "callback");
            object2 = this.getActivity();
            if (object2 != null) {
                KeyboardUtils.d((Activity)object2);
            }
            this.b = string2;
            this.j = bl = true;
            Object object3 = (i)this.getMViewBinding();
            if (object3 != null && (object3 = ((i)object3).b) != null) {
                Throwable throwable2;
                Object object4;
                block6: {
                    int n8;
                    block5: {
                        block4: {
                            object4 = this.b;
                            ((TextView)object3).setText((CharSequence)object4);
                            try {
                                object4 = Result.Companion;
                                object4 = ((EditText)object3).getText();
                                if (object4 == null) break block4;
                                n8 = object4.length();
                                String string3 = this.b;
                                int n9 = string3.length();
                                n8 = RangesKt.i(n8, n9);
                                break block5;
                            }
                            catch (Throwable throwable2) {
                                break block6;
                            }
                        }
                        n8 = 0;
                        object4 = null;
                    }
                    ((EditText)object3).setSelection(n8);
                    object3 = Unit.a;
                    Result.constructor-impl(object3);
                    break block7;
                }
                object4 = Result.Companion;
                Object object5 = ResultKt.a(throwable2);
                Result.constructor-impl(object5);
            }
        }
        this.a = bl ? 1 : 0;
        this.E0((String)object);
        object = SearchManager.f.a();
        object2 = this.b;
        ((SearchManager)object).g((String)object2);
        function1.invoke(string2);
    }

    public i w0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rq.i.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

