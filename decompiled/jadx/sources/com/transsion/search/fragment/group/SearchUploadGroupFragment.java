package com.transsion.search.fragment.group;

import android.annotation.SuppressLint;
import android.content.Context;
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
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.KeyboardUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baseui.R$color;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.publish.api.GroupBean;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search.SearchManager;
import com.transsion.search.bean.Pager;
import com.transsion.search.bean.PagerEntity;
import com.transsion.search.bean.SearchGroupEntity;
import com.transsion.search.bean.SearchSubject;
import com.transsion.search.bean.SearchWorkEntity;
import com.transsion.search.dialog.CheckTipsDialog;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import nh.m;
import nh.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 R2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001SB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J5\u0010\u001d\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J!\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\u0005J\u0017\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b/\u0010.J\u0011\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b1\u00102R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00170>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010F\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010ER\u0016\u0010G\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010ER\u0016\u0010H\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010J\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020L8BX\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P¨\u0006T"}, d2 = {"Lcom/transsion/search/fragment/group/SearchUploadGroupFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lrq/d;", "Lcom/tn/lib/widget/dialog/TRDialogListener;", "<init>", "()V", "", "clear", "", "resetContent", "(Z)V", "postFinsh", "Lcom/transsion/publish/api/GroupBean;", "groupBean", "postGroup", "(Lcom/transsion/publish/api/GroupBean;)V", "searchJob", "initViewModel", "Landroid/view/View;", "emptyView", "()Landroid/view/View;", "clearTipsDialog", "showCheckDialog", "", "group_id", "subject_id", "opt", "", "position", "reportClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Landroid/view/LayoutInflater;", "inflater", "getViewBinding", "(Landroid/view/LayoutInflater;)Lrq/d;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initView", "lazyLoadData", "onDestroyView", "Lcom/tn/lib/widget/dialog/TRDialog;", "dialog", "onLeftButtonClick", "(Lcom/tn/lib/widget/dialog/TRDialog;)V", "onRightButtonClick", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "isRefreshing", "Z", "Lcom/transsion/search/fragment/group/adapter/a;", "mSearchGroupAdapter", "Lcom/transsion/search/fragment/group/adapter/a;", "Lcom/transsion/search/fragment/group/adapter/b;", "mSearchKeywordAdapter", "Lcom/transsion/search/fragment/group/adapter/b;", "Lcom/transsion/search/adapter/b;", "mSearchWorkAdapter", "Lcom/transsion/search/adapter/b;", "", "mHistoryList", "Ljava/util/List;", "Lcom/transsion/search/viewmodel/SearchViewModel;", "mSearchViewModel", "Lcom/transsion/search/viewmodel/SearchViewModel;", "mType", "I", "page", "perPage", "mKeyword", "Ljava/lang/String;", "selectGroup", "Lcom/transsion/publish/api/GroupBean;", "Lcom/transsion/search/dialog/CheckTipsDialog;", "mCheckTipsDialog$delegate", "Lkotlin/Lazy;", "getMCheckTipsDialog", "()Lcom/transsion/search/dialog/CheckTipsDialog;", "mCheckTipsDialog", "Companion", "a", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchUploadGroupFragment extends BaseFragment<rq.d> implements TRDialogListener {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    private boolean isRefreshing;
    private final Lazy mCheckTipsDialog$delegate = LazyKt.b(new e());
    /* access modifiers changed from: private */
    public List<String> mHistoryList = new ArrayList();
    /* access modifiers changed from: private */
    public String mKeyword = "";
    /* access modifiers changed from: private */
    public com.transsion.search.fragment.group.adapter.a mSearchGroupAdapter;
    /* access modifiers changed from: private */
    public com.transsion.search.fragment.group.adapter.b mSearchKeywordAdapter;
    /* access modifiers changed from: private */
    public SearchViewModel mSearchViewModel;
    /* access modifiers changed from: private */
    public com.transsion.search.adapter.b mSearchWorkAdapter;
    private int mType;
    private int page = 1;
    private int perPage = 10;
    /* access modifiers changed from: private */
    public GroupBean selectGroup;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SearchUploadGroupFragment a(int i11) {
            SearchUploadGroupFragment searchUploadGroupFragment = new SearchUploadGroupFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(NativeComponentConstants.KEY_COMPONENT_TYPE, i11);
            searchUploadGroupFragment.setArguments(bundle);
            return searchUploadGroupFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchUploadGroupFragment f60808a;

        b(SearchUploadGroupFragment searchUploadGroupFragment) {
            this.f60808a = searchUploadGroupFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            r6.f h02;
            List<Object> data;
            r6.f h03;
            List<Object> data2;
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            com.transsion.search.adapter.b access$getMSearchWorkAdapter$p = this.f60808a.mSearchWorkAdapter;
            if (access$getMSearchWorkAdapter$p == null || (data2 = access$getMSearchWorkAdapter$p.getData()) == null || !data2.isEmpty()) {
                com.transsion.search.adapter.b access$getMSearchWorkAdapter$p2 = this.f60808a.mSearchWorkAdapter;
                if (!(access$getMSearchWorkAdapter$p2 == null || (h03 = access$getMSearchWorkAdapter$p2.h0()) == null)) {
                    h03.w();
                }
            } else {
                this.f60808a.searchJob();
            }
            com.transsion.search.fragment.group.adapter.a access$getMSearchGroupAdapter$p = this.f60808a.mSearchGroupAdapter;
            if (access$getMSearchGroupAdapter$p == null || (data = access$getMSearchGroupAdapter$p.getData()) == null || !data.isEmpty()) {
                com.transsion.search.fragment.group.adapter.a access$getMSearchGroupAdapter$p2 = this.f60808a.mSearchGroupAdapter;
                if (access$getMSearchGroupAdapter$p2 != null && (h02 = access$getMSearchGroupAdapter$p2.h0()) != null) {
                    h02.w();
                    return;
                }
                return;
            }
            this.f60808a.searchJob();
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    public static final class c implements TextView.OnEditorActionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchUploadGroupFragment f60809a;

        c(SearchUploadGroupFragment searchUploadGroupFragment) {
            this.f60809a = searchUploadGroupFragment;
        }

        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            CharSequence charSequence;
            if (i11 != 0 && i11 != 3) {
                return false;
            }
            SearchUploadGroupFragment searchUploadGroupFragment = this.f60809a;
            if (textView != null) {
                charSequence = textView.getText();
            } else {
                charSequence = null;
            }
            searchUploadGroupFragment.mKeyword = String.valueOf(charSequence);
            this.f60809a.searchJob();
            return true;
        }
    }

    /* compiled from: source */
    public static final class e extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchUploadGroupFragment f60811a;

        e(SearchUploadGroupFragment searchUploadGroupFragment) {
            this.f60811a = searchUploadGroupFragment;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            FragmentActivity activity;
            rq.d dVar;
            EditText editText;
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            if (i11 == 1 && (activity = this.f60811a.getActivity()) != null) {
                SearchUploadGroupFragment searchUploadGroupFragment = this.f60811a;
                if (KeyboardUtils.g(activity) && (dVar = (rq.d) searchUploadGroupFragment.getMViewBinding()) != null && (editText = dVar.f63112b) != null) {
                    KeyboardUtils.e(editText);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class f implements com.transsion.search.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchUploadGroupFragment f60812a;

        f(SearchUploadGroupFragment searchUploadGroupFragment) {
            this.f60812a = searchUploadGroupFragment;
        }

        /* access modifiers changed from: private */
        public static final void c(List list, SearchUploadGroupFragment searchUploadGroupFragment) {
            RelativeLayout relativeLayout;
            Collection collection = list;
            if (!collection.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(collection);
                CollectionsKt.Y(arrayList);
                searchUploadGroupFragment.mHistoryList = arrayList;
                com.transsion.search.fragment.group.adapter.b access$getMSearchKeywordAdapter$p = searchUploadGroupFragment.mSearchKeywordAdapter;
                if (access$getMSearchKeywordAdapter$p != null) {
                    access$getMSearchKeywordAdapter$p.q1(arrayList);
                    return;
                }
                return;
            }
            rq.d dVar = (rq.d) searchUploadGroupFragment.getMViewBinding();
            if (dVar != null && (relativeLayout = dVar.f63117g) != null) {
                relativeLayout.setVisibility(8);
            }
        }

        public void a(List list) {
            Intrinsics.h(list, "list");
            FragmentActivity activity = this.f60812a.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new s(list, this.f60812a));
            }
        }
    }

    /* compiled from: source */
    static final class h implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60814a;

        h(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60814a = function1;
        }

        public final Function a() {
            return this.f60814a;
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
            this.f60814a.invoke(obj);
        }
    }

    private final void clearTipsDialog() {
        try {
            TRDialog.a aVar = new TRDialog.a();
            String string = getString(R$string.search_clear_title);
            Intrinsics.g(string, "getString(...)");
            TRDialog.a k11 = aVar.k(string);
            String string2 = getString(R$string.search_clear_des);
            Intrinsics.g(string2, "getString(...)");
            TRDialog.a g11 = k11.g(string2);
            String string3 = getString(R$string.search_clear_cancel);
            Intrinsics.g(string3, "getString(...)");
            TRDialog.a e11 = g11.e(string3);
            String string4 = getString(R$string.search_clear_clear);
            Intrinsics.g(string4, "getString(...)");
            e11.j(string4).h(R$drawable.btn_bg_dialog_edit_selector).c(R$drawable.btn_bg_dialog_edit_selector).i(com.blankj.utilcode.util.h.a(R$color.base_color_black)).f(this).a().d0(this, "clear_tips");
        } catch (Exception unused) {
        }
    }

    private final View emptyView() {
        EditText editText;
        Editable editable = null;
        View inflate = getLayoutInflater().inflate(R$layout.view_search_manager_empty, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R$id.tv_empty_tips);
        ImageView imageView = (ImageView) inflate.findViewById(R$id.iv_tips);
        AppCompatTextView appCompatTextView = (AppCompatTextView) inflate.findViewById(R$id.tv_retry);
        if (m.f34545a.e()) {
            rq.d dVar = (rq.d) getMViewBinding();
            if (!(dVar == null || (editText = dVar.f63112b) == null)) {
                editable = editText.getText();
            }
            String valueOf = String.valueOf(editable);
            String string = getString(R$string.user_works_empty);
            textView.setText(string + " \"" + valueOf + "\"");
            appCompatTextView.setVisibility(8);
            imageView.setImageResource(R$mipmap.ic_no_content);
        } else {
            textView.setText(com.transsion.baseui.R$string.base_net_err);
            imageView.setImageResource(R$mipmap.ic_no_network);
            appCompatTextView.setVisibility(0);
            appCompatTextView.setOnClickListener(new d(this));
        }
        Intrinsics.e(inflate);
        return inflate;
    }

    /* access modifiers changed from: private */
    public static final void emptyView$lambda$29(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        searchUploadGroupFragment.searchJob();
    }

    private final CheckTipsDialog getMCheckTipsDialog() {
        return (CheckTipsDialog) this.mCheckTipsDialog$delegate.getValue();
    }

    @SuppressLint({"InflateParams"})
    private final void initViewModel() {
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        SearchViewModel searchViewModel = (SearchViewModel) new v0((y0) requireActivity).a(SearchViewModel.class);
        searchViewModel.o().j(getViewLifecycleOwner(), new h(new f(this)));
        searchViewModel.q().j(getViewLifecycleOwner(), new h(new g(this)));
        searchViewModel.m().j(getViewLifecycleOwner(), new h(new h(this)));
        this.mSearchViewModel = searchViewModel;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$28$lambda$24(SearchUploadGroupFragment searchUploadGroupFragment, SearchGroupEntity searchGroupEntity) {
        List<GroupBean> list;
        boolean z10;
        int i11;
        int i12;
        List<Object> data;
        RecyclerView recyclerView;
        RelativeLayout relativeLayout;
        RecyclerView recyclerView2;
        ProgressBar progressBar;
        PagerEntity pager;
        PagerEntity pager2;
        String nextPage;
        Integer v11;
        PagerEntity pager3;
        RecyclerView.Adapter adapter = null;
        if (searchGroupEntity != null) {
            list = searchGroupEntity.getItems();
        } else {
            list = null;
        }
        if (searchGroupEntity == null || (pager3 = searchGroupEntity.getPager()) == null) {
            z10 = false;
        } else {
            z10 = pager3.getHasMore();
        }
        if (searchGroupEntity == null || (pager2 = searchGroupEntity.getPager()) == null || (nextPage = pager2.getNextPage()) == null || (v11 = StringsKt.v(nextPage)) == null) {
            i11 = 1;
        } else {
            i11 = v11.intValue();
        }
        searchUploadGroupFragment.page = i11;
        if (searchGroupEntity == null || (pager = searchGroupEntity.getPager()) == null) {
            i12 = 10;
        } else {
            i12 = pager.getPerPage();
        }
        searchUploadGroupFragment.perPage = i12;
        rq.d dVar = (rq.d) searchUploadGroupFragment.getMViewBinding();
        if (!(dVar == null || (progressBar = dVar.f63116f) == null)) {
            jg.c.g(progressBar);
        }
        com.transsion.search.fragment.group.adapter.a aVar = searchUploadGroupFragment.mSearchGroupAdapter;
        if (aVar != null) {
            aVar.h0().s();
            Collection collection = list;
            if (collection == null || collection.isEmpty()) {
                com.transsion.search.fragment.group.adapter.a aVar2 = searchUploadGroupFragment.mSearchGroupAdapter;
                if (aVar2 != null) {
                    aVar2.q1(new ArrayList());
                }
                aVar.Y0(searchUploadGroupFragment.emptyView());
                aVar.z1(true);
            }
            rq.d dVar2 = (rq.d) searchUploadGroupFragment.getMViewBinding();
            if (!(dVar2 == null || (recyclerView2 = dVar2.f63118h) == null)) {
                adapter = recyclerView2.getAdapter();
            }
            if (adapter instanceof com.transsion.search.fragment.group.adapter.b) {
                rq.d dVar3 = (rq.d) searchUploadGroupFragment.getMViewBinding();
                if (!(dVar3 == null || (relativeLayout = dVar3.f63117g) == null)) {
                    relativeLayout.setVisibility(8);
                }
                rq.d dVar4 = (rq.d) searchUploadGroupFragment.getMViewBinding();
                if (!(dVar4 == null || (recyclerView = dVar4.f63118h) == null)) {
                    recyclerView.setAdapter(searchUploadGroupFragment.mSearchGroupAdapter);
                }
            }
            if (collection != null && !collection.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object next : list) {
                    GroupBean groupBean = (GroupBean) next;
                    com.transsion.search.fragment.group.adapter.a aVar3 = searchUploadGroupFragment.mSearchGroupAdapter;
                    if (!(aVar3 == null || (data = aVar3.getData()) == null || data.contains(groupBean))) {
                        arrayList.add(next);
                    }
                }
                if (arrayList.isEmpty()) {
                    aVar.h0().t(false);
                } else if (searchUploadGroupFragment.isRefreshing) {
                    searchUploadGroupFragment.isRefreshing = false;
                    com.transsion.search.fragment.group.adapter.a aVar4 = searchUploadGroupFragment.mSearchGroupAdapter;
                    if (aVar4 != null) {
                        aVar4.n1(arrayList);
                    }
                } else {
                    com.transsion.search.fragment.group.adapter.a aVar5 = searchUploadGroupFragment.mSearchGroupAdapter;
                    if (aVar5 != null) {
                        aVar5.q(arrayList);
                    }
                }
            }
            if (!z10) {
                aVar.h0().t(false);
            }
            if (searchGroupEntity == null) {
                aVar.h0().v();
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$28$lambda$26(SearchUploadGroupFragment searchUploadGroupFragment, SearchWorkEntity searchWorkEntity) {
        List<SearchSubject> list;
        boolean z10;
        int i11;
        int i12;
        Boolean bool;
        HashMap g11;
        RecyclerView recyclerView;
        RelativeLayout relativeLayout;
        RecyclerView recyclerView2;
        Pager pager;
        List<Object> data;
        ProgressBar progressBar;
        Pager pager2;
        Pager pager3;
        Pager pager4;
        RecyclerView.Adapter adapter = null;
        if (searchWorkEntity != null) {
            list = searchWorkEntity.getItems();
        } else {
            list = null;
        }
        if (searchWorkEntity == null || (pager4 = searchWorkEntity.getPager()) == null) {
            z10 = false;
        } else {
            z10 = pager4.getHasMore();
        }
        if (searchWorkEntity == null || (pager3 = searchWorkEntity.getPager()) == null) {
            i11 = 1;
        } else {
            i11 = pager3.getNextPage();
        }
        searchUploadGroupFragment.page = i11;
        if (searchWorkEntity == null || (pager2 = searchWorkEntity.getPager()) == null) {
            i12 = 10;
        } else {
            i12 = pager2.getPerPage();
        }
        searchUploadGroupFragment.perPage = i12;
        rq.d dVar = (rq.d) searchUploadGroupFragment.getMViewBinding();
        if (!(dVar == null || (progressBar = dVar.f63116f) == null)) {
            jg.c.g(progressBar);
        }
        com.transsion.search.adapter.b bVar = searchUploadGroupFragment.mSearchWorkAdapter;
        if (bVar != null) {
            bVar.h0().s();
            com.transsion.search.adapter.b bVar2 = searchUploadGroupFragment.mSearchWorkAdapter;
            if (bVar2 == null || (data = bVar2.getData()) == null) {
                bool = null;
            } else {
                bool = Boolean.valueOf(data.isEmpty());
            }
            Collection collection = list;
            if ((collection == null || collection.isEmpty()) && Intrinsics.c(bool, Boolean.TRUE) && (searchUploadGroupFragment.page == 1 || !(searchWorkEntity == null || (pager = searchWorkEntity.getPager()) == null || pager.getPage() != 1))) {
                com.transsion.search.adapter.b bVar3 = searchUploadGroupFragment.mSearchWorkAdapter;
                if (bVar3 != null) {
                    bVar3.q1(new ArrayList());
                }
                bVar.Y0(searchUploadGroupFragment.emptyView());
                bVar.z1(true);
            }
            rq.d dVar2 = (rq.d) searchUploadGroupFragment.getMViewBinding();
            if (!(dVar2 == null || (recyclerView2 = dVar2.f63118h) == null)) {
                adapter = recyclerView2.getAdapter();
            }
            if (adapter instanceof com.transsion.search.fragment.group.adapter.b) {
                rq.d dVar3 = (rq.d) searchUploadGroupFragment.getMViewBinding();
                if (!(dVar3 == null || (relativeLayout = dVar3.f63117g) == null)) {
                    relativeLayout.setVisibility(8);
                }
                rq.d dVar4 = (rq.d) searchUploadGroupFragment.getMViewBinding();
                if (!(dVar4 == null || (recyclerView = dVar4.f63118h) == null)) {
                    recyclerView.setAdapter(searchUploadGroupFragment.mSearchWorkAdapter);
                }
            }
            if (collection == null || collection.isEmpty()) {
                bVar.h0().t(false);
            } else {
                if (searchUploadGroupFragment.isRefreshing) {
                    searchUploadGroupFragment.isRefreshing = false;
                    com.transsion.search.adapter.b bVar4 = searchUploadGroupFragment.mSearchWorkAdapter;
                    if (bVar4 != null) {
                        bVar4.n1(collection);
                    }
                } else {
                    com.transsion.search.adapter.b bVar5 = searchUploadGroupFragment.mSearchWorkAdapter;
                    if (bVar5 != null) {
                        bVar5.q(collection);
                    }
                }
                hj.b logViewConfig = searchUploadGroupFragment.getLogViewConfig();
                if (logViewConfig != null) {
                    logViewConfig.k(true);
                }
                hj.b logViewConfig2 = searchUploadGroupFragment.getLogViewConfig();
                if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
                    g11.put(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(searchUploadGroupFragment.mType));
                }
            }
            if (!z10) {
                bVar.h0().t(false);
            }
            if (searchWorkEntity == null) {
                bVar.h0().v();
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$28$lambda$27(SearchUploadGroupFragment searchUploadGroupFragment, String str) {
        if (TextUtils.isEmpty(str)) {
            return Unit.f74408a;
        }
        if (searchUploadGroupFragment.selectGroup == null) {
            return Unit.f74408a;
        }
        searchUploadGroupFragment.postFinsh();
        searchUploadGroupFragment.postGroup(searchUploadGroupFragment.selectGroup);
        FragmentActivity activity = searchUploadGroupFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final CheckTipsDialog mCheckTipsDialog_delegate$lambda$0() {
        return CheckTipsDialog.f60785g.a();
    }

    /* access modifiers changed from: private */
    public static final void onViewCreated$lambda$10$lambda$7(SearchUploadGroupFragment searchUploadGroupFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            SearchViewModel searchViewModel = searchUploadGroupFragment.mSearchViewModel;
            if (searchViewModel != null) {
                searchViewModel.C(searchUploadGroupFragment.page, searchUploadGroupFragment.perPage, searchUploadGroupFragment.mKeyword);
                return;
            }
            return;
        }
        uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
        rq.d dVar = (rq.d) searchUploadGroupFragment.getMViewBinding();
        if (dVar != null && (recyclerView = dVar.f63118h) != null) {
            recyclerView.postDelayed(new a(searchUploadGroupFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void onViewCreated$lambda$10$lambda$7$lambda$6(SearchUploadGroupFragment searchUploadGroupFragment) {
        r6.f h02;
        com.transsion.search.adapter.b bVar = searchUploadGroupFragment.mSearchWorkAdapter;
        if (bVar != null && (h02 = bVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void onViewCreated$lambda$10$lambda$9(SearchUploadGroupFragment searchUploadGroupFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        List<Object> data;
        GroupBean groupBean;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        com.transsion.search.fragment.group.adapter.a aVar = searchUploadGroupFragment.mSearchGroupAdapter;
        if (aVar != null && (data = aVar.getData()) != null && (groupBean = (GroupBean) data.get(i11)) != null) {
            searchUploadGroupFragment.selectGroup = groupBean;
            searchUploadGroupFragment.reportClick(groupBean.getGroupId(), "", groupBean.getOps(), i11);
            searchUploadGroupFragment.postFinsh();
            searchUploadGroupFragment.postGroup(searchUploadGroupFragment.selectGroup);
            FragmentActivity activity = searchUploadGroupFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void onViewCreated$lambda$11(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        searchUploadGroupFragment.clearTipsDialog();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x006c, code lost:
        if (r2 != 3) goto L_0x007a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void onViewCreated$lambda$14(com.transsion.search.fragment.group.SearchUploadGroupFragment r1, com.chad.library.adapter.base.BaseQuickAdapter r2, android.view.View r3, int r4) {
        /*
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.Intrinsics.h(r2, r0)
            java.lang.String r2 = "view"
            kotlin.jvm.internal.Intrinsics.h(r3, r2)
            int r2 = r3.getId()
            int r3 = com.transsion.search.R$id.tv_keyword
            if (r2 != r3) goto L_0x0085
            androidx.fragment.app.FragmentActivity r2 = r1.getActivity()
            if (r2 == 0) goto L_0x001b
            com.blankj.utilcode.util.KeyboardUtils.d(r2)
        L_0x001b:
            com.transsion.search.fragment.group.adapter.b r2 = r1.mSearchKeywordAdapter
            if (r2 == 0) goto L_0x0026
            java.lang.Object r2 = r2.getItem(r4)
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x0027
        L_0x0026:
            r2 = 0
        L_0x0027:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.mKeyword = r2
            g4.a r2 = r1.getMViewBinding()
            rq.d r2 = (rq.d) r2
            if (r2 == 0) goto L_0x003e
            android.widget.EditText r2 = r2.f63112b
            if (r2 == 0) goto L_0x003e
            java.lang.String r3 = r1.mKeyword
            r2.setText(r3)
        L_0x003e:
            java.lang.String r2 = r1.mKeyword
            int r2 = r2.length()
            g4.a r3 = r1.getMViewBinding()
            rq.d r3 = (rq.d) r3
            if (r3 == 0) goto L_0x0053
            android.widget.EditText r3 = r3.f63112b
            if (r3 == 0) goto L_0x0053
            r3.setSelection(r2)
        L_0x0053:
            g4.a r2 = r1.getMViewBinding()
            rq.d r2 = (rq.d) r2
            if (r2 == 0) goto L_0x0063
            android.widget.ProgressBar r2 = r2.f63116f
            if (r2 == 0) goto L_0x0063
            r3 = 0
            r2.setVisibility(r3)
        L_0x0063:
            int r2 = r1.mType
            r3 = 1
            if (r2 == r3) goto L_0x0075
            r4 = 2
            if (r2 == r4) goto L_0x006f
            r4 = 3
            if (r2 == r4) goto L_0x0075
            goto L_0x007a
        L_0x006f:
            r1.page = r3
            r1.searchJob()
            goto L_0x007a
        L_0x0075:
            r1.page = r3
            r1.searchJob()
        L_0x007a:
            com.transsion.search.SearchManager$a r2 = com.transsion.search.SearchManager.f33514f
            com.transsion.search.SearchManager r2 = r2.a()
            java.lang.String r1 = r1.mKeyword
            r2.g(r1)
        L_0x0085:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.fragment.group.SearchUploadGroupFragment.onViewCreated$lambda$14(com.transsion.search.fragment.group.SearchUploadGroupFragment, com.chad.library.adapter.base.BaseQuickAdapter, android.view.View, int):void");
    }

    /* access modifiers changed from: private */
    public static final void onViewCreated$lambda$15(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        TextView textView;
        rq.d dVar = (rq.d) searchUploadGroupFragment.getMViewBinding();
        if (dVar != null && (textView = dVar.f63120j) != null) {
            jg.c.k(textView);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000f, code lost:
        if (r3 != 3) goto L_0x0067;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void onViewCreated$lambda$16(com.transsion.search.fragment.group.SearchUploadGroupFragment r2, android.view.View r3, boolean r4) {
        /*
            r3.dispatchWindowFocusChanged(r4)
            if (r4 == 0) goto L_0x0067
            int r3 = r2.mType
            r4 = 0
            r0 = 1
            if (r3 == r0) goto L_0x003d
            r1 = 2
            if (r3 == r1) goto L_0x0012
            r1 = 3
            if (r3 == r1) goto L_0x003d
            goto L_0x0067
        L_0x0012:
            com.transsion.search.fragment.group.adapter.a r3 = r2.mSearchGroupAdapter
            if (r3 == 0) goto L_0x0067
            java.util.List r3 = r3.getData()
            if (r3 == 0) goto L_0x0067
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != r0) goto L_0x0067
            g4.a r3 = r2.getMViewBinding()
            rq.d r3 = (rq.d) r3
            if (r3 == 0) goto L_0x0033
            android.widget.RelativeLayout r3 = r3.f63117g
            if (r3 == 0) goto L_0x0033
            r3.setVisibility(r4)
        L_0x0033:
            com.transsion.search.fragment.group.adapter.b r3 = r2.mSearchKeywordAdapter
            if (r3 == 0) goto L_0x0067
            java.util.List<java.lang.String> r4 = r2.mHistoryList
            r3.q1(r4)
            goto L_0x0067
        L_0x003d:
            com.transsion.search.adapter.b r3 = r2.mSearchWorkAdapter
            if (r3 == 0) goto L_0x0067
            java.util.List r3 = r3.getData()
            if (r3 == 0) goto L_0x0067
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != r0) goto L_0x0067
            g4.a r3 = r2.getMViewBinding()
            rq.d r3 = (rq.d) r3
            if (r3 == 0) goto L_0x005e
            android.widget.RelativeLayout r3 = r3.f63117g
            if (r3 == 0) goto L_0x005e
            r3.setVisibility(r4)
        L_0x005e:
            com.transsion.search.fragment.group.adapter.b r3 = r2.mSearchKeywordAdapter
            if (r3 == 0) goto L_0x0067
            java.util.List<java.lang.String> r4 = r2.mHistoryList
            r3.q1(r4)
        L_0x0067:
            java.util.List<java.lang.String> r3 = r2.mHistoryList
            java.lang.String r3 = com.blankj.utilcode.util.o.j(r3)
            hj.b r2 = r2.getLogViewConfig()
            if (r2 == 0) goto L_0x007e
            java.util.HashMap r2 = r2.g()
            if (r2 == 0) goto L_0x007e
            java.lang.String r4 = "keyword"
            r2.put(r4, r3)
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.fragment.group.SearchUploadGroupFragment.onViewCreated$lambda$16(com.transsion.search.fragment.group.SearchUploadGroupFragment, android.view.View, boolean):void");
    }

    /* access modifiers changed from: private */
    public static final void onViewCreated$lambda$17(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        searchUploadGroupFragment.searchJob();
    }

    /* access modifiers changed from: private */
    public static final void onViewCreated$lambda$18(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        searchUploadGroupFragment.resetContent(false);
    }

    /* access modifiers changed from: private */
    public static final void onViewCreated$lambda$19(SearchUploadGroupFragment searchUploadGroupFragment, View view) {
        searchUploadGroupFragment.postFinsh();
        FragmentActivity activity = searchUploadGroupFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void onViewCreated$lambda$5$lambda$2(SearchUploadGroupFragment searchUploadGroupFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            SearchViewModel searchViewModel = searchUploadGroupFragment.mSearchViewModel;
            if (searchViewModel != null) {
                searchViewModel.D(searchUploadGroupFragment.page, searchUploadGroupFragment.perPage, searchUploadGroupFragment.mKeyword);
                return;
            }
            return;
        }
        uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
        rq.d dVar = (rq.d) searchUploadGroupFragment.getMViewBinding();
        if (dVar != null && (recyclerView = dVar.f63118h) != null) {
            recyclerView.postDelayed(new i(searchUploadGroupFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void onViewCreated$lambda$5$lambda$2$lambda$1(SearchUploadGroupFragment searchUploadGroupFragment) {
        r6.f h02;
        com.transsion.search.adapter.b bVar = searchUploadGroupFragment.mSearchWorkAdapter;
        if (bVar != null && (h02 = bVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void onViewCreated$lambda$5$lambda$4(SearchUploadGroupFragment searchUploadGroupFragment, com.transsion.search.adapter.b bVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        List<Object> data;
        SearchSubject searchSubject;
        int i12;
        SearchUploadGroupFragment searchUploadGroupFragment2 = searchUploadGroupFragment;
        int i13 = i11;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        com.transsion.search.adapter.b bVar2 = searchUploadGroupFragment2.mSearchWorkAdapter;
        if (bVar2 != null && (data = bVar2.getData()) != null && (searchSubject = (SearchSubject) data.get(i13)) != null) {
            searchUploadGroupFragment.reportClick("", searchSubject.getSubjectId(), searchSubject.getOps(), i13);
            if (searchUploadGroupFragment2.mType == 3) {
                Integer subjectType = searchSubject.getSubjectType();
                int value = SubjectType.SHORT_TV.getValue();
                if (subjectType != null && subjectType.intValue() == value) {
                    DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
                    Context context = bVar.getContext();
                    Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    DownloadManagerApi.e0(a11, (FragmentActivity) context, "searchpage", "", searchSubject.getOps(), "download_subject", false, searchSubject, (String) null, (Boolean) null, 384, (Object) null);
                    return;
                }
                Navigator c11 = TheRouter.c("/movie/detail");
                Integer subjectType2 = searchSubject.getSubjectType();
                if (subjectType2 != null) {
                    i12 = subjectType2.intValue();
                } else {
                    i12 = SubjectType.MOVIE.getValue();
                }
                Navigator.x(c11.F("subject_type", i12).K("id", searchSubject.getSubjectId()).K("ops", searchSubject.getOps()), searchUploadGroupFragment.requireContext(), (bg.c) null, 2, (Object) null);
                return;
            }
            fp.a aVar = new fp.a();
            aVar.o(3);
            aVar.n(1);
            aVar.s(searchSubject);
            String name = fp.a.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
            FragmentActivity activity = searchUploadGroupFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    private final void postFinsh() {
        pq.a aVar = new pq.a();
        String name = pq.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
    }

    private final void postGroup(GroupBean groupBean) {
        fp.a aVar = new fp.a();
        aVar.o(6);
        aVar.n(1);
        aVar.m(groupBean);
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
    }

    private final void reportClick(String str, String str2, String str3, int i11) {
        HashMap hashMap = new HashMap();
        if (str == null) {
            str = "";
        }
        hashMap.put("group_id", str);
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("subject_id", str2);
        hashMap.put("sequence", String.valueOf(i11));
        if (str3 == null) {
            str3 = "";
        }
        hashMap.put("ops", str3);
        com.transsion.baselib.helper.a.f52514a.f("searchresult", hashMap);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001e, code lost:
        if (r3 != 3) goto L_0x00a2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void resetContent(boolean r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L_0x0015
            g4.a r3 = r2.getMViewBinding()
            rq.d r3 = (rq.d) r3
            java.lang.String r0 = ""
            if (r3 == 0) goto L_0x0013
            android.widget.EditText r3 = r3.f63112b
            if (r3 == 0) goto L_0x0013
            r3.setText(r0)
        L_0x0013:
            r2.mKeyword = r0
        L_0x0015:
            int r3 = r2.mType
            r0 = 1
            if (r3 == r0) goto L_0x0036
            r0 = 2
            if (r3 == r0) goto L_0x0022
            r0 = 3
            if (r3 == r0) goto L_0x0036
            goto L_0x00a2
        L_0x0022:
            com.transsion.search.fragment.group.adapter.a r3 = r2.mSearchGroupAdapter
            if (r3 == 0) goto L_0x002e
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.q1(r0)
        L_0x002e:
            com.transsion.search.adapter.b r3 = r2.mSearchWorkAdapter
            if (r3 == 0) goto L_0x00a2
            r3.H0()
            goto L_0x00a2
        L_0x0036:
            com.transsion.search.adapter.b r3 = r2.mSearchWorkAdapter
            if (r3 == 0) goto L_0x0042
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.q1(r0)
        L_0x0042:
            com.transsion.search.adapter.b r3 = r2.mSearchWorkAdapter
            if (r3 == 0) goto L_0x0049
            r3.H0()
        L_0x0049:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.transsion.search.SearchManager$a r0 = com.transsion.search.SearchManager.f33514f
            com.transsion.search.SearchManager r0 = r0.a()
            java.util.List r0 = r0.l()
            java.util.Collection r0 = (java.util.Collection) r0
            r3.addAll(r0)
            kotlin.collections.CollectionsKt.Y(r3)
            r2.mHistoryList = r3
            com.transsion.search.fragment.group.adapter.b r0 = r2.mSearchKeywordAdapter
            if (r0 == 0) goto L_0x0069
            r0.q1(r3)
        L_0x0069:
            g4.a r0 = r2.getMViewBinding()
            rq.d r0 = (rq.d) r0
            if (r0 == 0) goto L_0x007a
            androidx.recyclerview.widget.RecyclerView r0 = r0.f63118h
            if (r0 == 0) goto L_0x007a
            com.transsion.search.fragment.group.adapter.b r1 = r2.mSearchKeywordAdapter
            r0.setAdapter(r1)
        L_0x007a:
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x0091
            g4.a r3 = r2.getMViewBinding()
            rq.d r3 = (rq.d) r3
            if (r3 == 0) goto L_0x00a2
            android.widget.RelativeLayout r3 = r3.f63117g
            if (r3 == 0) goto L_0x00a2
            r0 = 0
            r3.setVisibility(r0)
            goto L_0x00a2
        L_0x0091:
            g4.a r3 = r2.getMViewBinding()
            rq.d r3 = (rq.d) r3
            if (r3 == 0) goto L_0x00a2
            android.widget.RelativeLayout r3 = r3.f63117g
            if (r3 == 0) goto L_0x00a2
            r0 = 8
            r3.setVisibility(r0)
        L_0x00a2:
            g4.a r3 = r2.getMViewBinding()
            rq.d r3 = (rq.d) r3
            if (r3 == 0) goto L_0x00b1
            android.widget.EditText r3 = r3.f63112b
            if (r3 == 0) goto L_0x00b1
            com.blankj.utilcode.util.KeyboardUtils.i(r3)
        L_0x00b1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.fragment.group.SearchUploadGroupFragment.resetContent(boolean):void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00b3, code lost:
        if (r2 != 3) goto L_0x00d1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void searchJob() {
        /*
            r4 = this;
            java.lang.String r0 = r4.mKeyword
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 2
            if (r0 == 0) goto L_0x002d
            int r0 = r4.mType
            r2 = 16
            if (r0 != r1) goto L_0x001e
            com.tn.lib.widget.toast.core.h r0 = com.tn.lib.widget.toast.core.h.f33286a
            r0.e(r2)
            int r1 = com.transsion.search.R$string.tips_room
            java.lang.String r1 = r4.getString(r1)
            r0.l(r1)
            goto L_0x002c
        L_0x001e:
            com.tn.lib.widget.toast.core.h r0 = com.tn.lib.widget.toast.core.h.f33286a
            r0.e(r2)
            int r1 = com.transsion.search.R$string.tips_movie
            java.lang.String r1 = r4.getString(r1)
            r0.l(r1)
        L_0x002c:
            return
        L_0x002d:
            r0 = 1
            r4.isRefreshing = r0
            com.transsion.search.SearchManager$a r2 = com.transsion.search.SearchManager.f33514f
            com.transsion.search.SearchManager r2 = r2.a()
            java.lang.String r3 = r4.mKeyword
            r2.g(r3)
            g4.a r2 = r4.getMViewBinding()
            rq.d r2 = (rq.d) r2
            if (r2 == 0) goto L_0x0046
            android.widget.EditText r2 = r2.f63112b
            goto L_0x0047
        L_0x0046:
            r2 = 0
        L_0x0047:
            kotlin.jvm.internal.Intrinsics.e(r2)
            com.blankj.utilcode.util.KeyboardUtils.e(r2)
            nh.m r2 = nh.m.f34545a
            boolean r2 = r2.e()
            r3 = 3
            if (r2 != 0) goto L_0x008f
            int r2 = r4.mType
            if (r2 == r0) goto L_0x0077
            if (r2 == r1) goto L_0x005f
            if (r2 == r3) goto L_0x0077
            goto L_0x008e
        L_0x005f:
            com.transsion.search.fragment.group.adapter.a r0 = r4.mSearchGroupAdapter
            if (r0 == 0) goto L_0x006a
            android.view.View r1 = r4.emptyView()
            r0.Y0(r1)
        L_0x006a:
            com.transsion.search.fragment.group.adapter.a r0 = r4.mSearchGroupAdapter
            if (r0 == 0) goto L_0x008e
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.q1(r1)
            goto L_0x008e
        L_0x0077:
            com.transsion.search.adapter.b r0 = r4.mSearchWorkAdapter
            if (r0 == 0) goto L_0x0082
            android.view.View r1 = r4.emptyView()
            r0.Y0(r1)
        L_0x0082:
            com.transsion.search.adapter.b r0 = r4.mSearchWorkAdapter
            if (r0 == 0) goto L_0x008e
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.q1(r1)
        L_0x008e:
            return
        L_0x008f:
            g4.a r2 = r4.getMViewBinding()
            rq.d r2 = (rq.d) r2
            if (r2 == 0) goto L_0x009e
            android.widget.ProgressBar r2 = r2.f63116f
            if (r2 == 0) goto L_0x009e
            jg.c.k(r2)
        L_0x009e:
            g4.a r2 = r4.getMViewBinding()
            rq.d r2 = (rq.d) r2
            if (r2 == 0) goto L_0x00ad
            android.widget.TextView r2 = r2.f63120j
            if (r2 == 0) goto L_0x00ad
            jg.c.g(r2)
        L_0x00ad:
            int r2 = r4.mType
            if (r2 == r0) goto L_0x00c4
            if (r2 == r1) goto L_0x00b6
            if (r2 == r3) goto L_0x00c4
            goto L_0x00d1
        L_0x00b6:
            r4.page = r0
            com.transsion.search.viewmodel.SearchViewModel r1 = r4.mSearchViewModel
            if (r1 == 0) goto L_0x00d1
            int r2 = r4.perPage
            java.lang.String r3 = r4.mKeyword
            r1.C(r0, r2, r3)
            goto L_0x00d1
        L_0x00c4:
            r4.page = r0
            com.transsion.search.viewmodel.SearchViewModel r1 = r4.mSearchViewModel
            if (r1 == 0) goto L_0x00d1
            int r2 = r4.perPage
            java.lang.String r3 = r4.mKeyword
            r1.D(r0, r2, r3)
        L_0x00d1:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "module_name"
            java.lang.String r2 = "search"
            r0.put(r1, r2)
            java.lang.String r1 = "key_word"
            java.lang.String r2 = r4.mKeyword
            r0.put(r1, r2)
            int r1 = r4.mType
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "type"
            r0.put(r2, r1)
            com.transsion.baselib.helper.a r1 = com.transsion.baselib.helper.a.f52514a
            java.lang.String r2 = "searchpage"
            r1.f(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.fragment.group.SearchUploadGroupFragment.searchJob():void");
    }

    private final void showCheckDialog() {
        getMCheckTipsDialog().l0(this, "mCheckTipsDialog");
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        setNetListener(new b(this));
    }

    public hj.b newLogViewConfig() {
        return new hj.b("searchpage", false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroyView() {
        ProgressBar progressBar;
        rq.d dVar = (rq.d) getMViewBinding();
        if (!(dVar == null || (progressBar = dVar.f63116f) == null)) {
            jg.c.g(progressBar);
        }
        super.onDestroyView();
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        RelativeLayout relativeLayout;
        Intrinsics.h(tRDialog, "dialog");
        if (TextUtils.equals(tRDialog.getTag(), "clear_tips")) {
            SearchManager.f33514f.a().j();
            rq.d dVar = (rq.d) getMViewBinding();
            if (!(dVar == null || (relativeLayout = dVar.f63117g) == null)) {
                relativeLayout.setVisibility(8);
            }
            com.transsion.search.fragment.group.adapter.b bVar = this.mSearchKeywordAdapter;
            if (bVar != null) {
                bVar.q1(new ArrayList());
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0021, code lost:
        if (r5 != 3) goto L_0x00e0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0217  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0226  */
    /* JADX WARNING: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0108  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onViewCreated(android.view.View r5, android.os.Bundle r6) {
        /*
            r4 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.h(r5, r0)
            super.onViewCreated(r5, r6)
            android.os.Bundle r5 = r4.getArguments()
            r6 = 1
            if (r5 == 0) goto L_0x0016
            java.lang.String r0 = "type"
            int r5 = r5.getInt(r0)
            goto L_0x0017
        L_0x0016:
            r5 = r6
        L_0x0017:
            r4.mType = r5
            r0 = 0
            r1 = 0
            if (r5 == r6) goto L_0x0070
            r2 = 2
            if (r5 == r2) goto L_0x0025
            r2 = 3
            if (r5 == r2) goto L_0x0070
            goto L_0x00e0
        L_0x0025:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x0036
            android.widget.EditText r5 = r5.f63112b
            if (r5 == 0) goto L_0x0036
            int r2 = com.transsion.search.R$string.search_hint_input_group
            r5.setHint(r2)
        L_0x0036:
            com.transsion.search.fragment.group.adapter.a r5 = new com.transsion.search.fragment.group.adapter.a
            r5.<init>(r1, r6, r0)
            r6.f r2 = r5.h0()
            com.transsion.search.fragment.group.m r3 = new com.transsion.search.fragment.group.m
            r3.<init>(r4)
            r2.D(r3)
            com.transsion.search.fragment.group.n r2 = new com.transsion.search.fragment.group.n
            r2.<init>(r4)
            r5.w1(r2)
            r4.mSearchGroupAdapter = r5
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x00e0
            androidx.recyclerview.widget.RecyclerView r5 = r5.f63118h
            if (r5 == 0) goto L_0x00e0
            fk.a r2 = new fk.a
            com.transsion.search.fragment.group.adapter.a r3 = r4.mSearchGroupAdapter
            if (r3 == 0) goto L_0x0068
            r6.f r3 = r3.h0()
            goto L_0x0069
        L_0x0068:
            r3 = r0
        L_0x0069:
            r2.<init>(r3)
            r5.addOnScrollListener(r2)
            goto L_0x00e0
        L_0x0070:
            com.transsion.search.adapter.b r5 = new com.transsion.search.adapter.b
            android.content.Context r2 = r4.requireContext()
            java.lang.String r3 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r5.<init>(r2, r3)
            r6.f r2 = r5.h0()
            com.transsion.search.fragment.group.j r3 = new com.transsion.search.fragment.group.j
            r3.<init>(r4)
            r2.D(r3)
            com.transsion.search.fragment.group.l r2 = new com.transsion.search.fragment.group.l
            r2.<init>(r4, r5)
            r5.w1(r2)
            r4.mSearchWorkAdapter = r5
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x00b1
            androidx.recyclerview.widget.RecyclerView r5 = r5.f63118h
            if (r5 == 0) goto L_0x00b1
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r3 = r4.requireContext()
            r2.<init>(r3, r6, r1)
            r5.setLayoutManager(r2)
        L_0x00b1:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x00c2
            androidx.recyclerview.widget.RecyclerView r5 = r5.f63118h
            if (r5 == 0) goto L_0x00c2
            com.transsion.search.adapter.b r2 = r4.mSearchWorkAdapter
            r5.setAdapter(r2)
        L_0x00c2:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x00e0
            androidx.recyclerview.widget.RecyclerView r5 = r5.f63118h
            if (r5 == 0) goto L_0x00e0
            fk.a r2 = new fk.a
            com.transsion.search.adapter.b r3 = r4.mSearchWorkAdapter
            if (r3 == 0) goto L_0x00d9
            r6.f r3 = r3.h0()
            goto L_0x00da
        L_0x00d9:
            r3 = r0
        L_0x00da:
            r2.<init>(r3)
            r5.addOnScrollListener(r2)
        L_0x00e0:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x00f4
            android.widget.TextView r5 = r5.f63119i
            if (r5 == 0) goto L_0x00f4
            com.transsion.search.fragment.group.o r2 = new com.transsion.search.fragment.group.o
            r2.<init>(r4)
            r5.setOnClickListener(r2)
        L_0x00f4:
            com.transsion.search.fragment.group.adapter.b r5 = new com.transsion.search.fragment.group.adapter.b
            r5.<init>(r1, r6, r0)
            r4.mSearchKeywordAdapter = r5
            int r0 = com.transsion.search.R$id.tv_keyword
            int[] r0 = new int[]{r0}
            r5.l(r0)
            com.transsion.search.fragment.group.adapter.b r5 = r4.mSearchKeywordAdapter
            if (r5 == 0) goto L_0x0110
            com.transsion.search.fragment.group.p r0 = new com.transsion.search.fragment.group.p
            r0.<init>(r4)
            r5.s1(r0)
        L_0x0110:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x0128
            androidx.recyclerview.widget.RecyclerView r5 = r5.f63118h
            if (r5 == 0) goto L_0x0128
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r2 = r4.requireContext()
            r0.<init>(r2, r6, r1)
            r5.setLayoutManager(r0)
        L_0x0128:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x0139
            androidx.recyclerview.widget.RecyclerView r5 = r5.f63118h
            if (r5 == 0) goto L_0x0139
            com.transsion.search.fragment.group.adapter.b r0 = r4.mSearchKeywordAdapter
            r5.setAdapter(r0)
        L_0x0139:
            com.transsion.search.SearchManager$a r5 = com.transsion.search.SearchManager.f33514f
            com.transsion.search.SearchManager r5 = r5.a()
            int r0 = r4.mType
            com.transsion.search.fragment.group.SearchUploadGroupFragment$f r1 = new com.transsion.search.fragment.group.SearchUploadGroupFragment$f
            r1.<init>(r4)
            r5.m(r0, r1)
            r4.initViewModel()
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x0160
            android.widget.EditText r5 = r5.f63112b
            if (r5 == 0) goto L_0x0160
            com.transsion.search.fragment.group.q r0 = new com.transsion.search.fragment.group.q
            r0.<init>(r4)
            r5.setOnClickListener(r0)
        L_0x0160:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x0174
            android.widget.EditText r5 = r5.f63112b
            if (r5 == 0) goto L_0x0174
            com.transsion.search.fragment.group.r r0 = new com.transsion.search.fragment.group.r
            r0.<init>(r4)
            r5.setOnFocusChangeListener(r0)
        L_0x0174:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x0188
            android.widget.TextView r5 = r5.f63120j
            if (r5 == 0) goto L_0x0188
            com.transsion.search.fragment.group.b r0 = new com.transsion.search.fragment.group.b
            r0.<init>(r4)
            r5.setOnClickListener(r0)
        L_0x0188:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x019c
            android.widget.EditText r5 = r5.f63112b
            if (r5 == 0) goto L_0x019c
            com.transsion.search.fragment.group.SearchUploadGroupFragment$g r0 = new com.transsion.search.fragment.group.SearchUploadGroupFragment$g
            r0.<init>(r4)
            r5.addTextChangedListener(r0)
        L_0x019c:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x01b0
            android.widget.EditText r5 = r5.f63112b
            if (r5 == 0) goto L_0x01b0
            com.transsion.search.fragment.group.SearchUploadGroupFragment$c r0 = new com.transsion.search.fragment.group.SearchUploadGroupFragment$c
            r0.<init>(r4)
            r5.setOnEditorActionListener(r0)
        L_0x01b0:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x01c4
            androidx.appcompat.widget.AppCompatImageView r5 = r5.f63114d
            if (r5 == 0) goto L_0x01c4
            com.transsion.search.fragment.group.c r0 = new com.transsion.search.fragment.group.c
            r0.<init>(r4)
            r5.setOnClickListener(r0)
        L_0x01c4:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x01d3
            android.widget.ProgressBar r5 = r5.f63116f
            if (r5 == 0) goto L_0x01d3
            jg.c.g(r5)
        L_0x01d3:
            com.transsion.search.dialog.CheckTipsDialog r5 = r4.getMCheckTipsDialog()
            com.transsion.search.fragment.group.SearchUploadGroupFragment$d r0 = new com.transsion.search.fragment.group.SearchUploadGroupFragment$d
            r0.<init>(r4)
            r5.s0(r0)
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x01f3
            android.widget.ImageView r5 = r5.f63113c
            if (r5 == 0) goto L_0x01f3
            com.transsion.search.fragment.group.k r0 = new com.transsion.search.fragment.group.k
            r0.<init>(r4)
            r5.setOnClickListener(r0)
        L_0x01f3:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x0202
            android.widget.EditText r5 = r5.f63112b
            if (r5 == 0) goto L_0x0202
            r5.requestFocus()
        L_0x0202:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x0211
            android.widget.EditText r5 = r5.f63112b
            if (r5 == 0) goto L_0x0211
            com.blankj.utilcode.util.KeyboardUtils.i(r5)
        L_0x0211:
            hj.b r5 = r4.getLogViewConfig()
            if (r5 == 0) goto L_0x021a
            r5.k(r6)
        L_0x021a:
            g4.a r5 = r4.getMViewBinding()
            rq.d r5 = (rq.d) r5
            if (r5 == 0) goto L_0x022e
            androidx.recyclerview.widget.RecyclerView r5 = r5.f63118h
            if (r5 == 0) goto L_0x022e
            com.transsion.search.fragment.group.SearchUploadGroupFragment$e r6 = new com.transsion.search.fragment.group.SearchUploadGroupFragment$e
            r6.<init>(r4)
            r5.addOnScrollListener(r6)
        L_0x022e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.fragment.group.SearchUploadGroupFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public rq.d getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        rq.d c11 = rq.d.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* compiled from: source */
    public static final class d implements sq.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchUploadGroupFragment f60810a;

        d(SearchUploadGroupFragment searchUploadGroupFragment) {
            this.f60810a = searchUploadGroupFragment;
        }

        public void a() {
            String groupId;
            SearchViewModel access$getMSearchViewModel$p;
            GroupBean access$getSelectGroup$p = this.f60810a.selectGroup;
            if (access$getSelectGroup$p != null && (groupId = access$getSelectGroup$p.getGroupId()) != null && (access$getMSearchViewModel$p = this.f60810a.mSearchViewModel) != null) {
                access$getMSearchViewModel$p.y(groupId);
            }
        }

        public void b() {
        }
    }

    public void lazyLoadData() {
    }

    /* compiled from: source */
    public static final class g implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchUploadGroupFragment f60813a;

        g(SearchUploadGroupFragment searchUploadGroupFragment) {
            this.f60813a = searchUploadGroupFragment;
        }

        public void afterTextChanged(Editable editable) {
            int i11;
            AppCompatImageView appCompatImageView;
            AppCompatImageView appCompatImageView2;
            if (editable != null) {
                i11 = editable.length();
            } else {
                i11 = 0;
            }
            if (i11 > 0) {
                rq.d dVar = (rq.d) this.f60813a.getMViewBinding();
                if (!(dVar == null || (appCompatImageView2 = dVar.f63114d) == null)) {
                    appCompatImageView2.setVisibility(0);
                }
            } else {
                rq.d dVar2 = (rq.d) this.f60813a.getMViewBinding();
                if (!(dVar2 == null || (appCompatImageView = dVar2.f63114d) == null)) {
                    appCompatImageView.setVisibility(8);
                }
                this.f60813a.resetContent(true);
            }
            this.f60813a.mKeyword = String.valueOf(editable);
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            TextView textView;
            rq.d dVar = (rq.d) this.f60813a.getMViewBinding();
            if (dVar != null && (textView = dVar.f63120j) != null) {
                jg.c.k(textView);
            }
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
