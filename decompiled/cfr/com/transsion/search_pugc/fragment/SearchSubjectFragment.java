/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment;

import android.app.Activity;
import android.content.Context;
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
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import com.blankj.utilcode.util.KeyboardUtils;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.search.R$id;
import com.transsion.search.R$string;
import com.transsion.search.SearchManager;
import com.transsion.search_pugc.fragment.BaseSearchMainFragment;
import com.transsion.search_pugc.fragment.SearchSubjectFragment$a;
import com.transsion.search_pugc.fragment.SearchSubjectFragment$b;
import com.transsion.search_pugc.fragment.SearchSubjectFragment$c;
import com.transsion.search_pugc.fragment.SearchSubjectFragment$d;
import com.transsion.search_pugc.fragment.SearchSubjectFragment$e;
import com.transsion.search_pugc.fragment.SearchSubjectFragment$f;
import com.transsion.search_pugc.fragment.SearchSubjectFragment$g;
import com.transsion.search_pugc.fragment.SearchSubjectFragment$initView$3;
import com.transsion.search_pugc.fragment.a;
import com.transsion.search_pugc.fragment.b;
import com.transsion.search_pugc.fragment.c;
import com.transsion.search_pugc.fragment.d;
import com.transsion.search_pugc.fragment.e;
import com.transsion.search_pugc.fragment.f;
import com.transsion.search_pugc.fragment.h;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment$a;
import com.transsion.search_pugc.fragment.i;
import com.transsion.search_pugc.fragment.j;
import com.transsion.search_pugc.fragment.k;
import com.transsion.search_pugc.fragment.l;
import com.transsion.search_pugc.fragment.result.SearchResultFragment;
import com.transsion.search_pugc.fragment.result.SearchResultViewModel;
import com.transsion.search_pugc.fragment.suggest.SearchSuggestFragment;
import com.transsion.search_pugc.fragment.suggest.SearchSuggestFragment$b;
import com.transsion.search_pugc.g;
import com.transsion.search_pugc.g$b;
import com.transsion.search_pugc.speech.SpeechRecognizerView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import uh.b$a;

public final class SearchSubjectFragment
extends BaseFragment {
    public static final SearchSubjectFragment$a o;
    private int a = 1;
    private String b = "";
    private String c;
    private int d;
    private boolean e;
    private String f;
    private Fragment g;
    private SearchHotFragment h;
    private SearchSuggestFragment i;
    private SearchResultFragment j;
    private boolean k;
    private boolean l;
    private final Lazy m;
    private final Lazy n;

    static {
        SearchSubjectFragment$a searchSubjectFragment$a;
        o = searchSubjectFragment$a = new SearchSubjectFragment$a(null);
    }

    public SearchSubjectFragment() {
        Object object = new e(this);
        this.m = object = LazyKt.b((Function0)object);
        object = new f(this);
        this.n = object = LazyKt.b((Function0)object);
    }

    private final SearchResultViewModel C0() {
        return (SearchResultViewModel)this.n.getValue();
    }

    private final void D0() {
        boolean bl = this.e;
        if (bl) {
            FragmentActivity fragmentActivity = this.getActivity();
            if (fragmentActivity != null) {
                fragmentActivity.finish();
            }
            return;
        }
        Object object = this.g;
        boolean bl2 = object instanceof SearchHotFragment;
        if (bl2) {
            object = this.getActivity();
            if (object != null) {
                ((Activity)object).finish();
            }
        } else {
            bl2 = this.l;
            if (bl2 && !(bl2 = object instanceof SearchSuggestFragment)) {
                bl = object instanceof SearchResultFragment;
                if (bl) {
                    object = this.i;
                    this.N0((Fragment)object);
                }
            } else {
                bl = false;
                this.l = false;
                object = (rq.i)this.getMViewBinding();
                if (object != null && (object = ((rq.i)object).b) != null) {
                    String string2 = "";
                    ((TextView)object).setText(string2);
                }
            }
        }
    }

    private static final Unit E0(SearchSubjectFragment searchSubjectFragment, Boolean serializable) {
        boolean bl = serializable;
        if (bl) {
            serializable = searchSubjectFragment.h;
            searchSubjectFragment.N0((Fragment)((Object)serializable));
        }
        return Unit.a;
    }

    private final void F0() {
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
        if (object != null && (n8 = object.length()) > 0 && (object = (rq.i)this.getMViewBinding()) != null && (object = ((rq.i)object).b) != null) {
            string2 = this.c;
            ((TextView)object).setHint(string2);
        }
    }

    private static final Unit G0(SearchSubjectFragment object, String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        String string3 = " --> mViewBinding?.sRView?.setCallback{} --> onResult = ";
        Object object2 = SearchSubjectFragment.class;
        if (bl) {
            Object object3 = (rq.i)((BaseFragment)object).getMViewBinding();
            if (object3 != null && (object3 = ((rq.i)object3).b) != null) {
                h h9 = new h((SearchSubjectFragment)object);
                long l8 = 500L;
                ((View)object3).postDelayed(h9, l8);
            }
            object = com.transsion.search_pugc.speech.f.a;
            object3 = ((Class)object2).getSimpleName();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(" --> \u62c9\u8d77\u952e\u76d8");
            string2 = ((StringBuilder)object2).toString();
            ((com.transsion.search_pugc.speech.f)object).b(string2);
        } else {
            String string4 = string2 == null ? "" : string2;
            ((SearchSubjectFragment)object).W0(string4);
            string4 = "voice";
            ((SearchSubjectFragment)object).L0(string4);
            String string5 = ((SearchSubjectFragment)object).b;
            super.getSearchReporter().E(string4, string5);
            object = com.transsion.search_pugc.speech.f.a;
            string4 = ((Class)object2).getSimpleName();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(string4);
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(" --> \u9690\u85cf\u952e\u76d8");
            string2 = ((StringBuilder)object2).toString();
            ((com.transsion.search_pugc.speech.f)object).b(string2);
        }
        return Unit.a;
    }

    private static final void H0(SearchSubjectFragment object) {
        Object object2 = (rq.i)((BaseFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((rq.i)object2).b) != null) {
            ((View)object2).requestFocus();
        }
        if ((object = (rq.i)((BaseFragment)object).getMViewBinding()) != null && (object = ((rq.i)object).b) != null) {
            KeyboardUtils.i((View)object);
        }
    }

    private final boolean I0() {
        this.D0();
        return true;
    }

    private final void J0(boolean bl) {
        Object object = (rq.i)this.getMViewBinding();
        if (object != null && (object = ((rq.i)object).b) != null) {
            boolean bl2 = ((View)object).hasFocus();
            if (!bl2) {
                ((View)object).requestFocus();
            }
            if (bl) {
                com.transsion.search_pugc.fragment.g g9 = new com.transsion.search_pugc.fragment.g(this, (EditText)object);
                ((View)object).post(g9);
            }
        }
    }

    private static final void K0(SearchSubjectFragment searchSubjectFragment, EditText editText) {
        boolean bl = searchSubjectFragment.isAdded();
        if (bl && (bl = editText.hasFocus())) {
            KeyboardUtils.i(editText);
        }
    }

    private static final g M0(SearchSubjectFragment object) {
        g$b g$b = com.transsion.search_pugc.g.h;
        object = ((Fragment)object).getContext();
        return g$b.a((Context)object);
    }

    private final void N0(Fragment object) {
        Object object2;
        boolean bl;
        if (object != null && !(bl = Intrinsics.c(object2 = this.g, object)) && (bl = this.isAdded()) && !(bl = this.isDetached()) && !(bl = this.isRemoving())) {
            Fragment fragment;
            boolean bl2;
            this.g = object;
            object2 = this.getChildFragmentManager().p();
            BaseSearchMainFragment baseSearchMainFragment = this.h;
            if (baseSearchMainFragment != null && !(bl2 = Intrinsics.c(fragment = this.g, baseSearchMainFragment))) {
                ((w)object2).p(baseSearchMainFragment);
            }
            if ((baseSearchMainFragment = this.i) != null && !(bl2 = Intrinsics.c(fragment = this.g, baseSearchMainFragment))) {
                ((w)object2).p(baseSearchMainFragment);
            }
            if ((baseSearchMainFragment = this.j) != null && !(bl2 = Intrinsics.c(fragment = this.g, baseSearchMainFragment))) {
                ((w)object2).p(baseSearchMainFragment);
            }
            ((w)object2).y((Fragment)object);
            ((w)object2).j();
            object2 = this.j;
            boolean bl3 = Intrinsics.c(object, object2);
            if (bl3) {
                object = (rq.i)this.getMViewBinding();
                if (object != null && (object = ((rq.i)object).b) != null) {
                    ((View)object).clearFocus();
                    KeyboardUtils.e((View)object);
                }
            } else {
                object = (Boolean)this.C0().i().f();
                if (object == null || !(bl3 = ((Boolean)object).booleanValue())) {
                    bl3 = false;
                    object = null;
                    this.J0(false);
                }
            }
        }
    }

    private final void O0(boolean bl) {
        Object object;
        Object object2;
        Object object3 = (rq.i)this.getMViewBinding();
        if (object3 != null && (object3 = ((rq.i)object3).b) != null) {
            object2 = new i(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object3 = (rq.i)this.getMViewBinding()) != null && (object3 = ((rq.i)object3).j) != null) {
            object2 = new j(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object3 = (rq.i)this.getMViewBinding()) != null && (object3 = ((rq.i)object3).b) != null) {
            object2 = new SearchSubjectFragment$f(this);
            ((TextView)object3).addTextChangedListener((TextWatcher)object2);
        }
        if ((object3 = (rq.i)this.getMViewBinding()) != null && (object3 = ((rq.i)object3).b) != null) {
            object2 = new SearchSubjectFragment$g(this);
            ((TextView)object3).setOnEditorActionListener((TextView.OnEditorActionListener)object2);
        }
        if ((object3 = (rq.i)this.getMViewBinding()) != null && (object3 = ((rq.i)object3).b) != null) {
            object2 = new k(this);
            ((View)object3).setOnFocusChangeListener((View.OnFocusChangeListener)object2);
        }
        if ((object3 = (rq.i)this.getMViewBinding()) != null && (object3 = ((rq.i)object3).g) != null) {
            object2 = new l(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object3 = (rq.i)this.getMViewBinding()) != null && (object3 = ((rq.i)object3).d) != null) {
            object2 = new b(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        boolean bl2 = true;
        if (!bl) {
            this.J0(bl2);
        }
        if ((object = this.getLogViewConfig()) != null) {
            ((hj.b)object).k(bl2);
        }
        object = new c(this);
        this.x0(this, (Function0)object);
    }

    private static final void P0(SearchSubjectFragment object, View view) {
        if ((object = (rq.i)((BaseFragment)object).getMViewBinding()) != null && (object = ((rq.i)object).j) != null) {
            jg.c.k((View)object);
        }
    }

    private static final void Q0(SearchSubjectFragment searchSubjectFragment, View object) {
        object = "input";
        searchSubjectFragment.L0((String)object);
        String string2 = searchSubjectFragment.b;
        searchSubjectFragment.getSearchReporter().E((String)object, string2);
    }

    private static final void R0(SearchSubjectFragment object, View object2, boolean n8) {
        int n9 = 16;
        if (n8 != 0) {
            int n10;
            Object object3 = (rq.i)((BaseFragment)object).getMViewBinding();
            if (object3 != null && (object3 = ((rq.i)object3).j) != null) {
                jg.c.k((View)object3);
            }
            if ((object3 = (rq.i)((BaseFragment)object).getMViewBinding()) != null && (object3 = ((rq.i)object3).g) != null) {
                jg.c.g((View)object3);
            }
            if ((object3 = (rq.i)((BaseFragment)object).getMViewBinding()) != null && (object3 = ((rq.i)object3).b) != null && (object3 = ((View)object3).getLayoutParams()) != null && (n10 = object3 instanceof RelativeLayout.LayoutParams) != 0) {
                object3 = (RelativeLayout.LayoutParams)object3;
                n10 = R$id.tv_search;
                ((RelativeLayout.LayoutParams)object3).addRule(n9, n10);
            }
            if ((n9 = (object2 = ((SearchSubjectFragment)object).g) instanceof SearchResultFragment) != 0) {
                object2 = (rq.i)((BaseFragment)object).getMViewBinding();
                if (object2 != null && (object2 = ((rq.i)object2).b) != null) {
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
                    super.X0((String)object2);
                } else {
                    object2 = ((SearchSubjectFragment)object).h;
                    super.N0((Fragment)object2);
                }
            }
        } else {
            Object object4 = (rq.i)((BaseFragment)object).getMViewBinding();
            if (object4 != null && (object4 = ((rq.i)object4).j) != null) {
                jg.c.g((View)object4);
            }
            if ((object4 = (rq.i)((BaseFragment)object).getMViewBinding()) != null && (object4 = ((rq.i)object4).g) != null) {
                jg.c.k((View)object4);
            }
            if ((object = (rq.i)((BaseFragment)object).getMViewBinding()) != null && (object = ((rq.i)object).b) != null && (object = ((View)object).getLayoutParams()) != null && (n8 = object instanceof RelativeLayout.LayoutParams) != 0) {
                object = (RelativeLayout.LayoutParams)object;
                n8 = R$id.search_edit_clear;
                ((RelativeLayout.LayoutParams)object).addRule(n9, n8);
            }
        }
    }

    private static final void S0(SearchSubjectFragment object, View object2) {
        object2 = (rq.i)((BaseFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((rq.i)object2).b) != null) {
            String string2 = "";
            ((TextView)object2).setText(string2);
        }
        if ((object = (rq.i)((BaseFragment)object).getMViewBinding()) != null && (object = ((rq.i)object).g) != null) {
            jg.c.g((View)object);
        }
    }

    private static final void T0(SearchSubjectFragment searchSubjectFragment, View view) {
        searchSubjectFragment.D0();
    }

    private static final boolean U0(SearchSubjectFragment searchSubjectFragment) {
        return searchSubjectFragment.I0();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void W0(String object) {
        Throwable throwable2;
        Object object2;
        block5: {
            block4: {
                block3: {
                    object2 = (rq.i)this.getMViewBinding();
                    if (object2 != null && (object2 = ((rq.i)object2).b) != null) {
                        ((TextView)object2).setText((CharSequence)object);
                    }
                    try {
                        object2 = Result.Companion;
                        object2 = this.getMViewBinding();
                        object2 = (rq.i)object2;
                        if (object2 == null || (object2 = ((rq.i)object2).b) == null) break block3;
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

    private final void X0(String object) {
        int n8 = object.length();
        if (n8 == 0) {
            object = this.h;
            this.N0((Fragment)object);
            return;
        }
        Object object2 = nh.m.a;
        n8 = ((m)object2).e() ? 1 : 0;
        if (n8 == 0) {
            return;
        }
        n8 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
        if (n8 == 0 && (object2 = this.i) != null) {
            ((SearchSuggestFragment)object2).o0((String)object);
        }
        object = this.i;
        this.N0((Fragment)object);
    }

    private static final SearchResultViewModel Y0(SearchSubjectFragment y02) {
        y02 = y02.requireActivity();
        Intrinsics.g(y02, "requireActivity(...)");
        v0 v02 = new v0(y02);
        return (SearchResultViewModel)v02.a(SearchResultViewModel.class);
    }

    public static /* synthetic */ boolean a0(SearchSubjectFragment searchSubjectFragment) {
        return SearchSubjectFragment.U0(searchSubjectFragment);
    }

    public static /* synthetic */ g b0(SearchSubjectFragment searchSubjectFragment) {
        return SearchSubjectFragment.M0(searchSubjectFragment);
    }

    public static /* synthetic */ void c0(SearchSubjectFragment searchSubjectFragment, View view) {
        SearchSubjectFragment.Q0(searchSubjectFragment, view);
    }

    public static /* synthetic */ void d0(SearchSubjectFragment searchSubjectFragment, View view) {
        SearchSubjectFragment.P0(searchSubjectFragment, view);
    }

    public static /* synthetic */ void e0(SearchSubjectFragment searchSubjectFragment, View view) {
        SearchSubjectFragment.T0(searchSubjectFragment, view);
    }

    public static /* synthetic */ void f0(SearchSubjectFragment searchSubjectFragment, EditText editText) {
        SearchSubjectFragment.K0(searchSubjectFragment, editText);
    }

    public static /* synthetic */ Unit g0(SearchSubjectFragment searchSubjectFragment, Boolean bl) {
        return SearchSubjectFragment.E0(searchSubjectFragment, bl);
    }

    private final g getSearchReporter() {
        return (g)this.m.getValue();
    }

    public static /* synthetic */ SearchResultViewModel h0(SearchSubjectFragment searchSubjectFragment) {
        return SearchSubjectFragment.Y0(searchSubjectFragment);
    }

    public static /* synthetic */ void i0(SearchSubjectFragment searchSubjectFragment, View view) {
        SearchSubjectFragment.S0(searchSubjectFragment, view);
    }

    public static /* synthetic */ void j0(SearchSubjectFragment searchSubjectFragment) {
        SearchSubjectFragment.H0(searchSubjectFragment);
    }

    public static /* synthetic */ void k0(SearchSubjectFragment searchSubjectFragment, View view, boolean bl) {
        SearchSubjectFragment.R0(searchSubjectFragment, view, bl);
    }

    public static /* synthetic */ Unit l0(SearchSubjectFragment searchSubjectFragment, String string2) {
        return SearchSubjectFragment.G0(searchSubjectFragment, string2);
    }

    public static final /* synthetic */ Fragment m0(SearchSubjectFragment searchSubjectFragment) {
        return searchSubjectFragment.g;
    }

    public static final /* synthetic */ boolean n0(SearchSubjectFragment searchSubjectFragment) {
        return searchSubjectFragment.k;
    }

    public static final /* synthetic */ String o0(SearchSubjectFragment searchSubjectFragment) {
        return searchSubjectFragment.b;
    }

    public static final /* synthetic */ g p0(SearchSubjectFragment searchSubjectFragment) {
        return searchSubjectFragment.getSearchReporter();
    }

    public static final /* synthetic */ SearchResultViewModel q0(SearchSubjectFragment searchSubjectFragment) {
        return searchSubjectFragment.C0();
    }

    public static final /* synthetic */ void r0(SearchSubjectFragment searchSubjectFragment, boolean bl) {
        searchSubjectFragment.k = bl;
    }

    public static final /* synthetic */ void s0(SearchSubjectFragment searchSubjectFragment, String string2) {
        searchSubjectFragment.b = string2;
    }

    public static final /* synthetic */ void t0(SearchSubjectFragment searchSubjectFragment, boolean bl) {
        searchSubjectFragment.l = bl;
    }

    public static final /* synthetic */ void u0(SearchSubjectFragment searchSubjectFragment, String string2) {
        searchSubjectFragment.W0(string2);
    }

    public static final /* synthetic */ void v0(SearchSubjectFragment searchSubjectFragment, String string2) {
        searchSubjectFragment.X0(string2);
    }

    private final void w0() {
        Object object = this.h;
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
            this.h = object2;
            ((w)object).j();
        }
    }

    private final androidx.activity.u x0(u u8, Function0 function0) {
        SearchSubjectFragment$b searchSubjectFragment$b = new SearchSubjectFragment$b(function0, this);
        this.requireActivity().getOnBackPressedDispatcher().i(u8, searchSubjectFragment$b);
        return searchSubjectFragment$b;
    }

    private final void y0() {
        Object object = this.i;
        if (object == null) {
            object = this.getChildFragmentManager();
            Intrinsics.g(object, "getChildFragmentManager(...)");
            object = ((FragmentManager)object).p();
            Intrinsics.g(object, "beginTransaction()");
            Object object2 = SearchSuggestFragment.h.a();
            int n8 = R$id.search_fragment_container;
            ((w)object).b(n8, (Fragment)object2);
            this.i = object2;
            ((w)object).j();
            object = this.i;
            if (object != null) {
                object2 = new SearchSubjectFragment$c(this);
                ((SearchSuggestFragment)object).q0((SearchSuggestFragment$b)object2);
            }
        }
    }

    private final void z0() {
        Object object = this.j;
        if (object == null) {
            object = this.getChildFragmentManager();
            Intrinsics.g(object, "getChildFragmentManager(...)");
            object = ((FragmentManager)object).p();
            Intrinsics.g(object, "beginTransaction()");
            SearchResultFragment searchResultFragment = new SearchResultFragment();
            int n8 = R$id.search_fragment_container;
            ((w)object).b(n8, searchResultFragment);
            this.j = searchResultFragment;
            ((w)object).l();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void A0(String string2, String object, Function1 function1) {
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
            this.k = bl = true;
            Object object3 = (rq.i)this.getMViewBinding();
            if (object3 != null && (object3 = ((rq.i)object3).b) != null) {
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
        this.L0((String)object);
        object = SearchManager.f.a();
        object2 = this.b;
        ((SearchManager)object).g((String)object2);
        function1.invoke(string2);
    }

    public rq.i B0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rq.i.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final void L0(String object) {
        int n8;
        String string2;
        CharSequence charSequence;
        int n9;
        int n10;
        Object object2 = nh.m.a;
        boolean n92 = ((m)object2).e();
        if (!n92) {
            object2 = uh.b.a;
            n10 = com.tn.lib.widget.R$string.no_network_toast;
            ((b$a)object2).d(n10);
        }
        if ((n9 = (object2 = this.b).length()) == 0 && (object2 = (rq.i)this.getMViewBinding()) != null && (object2 = ((rq.i)object2).b) != null && (n10 = (int)(Intrinsics.c(charSequence = ((TextView)object2).getHint(), string2 = this.c) ? 1 : 0)) != 0) {
            this.b = object = String.valueOf(this.c);
            this.k = true;
            object = String.valueOf(this.c);
            ((TextView)object2).setText((CharSequence)object);
            int n11 = ((EditText)object2).getText().length();
            ((EditText)object2).setSelection(n11);
            object = this.b;
            object2 = this.getSearchReporter();
            charSequence = "hint";
            ((g)object2).E((String)charSequence, (String)object);
            object = charSequence;
        }
        if ((n8 = (object2 = this.b).length()) == 0) {
            object = com.tn.lib.widget.toast.core.h.a;
            ((com.tn.lib.widget.toast.core.h)object).e(16);
            int n12 = R$string.tips_movie;
            object2 = this.getString(n12);
            ((com.tn.lib.widget.toast.core.h)object).l((CharSequence)object2);
            return;
        }
        object2 = this.h;
        if (object2 != null) {
            charSequence = this.b;
            ((SearchHotFragment)object2).addHistoryWord((String)charSequence);
        }
        if ((object2 = this.j) != null) {
            charSequence = this.b;
            string2 = this.f;
            ((SearchResultFragment)object2).u0((String)charSequence, (String)object, string2);
        }
        object = this.j;
        this.N0((Fragment)object);
    }

    public final void V0() {
        int n8;
        Object object = br.b.a;
        Object object2 = ((br.b$a)object).a();
        if (object2 != null && (n8 = object2.isEmpty()) == 0) {
            object2 = ((br.b$a)object).a();
            if (object2 != null) {
                n8 = object2.size();
            } else {
                n8 = 0;
                object2 = null;
            }
            object = ((br.b$a)object).a();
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
            if ((object = (rq.i)this.getMViewBinding()) != null && (object = ((rq.i)object).b) != null) {
                object2 = this.c;
                ((TextView)object).setHint((CharSequence)object2);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void initData(View object, Bundle object2) {
        void var4_7;
        Object object3;
        Object object4 = "view";
        Intrinsics.h(object, (String)object4);
        super.initData((View)object, (Bundle)object2);
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "keyword"))) == null) {
            object = "";
        }
        if ((object2 = this.getArguments()) != null) {
            object4 = "form_ugc_video_id";
            object2 = ((BaseBundle)object2).getString((String)object4);
        } else {
            boolean n8 = false;
            object2 = null;
        }
        this.f = object2;
        object2 = this.getArguments();
        boolean bl = false;
        object4 = null;
        if (object2 != null) {
            object3 = "back_exit";
            boolean bl2 = ((BaseBundle)object2).getBoolean((String)object3);
        } else {
            boolean bl3 = false;
            object2 = null;
        }
        this.e = var4_7;
        int n8 = object.length();
        if (n8 > 0) {
            bl = true;
        }
        this.O0(bl);
        int n9 = object.length();
        if (n9 > 0) {
            this.b = object;
            object = (rq.i)this.getMViewBinding();
            if (object != null && (object = ((rq.i)object).b) != null) {
                object2 = this.b;
                ((TextView)object).setText((CharSequence)object2);
            }
            if ((object = (rq.i)this.getMViewBinding()) != null && (object = ((rq.i)object).g) != null) {
                jg.c.k((View)object);
            }
            object = "deeplink";
            this.L0((String)object);
            object2 = this.b;
            object4 = this.getSearchReporter();
            ((g)object4).E((String)object, (String)object2);
        }
        object = this.C0().i();
        object2 = this.getViewLifecycleOwner();
        object4 = new a(this);
        object3 = new SearchSubjectFragment$e((Function1)object4);
        ((LiveData)object).j((u)object2, (c0)object3);
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        this.F0();
        object = new SearchSubjectFragment$d(this);
        this.setNetListener((n)object);
        object = (rq.i)this.getMViewBinding();
        if (object != null && (object = ((rq.i)object).f) != null) {
            object2 = new d(this);
            ((SpeechRecognizerView)object).setCallback((Function1)object2);
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        SearchSubjectFragment$initView$3 searchSubjectFragment$initView$3 = new SearchSubjectFragment$initView$3(null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, searchSubjectFragment$initView$3, 3, null);
        this.w0();
        this.y0();
        this.z0();
        object = this.h;
        this.N0((Fragment)object);
    }

    public void lazyLoadData() {
    }
}

