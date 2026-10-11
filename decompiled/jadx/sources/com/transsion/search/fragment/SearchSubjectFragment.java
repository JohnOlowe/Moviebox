package com.transsion.search.fragment;

import ak.k;
import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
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
import com.blankj.utilcode.util.KeyboardUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.R$id;
import com.transsion.search.SearchManager;
import com.transsion.search.activity.SearchManagerActivity;
import com.transsion.search.bean.SuggestEntity;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.hot.SearchHotFragment;
import com.transsion.search.fragment.result.SearchResultFragment;
import com.transsion.search.fragment.suggest.SearchSuggestFragment;
import com.transsion.search_pugc.speech.SpeechRecognizerView;
import com.transsnet.downloader.DownloadManagerApi;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import nh.m;
import nh.n;
import qq.c;
import rq.i;
import tq.g;
import tq.h;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 Z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u000bJ%\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010\u001fJ\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u0017\u0010&\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J!\u0010,\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0005¢\u0006\u0004\b.\u0010\u0004J3\u00102\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u00010\u001c2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000500¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b4\u0010-J\u0017\u00105\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b5\u0010\u001fJ\u000f\u00106\u001a\u00020\u0005H\u0016¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\u0005H\u0016¢\u0006\u0004\b7\u0010\u0004J\u000f\u00108\u001a\u00020\u0005H\u0016¢\u0006\u0004\b8\u0010\u0004R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010A\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010>R\u0016\u0010C\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010;R\u0016\u0010F\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010ER\u0016\u0010Y\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010E¨\u0006["}, d2 = {"Lcom/transsion/search/fragment/SearchSubjectFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lrq/i;", "<init>", "()V", "", "y0", "r0", "", "withoutKeyboard", "G0", "(Z)V", "x0", "Landroidx/fragment/app/Fragment;", "fragment", "F0", "(Landroidx/fragment/app/Fragment;)V", "showKeyboard", "C0", "Landroidx/lifecycle/u;", "owner", "Lkotlin/Function0;", "onBackPressed", "Landroidx/activity/u;", "s0", "(Landroidx/lifecycle/u;Lkotlin/jvm/functions/Function0;)Landroidx/activity/u;", "B0", "()Z", "", "keyWord", "O0", "(Ljava/lang/String;)V", "t0", "keyword", "P0", "u0", "Landroid/view/LayoutInflater;", "inflater", "w0", "(Landroid/view/LayoutInflater;)Lrq/i;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "N0", "searchFrom", "Lkotlin/Function1;", "callback", "v0", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "initData", "E0", "lazyLoadData", "onDestroyView", "onDestroy", "", "a", "I", "page", "b", "Ljava/lang/String;", "mKeyword", "c", "hintSearchWord", "d", "hintSearchIndex", "e", "Z", "backExitSearch", "f", "Landroidx/fragment/app/Fragment;", "currentPage", "Lcom/transsion/search/fragment/hot/SearchHotFragment;", "g", "Lcom/transsion/search/fragment/hot/SearchHotFragment;", "hotFragment", "Lcom/transsion/search/fragment/suggest/SearchSuggestFragment;", "h", "Lcom/transsion/search/fragment/suggest/SearchSuggestFragment;", "suggestFragment", "Lcom/transsion/search/fragment/result/SearchResultFragment;", "i", "Lcom/transsion/search/fragment/result/SearchResultFragment;", "searchResultFragment", "j", "ignoreEditChanged", "k", "isSuggestClick", "l", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchSubjectFragment extends BaseFragment<i> {

    /* renamed from: l  reason: collision with root package name */
    public static final a f60790l = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private int f60791a = 1;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f60792b = "";

    /* renamed from: c  reason: collision with root package name */
    private String f60793c;

    /* renamed from: d  reason: collision with root package name */
    private int f60794d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f60795e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public Fragment f60796f;

    /* renamed from: g  reason: collision with root package name */
    private SearchHotFragment f60797g;

    /* renamed from: h  reason: collision with root package name */
    private SearchSuggestFragment f60798h;

    /* renamed from: i  reason: collision with root package name */
    private SearchResultFragment f60799i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f60800j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f60801k;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SearchSubjectFragment a(String str, String str2, boolean z10) {
            SearchSubjectFragment searchSubjectFragment = new SearchSubjectFragment();
            Bundle bundle = new Bundle();
            bundle.putString("hot_search_word", str);
            bundle.putString("keyword", str2);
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
        final /* synthetic */ Function0 f60802a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SearchSubjectFragment f60803b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Function0 function0, SearchSubjectFragment searchSubjectFragment) {
            super(true);
            this.f60802a = function0;
            this.f60803b = searchSubjectFragment;
        }

        public void handleOnBackPressed() {
            if (!((Boolean) this.f60802a.invoke()).booleanValue()) {
                setEnabled(false);
                this.f60803b.requireActivity().getOnBackPressedDispatcher().l();
                setEnabled(true);
            }
        }
    }

    /* compiled from: source */
    public static final class c implements SearchSuggestFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchSubjectFragment f60804a;

        c(SearchSubjectFragment searchSubjectFragment) {
            this.f60804a = searchSubjectFragment;
        }

        public void a(SuggestEntity suggestEntity, int i11, String str, String str2) {
            Integer num;
            Staff staff;
            int i12;
            Integer subjectType;
            String deeplink;
            EditText editText;
            String str3 = str;
            String str4 = str2;
            Intrinsics.h(str3, "keyWord");
            Intrinsics.h(str4, "mOps");
            i iVar = (i) this.f60804a.getMViewBinding();
            if (!(iVar == null || (editText = iVar.f63144b) == null)) {
                KeyboardUtils.e(editText);
            }
            String str5 = null;
            if (suggestEntity != null) {
                num = suggestEntity.getType();
            } else {
                num = null;
            }
            if (num != null && num.intValue() == 2) {
                VerticalRank verticalRank = suggestEntity.getVerticalRank();
                if (verticalRank != null && (deeplink = verticalRank.getDeeplink()) != null) {
                    Uri g11 = com.transsion.baselib.helper.b.f52516a.g(Uri.parse(deeplink + "&ops=" + str4));
                    if (g11 != null) {
                        k.o(g11);
                        return;
                    }
                    return;
                }
                return;
            }
            String str6 = "";
            if (num != null && num.intValue() == 1) {
                try {
                    Subject subject = suggestEntity.getSubject();
                    if (subject != null) {
                        Integer subjectType2 = subject.getSubjectType();
                        int value = SubjectType.SHORT_TV.getValue();
                        if (subjectType2 != null) {
                            if (subjectType2.intValue() == value) {
                                DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
                                Context context = this.f60804a.getContext();
                                Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                                FragmentActivity fragmentActivity = (FragmentActivity) context;
                                Subject subject2 = suggestEntity.getSubject();
                                if (subject2 != null) {
                                    str5 = subject2.getOps();
                                }
                                DownloadManagerApi.e0(a11, fragmentActivity, "searchpage", "", str5, "download_subject", false, suggestEntity.getSubject(), (String) null, (Boolean) null, 384, (Object) null);
                                return;
                            }
                        }
                    }
                    Navigator c11 = TheRouter.c("/movie/detail");
                    Subject subject3 = suggestEntity.getSubject();
                    if (subject3 == null || (subjectType = subject3.getSubjectType()) == null) {
                        i12 = SubjectType.MOVIE.getValue();
                    } else {
                        i12 = subjectType.intValue();
                    }
                    Navigator F = c11.F("subject_type", i12);
                    Subject subject4 = suggestEntity.getSubject();
                    if (subject4 != null) {
                        String subjectId = subject4.getSubjectId();
                        if (subjectId != null) {
                            str6 = subjectId;
                        }
                    }
                    Navigator.x(F.K("id", str6).K("ops", str4), this.f60804a.requireContext(), (bg.c) null, 2, (Object) null);
                } catch (Exception unused) {
                }
            } else if (num != null && num.intValue() == 0) {
                this.f60804a.f60792b = str3;
                this.f60804a.f60801k = true;
                SearchSubjectFragment searchSubjectFragment = this.f60804a;
                String word = suggestEntity.getWord();
                if (word != null) {
                    str6 = word;
                }
                searchSubjectFragment.O0(str6);
                this.f60804a.E0("suggest");
            } else if (num != null && num.intValue() == 3 && (staff = suggestEntity.getStaff()) != null) {
                Navigator.x(TheRouter.c("/movie/staff").J("staff", staff), this.f60804a.requireContext(), (bg.c) null, 2, (Object) null);
            }
        }
    }

    /* compiled from: source */
    public static final class d implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchSubjectFragment f60805a;

        d(SearchSubjectFragment searchSubjectFragment) {
            this.f60805a = searchSubjectFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            if (this.f60805a.f60796f instanceof SearchHotFragment) {
                Fragment j02 = this.f60805a.f60796f;
                Intrinsics.f(j02, "null cannot be cast to non-null type com.transsion.search.fragment.hot.SearchHotFragment");
                ((SearchHotFragment) j02).onConnected();
            }
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    public static final class f implements TextView.OnEditorActionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchSubjectFragment f60807a;

        f(SearchSubjectFragment searchSubjectFragment) {
            this.f60807a = searchSubjectFragment;
        }

        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            CharSequence charSequence;
            if (i11 != 0 && i11 != 3) {
                return false;
            }
            SearchSubjectFragment searchSubjectFragment = this.f60807a;
            if (textView != null) {
                charSequence = textView.getText();
            } else {
                charSequence = null;
            }
            searchSubjectFragment.f60792b = String.valueOf(charSequence);
            this.f60807a.E0("input");
            return true;
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(SearchSubjectFragment searchSubjectFragment) {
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

    private final boolean B0() {
        x0();
        return true;
    }

    private final void C0(boolean z10) {
        EditText editText;
        i iVar = (i) getMViewBinding();
        if (iVar != null && (editText = iVar.f63144b) != null) {
            if (!editText.hasFocus()) {
                editText.requestFocus();
            }
            if (z10) {
                editText.post(new tq.b(this, editText));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void D0(SearchSubjectFragment searchSubjectFragment, EditText editText) {
        if (searchSubjectFragment.isAdded() && editText.hasFocus()) {
            KeyboardUtils.i(editText);
        }
    }

    private final void F0(Fragment fragment) {
        EditText editText;
        if (fragment != null && !Intrinsics.c(this.f60796f, fragment) && isAdded() && !isDetached() && !isRemoving()) {
            this.f60796f = fragment;
            w p11 = getChildFragmentManager().p();
            SearchHotFragment searchHotFragment = this.f60797g;
            if (searchHotFragment != null && !Intrinsics.c(this.f60796f, searchHotFragment)) {
                p11.p(searchHotFragment);
            }
            SearchSuggestFragment searchSuggestFragment = this.f60798h;
            if (searchSuggestFragment != null && !Intrinsics.c(this.f60796f, searchSuggestFragment)) {
                p11.p(searchSuggestFragment);
            }
            SearchResultFragment searchResultFragment = this.f60799i;
            if (searchResultFragment != null && !Intrinsics.c(this.f60796f, searchResultFragment)) {
                p11.p(searchResultFragment);
            }
            p11.y(fragment);
            p11.l();
            if (Intrinsics.c(fragment, this.f60799i)) {
                i iVar = (i) getMViewBinding();
                if (iVar != null && (editText = iVar.f63144b) != null) {
                    editText.clearFocus();
                    KeyboardUtils.e(editText);
                    return;
                }
                return;
            }
            C0(false);
        }
    }

    private final void G0(boolean z10) {
        AppCompatImageView appCompatImageView;
        ImageView imageView;
        EditText editText;
        EditText editText2;
        EditText editText3;
        TextView textView;
        EditText editText4;
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (editText4 = iVar.f63144b) == null)) {
            editText4.setOnClickListener(new tq.c(this));
        }
        i iVar2 = (i) getMViewBinding();
        if (!(iVar2 == null || (textView = iVar2.f63152j) == null)) {
            textView.setOnClickListener(new tq.d(this));
        }
        i iVar3 = (i) getMViewBinding();
        if (!(iVar3 == null || (editText3 = iVar3.f63144b) == null)) {
            editText3.addTextChangedListener(new e(this));
        }
        i iVar4 = (i) getMViewBinding();
        if (!(iVar4 == null || (editText2 = iVar4.f63144b) == null)) {
            editText2.setOnEditorActionListener(new f(this));
        }
        i iVar5 = (i) getMViewBinding();
        if (!(iVar5 == null || (editText = iVar5.f63144b) == null)) {
            editText.setOnFocusChangeListener(new tq.e(this));
        }
        i iVar6 = (i) getMViewBinding();
        if (!(iVar6 == null || (imageView = iVar6.f63149g) == null)) {
            imageView.setOnClickListener(new tq.f(this));
        }
        i iVar7 = (i) getMViewBinding();
        if (!(iVar7 == null || (appCompatImageView = iVar7.f63146d) == null)) {
            appCompatImageView.setOnClickListener(new g(this));
        }
        if (!z10) {
            C0(true);
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        s0(this, new h(this));
    }

    /* access modifiers changed from: private */
    public static final void H0(SearchSubjectFragment searchSubjectFragment, View view) {
        TextView textView;
        i iVar = (i) searchSubjectFragment.getMViewBinding();
        if (iVar != null && (textView = iVar.f63152j) != null) {
            jg.c.k(textView);
        }
    }

    /* access modifiers changed from: private */
    public static final void I0(SearchSubjectFragment searchSubjectFragment, View view) {
        searchSubjectFragment.E0("input");
    }

    /* access modifiers changed from: private */
    public static final void J0(SearchSubjectFragment searchSubjectFragment, View view, boolean z10) {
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
            if (searchSubjectFragment.f60796f instanceof SearchResultFragment) {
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
                    searchSubjectFragment.P0(str);
                    return;
                }
                searchSubjectFragment.F0(searchSubjectFragment.f60797g);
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
    public static final void K0(SearchSubjectFragment searchSubjectFragment, View view) {
        EditText editText;
        i iVar = (i) searchSubjectFragment.getMViewBinding();
        if (iVar != null && (editText = iVar.f63144b) != null) {
            editText.setText("");
        }
    }

    /* access modifiers changed from: private */
    public static final void L0(SearchSubjectFragment searchSubjectFragment, View view) {
        searchSubjectFragment.x0();
    }

    /* access modifiers changed from: private */
    public static final boolean M0(SearchSubjectFragment searchSubjectFragment) {
        return searchSubjectFragment.B0();
    }

    /* access modifiers changed from: private */
    public final void O0(String str) {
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
    public final void P0(String str) {
        SearchSuggestFragment searchSuggestFragment;
        if (str.length() == 0) {
            F0(this.f60797g);
        } else if (!m.f34545a.e()) {
            SearchManagerActivity.f48637m.a("showLinkageSearchFragment --> currently no network does not use linkage");
        } else {
            if (!TextUtils.isEmpty(str) && (searchSuggestFragment = this.f60798h) != null) {
                searchSuggestFragment.n0(str);
            }
            F0(this.f60798h);
        }
    }

    private final void r0() {
        if (this.f60797g == null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            w p11 = childFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            SearchHotFragment a11 = SearchHotFragment.Companion.a(this.f60793c);
            p11.b(R$id.search_fragment_container, a11);
            this.f60797g = a11;
            p11.j();
        }
    }

    private final u s0(androidx.lifecycle.u uVar, Function0 function0) {
        b bVar = new b(function0, this);
        requireActivity().getOnBackPressedDispatcher().i(uVar, bVar);
        return bVar;
    }

    private final void t0() {
        if (this.f60798h == null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            w p11 = childFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            SearchSuggestFragment a11 = SearchSuggestFragment.f60946g.a();
            p11.b(R$id.search_fragment_container, a11);
            this.f60798h = a11;
            p11.j();
            SearchSuggestFragment searchSuggestFragment = this.f60798h;
            if (searchSuggestFragment != null) {
                searchSuggestFragment.o0(new c(this));
            }
        }
    }

    private final void u0() {
        if (this.f60799i == null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            w p11 = childFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            SearchResultFragment searchResultFragment = new SearchResultFragment();
            p11.b(R$id.search_fragment_container, searchResultFragment);
            this.f60799i = searchResultFragment;
            p11.l();
        }
    }

    private final void x0() {
        EditText editText;
        Fragment fragment = this.f60796f;
        if (fragment instanceof SearchHotFragment) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else if (!this.f60801k || (fragment instanceof SearchSuggestFragment)) {
            this.f60801k = false;
            i iVar = (i) getMViewBinding();
            if (iVar != null && (editText = iVar.f63144b) != null) {
                editText.setText("");
            }
        } else if (fragment instanceof SearchResultFragment) {
            F0(this.f60798h);
        }
    }

    private final void y0() {
        String str;
        i iVar;
        EditText editText;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("hot_search_word");
        } else {
            str = null;
        }
        this.f60793c = str;
        if (str != null && str.length() > 0 && (iVar = (i) getMViewBinding()) != null && (editText = iVar.f63144b) != null) {
            editText.setHint(this.f60793c);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit z0(SearchSubjectFragment searchSubjectFragment, String str) {
        String str2;
        EditText editText;
        Class<SearchSubjectFragment> cls = SearchSubjectFragment.class;
        if (TextUtils.isEmpty(str)) {
            i iVar = (i) searchSubjectFragment.getMViewBinding();
            if (!(iVar == null || (editText = iVar.f63144b) == null)) {
                editText.postDelayed(new tq.i(searchSubjectFragment), 500);
            }
            com.transsion.search.speech.f fVar = com.transsion.search.speech.f.f61018a;
            String simpleName = cls.getSimpleName();
            fVar.b(simpleName + " --> mViewBinding?.sRView?.setCallback{} --> onResult = " + str + " --> 拉起键盘");
        } else {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            searchSubjectFragment.O0(str2);
            searchSubjectFragment.E0("voice");
            com.transsion.search.speech.f fVar2 = com.transsion.search.speech.f.f61018a;
            String simpleName2 = cls.getSimpleName();
            fVar2.b(simpleName2 + " --> mViewBinding?.sRView?.setCallback{} --> onResult = " + str + " --> 隐藏键盘");
        }
        return Unit.f74408a;
    }

    public final void E0(String str) {
        i iVar;
        EditText editText;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
        }
        if (this.f60792b.length() == 0 && (iVar = (i) getMViewBinding()) != null && (editText = iVar.f63144b) != null && Intrinsics.c(editText.getHint(), this.f60793c)) {
            this.f60792b = String.valueOf(this.f60793c);
            this.f60800j = true;
            editText.setText(String.valueOf(this.f60793c));
            editText.setSelection(editText.getText().length());
            str = "hint";
        }
        if (this.f60792b.length() == 0) {
            com.tn.lib.widget.toast.core.h hVar = com.tn.lib.widget.toast.core.h.f33286a;
            hVar.e(16);
            hVar.l(getString(com.transsion.search.R$string.tips_movie));
            return;
        }
        SearchHotFragment searchHotFragment = this.f60797g;
        if (searchHotFragment != null) {
            searchHotFragment.addHistoryWord(this.f60792b);
        }
        SearchResultFragment searchResultFragment = this.f60799i;
        if (searchResultFragment != null) {
            searchResultFragment.v0(this.f60792b, str);
        }
        F0(this.f60799i);
    }

    public final void N0() {
        int i11;
        String str;
        EditText editText;
        c.a aVar = qq.c.f63025a;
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
                int i12 = this.f60794d;
                this.f60794d = i12 + 1;
                str = (String) CollectionsKt.l0(a13, i12 % i11);
            } else {
                str = null;
            }
            if (!(str == null || str.length() == 0)) {
                this.f60793c = str;
            }
            i iVar = (i) getMViewBinding();
            if (iVar != null && (editText = iVar.f63144b) != null) {
                editText.setHint(this.f60793c);
            }
        }
    }

    public void initData(View view, Bundle bundle) {
        String str;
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
        boolean z11 = false;
        if (arguments2 != null) {
            z10 = arguments2.getBoolean("back_exit");
        } else {
            z10 = false;
        }
        this.f60795e = z10;
        if (str.length() > 0) {
            z11 = true;
        }
        G0(z11);
        if (str.length() > 0) {
            this.f60792b = str;
            i iVar = (i) getMViewBinding();
            if (!(iVar == null || (editText = iVar.f63144b) == null)) {
                editText.setText(this.f60792b);
            }
            i iVar2 = (i) getMViewBinding();
            if (!(iVar2 == null || (imageView = iVar2.f63149g) == null)) {
                jg.c.k(imageView);
            }
            E0("deeplink");
        }
    }

    public void initView(View view, Bundle bundle) {
        SpeechRecognizerView speechRecognizerView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        BaseSearchMainFragment.Companion.b();
        y0();
        setNetListener(new d(this));
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (speechRecognizerView = iVar.f63148f) == null)) {
            speechRecognizerView.setCallback(new tq.a(this));
        }
        r0();
        t0();
        u0();
        F0(this.f60797g);
    }

    public void onDestroy() {
        super.onDestroy();
        this.f60796f = null;
        this.f60797g = null;
        this.f60798h = null;
        this.f60799i = null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f60796f = null;
        this.f60797g = null;
        this.f60798h = null;
        this.f60799i = null;
        setNetListener((n) null);
        setMViewBinding(null);
    }

    public final void v0(String str, String str2, Function1 function1) {
        EditText editText;
        int i11;
        Intrinsics.h(str, "keyWord");
        Intrinsics.h(function1, "callback");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            KeyboardUtils.d(activity);
        }
        this.f60792b = str;
        this.f60800j = true;
        i iVar = (i) getMViewBinding();
        if (!(iVar == null || (editText = iVar.f63144b) == null)) {
            editText.setText(this.f60792b);
            try {
                Result.Companion companion = Result.Companion;
                Editable text = editText.getText();
                if (text != null) {
                    i11 = RangesKt.i(text.length(), this.f60792b.length());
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
        this.f60791a = 1;
        E0(str2);
        SearchManager.f33514f.a().g(this.f60792b);
        function1.invoke(str);
    }

    /* renamed from: w0 */
    public i getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        i c11 = i.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void lazyLoadData() {
    }

    /* compiled from: source */
    public static final class e implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchSubjectFragment f60806a;

        e(SearchSubjectFragment searchSubjectFragment) {
            this.f60806a = searchSubjectFragment;
        }

        public void afterTextChanged(Editable editable) {
            if (this.f60806a.f60800j) {
                this.f60806a.f60800j = false;
                return;
            }
            this.f60806a.f60792b = String.valueOf(editable);
            SearchSubjectFragment searchSubjectFragment = this.f60806a;
            searchSubjectFragment.P0(searchSubjectFragment.f60792b);
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            TextView textView;
            i iVar = (i) this.f60806a.getMViewBinding();
            if (iVar != null && (textView = iVar.f63152j) != null) {
                jg.c.k(textView);
            }
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
