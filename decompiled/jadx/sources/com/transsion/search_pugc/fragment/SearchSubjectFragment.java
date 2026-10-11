package com.transsion.search_pugc.fragment;

import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.u;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import br.b;
import com.blankj.utilcode.util.KeyboardUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.search.R$id;
import com.transsion.search.SearchManager;
import com.transsion.search_pugc.bean.SearchSuggestItem;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment;
import com.transsion.search_pugc.fragment.result.SearchResultFragment;
import com.transsion.search_pugc.fragment.result.SearchResultViewModel;
import com.transsion.search_pugc.fragment.suggest.SearchSuggestFragment;
import com.transsion.search_pugc.speech.SpeechRecognizerView;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import nh.m;
import nh.n;
import rq.i;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u000bJ%\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010\u001fJ\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u0017\u0010&\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J!\u0010,\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0005¢\u0006\u0004\b.\u0010\u0004J3\u00102\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u00010\u001c2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000500¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b4\u0010-J\u0017\u00105\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b5\u0010\u001fJ\u000f\u00106\u001a\u00020\u0005H\u0016¢\u0006\u0004\b6\u0010\u0004R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u0016\u0010A\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u00109R\u0016\u0010D\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010<R\u0018\u0010I\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010CR\u0016\u0010Y\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010CR\u001b\u0010_\u001a\u00020Z8BX\u0002¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0002¢\u0006\f\n\u0004\ba\u0010\\\u001a\u0004\bb\u0010c¨\u0006f"}, d2 = {"Lcom/transsion/search_pugc/fragment/SearchSubjectFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lrq/i;", "<init>", "()V", "", "F0", "w0", "", "withoutKeyboard", "O0", "(Z)V", "D0", "Landroidx/fragment/app/Fragment;", "fragment", "N0", "(Landroidx/fragment/app/Fragment;)V", "showKeyboard", "J0", "Landroidx/lifecycle/u;", "owner", "Lkotlin/Function0;", "onBackPressed", "Landroidx/activity/u;", "x0", "(Landroidx/lifecycle/u;Lkotlin/jvm/functions/Function0;)Landroidx/activity/u;", "I0", "()Z", "", "keyWord", "W0", "(Ljava/lang/String;)V", "y0", "keyword", "X0", "z0", "Landroid/view/LayoutInflater;", "inflater", "B0", "(Landroid/view/LayoutInflater;)Lrq/i;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "V0", "searchFrom", "Lkotlin/Function1;", "callback", "A0", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "initData", "L0", "lazyLoadData", "", "a", "I", "page", "b", "Ljava/lang/String;", "mKeyword", "c", "hintSearchWord", "d", "hintSearchIndex", "e", "Z", "backExitSearch", "f", "fromUGCVideoId", "g", "Landroidx/fragment/app/Fragment;", "currentPage", "Lcom/transsion/search_pugc/fragment/hot/SearchHotFragment;", "h", "Lcom/transsion/search_pugc/fragment/hot/SearchHotFragment;", "hotFragment", "Lcom/transsion/search_pugc/fragment/suggest/SearchSuggestFragment;", "i", "Lcom/transsion/search_pugc/fragment/suggest/SearchSuggestFragment;", "suggestFragment", "Lcom/transsion/search_pugc/fragment/result/SearchResultFragment;", "j", "Lcom/transsion/search_pugc/fragment/result/SearchResultFragment;", "searchResultFragment", "k", "ignoreEditChanged", "l", "isSuggestClick", "Lcom/transsion/search_pugc/g;", "m", "Lkotlin/Lazy;", "getSearchReporter", "()Lcom/transsion/search_pugc/g;", "searchReporter", "Lcom/transsion/search_pugc/fragment/result/SearchResultViewModel;", "n", "C0", "()Lcom/transsion/search_pugc/fragment/result/SearchResultViewModel;", "viewModel", "o", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchSubjectFragment extends BaseFragment<i> {

    /* renamed from: o  reason: collision with root package name */
    public static final a f64538o = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private int f64539a = 1;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f64540b = "";

    /* renamed from: c  reason: collision with root package name */
    private String f64541c;

    /* renamed from: d  reason: collision with root package name */
    private int f64542d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f64543e;

    /* renamed from: f  reason: collision with root package name */
    private String f64544f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public Fragment f64545g;

    /* renamed from: h  reason: collision with root package name */
    private SearchHotFragment f64546h;

    /* renamed from: i  reason: collision with root package name */
    private SearchSuggestFragment f64547i;

    /* renamed from: j  reason: collision with root package name */
    private SearchResultFragment f64548j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f64549k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f64550l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f64551m = LazyKt.b(new e(this));

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f64552n = LazyKt.b(new f(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SearchSubjectFragment a(String str, String str2, boolean z10, String str3) {
            SearchSubjectFragment searchSubjectFragment = new SearchSubjectFragment();
            Bundle bundle = new Bundle();
            bundle.putString("hot_search_word", str);
            bundle.putString("keyword", str2);
            bundle.putString("form_ugc_video_id", str3);
            bundle.putBoolean("back_exit", z10);
            searchSubjectFragment.setArguments(bundle);
            return searchSubjectFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f64553a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SearchSubjectFragment f64554b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Function0 function0, SearchSubjectFragment searchSubjectFragment) {
            super(true);
            this.f64553a = function0;
            this.f64554b = searchSubjectFragment;
        }

        public void handleOnBackPressed() {
            if (!((Boolean) this.f64553a.invoke()).booleanValue()) {
                setEnabled(false);
                this.f64554b.requireActivity().getOnBackPressedDispatcher().l();
                setEnabled(true);
            }
        }
    }

    /* compiled from: source */
    public static final class c implements SearchSuggestFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchSubjectFragment f64555a;

        c(SearchSubjectFragment searchSubjectFragment) {
            this.f64555a = searchSubjectFragment;
        }

        public void a(SearchSuggestItem searchSuggestItem, int i11, String str, String str2) {
            String str3;
            EditText editText;
            Intrinsics.h(str, "keyWord");
            Intrinsics.h(str2, "mOps");
            i iVar = (i) this.f64555a.getMViewBinding();
            if (!(iVar == null || (editText = iVar.f63144b) == null)) {
                KeyboardUtils.e(editText);
            }
            this.f64555a.f64540b = str;
            this.f64555a.f64550l = true;
            SearchSubjectFragment searchSubjectFragment = this.f64555a;
            if (searchSuggestItem == null || (str3 = searchSuggestItem.getWord()) == null) {
                str3 = "";
            }
            searchSubjectFragment.W0(str3);
            this.f64555a.L0("suggest");
            this.f64555a.getSearchReporter().E("suggest", this.f64555a.f64540b);
        }
    }

    /* compiled from: source */
    public static final class d implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchSubjectFragment f64556a;

        d(SearchSubjectFragment searchSubjectFragment) {
            this.f64556a = searchSubjectFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            if (this.f64556a.f64545g instanceof SearchHotFragment) {
                Fragment m02 = this.f64556a.f64545g;
                Intrinsics.f(m02, "null cannot be cast to non-null type com.transsion.search_pugc.fragment.hot.SearchHotFragment");
                ((SearchHotFragment) m02).onConnected();
            }
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    static final class e implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f64557a;

        e(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f64557a = function1;
        }

        public final Function a() {
            return this.f64557a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f64557a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class g implements TextView.OnEditorActionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchSubjectFragment f64559a;

        g(SearchSubjectFragment searchSubjectFragment) {
            this.f64559a = searchSubjectFragment;
        }

        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            CharSequence charSequence;
            if (i11 != 0 && i11 != 3) {
                return false;
            }
            SearchSubjectFragment searchSubjectFragment = this.f64559a;
            if (textView != null) {
                charSequence = textView.getText();
            } else {
                charSequence = null;
            }
            searchSubjectFragment.f64540b = String.valueOf(charSequence);
            this.f64559a.L0("input");
            this.f64559a.getSearchReporter().E("input", this.f64559a.f64540b);
            return true;
        }
    }

    /* access modifiers changed from: private */
    public final SearchResultViewModel C0() {
        return (SearchResultViewModel) this.f64552n.getValue();
    }

    private final void D0() {
        EditText editText;
        if (this.f64543e) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        Fragment fragment = this.f64545g;
        if (fragment instanceof SearchHotFragment) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        } else if (!this.f64550l || (fragment instanceof SearchSuggestFragment)) {
            this.f64550l = false;
            i iVar = (i) getMViewBinding();
            if (iVar != null && (editText = iVar.f63144b) != null) {
                editText.setText("");
            }
        } else if (fragment instanceof SearchResultFragment) {
            N0(this.f64547i);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit E0(SearchSubjectFragment searchSubjectFragment, Boolean bool) {
        if (bool.booleanValue()) {
            searchSubjectFragment.N0(searchSubjectFragment.f64546h);
        }
        return Unit.f74408a;
    }

    private final void F0() {
        String str;
        i iVar;
        EditText editText;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("hot_search_word");
        } else {
            str = null;
        }
        this.f64541c = str;
        if (str != null && str.length() > 0 && (iVar = (i) getMViewBinding()) != null && (editText = iVar.f63144b) != null) {
            editText.setHint(this.f64541c);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit G0(SearchSubjectFragment searchSubjectFragment, String str) {
        String str2;
        EditText editText;
        Class<SearchSubjectFragment> cls = SearchSubjectFragment.class;
        if (TextUtils.isEmpty(str)) {
            i iVar = (i) searchSubjectFragment.getMViewBinding();
            if (!(iVar == null || (editText = iVar.f63144b) == null)) {
                editText.postDelayed(new h(searchSubjectFragment), 500);
            }
            com.transsion.search_pugc.speech.f fVar = com.transsion.search_pugc.speech.f.f64732a;
            String simpleName = cls.getSimpleName();
            fVar.b(simpleName + " --> mViewBinding?.sRView?.setCallback{} --> onResult = " + str + " --> 拉起键盘");
        } else {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            searchSubjectFragment.W0(str2);
            searchSubjectFragment.L0("voice");
            searchSubjectFragment.getSearchReporter().E("voice", searchSubjectFragment.f64540b);
            com.transsion.search_pugc.speech.f fVar2 = com.transsion.search_pugc.speech.f.f64732a;
            String simpleName2 = cls.getSimpleName();
            fVar2.b(simpleName2 + " --> mViewBinding?.sRView?.setCallback{} --> onResult = " + str + " --> 隐藏键盘");
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void H0(SearchSubjectFragment searchSubjectFragment) {
        EditText editText;
        EditText editText2;
        i iVar = (i) searchSubjectFragment.getMViewBinding();
        if (!(iVar == null || (editText2 = iVar.f63144b) == null)) {
            editText2.requestFocus();
        }
        i iVar2 = (i) searchSubjectFragment.getMViewBinding();
        if (iVar2 != null && (editText = iVar2.f63144b) != null) {
            KeyboardUtils.i(editText);
        }
    }

    private final boolean I0() {
        D0();
        return true;
    }

    private final void J0(boolean z10) {
        EditText editText;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (editText = iVar.f63144b) != null) {
            if (!editText.hasFocus()) {
                editText.requestFocus();
            }
            if (z10) {
                editText.post(new g(this, editText));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void K0(SearchSubjectFragment searchSubjectFragment, EditText editText) {
        if (searchSubjectFragment.isAdded() && editText.hasFocus()) {
            KeyboardUtils.i(editText);
        }
    }

    /* access modifiers changed from: private */
    public static final com.transsion.search_pugc.g M0(SearchSubjectFragment searchSubjectFragment) {
        return com.transsion.search_pugc.g.f61110h.a(searchSubjectFragment.getContext());
    }

    private final void N0(Fragment fragment) {
        EditText editText;
        if (fragment != null && !Intrinsics.c(this.f64545g, fragment) && isAdded() && !isDetached() && !isRemoving()) {
            this.f64545g = fragment;
            w p11 = getChildFragmentManager().p();
            SearchHotFragment searchHotFragment = this.f64546h;
            if (searchHotFragment != null && !Intrinsics.c(this.f64545g, searchHotFragment)) {
                p11.p(searchHotFragment);
            }
            SearchSuggestFragment searchSuggestFragment = this.f64547i;
            if (searchSuggestFragment != null && !Intrinsics.c(this.f64545g, searchSuggestFragment)) {
                p11.p(searchSuggestFragment);
            }
            SearchResultFragment searchResultFragment = this.f64548j;
            if (searchResultFragment != null && !Intrinsics.c(this.f64545g, searchResultFragment)) {
                p11.p(searchResultFragment);
            }
            p11.y(fragment);
            p11.j();
            if (Intrinsics.c(fragment, this.f64548j)) {
                i iVar = (i) getMViewBinding();
                if (iVar != null && (editText = iVar.f63144b) != null) {
                    editText.clearFocus();
                    KeyboardUtils.e(editText);
                    return;
                }
                return;
            }
            Boolean bool = (Boolean) C0().i().f();
            if (bool == null || !bool.booleanValue()) {
                J0(false);
            }
        }
    }

    private final void O0(boolean z10) {
        AppCompatImageView appCompatImageView;
        ImageView imageView;
        EditText editText;
        EditText editText2;
        EditText editText3;
        TextView textView;
        EditText editText4;
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (editText4 = iVar.f63144b) == null)) {
            editText4.setOnClickListener(new i(this));
        }
        i iVar2 = (i) getMViewBinding();
        if (!(iVar2 == null || (textView = iVar2.f63152j) == null)) {
            textView.setOnClickListener(new j(this));
        }
        i iVar3 = (i) getMViewBinding();
        if (!(iVar3 == null || (editText3 = iVar3.f63144b) == null)) {
            editText3.addTextChangedListener(new f(this));
        }
        i iVar4 = (i) getMViewBinding();
        if (!(iVar4 == null || (editText2 = iVar4.f63144b) == null)) {
            editText2.setOnEditorActionListener(new g(this));
        }
        i iVar5 = (i) getMViewBinding();
        if (!(iVar5 == null || (editText = iVar5.f63144b) == null)) {
            editText.setOnFocusChangeListener(new k(this));
        }
        i iVar6 = (i) getMViewBinding();
        if (!(iVar6 == null || (imageView = iVar6.f63149g) == null)) {
            imageView.setOnClickListener(new l(this));
        }
        i iVar7 = (i) getMViewBinding();
        if (!(iVar7 == null || (appCompatImageView = iVar7.f63146d) == null)) {
            appCompatImageView.setOnClickListener(new b(this));
        }
        if (!z10) {
            J0(true);
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        x0(this, new c(this));
    }

    /* access modifiers changed from: private */
    public static final void P0(SearchSubjectFragment searchSubjectFragment, View view) {
        TextView textView;
        i iVar = (i) searchSubjectFragment.getMViewBinding();
        if (iVar != null && (textView = iVar.f63152j) != null) {
            jg.c.k(textView);
        }
    }

    /* access modifiers changed from: private */
    public static final void Q0(SearchSubjectFragment searchSubjectFragment, View view) {
        searchSubjectFragment.L0("input");
        searchSubjectFragment.getSearchReporter().E("input", searchSubjectFragment.f64540b);
    }

    /* access modifiers changed from: private */
    public static final void R0(SearchSubjectFragment searchSubjectFragment, View view, boolean z10) {
        EditText editText;
        ViewGroup.LayoutParams layoutParams;
        ImageView imageView;
        TextView textView;
        Editable editable;
        int i11;
        String str;
        EditText editText2;
        EditText editText3;
        ViewGroup.LayoutParams layoutParams2;
        ImageView imageView2;
        TextView textView2;
        if (z10) {
            i iVar = (i) searchSubjectFragment.getMViewBinding();
            if (!(iVar == null || (textView2 = iVar.f63152j) == null)) {
                jg.c.k(textView2);
            }
            i iVar2 = (i) searchSubjectFragment.getMViewBinding();
            if (!(iVar2 == null || (imageView2 = iVar2.f63149g) == null)) {
                jg.c.g(imageView2);
            }
            i iVar3 = (i) searchSubjectFragment.getMViewBinding();
            if (!(iVar3 == null || (editText3 = iVar3.f63144b) == null || (layoutParams2 = editText3.getLayoutParams()) == null || !(layoutParams2 instanceof RelativeLayout.LayoutParams))) {
                ((RelativeLayout.LayoutParams) layoutParams2).addRule(16, R$id.tv_search);
            }
            if (searchSubjectFragment.f64545g instanceof SearchResultFragment) {
                i iVar4 = (i) searchSubjectFragment.getMViewBinding();
                if (iVar4 == null || (editText2 = iVar4.f63144b) == null) {
                    editable = null;
                } else {
                    editable = editText2.getText();
                }
                if (editable != null) {
                    i11 = editable.length();
                } else {
                    i11 = 0;
                }
                if (i11 > 0) {
                    if (editable == null || (str = editable.toString()) == null) {
                        str = "";
                    }
                    searchSubjectFragment.X0(str);
                    return;
                }
                searchSubjectFragment.N0(searchSubjectFragment.f64546h);
                return;
            }
            return;
        }
        i iVar5 = (i) searchSubjectFragment.getMViewBinding();
        if (!(iVar5 == null || (textView = iVar5.f63152j) == null)) {
            jg.c.g(textView);
        }
        i iVar6 = (i) searchSubjectFragment.getMViewBinding();
        if (!(iVar6 == null || (imageView = iVar6.f63149g) == null)) {
            jg.c.k(imageView);
        }
        i iVar7 = (i) searchSubjectFragment.getMViewBinding();
        if (iVar7 != null && (editText = iVar7.f63144b) != null && (layoutParams = editText.getLayoutParams()) != null && (layoutParams instanceof RelativeLayout.LayoutParams)) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(16, R$id.search_edit_clear);
        }
    }

    /* access modifiers changed from: private */
    public static final void S0(SearchSubjectFragment searchSubjectFragment, View view) {
        ImageView imageView;
        EditText editText;
        i iVar = (i) searchSubjectFragment.getMViewBinding();
        if (!(iVar == null || (editText = iVar.f63144b) == null)) {
            editText.setText("");
        }
        i iVar2 = (i) searchSubjectFragment.getMViewBinding();
        if (iVar2 != null && (imageView = iVar2.f63149g) != null) {
            jg.c.g(imageView);
        }
    }

    /* access modifiers changed from: private */
    public static final void T0(SearchSubjectFragment searchSubjectFragment, View view) {
        searchSubjectFragment.D0();
    }

    /* access modifiers changed from: private */
    public static final boolean U0(SearchSubjectFragment searchSubjectFragment) {
        return searchSubjectFragment.I0();
    }

    /* access modifiers changed from: private */
    public final void W0(String str) {
        Unit unit;
        EditText editText;
        EditText editText2;
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (editText2 = iVar.f63144b) == null)) {
            editText2.setText(str);
        }
        try {
            Result.Companion companion = Result.Companion;
            i iVar2 = (i) getMViewBinding();
            if (iVar2 == null || (editText = iVar2.f63144b) == null) {
                unit = null;
            } else {
                editText.setSelection(str.length());
                unit = Unit.f74408a;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public final void X0(String str) {
        SearchSuggestFragment searchSuggestFragment;
        if (str.length() == 0) {
            N0(this.f64546h);
        } else if (m.f34545a.e()) {
            if (!TextUtils.isEmpty(str) && (searchSuggestFragment = this.f64547i) != null) {
                searchSuggestFragment.o0(str);
            }
            N0(this.f64547i);
        }
    }

    /* access modifiers changed from: private */
    public static final SearchResultViewModel Y0(SearchSubjectFragment searchSubjectFragment) {
        FragmentActivity requireActivity = searchSubjectFragment.requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        return (SearchResultViewModel) new v0((y0) requireActivity).a(SearchResultViewModel.class);
    }

    /* access modifiers changed from: private */
    public final com.transsion.search_pugc.g getSearchReporter() {
        return (com.transsion.search_pugc.g) this.f64551m.getValue();
    }

    private final void w0() {
        if (this.f64546h == null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            w p11 = childFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            SearchHotFragment a11 = SearchHotFragment.Companion.a(this.f64541c);
            p11.b(R$id.search_fragment_container, a11);
            this.f64546h = a11;
            p11.j();
        }
    }

    private final u x0(androidx.lifecycle.u uVar, Function0 function0) {
        b bVar = new b(function0, this);
        requireActivity().getOnBackPressedDispatcher().i(uVar, bVar);
        return bVar;
    }

    private final void y0() {
        if (this.f64547i == null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            w p11 = childFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            SearchSuggestFragment a11 = SearchSuggestFragment.f64689h.a();
            p11.b(R$id.search_fragment_container, a11);
            this.f64547i = a11;
            p11.j();
            SearchSuggestFragment searchSuggestFragment = this.f64547i;
            if (searchSuggestFragment != null) {
                searchSuggestFragment.q0(new c(this));
            }
        }
    }

    private final void z0() {
        if (this.f64548j == null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            w p11 = childFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            SearchResultFragment searchResultFragment = new SearchResultFragment();
            p11.b(R$id.search_fragment_container, searchResultFragment);
            this.f64548j = searchResultFragment;
            p11.l();
        }
    }

    public final void A0(String str, String str2, Function1 function1) {
        EditText editText;
        int i11;
        Intrinsics.h(str, "keyWord");
        Intrinsics.h(function1, "callback");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            KeyboardUtils.d(activity);
        }
        this.f64540b = str;
        this.f64549k = true;
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (editText = iVar.f63144b) == null)) {
            editText.setText(this.f64540b);
            try {
                Result.Companion companion = Result.Companion;
                Editable text = editText.getText();
                if (text != null) {
                    i11 = RangesKt.i(text.length(), this.f64540b.length());
                } else {
                    i11 = 0;
                }
                editText.setSelection(i11);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
        this.f64539a = 1;
        L0(str2);
        SearchManager.f33514f.a().g(this.f64540b);
        function1.invoke(str);
    }

    /* renamed from: B0 */
    public i getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        i c11 = i.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void L0(String str) {
        i iVar;
        EditText editText;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
        }
        if (this.f64540b.length() == 0 && (iVar = (i) getMViewBinding()) != null && (editText = iVar.f63144b) != null && Intrinsics.c(editText.getHint(), this.f64541c)) {
            this.f64540b = String.valueOf(this.f64541c);
            this.f64549k = true;
            editText.setText(String.valueOf(this.f64541c));
            editText.setSelection(editText.getText().length());
            getSearchReporter().E("hint", this.f64540b);
            str = "hint";
        }
        if (this.f64540b.length() == 0) {
            h hVar = h.f33286a;
            hVar.e(16);
            hVar.l(getString(com.transsion.search.R$string.tips_movie));
            return;
        }
        SearchHotFragment searchHotFragment = this.f64546h;
        if (searchHotFragment != null) {
            searchHotFragment.addHistoryWord(this.f64540b);
        }
        SearchResultFragment searchResultFragment = this.f64548j;
        if (searchResultFragment != null) {
            searchResultFragment.u0(this.f64540b, str, this.f64544f);
        }
        N0(this.f64548j);
    }

    public final void V0() {
        int i11;
        String str;
        EditText editText;
        b.a aVar = br.b.f64483a;
        Collection a11 = aVar.a();
        if (a11 != null && !a11.isEmpty()) {
            List a12 = aVar.a();
            if (a12 != null) {
                i11 = a12.size();
            } else {
                i11 = 0;
            }
            List a13 = aVar.a();
            if (a13 != null) {
                int i12 = this.f64542d;
                this.f64542d = i12 + 1;
                str = (String) CollectionsKt.l0(a13, i12 % i11);
            } else {
                str = null;
            }
            if (!(str == null || str.length() == 0)) {
                this.f64541c = str;
            }
            i iVar = (i) getMViewBinding();
            if (iVar != null && (editText = iVar.f63144b) != null) {
                editText.setHint(this.f64541c);
            }
        }
    }

    public void initData(View view, Bundle bundle) {
        String str;
        String str2;
        boolean z10;
        ImageView imageView;
        EditText editText;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("keyword")) == null) {
            str = "";
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("form_ugc_video_id");
        } else {
            str2 = null;
        }
        this.f64544f = str2;
        Bundle arguments3 = getArguments();
        boolean z11 = false;
        if (arguments3 != null) {
            z10 = arguments3.getBoolean("back_exit");
        } else {
            z10 = false;
        }
        this.f64543e = z10;
        if (str.length() > 0) {
            z11 = true;
        }
        O0(z11);
        if (str.length() > 0) {
            this.f64540b = str;
            i iVar = (i) getMViewBinding();
            if (!(iVar == null || (editText = iVar.f63144b) == null)) {
                editText.setText(this.f64540b);
            }
            i iVar2 = (i) getMViewBinding();
            if (!(iVar2 == null || (imageView = iVar2.f63149g) == null)) {
                jg.c.k(imageView);
            }
            L0("deeplink");
            getSearchReporter().E("deeplink", this.f64540b);
        }
        C0().i().j(getViewLifecycleOwner(), new e(new a(this)));
    }

    public void initView(View view, Bundle bundle) {
        SpeechRecognizerView speechRecognizerView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        F0();
        setNetListener(new d(this));
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (speechRecognizerView = iVar.f63148f) == null)) {
            speechRecognizerView.setCallback(new d(this));
        }
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new SearchSubjectFragment$initView$3((Continuation<? super SearchSubjectFragment$initView$3>) null), 3, (Object) null);
        w0();
        y0();
        z0();
        N0(this.f64546h);
    }

    public void lazyLoadData() {
    }

    /* compiled from: source */
    public static final class f implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchSubjectFragment f64558a;

        f(SearchSubjectFragment searchSubjectFragment) {
            this.f64558a = searchSubjectFragment;
        }

        public void afterTextChanged(Editable editable) {
            this.f64558a.C0().i().n(Boolean.FALSE);
            if (this.f64558a.f64549k) {
                this.f64558a.f64549k = false;
                return;
            }
            this.f64558a.f64540b = String.valueOf(editable);
            SearchSubjectFragment searchSubjectFragment = this.f64558a;
            searchSubjectFragment.X0(searchSubjectFragment.f64540b);
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            TextView textView;
            i iVar = (i) this.f64558a.getMViewBinding();
            if (iVar != null && (textView = iVar.f63152j) != null) {
                jg.c.k(textView);
            }
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
