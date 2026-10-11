package com.transsion.home.fragment.filter;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.google.android.material.tabs.TabLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.activity.k;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.LayoutStyle;
import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.bean.UGCFilterVideoItem;
import com.transsion.home.bean.ugc.UGCFilterGrade;
import com.transsion.home.bean.ugc.UGCFilterItem;
import com.transsion.home.bean.ugc.UGCFilterResponse;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.view.filter.expand.UGCFilterExpandView;
import com.transsion.home.view.layoutmanager.OffsetGridLayoutManager;
import com.transsion.home.viewmodel.UGCFilterViewModel;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.web.api.WebConstants;
import gl.f0;
import gl.n0;
import gl.o;
import hj.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import nh.m;
import nh.n;
import org.json.JSONObject;

@SourceDebugExtension
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0010\b\u0007\u0018\u0000 ±\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004²\u0001³\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u001b\u0010\u000f\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u0004J!\u0010&\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120(H\u0002¢\u0006\u0004\b)\u0010*J+\u0010-\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120+j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012`,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u0010\u0004J\u0017\u00101\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u0018H\u0002¢\u0006\u0004\b1\u0010\u001bJ\u0017\u00102\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0007H\u0002¢\u0006\u0004\b4\u0010\u0004J\u0019\u00106\u001a\u0004\u0018\u00010\u00122\u0006\u00105\u001a\u00020\u0012H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u0004\u0018\u00010\u00122\u0006\u00108\u001a\u00020\u0012H\u0002¢\u0006\u0004\b9\u00107J\u000f\u0010:\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010\u0004J\u000f\u0010;\u001a\u00020\u0007H\u0002¢\u0006\u0004\b;\u0010\u0004J\u0019\u0010=\u001a\u00020\u00072\b\u0010<\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0007H\u0002¢\u0006\u0004\b?\u0010\u0004J\u000f\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020@H\u0002¢\u0006\u0004\bC\u0010BJ\u000f\u0010D\u001a\u00020\u0007H\u0002¢\u0006\u0004\bD\u0010\u0004J+\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120(2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010E\u001a\u00020\u0012H\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u00022\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0019\u0010N\u001a\u00020\u00072\b\u0010M\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bN\u0010OJ!\u0010Q\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00052\b\u0010M\u001a\u0004\u0018\u00010LH\u0017¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0007H\u0016¢\u0006\u0004\bS\u0010\u0004J\u000f\u0010T\u001a\u00020\u0007H\u0016¢\u0006\u0004\bT\u0010\u0004J\u000f\u0010U\u001a\u00020\u0007H\u0016¢\u0006\u0004\bU\u0010\u0004J\u000f\u0010V\u001a\u00020\u0007H\u0016¢\u0006\u0004\bV\u0010\u0004J\u0017\u0010X\u001a\u00020\u00072\u0006\u0010W\u001a\u00020\rH\u0016¢\u0006\u0004\bX\u00103J\u000f\u0010Y\u001a\u00020\u0007H\u0016¢\u0006\u0004\bY\u0010\u0004J\u000f\u0010[\u001a\u00020ZH\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0007H\u0016¢\u0006\u0004\b]\u0010\u0004J\u000f\u0010^\u001a\u00020\u0012H\u0016¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\u0007H\u0016¢\u0006\u0004\b`\u0010\u0004J\u0011\u0010b\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\bb\u0010cJ\u001f\u0010g\u001a\u00020\u00072\u0006\u0010d\u001a\u00020@2\u0006\u0010f\u001a\u00020eH\u0016¢\u0006\u0004\bg\u0010hR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X.¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010v\u001a\u00020s8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010z\u001a\u00020w8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010}\u001a\u00020@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010\u0001\u001a\u00020~8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R+\u0010\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00180\u00010\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020@8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010|R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R9\u0010£\u0001\u001a\"\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010+j\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u0001`,8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001a\u0010§\u0001\u001a\u00030¤\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0019\u0010ª\u0001\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001a\u0010¬\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b«\u0001\u0010rR\u001a\u0010®\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b­\u0001\u0010rR\u001a\u0010°\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¯\u0001\u0010r¨\u0006´\u0001"}, d2 = {"Lcom/transsion/home/fragment/filter/UGCFilterFragment;", "Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;", "Lgl/o;", "<init>", "()V", "Landroid/view/View;", "header", "", "t1", "(Landroid/view/View;)V", "headerView", "s1", "Lcom/google/android/material/tabs/TabLayout$Tab;", "", "selected", "X0", "(Lcom/google/android/material/tabs/TabLayout$Tab;Z)V", "tab", "", "title", "D1", "(Lcom/google/android/material/tabs/TabLayout$Tab;Ljava/lang/String;Z)V", "n1", "l1", "Lcom/transsion/home/bean/ugc/UGCFilterItem;", "item", "C1", "(Lcom/transsion/home/bean/ugc/UGCFilterItem;)V", "o1", "i1", "Z0", "initViewModel", "loadData", "E1", "loadMore", "Lcom/transsion/ugcvideodetail/api/bean/UGCContentList;", "contentList", "isRefresh", "K1", "(Lcom/transsion/ugcvideodetail/api/bean/UGCContentList;Z)V", "", "Y0", "()Ljava/util/Map;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "j1", "()Ljava/util/HashMap;", "J1", "ugcFilterItem", "B1", "A1", "(Z)V", "M1", "categoryId", "a1", "(Ljava/lang/String;)Ljava/lang/String;", "gradeCode", "b1", "showLoadingView", "g1", "string", "H1", "(Ljava/lang/String;)V", "h1", "", "e1", "()I", "d1", "k1", "key", "c1", "(Lcom/transsion/home/bean/ugc/UGCFilterItem;Ljava/lang/String;)Ljava/util/Map;", "Landroid/view/LayoutInflater;", "inflater", "f1", "(Landroid/view/LayoutInflater;)Lgl/o;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "startLoading", "hideLoading", "onResume", "hidden", "onHiddenChanged", "onPause", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDestroyView", "g0", "()Ljava/lang/String;", "c0", "Landroidx/recyclerview/widget/RecyclerView;", "f0", "()Landroidx/recyclerview/widget/RecyclerView;", "lastAdPosition", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "wrapperNativeManager", "l0", "(ILcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "Lcom/transsion/home/adapter/filter/a;", "g", "Lcom/transsion/home/adapter/filter/a;", "mAdapter", "Lcom/transsion/home/viewmodel/UGCFilterViewModel;", "h", "Lcom/transsion/home/viewmodel/UGCFilterViewModel;", "mMovieModel", "i", "Landroid/view/View;", "Lgl/n0;", "j", "Lgl/n0;", "headerBinding", "Lcom/transsion/home/view/filter/expand/UGCFilterExpandView;", "k", "Lcom/transsion/home/view/filter/expand/UGCFilterExpandView;", "filterView", "l", "I", "mPage", "Lcom/transsion/home/fragment/filter/UGCFilterFragment$TabType;", "m", "Lcom/transsion/home/fragment/filter/UGCFilterFragment$TabType;", "mCurrentTab", "n", "Ljava/lang/String;", "mCategory", "o", "mFilterJson", "p", "fromOptId", "Lcom/transsion/home/bean/ugc/UGCFilterResponse;", "q", "Lcom/transsion/home/bean/ugc/UGCFilterResponse;", "mFilterResponse", "", "", "r", "Ljava/util/Map;", "categoryChildrenByParentIdMap", "s", "Ljava/lang/Integer;", "mSelectedLevel2", "t", "mSelectedLevel3", "u", "mSelectedLevel4", "v", "mSelectedGrade", "w", "mPerPage", "Lhl/b;", "x", "Lhl/b;", "mExposureHelper", "y", "Ljava/util/HashMap;", "mLatestSelectItems", "", "z", "J", "firstLoadStartTimeMillis", "A", "Z", "hasRecordedFirstLoadDuration", "B", "mNoNetworkView", "C", "mLoadingView", "D", "mNoResultView", "E", "a", "TabType", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCFilterFragment extends BaseHomeSubFragment<o> {
    public static final a E = new a((DefaultConstructorMarker) null);
    public static final int F = 8;
    private boolean A;
    /* access modifiers changed from: private */
    public View B;
    private View C;
    private View D;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public com.transsion.home.adapter.filter.a f54109g;

    /* renamed from: h  reason: collision with root package name */
    private UGCFilterViewModel f54110h;

    /* renamed from: i  reason: collision with root package name */
    private View f54111i;

    /* renamed from: j  reason: collision with root package name */
    private n0 f54112j;

    /* renamed from: k  reason: collision with root package name */
    private UGCFilterExpandView f54113k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f54114l = 1;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public TabType f54115m = TabType.FOR_U;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public String f54116n = "Education";

    /* renamed from: o  reason: collision with root package name */
    private volatile String f54117o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public String f54118p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public UGCFilterResponse f54119q;

    /* renamed from: r  reason: collision with root package name */
    private final Map f54120r = new LinkedHashMap();
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public Integer f54121s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public Integer f54122t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public Integer f54123u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public String f54124v;

    /* renamed from: w  reason: collision with root package name */
    private int f54125w = 12;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public hl.b f54126x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public HashMap f54127y;

    /* renamed from: z  reason: collision with root package name */
    private long f54128z;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/home/fragment/filter/UGCFilterFragment$TabType;", "", "apiValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getApiValue", "()Ljava/lang/String;", "FOR_U", "LATEST", "HOTTEST", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    private enum TabType {
        FOR_U("ForYou"),
        LATEST("Latest"),
        HOTTEST("New");
        
        private final String apiValue;

        static {
            TabType[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        private TabType(String str) {
            this.apiValue = str;
        }

        public static EnumEntries<TabType> getEntries() {
            return $ENTRIES;
        }

        public final String getApiValue() {
            return this.apiValue;
        }
    }

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCFilterFragment a(int i11, String str, String str2, String str3, String str4) {
            Intrinsics.h(str2, "category");
            Intrinsics.h(str4, "fromOptId");
            Bundle bundle = new Bundle();
            bundle.putInt("tab_id", i11);
            bundle.putString(WebConstants.TAB_CODE, str);
            bundle.putString("category", str2);
            bundle.putString("filter_json", str3);
            bundle.putString("fromOptId", str4);
            UGCFilterFragment uGCFilterFragment = new UGCFilterFragment();
            uGCFilterFragment.setArguments(bundle);
            return uGCFilterFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f54129a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.home.fragment.filter.UGCFilterFragment$TabType[] r0 = com.transsion.home.fragment.filter.UGCFilterFragment.TabType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.home.fragment.filter.UGCFilterFragment$TabType r1 = com.transsion.home.fragment.filter.UGCFilterFragment.TabType.FOR_U     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.home.fragment.filter.UGCFilterFragment$TabType r1 = com.transsion.home.fragment.filter.UGCFilterFragment.TabType.LATEST     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.home.fragment.filter.UGCFilterFragment$TabType r1 = com.transsion.home.fragment.filter.UGCFilterFragment.TabType.HOTTEST     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f54129a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.filter.UGCFilterFragment.b.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class c implements hl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCFilterFragment f54130a;

        c(UGCFilterFragment uGCFilterFragment) {
            this.f54130a = uGCFilterFragment;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:3:0x000e, code lost:
            if (r13.s0() == true) goto L_0x0012;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(int r10, long r11, android.view.View r13) {
            /*
                r9 = this;
                com.transsion.home.fragment.filter.UGCFilterFragment r13 = r9.f54130a
                com.transsion.home.adapter.filter.a r13 = r13.f54109g
                r0 = 0
                if (r13 == 0) goto L_0x0011
                boolean r13 = r13.s0()
                r1 = 1
                if (r13 != r1) goto L_0x0011
                goto L_0x0012
            L_0x0011:
                r1 = r0
            L_0x0012:
                int r10 = r10 - r1
                com.transsion.home.fragment.filter.UGCFilterFragment r13 = r9.f54130a
                com.transsion.home.adapter.filter.a r13 = r13.f54109g
                if (r13 == 0) goto L_0x0025
                java.util.List r13 = r13.getData()
                if (r13 == 0) goto L_0x0025
                int r0 = r13.size()
            L_0x0025:
                if (r10 < 0) goto L_0x01d2
                if (r10 >= r0) goto L_0x01d2
                com.transsion.home.fragment.filter.UGCFilterFragment r13 = r9.f54130a
                com.transsion.home.adapter.filter.a r13 = r13.f54109g
                r0 = 0
                if (r13 == 0) goto L_0x0039
                java.lang.Object r13 = r13.getItem(r10)
                com.transsion.home.bean.UGCFilterVideoItem r13 = (com.transsion.home.bean.UGCFilterVideoItem) r13
                goto L_0x003a
            L_0x0039:
                r13 = r0
            L_0x003a:
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                java.lang.String r2 = "browse_duration"
                java.lang.String r11 = java.lang.String.valueOf(r11)
                r1.put(r2, r11)
                java.lang.String r11 = "module_name"
                java.lang.String r12 = "item"
                r1.put(r11, r12)
                com.transsion.home.fragment.filter.UGCFilterFragment r11 = r9.f54130a
                com.transsion.home.bean.ugc.UGCFilterResponse r11 = r11.f54119q
                java.lang.String r12 = ""
                if (r11 == 0) goto L_0x00e5
                java.util.List r11 = r11.getItems()
                if (r11 == 0) goto L_0x00e5
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                com.transsion.home.fragment.filter.UGCFilterFragment r2 = r9.f54130a
                java.util.Iterator r11 = r11.iterator()
                r3 = r12
                r4 = r3
                r5 = r4
            L_0x006a:
                boolean r6 = r11.hasNext()
                if (r6 == 0) goto L_0x00e8
                java.lang.Object r6 = r11.next()
                com.transsion.home.bean.ugc.UGCFilterItem r6 = (com.transsion.home.bean.ugc.UGCFilterItem) r6
                java.lang.String r7 = r6.getCategoryId()
                java.lang.Integer r8 = r2.f54121s
                if (r8 == 0) goto L_0x0085
                java.lang.String r8 = r8.toString()
                goto L_0x0086
            L_0x0085:
                r8 = r0
            L_0x0086:
                boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r8)
                if (r7 == 0) goto L_0x0093
                java.lang.String r3 = r6.getName()
                if (r3 != 0) goto L_0x0093
                r3 = r12
            L_0x0093:
                java.lang.String r7 = r6.getCategoryId()
                java.lang.Integer r8 = r2.f54121s
                if (r8 == 0) goto L_0x00a2
                java.lang.String r8 = r8.toString()
                goto L_0x00a3
            L_0x00a2:
                r8 = r0
            L_0x00a3:
                boolean r8 = kotlin.jvm.internal.Intrinsics.c(r7, r8)
                if (r8 == 0) goto L_0x00b1
                java.lang.String r3 = r6.getName()
                if (r3 != 0) goto L_0x006a
                r3 = r12
                goto L_0x006a
            L_0x00b1:
                java.lang.Integer r8 = r2.f54122t
                if (r8 == 0) goto L_0x00bc
                java.lang.String r8 = r8.toString()
                goto L_0x00bd
            L_0x00bc:
                r8 = r0
            L_0x00bd:
                boolean r8 = kotlin.jvm.internal.Intrinsics.c(r7, r8)
                if (r8 == 0) goto L_0x00cb
                java.lang.String r4 = r6.getName()
                if (r4 != 0) goto L_0x006a
                r4 = r12
                goto L_0x006a
            L_0x00cb:
                java.lang.Integer r8 = r2.f54123u
                if (r8 == 0) goto L_0x00d6
                java.lang.String r8 = r8.toString()
                goto L_0x00d7
            L_0x00d6:
                r8 = r0
            L_0x00d7:
                boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r8)
                if (r7 == 0) goto L_0x006a
                java.lang.String r5 = r6.getName()
                if (r5 != 0) goto L_0x006a
                r5 = r12
                goto L_0x006a
            L_0x00e5:
                r3 = r12
                r4 = r3
                r5 = r4
            L_0x00e8:
                org.json.JSONObject r11 = new org.json.JSONObject
                r11.<init>()
                com.transsion.home.fragment.filter.UGCFilterFragment r0 = r9.f54130a
                java.lang.String r2 = "categoryLve2"
                r11.put(r2, r3)
                java.lang.String r2 = "categoryLve3"
                r11.put(r2, r4)
                java.lang.String r2 = "categoryLve4"
                r11.put(r2, r5)
                java.lang.String r2 = r0.f54124v
                if (r2 != 0) goto L_0x0105
                r2 = r12
            L_0x0105:
                java.lang.String r3 = "grade"
                r11.put(r3, r2)
                com.transsion.home.fragment.filter.UGCFilterFragment$TabType r0 = r0.f54115m
                java.lang.String r0 = r0.getApiValue()
                java.lang.String r2 = "sort"
                r11.put(r2, r0)
                java.lang.String r11 = r11.toString()
                java.lang.String r0 = "rank_category"
                r1.put(r0, r11)
                com.transsion.home.fragment.filter.UGCFilterFragment r11 = r9.f54130a
                java.lang.String r11 = r11.f54118p
                if (r11 != 0) goto L_0x0129
                r11 = r12
            L_0x0129:
                java.lang.String r0 = "from_opt_id"
                r1.put(r0, r11)
                com.transsion.home.fragment.filter.UGCFilterFragment r11 = r9.f54130a
                int r0 = com.transsion.home.R$string.filter
                java.lang.String r11 = r11.getString(r0)
                java.lang.String r0 = "title"
                r1.put(r0, r11)
                if (r13 == 0) goto L_0x0155
                com.transsion.ugcvideodetail.api.bean.UGCContent r11 = r13.getContent()
                if (r11 == 0) goto L_0x0155
                com.transsion.ugcvideodetail.api.bean.UGCVideo r11 = r11.getVideo()
                if (r11 == 0) goto L_0x0155
                com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r11 = r11.getBelongToCollection()
                if (r11 == 0) goto L_0x0155
                java.lang.String r11 = r11.getCollectionId()
                if (r11 != 0) goto L_0x0156
            L_0x0155:
                r11 = r12
            L_0x0156:
                java.lang.String r0 = "belong_to_collection_id"
                r1.put(r0, r11)
                if (r13 == 0) goto L_0x016f
                com.transsion.ugcvideodetail.api.bean.UGCContent r11 = r13.getContent()
                if (r11 == 0) goto L_0x016f
                com.transsion.ugcvideodetail.api.bean.UGCVideo r11 = r11.getVideo()
                if (r11 == 0) goto L_0x016f
                java.lang.String r11 = r11.getUgcVideoId()
                if (r11 != 0) goto L_0x0178
            L_0x016f:
                if (r13 == 0) goto L_0x0177
                java.lang.String r11 = r13.getVideoId()
                if (r11 != 0) goto L_0x0178
            L_0x0177:
                r11 = r12
            L_0x0178:
                java.lang.String r0 = "content_id"
                r1.put(r0, r11)
                if (r13 == 0) goto L_0x0191
                com.transsion.ugcvideodetail.api.bean.UGCContent r11 = r13.getContent()
                if (r11 == 0) goto L_0x0191
                com.transsion.ugcvideodetail.api.bean.UGCVideo r11 = r11.getVideo()
                if (r11 == 0) goto L_0x0191
                java.lang.String r11 = r11.getSubjectId()
                if (r11 != 0) goto L_0x0192
            L_0x0191:
                r11 = r12
            L_0x0192:
                java.lang.String r0 = "refer_subject_id"
                r1.put(r0, r11)
                java.lang.String r11 = "content_type"
                java.lang.String r0 = "ugc_video"
                r1.put(r11, r0)
                java.lang.String r11 = "position"
                java.lang.String r10 = java.lang.String.valueOf(r10)
                r1.put(r11, r10)
                if (r13 == 0) goto L_0x01b2
                java.lang.String r10 = r13.getOps()
                if (r10 != 0) goto L_0x01b0
                goto L_0x01b2
            L_0x01b0:
                r12 = r10
                goto L_0x01c6
            L_0x01b2:
                if (r13 == 0) goto L_0x01c6
                com.transsion.ugcvideodetail.api.bean.UGCContent r10 = r13.getContent()
                if (r10 == 0) goto L_0x01c6
                com.transsion.ugcvideodetail.api.bean.UGCVideo r10 = r10.getVideo()
                if (r10 == 0) goto L_0x01c6
                java.lang.String r10 = r10.getOps()
                if (r10 != 0) goto L_0x01b0
            L_0x01c6:
                java.lang.String r10 = "ops"
                r1.put(r10, r12)
                com.transsion.baselib.helper.a r10 = com.transsion.baselib.helper.a.f52514a
                java.lang.String r11 = "/home/ugc_filter"
                r10.e(r11, r1)
            L_0x01d2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.filter.UGCFilterFragment.c.a(int, long, android.view.View):void");
        }
    }

    /* compiled from: source */
    public static final class d extends DiffUtil.e {
        d() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(UGCFilterVideoItem uGCFilterVideoItem, UGCFilterVideoItem uGCFilterVideoItem2) {
            Intrinsics.h(uGCFilterVideoItem, "oldItem");
            Intrinsics.h(uGCFilterVideoItem2, "newItem");
            if (!Intrinsics.c(uGCFilterVideoItem.getVideoId(), uGCFilterVideoItem2.getVideoId()) || !Intrinsics.c(uGCFilterVideoItem.getTitle(), uGCFilterVideoItem2.getTitle())) {
                return false;
            }
            return true;
        }

        /* renamed from: b */
        public boolean areItemsTheSame(UGCFilterVideoItem uGCFilterVideoItem, UGCFilterVideoItem uGCFilterVideoItem2) {
            Intrinsics.h(uGCFilterVideoItem, "oldItem");
            Intrinsics.h(uGCFilterVideoItem2, "newItem");
            return Intrinsics.c(uGCFilterVideoItem.getVideoId(), uGCFilterVideoItem2.getVideoId());
        }
    }

    /* compiled from: source */
    public static final class f extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        private int f54132a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UGCFilterFragment f54133b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ View f54134c;

        f(UGCFilterFragment uGCFilterFragment, View view) {
            this.f54133b = uGCFilterFragment;
            this.f54134c = view;
        }

        private final void d(RecyclerView recyclerView) {
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            Intrinsics.f(layoutManager, "null cannot be cast to non-null type com.transsion.home.view.layoutmanager.OffsetGridLayoutManager");
            this.f54132a = ((OffsetGridLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            int i12;
            LoadMoreStatus loadMoreStatus;
            com.transsion.home.adapter.filter.a H0;
            r6.f h02;
            r6.f h03;
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            RecyclerView.m layoutManager = recyclerView.getLayoutManager();
            int i13 = 0;
            if (layoutManager != null) {
                i12 = layoutManager.getChildCount();
            } else {
                i12 = 0;
            }
            if (layoutManager != null) {
                i13 = layoutManager.getItemCount();
            }
            if (i11 == 0 && i12 > 0 && this.f54132a >= i13 - 1) {
                com.transsion.home.adapter.filter.a H02 = this.f54133b.f54109g;
                if (H02 == null || (h03 = H02.h0()) == null) {
                    loadMoreStatus = null;
                } else {
                    loadMoreStatus = h03.i();
                }
                if (loadMoreStatus == LoadMoreStatus.Fail && (H0 = this.f54133b.f54109g) != null && (h02 = H0.h0()) != null) {
                    h02.w();
                }
            }
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            f0 f0Var;
            ConstraintLayout constraintLayout;
            f0 f0Var2;
            f0 f0Var3;
            ConstraintLayout constraintLayout2;
            Intrinsics.h(recyclerView, "recyclerView");
            if (recyclerView.computeVerticalScrollOffset() > this.f54134c.getMeasuredHeight()) {
                o oVar = (o) this.f54133b.getMViewBinding();
                if (!(oVar == null || (f0Var3 = oVar.f61500b) == null || (constraintLayout2 = f0Var3.f61395c) == null)) {
                    jg.c.k(constraintLayout2);
                }
                o oVar2 = (o) this.f54133b.getMViewBinding();
                if (!(oVar2 == null || (f0Var2 = oVar2.f61500b) == null)) {
                    UGCFilterFragment uGCFilterFragment = this.f54133b;
                    ConstraintLayout constraintLayout3 = f0Var2.f61395c;
                    Intrinsics.g(constraintLayout3, "llTabFilter");
                    jg.c.k(constraintLayout3);
                    uGCFilterFragment.M1();
                }
            } else {
                o oVar3 = (o) this.f54133b.getMViewBinding();
                if (!(oVar3 == null || (f0Var = oVar3.f61500b) == null || (constraintLayout = f0Var.f61395c) == null)) {
                    jg.c.g(constraintLayout);
                }
            }
            d(recyclerView);
        }
    }

    /* compiled from: source */
    public static final class g implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCFilterFragment f54135a;

        g(UGCFilterFragment uGCFilterFragment) {
            this.f54135a = uGCFilterFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            boolean z10;
            r6.f h02;
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            if (this.f54135a.isResumed()) {
                View N0 = this.f54135a.B;
                if (N0 != null) {
                    jg.c.g(N0);
                }
                com.transsion.home.adapter.filter.a H0 = this.f54135a.f54109g;
                Map<String, String> map = null;
                List<Object> data = H0 != null ? H0.getData() : null;
                Collection collection = data;
                if (collection == null || collection.isEmpty()) {
                    this.f54135a.loadData();
                    return;
                }
                UGCFilterVideoItem uGCFilterVideoItem = (UGCFilterVideoItem) CollectionsKt.v0(data);
                boolean c11 = Intrinsics.c(uGCFilterVideoItem != null ? uGCFilterVideoItem.getChannelId() : null, this.f54135a.f54116n);
                HashMap M0 = this.f54135a.f54127y;
                if (M0 != null) {
                    if (uGCFilterVideoItem != null) {
                        map = uGCFilterVideoItem.getSelectItems();
                    }
                    z10 = Intrinsics.c(map, M0);
                } else {
                    z10 = false;
                }
                if (!c11 || !z10) {
                    this.f54135a.A1(true);
                    return;
                }
                com.transsion.home.adapter.filter.a H02 = this.f54135a.f54109g;
                if (H02 != null && (h02 = H02.h0()) != null) {
                    h02.w();
                }
            }
        }

        public void onDisconnected() {
        }
    }

    /* access modifiers changed from: private */
    public final void A1(boolean z10) {
        lg.a.f27369a.c("UGCFilterFragment", "loadDataWithCurrentFilter: page=" + this.f54114l + ", level2=" + this.f54121s + ", level3=" + this.f54122t + ", level4=" + this.f54123u + ", sort=" + this.f54115m.getApiValue() + ", isRefresh=" + z10, false);
        this.f54127y = new HashMap(Y0());
        if (z10 && !this.A && this.f54128z == 0) {
            this.f54128z = System.currentTimeMillis();
        }
        UGCFilterViewModel uGCFilterViewModel = this.f54110h;
        if (uGCFilterViewModel != null) {
            uGCFilterViewModel.m(this.f54116n, this.f54114l, this.f54125w, this.f54115m.getApiValue(), this.f54121s, this.f54122t, this.f54123u, this.f54124v, z10);
        }
        if (z10) {
            this.f54114l = 2;
        } else {
            this.f54114l++;
        }
    }

    private final void B1(UGCFilterItem uGCFilterItem) {
        a.C0299a aVar = lg.a.f27369a;
        String categoryId = uGCFilterItem.getCategoryId();
        String name = uGCFilterItem.getName();
        String parentId = uGCFilterItem.getParentId();
        aVar.c("UGCFilterFragment", "onUGCFilterItemSelected: id=" + categoryId + ", name=" + name + ", parentId=" + parentId, false);
        C1(uGCFilterItem);
    }

    private final void C1(UGCFilterItem uGCFilterItem) {
        com.transsion.baselib.helper.a.f52514a.i("/home/ugc_filter", c1(uGCFilterItem, "click_filter"));
    }

    private final void D1(TabLayout.Tab tab, String str, boolean z10) {
        Typeface typeface;
        int i11;
        LayoutInflater from = LayoutInflater.from(requireContext());
        int i12 = R$layout.item_home_filter_tab;
        n0 n0Var = this.f54112j;
        if (n0Var == null) {
            Intrinsics.z("headerBinding");
            n0Var = null;
        }
        View inflate = from.inflate(i12, n0Var.f61494c, false);
        TextView textView = (TextView) inflate.findViewById(R$id.tv_tab_title);
        textView.setText(str);
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        if (z10) {
            typeface = jg.a.c(requireContext);
        } else {
            typeface = jg.a.d(requireContext);
        }
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
        Context requireContext2 = requireContext();
        if (z10) {
            i11 = R$color.text_01;
        } else {
            i11 = R$color.text_02;
        }
        textView.setTextColor(androidx.core.content.b.getColor(requireContext2, i11));
        if (z10) {
            inflate.setBackgroundResource(R$drawable.bg_item_filter_tab);
        } else {
            inflate.setBackgroundColor(0);
        }
        inflate.setSelected(z10);
        tab.setCustomView(inflate);
    }

    private final void E1() {
        if (this.B == null) {
            n0 n0Var = this.f54112j;
            if (n0Var == null) {
                Intrinsics.z("headerBinding");
                n0Var = null;
            }
            this.B = n0Var.f61496e.inflate();
        }
        View view = this.B;
        if (view != null) {
            jg.c.k(view);
            NoNetworkBigView noNetworkBigView = (NoNetworkBigView) view.findViewById(R$id.state_view);
            if (noNetworkBigView != null) {
                NoNetworkBigView.showTitle$default(noNetworkBigView, false, (String) null, 2, (Object) null);
                noNetworkBigView.retry(new p(noNetworkBigView, this));
                noNetworkBigView.goToSetting(new q());
            }
            r.a("/home/ugc_filter");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit F1(NoNetworkBigView noNetworkBigView, UGCFilterFragment uGCFilterFragment) {
        jg.c.g(noNetworkBigView);
        uGCFilterFragment.loadData();
        r.b("/home/ugc_filter");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit G1() {
        r.c("/home/ugc_filter");
        return Unit.f74408a;
    }

    private final void H1(String str) {
        if (this.D == null) {
            n0 n0Var = this.f54112j;
            if (n0Var == null) {
                Intrinsics.z("headerBinding");
                n0Var = null;
            }
            this.D = n0Var.f61497f.inflate();
        }
        View view = this.D;
        if (view != null) {
            jg.c.k(view);
            TextView textView = (TextView) view.findViewById(R$id.tv_no_result);
            if (textView != null) {
                textView.setText(str);
            }
            View findViewById = view.findViewById(R$id.tv_reset);
            if (findViewById != null) {
                findViewById.setOnClickListener(new s(this, view));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void I1(UGCFilterFragment uGCFilterFragment, View view, View view2) {
        uGCFilterFragment.f54121s = null;
        uGCFilterFragment.f54122t = null;
        uGCFilterFragment.f54123u = null;
        uGCFilterFragment.f54117o = "";
        jg.c.g(view);
        uGCFilterFragment.loadData();
    }

    private final void J1() {
        List<UGCFilterItem> list;
        List<UGCFilterGrade> list2;
        UGCFilterResponse uGCFilterResponse = this.f54119q;
        if (uGCFilterResponse == null || (list = uGCFilterResponse.getItems()) == null) {
            list = CollectionsKt.l();
        }
        UGCFilterExpandView uGCFilterExpandView = null;
        if (list.isEmpty()) {
            UGCFilterExpandView uGCFilterExpandView2 = this.f54113k;
            if (uGCFilterExpandView2 == null) {
                Intrinsics.z("filterView");
            } else {
                uGCFilterExpandView = uGCFilterExpandView2;
            }
            jg.c.g(uGCFilterExpandView);
            lg.a.f27369a.x("UGCFilterFragment", "updateFilterViewData: no filter items", false);
            return;
        }
        Map c11 = MapsKt.c();
        Integer num = this.f54121s;
        if (num != null) {
            String str = (String) c11.put("level2", String.valueOf(num.intValue()));
        }
        Integer num2 = this.f54122t;
        if (num2 != null) {
            String str2 = (String) c11.put("level3", String.valueOf(num2.intValue()));
        }
        Integer num3 = this.f54123u;
        if (num3 != null) {
            String str3 = (String) c11.put("level4", String.valueOf(num3.intValue()));
        }
        String str4 = this.f54124v;
        if (str4 != null) {
            c11.put("grade", str4);
        }
        Map b11 = MapsKt.b(c11);
        lg.a.f27369a.c("UGCFilterFragment", "updateFilterViewData: items size=" + list.size() + ", selected=" + b11, false);
        UGCFilterExpandView uGCFilterExpandView3 = this.f54113k;
        if (uGCFilterExpandView3 == null) {
            Intrinsics.z("filterView");
            uGCFilterExpandView3 = null;
        }
        jg.c.k(uGCFilterExpandView3);
        UGCFilterExpandView uGCFilterExpandView4 = this.f54113k;
        if (uGCFilterExpandView4 == null) {
            Intrinsics.z("filterView");
        } else {
            uGCFilterExpandView = uGCFilterExpandView4;
        }
        UGCFilterResponse uGCFilterResponse2 = this.f54119q;
        if (uGCFilterResponse2 == null || (list2 = uGCFilterResponse2.getGrades()) == null) {
            list2 = CollectionsKt.l();
        }
        uGCFilterExpandView.updateList(list, "4", b11, list2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:55:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0105  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void K1(com.transsion.ugcvideodetail.api.bean.UGCContentList r10, boolean r11) {
        /*
            r9 = this;
            lg.a$a r0 = lg.a.f27369a
            r1 = 0
            if (r10 == 0) goto L_0x0010
            java.util.List r2 = r10.getItems()
            if (r2 == 0) goto L_0x0010
            int r2 = r2.size()
            goto L_0x0011
        L_0x0010:
            r2 = r1
        L_0x0011:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "updateMovieList: isRefresh="
            r3.append(r4)
            r3.append(r11)
            java.lang.String r4 = ", size="
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "UGCFilterFragment"
            r0.c(r3, r2, r1)
            if (r10 == 0) goto L_0x01e6
            com.transsion.moviedetailapi.bean.Pager r0 = r10.getPager()
            if (r0 == 0) goto L_0x0042
            java.lang.Integer r0 = r0.getPerPage()
            if (r0 == 0) goto L_0x0042
            int r0 = r0.intValue()
            goto L_0x0044
        L_0x0042:
            r0 = 12
        L_0x0044:
            r9.f54125w = r0
            java.util.List r0 = r10.getItems()
            r2 = 0
            if (r0 == 0) goto L_0x007f
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = kotlin.collections.CollectionsKt.v(r0, r5)
            r4.<init>(r5)
            java.util.Iterator r0 = r0.iterator()
        L_0x005e:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x007a
            java.lang.Object r5 = r0.next()
            com.transsion.ugcvideodetail.api.bean.UGCContent r5 = (com.transsion.ugcvideodetail.api.bean.UGCContent) r5
            com.transsion.home.bean.UGCFilterVideoItem$a r6 = com.transsion.home.bean.UGCFilterVideoItem.Companion
            java.lang.String r7 = r9.f54116n
            java.util.Map r8 = r9.Y0()
            com.transsion.home.bean.UGCFilterVideoItem r5 = r6.b(r5, r7, r8)
            r4.add(r5)
            goto L_0x005e
        L_0x007a:
            java.util.List r0 = kotlin.collections.CollectionsKt.U0(r4)
            goto L_0x0080
        L_0x007f:
            r0 = r2
        L_0x0080:
            r4 = 1
            if (r11 == 0) goto L_0x010a
            g4.a r11 = r9.getMViewBinding()
            gl.o r11 = (gl.o) r11
            if (r11 == 0) goto L_0x00a4
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r11 = r11.f61502d
            if (r11 == 0) goto L_0x00a4
            boolean r11 = r11.isRefreshing()
            if (r11 != r4) goto L_0x00a4
            g4.a r11 = r9.getMViewBinding()
            gl.o r11 = (gl.o) r11
            if (r11 == 0) goto L_0x00a4
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r11 = r11.f61502d
            if (r11 == 0) goto L_0x00a4
            r11.setRefreshing(r1)
        L_0x00a4:
            if (r0 == 0) goto L_0x00bf
            java.lang.Object r11 = kotlin.collections.CollectionsKt.k0(r0)
            com.transsion.home.bean.UGCFilterVideoItem r11 = (com.transsion.home.bean.UGCFilterVideoItem) r11
            if (r11 == 0) goto L_0x00bf
            com.transsion.ugcvideodetail.api.bean.UGCContent r11 = r11.getContent()
            if (r11 == 0) goto L_0x00bf
            com.transsion.ugcvideodetail.api.bean.UGCVideo r11 = r11.getVideo()
            if (r11 == 0) goto L_0x00bf
            java.lang.String r11 = r11.getCategory()
            goto L_0x00c0
        L_0x00bf:
            r11 = r2
        L_0x00c0:
            com.transsion.ugcvideodetail.api.UGCVideoType r5 = com.transsion.ugcvideodetail.api.UGCVideoType.EDUCATION
            java.lang.String r5 = r5.getValue()
            boolean r11 = kotlin.jvm.internal.Intrinsics.c(r11, r5)
            if (r11 != 0) goto L_0x00db
            com.transsion.home.adapter.filter.a r11 = r9.f54109g
            if (r11 == 0) goto L_0x00d5
            boolean r11 = r11.S1()
            goto L_0x00d6
        L_0x00d5:
            r11 = r1
        L_0x00d6:
            if (r11 == 0) goto L_0x00d9
            goto L_0x00db
        L_0x00d9:
            r11 = r1
            goto L_0x00dc
        L_0x00db:
            r11 = r4
        L_0x00dc:
            com.transsion.home.adapter.filter.a r5 = r9.f54109g
            if (r5 == 0) goto L_0x00e3
            r5.U1(r11)
        L_0x00e3:
            com.transsion.home.adapter.filter.a r11 = r9.f54109g
            if (r11 == 0) goto L_0x00ed
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            r11.n1(r5)
        L_0x00ed:
            if (r0 == 0) goto L_0x00f7
            boolean r11 = r0.isEmpty()
            if (r11 != r4) goto L_0x00f7
            r11 = r4
            goto L_0x00f8
        L_0x00f7:
            r11 = r1
        L_0x00f8:
            if (r11 == 0) goto L_0x0105
            int r11 = com.transsion.home.R$string.no_filter_result
            java.lang.String r11 = r9.getString(r11)
            r9.H1(r11)
            goto L_0x019f
        L_0x0105:
            r9.h1()
            goto L_0x019f
        L_0x010a:
            com.transsion.home.adapter.filter.a r11 = r9.f54109g
            if (r11 == 0) goto L_0x0113
            java.util.List r11 = r11.getData()
            goto L_0x0114
        L_0x0113:
            r11 = r2
        L_0x0114:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            if (r0 != 0) goto L_0x011f
            java.util.List r0 = kotlin.collections.CollectionsKt.l()
        L_0x011f:
            if (r11 == 0) goto L_0x012d
            r6 = r11
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            r6 = r6 ^ r4
            if (r6 != r4) goto L_0x012d
            r6 = r4
            goto L_0x012e
        L_0x012d:
            r6 = r1
        L_0x012e:
            if (r6 == 0) goto L_0x014b
            java.util.Iterator r0 = r0.iterator()
        L_0x0134:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x0150
            java.lang.Object r6 = r0.next()
            com.transsion.home.bean.UGCFilterVideoItem r6 = (com.transsion.home.bean.UGCFilterVideoItem) r6
            boolean r7 = r11.contains(r6)
            if (r7 == 0) goto L_0x0147
            goto L_0x0134
        L_0x0147:
            r5.add(r6)
            goto L_0x0134
        L_0x014b:
            java.util.Collection r0 = (java.util.Collection) r0
            r5.addAll(r0)
        L_0x0150:
            boolean r11 = r5.isEmpty()
            if (r11 == 0) goto L_0x016b
            com.transsion.home.adapter.filter.a r10 = r9.f54109g
            if (r10 == 0) goto L_0x0163
            r6.f r10 = r10.h0()
            if (r10 == 0) goto L_0x0163
            r6.f.u(r10, r1, r4, r2)
        L_0x0163:
            lg.a$a r10 = lg.a.f27369a
            java.lang.String r11 = "updateMovieList: all items are duplicated"
            r10.c(r3, r11, r1)
            return
        L_0x016b:
            com.transsion.home.adapter.filter.a r11 = r9.f54109g
            if (r11 == 0) goto L_0x0172
            r11.q(r5)
        L_0x0172:
            com.transsion.home.adapter.filter.a r11 = r9.f54109g
            if (r11 == 0) goto L_0x0184
            r6.f r11 = r11.h0()
            if (r11 == 0) goto L_0x0184
            boolean r11 = r11.r()
            if (r11 != r4) goto L_0x0184
            r11 = r4
            goto L_0x0185
        L_0x0184:
            r11 = r1
        L_0x0185:
            if (r11 == 0) goto L_0x019f
            g4.a r11 = r9.getMViewBinding()
            gl.o r11 = (gl.o) r11
            if (r11 == 0) goto L_0x019f
            android.widget.LinearLayout r11 = r11.getRoot()
            if (r11 == 0) goto L_0x019f
            com.transsion.home.fragment.filter.r r0 = new com.transsion.home.fragment.filter.r
            r0.<init>(r9)
            r5 = 300(0x12c, double:1.48E-321)
            r11.postDelayed(r0, r5)
        L_0x019f:
            com.transsion.moviedetailapi.bean.Pager r10 = r10.getPager()
            if (r10 == 0) goto L_0x01b0
            java.lang.Boolean r10 = r10.getHasMore()
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r10, r11)
            goto L_0x01b1
        L_0x01b0:
            r10 = r1
        L_0x01b1:
            if (r10 == 0) goto L_0x01c0
            com.transsion.home.adapter.filter.a r10 = r9.f54109g
            if (r10 == 0) goto L_0x01c0
            r6.f r10 = r10.h0()
            if (r10 == 0) goto L_0x01c0
            r6.f.u(r10, r1, r4, r2)
        L_0x01c0:
            lg.a$a r10 = lg.a.f27369a
            com.transsion.home.adapter.filter.a r11 = r9.f54109g
            if (r11 == 0) goto L_0x01d1
            java.util.List r11 = r11.getData()
            if (r11 == 0) goto L_0x01d1
            int r11 = r11.size()
            goto L_0x01d2
        L_0x01d1:
            r11 = r1
        L_0x01d2:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "updateMovieList: final adapter size="
            r0.append(r2)
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            r10.c(r3, r11, r1)
        L_0x01e6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.filter.UGCFilterFragment.K1(com.transsion.ugcvideodetail.api.bean.UGCContentList, boolean):void");
    }

    /* access modifiers changed from: private */
    public static final void L1(UGCFilterFragment uGCFilterFragment) {
        r6.f h02;
        com.transsion.home.adapter.filter.a aVar = uGCFilterFragment.f54109g;
        if (aVar != null && (h02 = aVar.h0()) != null) {
            h02.s();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: java.lang.StringBuilder} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void M1() {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Integer r1 = r5.f54121s
            java.lang.String r2 = " • "
            if (r1 == 0) goto L_0x002b
            int r1 = r1.intValue()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r1 = r5.a1(r1)
            if (r1 == 0) goto L_0x002b
            int r3 = com.tn.lib.widget.R$string.all
            java.lang.String r3 = r5.getString(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r1, r3)
            if (r3 != 0) goto L_0x002b
            r0.append(r1)
            r0.append(r2)
        L_0x002b:
            java.lang.Integer r1 = r5.f54122t
            if (r1 == 0) goto L_0x004f
            int r1 = r1.intValue()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r1 = r5.a1(r1)
            if (r1 == 0) goto L_0x004f
            int r3 = com.tn.lib.widget.R$string.all
            java.lang.String r3 = r5.getString(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r1, r3)
            if (r3 != 0) goto L_0x004f
            r0.append(r1)
            r0.append(r2)
        L_0x004f:
            java.lang.Integer r1 = r5.f54123u
            if (r1 == 0) goto L_0x0073
            int r1 = r1.intValue()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r1 = r5.a1(r1)
            if (r1 == 0) goto L_0x0073
            int r3 = com.tn.lib.widget.R$string.all
            java.lang.String r3 = r5.getString(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r1, r3)
            if (r3 != 0) goto L_0x0073
            r0.append(r1)
            r0.append(r2)
        L_0x0073:
            java.lang.String r1 = r5.f54124v
            if (r1 == 0) goto L_0x008f
            java.lang.String r1 = r5.b1(r1)
            if (r1 == 0) goto L_0x008f
            int r3 = com.tn.lib.widget.R$string.all
            java.lang.String r3 = r5.getString(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r1, r3)
            if (r3 != 0) goto L_0x008f
            r0.append(r1)
            r0.append(r2)
        L_0x008f:
            r1 = 0
            r3 = 0
            r4 = 2
            boolean r1 = kotlin.text.StringsKt.c0(r0, r2, r3, r4, r1)
            if (r1 == 0) goto L_0x00a1
            int r1 = r0.length()
            int r1 = r1 - r4
            java.lang.String r0 = r0.substring(r3, r1)
        L_0x00a1:
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 != 0) goto L_0x00b0
            int r0 = com.tn.lib.widget.R$string.all
            java.lang.String r0 = r5.getString(r0)
        L_0x00b0:
            g4.a r1 = r5.getMViewBinding()
            gl.o r1 = (gl.o) r1
            if (r1 == 0) goto L_0x00c8
            gl.f0 r1 = r1.f61500b
            if (r1 == 0) goto L_0x00c8
            androidx.appcompat.widget.AppCompatTextView r1 = r1.f61394b
            if (r1 == 0) goto L_0x00c8
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1.setText(r0)
            jg.c.k(r1)
        L_0x00c8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.filter.UGCFilterFragment.M1():void");
    }

    /* access modifiers changed from: private */
    public final void X0(TabLayout.Tab tab, boolean z10) {
        Typeface typeface;
        int i11;
        View customView = tab.getCustomView();
        if (customView != null) {
            customView.setSelected(z10);
            TextView textView = (TextView) customView.findViewById(R$id.tv_tab_title);
            if (textView != null) {
                Context requireContext = requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                if (z10) {
                    typeface = jg.a.c(requireContext);
                } else {
                    typeface = jg.a.d(requireContext);
                }
                if (typeface != null) {
                    textView.setTypeface(typeface);
                }
                Context requireContext2 = requireContext();
                if (z10) {
                    i11 = R$color.text_01;
                } else {
                    i11 = R$color.text_02;
                }
                textView.setTextColor(androidx.core.content.b.getColor(requireContext2, i11));
                if (z10) {
                    customView.setBackgroundResource(R$drawable.bg_item_filter_tab);
                } else {
                    customView.setBackgroundColor(0);
                }
            }
        }
    }

    private final Map Y0() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer num = this.f54121s;
        if (num != null) {
            String str = (String) linkedHashMap.put("level2", String.valueOf(num.intValue()));
        }
        Integer num2 = this.f54122t;
        if (num2 != null) {
            String str2 = (String) linkedHashMap.put("level3", String.valueOf(num2.intValue()));
        }
        Integer num3 = this.f54123u;
        if (num3 != null) {
            String str3 = (String) linkedHashMap.put("level4", String.valueOf(num3.intValue()));
        }
        String str4 = this.f54124v;
        if (str4 != null) {
            linkedHashMap.put("grade", str4);
        }
        return linkedHashMap;
    }

    private final void Z0() {
        Object obj = this.f54120r.get("4");
        if (obj == null) {
            obj = CollectionsKt.l();
        }
        if (!((List) obj).isEmpty()) {
            HashMap j12 = j1();
            if (this.f54115m != TabType.FOR_U) {
                n0 n0Var = this.f54112j;
                TabLayout.Tab tab = null;
                if (n0Var == null) {
                    Intrinsics.z("headerBinding");
                    n0Var = null;
                }
                TabLayout tabLayout = n0Var.f61498g;
                if (tabLayout != null) {
                    n0 n0Var2 = this.f54112j;
                    if (n0Var2 == null) {
                        Intrinsics.z("headerBinding");
                        n0Var2 = null;
                    }
                    TabLayout tabLayout2 = n0Var2.f61498g;
                    if (tabLayout2 != null) {
                        tab = tabLayout2.getTabAt(this.f54115m.ordinal());
                    }
                    tabLayout.selectTab(tab);
                }
            }
            if (!j12.isEmpty()) {
                this.f54117o = "";
            }
            lg.a.f27369a.c("UGCFilterFragment", "buildFilterView: level2=" + this.f54121s + ", level3=" + this.f54122t + ", level4=" + this.f54123u, false);
            J1();
        }
    }

    private final String a1(String str) {
        List<UGCFilterItem> items;
        Object obj;
        UGCFilterResponse uGCFilterResponse = this.f54119q;
        if (!(uGCFilterResponse == null || (items = uGCFilterResponse.getItems()) == null)) {
            Iterator it = items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.c(((UGCFilterItem) obj).getCategoryId(), str)) {
                    break;
                }
            }
            UGCFilterItem uGCFilterItem = (UGCFilterItem) obj;
            if (uGCFilterItem != null) {
                return uGCFilterItem.getName();
            }
        }
        return null;
    }

    private final String b1(String str) {
        List<UGCFilterGrade> grades;
        Object obj;
        UGCFilterResponse uGCFilterResponse = this.f54119q;
        if (!(uGCFilterResponse == null || (grades = uGCFilterResponse.getGrades()) == null)) {
            Iterator it = grades.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.c(((UGCFilterGrade) obj).getGrade(), str)) {
                    break;
                }
            }
            UGCFilterGrade uGCFilterGrade = (UGCFilterGrade) obj;
            if (uGCFilterGrade != null) {
                return uGCFilterGrade.getDescName();
            }
        }
        return null;
    }

    private final Map c1(UGCFilterItem uGCFilterItem, String str) {
        List<Object> data;
        UGCFilterVideoItem uGCFilterVideoItem;
        String ops;
        HashMap hashMap = new HashMap();
        hashMap.put("event_type", str);
        String name = uGCFilterItem.getName();
        String str2 = "";
        if (name == null) {
            name = str2;
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, name);
        String categoryId = uGCFilterItem.getCategoryId();
        if (categoryId == null) {
            categoryId = str2;
        }
        hashMap.put("category_id", categoryId);
        hashMap.put("tab_id", String.valueOf(e0()));
        hashMap.put("rank_category", "btn");
        String str3 = this.f54118p;
        if (str3 == null) {
            str3 = str2;
        }
        hashMap.put("from_opt_id", str3);
        com.transsion.home.adapter.filter.a aVar = this.f54109g;
        if (!(aVar == null || (data = aVar.getData()) == null || (uGCFilterVideoItem = (UGCFilterVideoItem) CollectionsKt.k0(data)) == null || (ops = uGCFilterVideoItem.getOps()) == null)) {
            str2 = ops;
        }
        hashMap.put("ops", str2);
        return hashMap;
    }

    private final int d1() {
        return R$layout.home_empty_view_loading;
    }

    private final int e1() {
        FragmentActivity activity = getActivity();
        if (activity == null || !com.transsion.baseui.util.b.a(activity)) {
            return 2;
        }
        return 3;
    }

    private final void g1() {
        View view = this.C;
        if (view != null) {
            jg.c.g(view);
        }
    }

    private final void h1() {
        View view = this.D;
        if (view != null) {
            jg.c.g(view);
        }
    }

    private final void i1() {
        Object obj = this.f54120r.get("4");
        if (obj == null) {
            obj = CollectionsKt.l();
        }
        List list = (List) obj;
        a.C0299a aVar = lg.a.f27369a;
        int size = list.size();
        aVar.c("UGCFilterFragment", "initChannelView: root categories size=" + size, false);
        if (list.isEmpty()) {
            UGCFilterExpandView uGCFilterExpandView = this.f54113k;
            if (uGCFilterExpandView == null) {
                Intrinsics.z("filterView");
                uGCFilterExpandView = null;
            }
            jg.c.g(uGCFilterExpandView);
            return;
        }
        Z0();
        A1(true);
    }

    private final void initViewModel() {
        UGCFilterViewModel uGCFilterViewModel = this.f54110h;
        if (uGCFilterViewModel != null) {
            uGCFilterViewModel.j().j(this, new c0(new o(this)));
            uGCFilterViewModel.n().j(this, new c0(new t(this)));
            uGCFilterViewModel.l().j(this, new c0(new u(this)));
        }
    }

    private final HashMap j1() {
        TabType tabType;
        HashMap hashMap = new HashMap();
        String str = this.f54117o;
        if (!(str == null || str.length() == 0)) {
            try {
                String str2 = this.f54117o;
                if (str2 == null) {
                    str2 = "";
                }
                JSONObject jSONObject = new JSONObject(str2);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String string = jSONObject.getString(next);
                    if (next != null) {
                        int hashCode = next.hashCode();
                        if (hashCode != 3536286) {
                            if (hashCode != 98615255) {
                                switch (hashCode) {
                                    case 426008981:
                                        if (next.equals("categoryLve2")) {
                                            Intrinsics.e(string);
                                            this.f54121s = StringsKt.v(string);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 426008982:
                                        if (next.equals("categoryLve3")) {
                                            Intrinsics.e(string);
                                            this.f54122t = StringsKt.v(string);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 426008983:
                                        if (next.equals("categoryLve4")) {
                                            Intrinsics.e(string);
                                            this.f54123u = StringsKt.v(string);
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                            } else if (next.equals("grade")) {
                                this.f54124v = string;
                            }
                        } else if (next.equals("sort")) {
                            if (Intrinsics.c(string, "Latest")) {
                                tabType = TabType.LATEST;
                            } else if (Intrinsics.c(string, "New")) {
                                tabType = TabType.HOTTEST;
                            } else {
                                tabType = TabType.FOR_U;
                            }
                            this.f54115m = tabType;
                        }
                    }
                    hashMap.put(next, string);
                }
                a.C0299a aVar = lg.a.f27369a;
                aVar.c("UGCFilterFragment", "initDefaultSelect: filterMap=" + hashMap, false);
            } catch (Exception e11) {
                a.C0299a aVar2 = lg.a.f27369a;
                String message = e11.getMessage();
                aVar2.i("UGCFilterFragment", "initDefaultSelect: parse filterJson failed: " + message, true);
            }
        }
        return hashMap;
    }

    private final void k1() {
        RecyclerView recyclerView;
        if (this.f54126x == null) {
            hl.b bVar = new hl.b(0.6f, new c(this), false, 4, (DefaultConstructorMarker) null);
            bVar.l(2);
            o oVar = (o) getMViewBinding();
            if (!(oVar == null || (recyclerView = oVar.f61501c) == null)) {
                recyclerView.addOnScrollListener(bVar);
            }
            this.f54126x = bVar;
        }
    }

    private final void l1() {
        UGCFilterExpandView uGCFilterExpandView = this.f54113k;
        UGCFilterExpandView uGCFilterExpandView2 = null;
        if (uGCFilterExpandView == null) {
            Intrinsics.z("filterView");
            uGCFilterExpandView = null;
        }
        uGCFilterExpandView.setFilterViewModel(this.f54110h);
        UGCFilterExpandView uGCFilterExpandView3 = this.f54113k;
        if (uGCFilterExpandView3 == null) {
            Intrinsics.z("filterView");
        } else {
            uGCFilterExpandView2 = uGCFilterExpandView3;
        }
        uGCFilterExpandView2.setOnSelectionChanged(new v(this));
    }

    /* access modifiers changed from: private */
    public final void loadData() {
        startLoading();
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f54116n;
        aVar.c("UGCFilterFragment", "loadData: category=" + str, false);
        UGCFilterViewModel uGCFilterViewModel = this.f54110h;
        if (uGCFilterViewModel != null) {
            uGCFilterViewModel.i(this.f54116n);
        }
    }

    private final void loadMore() {
        A1(false);
    }

    /* access modifiers changed from: private */
    public static final Unit m1(UGCFilterFragment uGCFilterFragment, String str, String str2, String str3, String str4) {
        UGCFilterItem uGCFilterItem;
        UGCFilterItem uGCFilterItem2;
        UGCFilterItem uGCFilterItem3;
        Integer num;
        Integer num2;
        Integer num3;
        RecyclerView recyclerView;
        a.C0299a aVar = lg.a.f27369a;
        UGCFilterViewModel uGCFilterViewModel = uGCFilterFragment.f54110h;
        UGCFilterExpandView uGCFilterExpandView = null;
        if (uGCFilterViewModel != null) {
            uGCFilterItem = uGCFilterViewModel.h(str);
        } else {
            uGCFilterItem = null;
        }
        UGCFilterViewModel uGCFilterViewModel2 = uGCFilterFragment.f54110h;
        if (uGCFilterViewModel2 != null) {
            uGCFilterItem2 = uGCFilterViewModel2.h(str2);
        } else {
            uGCFilterItem2 = null;
        }
        UGCFilterViewModel uGCFilterViewModel3 = uGCFilterFragment.f54110h;
        if (uGCFilterViewModel3 != null) {
            uGCFilterItem3 = uGCFilterViewModel3.h(str3);
        } else {
            uGCFilterItem3 = null;
        }
        aVar.c("UGCFilterFragment", "filter selection changed: lv2=" + str + " data=" + uGCFilterItem + ", lv3=" + str2 + "  data=" + uGCFilterItem2 + ", lv4=" + str3 + " selectedGradeId=" + str4 + " data=" + uGCFilterItem3, false);
        if (str != null) {
            num = StringsKt.v(str);
        } else {
            num = null;
        }
        uGCFilterFragment.f54121s = num;
        if (str2 != null) {
            num2 = StringsKt.v(str2);
        } else {
            num2 = null;
        }
        uGCFilterFragment.f54122t = num2;
        if (str3 != null) {
            num3 = StringsKt.v(str3);
        } else {
            num3 = null;
        }
        uGCFilterFragment.f54123u = num3;
        uGCFilterFragment.f54124v = str4;
        UGCFilterExpandView uGCFilterExpandView2 = uGCFilterFragment.f54113k;
        if (uGCFilterExpandView2 == null) {
            Intrinsics.z("filterView");
            uGCFilterExpandView2 = null;
        }
        uGCFilterFragment.f54124v = uGCFilterExpandView2.getSelectedIds().get("grade");
        UGCFilterExpandView uGCFilterExpandView3 = uGCFilterFragment.f54113k;
        if (uGCFilterExpandView3 == null) {
            Intrinsics.z("filterView");
        } else {
            uGCFilterExpandView = uGCFilterExpandView3;
        }
        uGCFilterExpandView.collapseAll();
        hl.b bVar = uGCFilterFragment.f54126x;
        if (bVar != null) {
            bVar.e();
        }
        uGCFilterFragment.f54114l = 1;
        uGCFilterFragment.A1(true);
        o oVar = (o) uGCFilterFragment.getMViewBinding();
        if (!(oVar == null || (recyclerView = oVar.f61501c) == null)) {
            recyclerView.scrollToPosition(0);
        }
        return Unit.f74408a;
    }

    private final void n1() {
        List<UGCFilterItem> items;
        this.f54120r.clear();
        UGCFilterResponse uGCFilterResponse = this.f54119q;
        if (uGCFilterResponse != null && (items = uGCFilterResponse.getItems()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object next : items) {
                String parentId = ((UGCFilterItem) next).getParentId();
                if (parentId == null) {
                    parentId = "4";
                }
                Object obj = linkedHashMap.get(parentId);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(parentId, obj);
                }
                ((List) obj).add(next);
            }
            this.f54120r.putAll(linkedHashMap);
            a.C0299a aVar = lg.a.f27369a;
            int size = this.f54120r.size();
            aVar.c("UGCFilterFragment", "initFilterMap: tree size=" + size, false);
        }
    }

    private final void o1() {
        boolean z10;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        o oVar;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        int e12 = e1();
        OffsetGridLayoutManager offsetGridLayoutManager = new OffsetGridLayoutManager(getContext(), e12, 1, false);
        o oVar2 = (o) getMViewBinding();
        if (!(oVar2 == null || (recyclerView4 = oVar2.f61501c) == null)) {
            recyclerView4.setLayoutManager(offsetGridLayoutManager);
        }
        if (HomeTabId.Companion.h(Integer.valueOf(e0()), false) || StringsKt.H(UGCVideoType.EDUCATION.getValue(), this.f54116n, true)) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.transsion.home.adapter.filter.a aVar = new com.transsion.home.adapter.filter.a(new ArrayList(), this.f54126x, (LayoutStyle) null, e12, z10);
        aVar.h0().z(true);
        aVar.h0().y(true);
        aVar.h0().D(new w(this));
        aVar.R0(new d());
        aVar.w1(new x(this));
        this.f54109g = aVar;
        o oVar3 = (o) getMViewBinding();
        if (!(oVar3 == null || (recyclerView2 = oVar3.f61501c) == null || recyclerView2.getItemDecorationCount() >= 1 || (oVar = (o) getMViewBinding()) == null || (recyclerView3 = oVar.f61501c) == null)) {
            recyclerView3.addItemDecoration(new ig.b(a0.a(4.0f), a0.a(4.0f), a0.a(16.0f), a0.a(16.0f)));
        }
        o oVar4 = (o) getMViewBinding();
        if (oVar4 != null && (recyclerView = oVar4.f61501c) != null) {
            recyclerView.setAdapter(this.f54109g);
        }
    }

    /* access modifiers changed from: private */
    public static final void p1(UGCFilterFragment uGCFilterFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            uGCFilterFragment.loadMore();
            return;
        }
        uh.b.f35468a.d(R$string.no_network_toast);
        o oVar = (o) uGCFilterFragment.getMViewBinding();
        if (oVar != null && (recyclerView = oVar.f61501c) != null) {
            recyclerView.postDelayed(new b0(uGCFilterFragment), 500);
        }
    }

    /* access modifiers changed from: private */
    public static final void q1(UGCFilterFragment uGCFilterFragment) {
        r6.f h02;
        com.transsion.home.adapter.filter.a aVar = uGCFilterFragment.f54109g;
        if (aVar != null && (h02 = aVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void r1(UGCFilterFragment uGCFilterFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        String str;
        String str2;
        UGCVideoBelongToCollection belongToCollection;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof UGCFilterVideoItem) {
            a.C0299a aVar = lg.a.f27369a;
            UGCFilterVideoItem uGCFilterVideoItem = (UGCFilterVideoItem) item;
            String videoId = uGCFilterVideoItem.getVideoId();
            String title = uGCFilterVideoItem.getTitle();
            aVar.c("UGCFilterFragment", "click ugc video: id=" + videoId + ", title=" + title, false);
            ov.c.f(uGCFilterVideoItem.getContent(), (Integer) null, (String) null, 3, (Object) null);
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", WebConstants.FIELD_ITEM);
            hashMap.put("rank_category", WebConstants.FIELD_ITEM);
            String str3 = uGCFilterFragment.f54118p;
            String str4 = "";
            if (str3 == null) {
                str3 = str4;
            }
            hashMap.put("from_opt_id", str3);
            UGCVideo video = uGCFilterVideoItem.getContent().getVideo();
            if (video == null || (belongToCollection = video.getBelongToCollection()) == null || (str = belongToCollection.getCollectionId()) == null) {
                str = str4;
            }
            hashMap.put("belong_to_collection_id", str);
            String videoId2 = uGCFilterVideoItem.getVideoId();
            if (videoId2 == null) {
                videoId2 = str4;
            }
            hashMap.put("content_id", videoId2);
            UGCVideo video2 = uGCFilterVideoItem.getContent().getVideo();
            if (video2 == null || (str2 = video2.getSubjectId()) == null) {
                str2 = str4;
            }
            hashMap.put("refer_subject_id", str2);
            hashMap.put("content_type", "ugc_video");
            hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            String ops = uGCFilterVideoItem.getOps();
            if (ops != null) {
                str4 = ops;
            }
            hashMap.put("ops", str4);
            com.transsion.baselib.helper.a.f52514a.f("/home/ugc_filter", hashMap);
        }
    }

    private final void s1(View view) {
        n0 n0Var = this.f54112j;
        n0 n0Var2 = null;
        if (n0Var == null) {
            Intrinsics.z("headerBinding");
            n0Var = null;
        }
        ConstraintLayout constraintLayout = n0Var.f61494c;
        Intrinsics.g(constraintLayout, "llTabMovie");
        n0 n0Var3 = this.f54112j;
        if (n0Var3 == null) {
            Intrinsics.z("headerBinding");
        } else {
            n0Var2 = n0Var3;
        }
        TabLayout tabLayout = n0Var2.f61498g;
        Intrinsics.g(tabLayout, "tabMovie");
        jg.c.k(constraintLayout);
        tabLayout.removeAllTabs();
        int i11 = 0;
        for (Object next : CollectionsKt.o(getString(com.transsion.home.R$string.item_filter_for_u), getString(com.transsion.home.R$string.item_filter_latest), getString(com.transsion.home.R$string.item_filter_hottest))) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            String str = (String) next;
            int i13 = b.f54129a[this.f54115m.ordinal()];
            boolean z10 = true;
            if (i13 != 1) {
                if (i13 != 2) {
                    if (i13 != 3) {
                        throw new NoWhenBranchMatchedException();
                    } else if (i11 == 2) {
                        TabLayout.Tab newTab = tabLayout.newTab();
                        Intrinsics.g(newTab, "newTab(...)");
                        Intrinsics.e(str);
                        D1(newTab, str, z10);
                        tabLayout.addTab(newTab, z10);
                        i11 = i12;
                    }
                } else if (i11 == 1) {
                    TabLayout.Tab newTab2 = tabLayout.newTab();
                    Intrinsics.g(newTab2, "newTab(...)");
                    Intrinsics.e(str);
                    D1(newTab2, str, z10);
                    tabLayout.addTab(newTab2, z10);
                    i11 = i12;
                }
            } else if (i11 == 0) {
                TabLayout.Tab newTab22 = tabLayout.newTab();
                Intrinsics.g(newTab22, "newTab(...)");
                Intrinsics.e(str);
                D1(newTab22, str, z10);
                tabLayout.addTab(newTab22, z10);
                i11 = i12;
            }
            z10 = false;
            TabLayout.Tab newTab222 = tabLayout.newTab();
            Intrinsics.g(newTab222, "newTab(...)");
            Intrinsics.e(str);
            D1(newTab222, str, z10);
            tabLayout.addTab(newTab222, z10);
            i11 = i12;
        }
        tabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new e(this));
    }

    private final void showLoadingView() {
        n0 n0Var = this.f54112j;
        if (n0Var == null) {
            Intrinsics.z("headerBinding");
            n0Var = null;
        }
        ViewStub viewStub = n0Var.f61495d;
        Intrinsics.g(viewStub, "loadingStub");
        viewStub.setLayoutResource(d1());
        if (this.C == null) {
            this.C = viewStub.inflate();
        }
        View view = this.C;
        if (view != null) {
            jg.c.k(view);
        }
    }

    private final void t1(View view) {
        f0 f0Var;
        ConstraintLayout constraintLayout;
        RecyclerView recyclerView;
        SwipeRefreshLayout swipeRefreshLayout;
        SwipeRefreshLayout swipeRefreshLayout2;
        o oVar = (o) getMViewBinding();
        if (!(oVar == null || (swipeRefreshLayout2 = oVar.f61502d) == null)) {
            swipeRefreshLayout2.setEnabled(false);
        }
        o oVar2 = (o) getMViewBinding();
        if (!(oVar2 == null || (swipeRefreshLayout = oVar2.f61502d) == null)) {
            swipeRefreshLayout.setOnRefreshListener(new y(this));
        }
        o oVar3 = (o) getMViewBinding();
        if (!(oVar3 == null || (recyclerView = oVar3.f61501c) == null)) {
            recyclerView.addOnScrollListener(new f(this, view));
        }
        o oVar4 = (o) getMViewBinding();
        if (oVar4 != null && (f0Var = oVar4.f61500b) != null && (constraintLayout = f0Var.f61395c) != null) {
            constraintLayout.setOnClickListener(new z(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void u1(UGCFilterFragment uGCFilterFragment) {
        uGCFilterFragment.c0();
    }

    /* access modifiers changed from: private */
    public static final void v1(UGCFilterFragment uGCFilterFragment, View view) {
        RecyclerView recyclerView;
        o oVar = (o) uGCFilterFragment.getMViewBinding();
        if (oVar != null && (recyclerView = oVar.f61501c) != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit w1(UGCFilterFragment uGCFilterFragment, BaseDto baseDto) {
        String str;
        SwipeRefreshLayout swipeRefreshLayout;
        int i11;
        List<UGCFilterItem> items;
        if (baseDto == null || !Intrinsics.c(baseDto.getCode(), "0")) {
            o oVar = (o) uGCFilterFragment.getMViewBinding();
            if (!(oVar == null || (swipeRefreshLayout = oVar.f61502d) == null)) {
                swipeRefreshLayout.postDelayed(new a0(uGCFilterFragment), 200);
            }
            a.C0299a aVar = lg.a.f27369a;
            String str2 = null;
            if (baseDto != null) {
                str = baseDto.getCode();
            } else {
                str = null;
            }
            if (baseDto != null) {
                str2 = baseDto.getMsg();
            }
            aVar.i("UGCFilterFragment", "getFilterItems failed: code=" + str + ", msg=" + str2, true);
            return Unit.f74408a;
        }
        a.C0299a aVar2 = lg.a.f27369a;
        UGCFilterResponse uGCFilterResponse = (UGCFilterResponse) baseDto.getData();
        if (uGCFilterResponse == null || (items = uGCFilterResponse.getItems()) == null) {
            i11 = 0;
        } else {
            i11 = items.size();
        }
        aVar2.c("UGCFilterFragment", "getFilterItems success: items size=" + i11, false);
        UGCFilterResponse uGCFilterResponse2 = (UGCFilterResponse) baseDto.getData();
        if (uGCFilterResponse2 != null) {
            uGCFilterFragment.hideLoading();
            uGCFilterFragment.f54119q = uGCFilterResponse2;
            uGCFilterFragment.n1();
            uGCFilterFragment.i1();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void x1(UGCFilterFragment uGCFilterFragment) {
        if (uGCFilterFragment.isAdded() && !uGCFilterFragment.isDetached() && !uGCFilterFragment.isRemoving()) {
            uGCFilterFragment.hideLoading();
            uGCFilterFragment.H1(uGCFilterFragment.getString(com.transsnet.downloader.R$string.str_ad_video_error_tips));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit y1(UGCFilterFragment uGCFilterFragment, RefreshBaseDto refreshBaseDto) {
        String str;
        List<Object> data;
        r6.f h02;
        com.transsion.home.adapter.filter.a aVar;
        r6.f h03;
        SwipeRefreshLayout swipeRefreshLayout;
        SwipeRefreshLayout swipeRefreshLayout2;
        HashMap g11;
        List<UGCContent> items;
        UGCContent uGCContent;
        UGCVideo video;
        List<Object> data2;
        HashMap g12;
        List<UGCContent> items2;
        UGCContent uGCContent2;
        UGCVideo video2;
        SwipeRefreshLayout swipeRefreshLayout3;
        o oVar = (o) uGCFilterFragment.getMViewBinding();
        if (!(oVar == null || (swipeRefreshLayout3 = oVar.f61502d) == null)) {
            swipeRefreshLayout3.setEnabled(true);
        }
        String str2 = null;
        if (refreshBaseDto == null || !Intrinsics.c(refreshBaseDto.getCode(), "0")) {
            if (refreshBaseDto == null || !refreshBaseDto.isRefresh()) {
                com.transsion.home.adapter.filter.a aVar2 = uGCFilterFragment.f54109g;
                if (!(aVar2 == null || (h02 = aVar2.h0()) == null || !h02.r() || (aVar = uGCFilterFragment.f54109g) == null || (h03 = aVar.h0()) == null)) {
                    h03.v();
                }
            } else {
                o oVar2 = (o) uGCFilterFragment.getMViewBinding();
                if (!(oVar2 == null || (swipeRefreshLayout = oVar2.f61502d) == null || !swipeRefreshLayout.isRefreshing())) {
                    o oVar3 = (o) uGCFilterFragment.getMViewBinding();
                    if (!(oVar3 == null || (swipeRefreshLayout2 = oVar3.f61502d) == null)) {
                        swipeRefreshLayout2.setRefreshing(false);
                    }
                    uGCFilterFragment.n0();
                }
            }
            com.transsion.home.adapter.filter.a aVar3 = uGCFilterFragment.f54109g;
            if (aVar3 == null || (data = aVar3.getData()) == null || data.size() != 0) {
                if (!m.f34545a.e()) {
                    uh.b.f35468a.d(R$string.no_network_toast);
                } else {
                    uh.b.f35468a.d(com.transsnet.downloader.R$string.str_ad_video_error_tips);
                }
                a.C0299a aVar4 = lg.a.f27369a;
                if (refreshBaseDto != null) {
                    str = refreshBaseDto.getCode();
                } else {
                    str = null;
                }
                if (refreshBaseDto != null) {
                    str2 = refreshBaseDto.getMsg();
                }
                aVar4.i("UGCFilterFragment", "getUGCContentList failed: code=" + str + ", msg=" + str2, true);
                return Unit.f74408a;
            }
            if (!m.f34545a.e()) {
                uGCFilterFragment.E1();
            } else {
                uGCFilterFragment.H1(uGCFilterFragment.getString(com.transsnet.downloader.R$string.str_ad_video_error_tips));
            }
            return Unit.f74408a;
        }
        hj.b logViewConfig = uGCFilterFragment.getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        com.transsion.home.adapter.filter.a aVar5 = uGCFilterFragment.f54109g;
        if (aVar5 == null || (data2 = aVar5.getData()) == null || !data2.isEmpty() || uGCFilterFragment.A || uGCFilterFragment.f54128z <= 0) {
            hj.b logViewConfig2 = uGCFilterFragment.getLogViewConfig();
            if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
                UGCContentList uGCContentList = (UGCContentList) refreshBaseDto.getData();
                if (!(uGCContentList == null || (items = uGCContentList.getItems()) == null || (uGCContent = (UGCContent) CollectionsKt.k0(items)) == null || (video = uGCContent.getVideo()) == null)) {
                    str2 = video.getOps();
                }
                g11.put("ops", str2);
            }
        } else {
            long currentTimeMillis = System.currentTimeMillis() - uGCFilterFragment.f54128z;
            hj.b logViewConfig3 = uGCFilterFragment.getLogViewConfig();
            if (!(logViewConfig3 == null || (g12 = logViewConfig3.g()) == null)) {
                g12.put("load_duration", String.valueOf(currentTimeMillis));
                UGCContentList uGCContentList2 = (UGCContentList) refreshBaseDto.getData();
                if (!(uGCContentList2 == null || (items2 = uGCContentList2.getItems()) == null || (uGCContent2 = (UGCContent) CollectionsKt.k0(items2)) == null || (video2 = uGCContent2.getVideo()) == null)) {
                    str2 = video2.getOps();
                }
                g12.put("ops", str2);
            }
            uGCFilterFragment.A = true;
        }
        UGCContentList uGCContentList3 = (UGCContentList) refreshBaseDto.getData();
        if (uGCContentList3 != null) {
            uGCFilterFragment.K1(uGCContentList3, refreshBaseDto.isRefresh());
            View view = uGCFilterFragment.B;
            if (view != null) {
                jg.c.g(view);
            }
        }
        uGCFilterFragment.hideLoading();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit z1(UGCFilterFragment uGCFilterFragment, UGCFilterItem uGCFilterItem) {
        if (uGCFilterItem != null) {
            a.C0299a aVar = lg.a.f27369a;
            String categoryId = uGCFilterItem.getCategoryId();
            String name = uGCFilterItem.getName();
            aVar.c("UGCFilterFragment", "selectFilterItemLiveData changed: id=" + categoryId + ", name=" + name, false);
            uGCFilterFragment.B1(uGCFilterItem);
            hl.b bVar = uGCFilterFragment.f54126x;
            if (bVar != null) {
                bVar.e();
            }
        }
        return Unit.f74408a;
    }

    public void c0() {
        super.c0();
        this.f54114l = 1;
        A1(true);
        hl.b bVar = this.f54126x;
        if (bVar != null) {
            bVar.e();
        }
    }

    public RecyclerView f0() {
        o oVar = (o) getMViewBinding();
        if (oVar != null) {
            return oVar.f61501c;
        }
        return null;
    }

    /* renamed from: f1 */
    public o getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        o c11 = o.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String g0() {
        int e12 = e1();
        if (e12 == 2) {
            return "HomeFragmentListGrid2TemplateAd";
        }
        if (e12 != 3) {
            return "HomeFragmentListLinearTemplateAd";
        }
        return "HomeFragmentListGrid3TemplateAd";
    }

    public void hideLoading() {
        g1();
    }

    public void initView(View view, Bundle bundle) {
        f0 f0Var;
        ConstraintLayout constraintLayout;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initView(view, bundle);
        this.f54110h = (UGCFilterViewModel) new v0((y0) this).a(UGCFilterViewModel.class);
        n0 n0Var = null;
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.ugc_header_filter, (ViewGroup) null);
        n0 a11 = n0.a(inflate);
        this.f54112j = a11;
        if (a11 == null) {
            Intrinsics.z("headerBinding");
        } else {
            n0Var = a11;
        }
        this.f54113k = n0Var.f61493b;
        l1();
        Intrinsics.e(inflate);
        s1(inflate);
        k1();
        o1();
        t1(inflate);
        com.transsion.home.adapter.filter.a aVar = this.f54109g;
        if (aVar != null) {
            BaseQuickAdapter.y(aVar, inflate, 0, 0, 6, (Object) null);
        }
        initViewModel();
        setNetListener(new g(this));
        this.f54111i = inflate;
        int color = androidx.core.content.b.getColor(requireContext(), R$color.module_01);
        o oVar = (o) getMViewBinding();
        if (oVar != null && (f0Var = oVar.f61500b) != null && (constraintLayout = f0Var.f61395c) != null) {
            constraintLayout.setBackgroundColor(color);
        }
    }

    public void l0(int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        Integer num;
        List<Object> data;
        List<Object> data2;
        Intrinsics.h(biddingNativeManager, "wrapperNativeManager");
        if (biddingNativeManager != null) {
            UGCFilterVideoItem a11 = UGCFilterVideoItem.Companion.a(biddingNativeManager, this.f54116n, Y0());
            com.transsion.home.adapter.filter.a aVar = this.f54109g;
            if (aVar == null || (data2 = aVar.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i11 < 0 || i11 > i12) {
                com.transsion.home.adapter.filter.a aVar2 = this.f54109g;
                if (aVar2 != null) {
                    aVar2.p(a11);
                }
            } else {
                com.transsion.home.adapter.filter.a aVar3 = this.f54109g;
                if (aVar3 != null) {
                    aVar3.n(i11, a11);
                }
            }
            a.C0299a aVar4 = lg.a.f27369a;
            com.transsion.home.adapter.filter.a aVar5 = this.f54109g;
            if (aVar5 == null || (data = aVar5.getData()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(data.size());
            }
            aVar4.c("UGCFilterFragment", "onAdCallback: insert ad at position=" + i11 + ", total size=" + num, false);
        }
    }

    public void lazyLoadData() {
        loadData();
    }

    public hj.b newLogViewConfig() {
        return new hj.b("/home/ugc_filter", false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        HashMap g11;
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("category")) == null) {
            str = "Education";
        }
        this.f54116n = str;
        if (str.length() == 0) {
            this.f54116n = "Education";
        }
        Bundle arguments2 = getArguments();
        String str3 = "";
        if (arguments2 == null || (str2 = arguments2.getString("filter_json")) == null) {
            str2 = str3;
        }
        this.f54117o = str2;
        Bundle arguments3 = getArguments();
        if (!(arguments3 == null || (string = arguments3.getString("fromOptId")) == null)) {
            str3 = string;
        }
        this.f54118p = str3;
        a.C0299a aVar = lg.a.f27369a;
        String str4 = this.f54116n;
        String str5 = this.f54117o;
        aVar.c("UGCFilterFragment", "onCreate: category=" + str4 + ", filterJson=" + str5, false);
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            g11.put(WebConstants.PAGE_FROM, i.f61672a.i());
            g11.put("from_opt_id", this.f54118p);
        }
    }

    public void onDestroyView() {
        b0 o11;
        b0 k11;
        this.f54114l = 1;
        UGCFilterViewModel uGCFilterViewModel = this.f54110h;
        if (!(uGCFilterViewModel == null || (k11 = uGCFilterViewModel.k()) == null)) {
            k11.q((Object) null);
        }
        UGCFilterViewModel uGCFilterViewModel2 = this.f54110h;
        if (!(uGCFilterViewModel2 == null || (o11 = uGCFilterViewModel2.o()) == null)) {
            o11.q((Object) null);
        }
        lg.a.f27369a.c("UGCFilterFragment", "onDestroyView: clear data", false);
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        int e02 = e0();
        k.h((String) null, this, z10, "tabId=" + e02, 1, (Object) null);
        if (!isResumed()) {
            return;
        }
        if (z10) {
            logPause();
        } else {
            logResume();
        }
    }

    public void onPause() {
        super.onPause();
        hl.b bVar = this.f54126x;
        if (bVar != null) {
            bVar.e();
        }
        int e02 = e0();
        k.l((String) null, this, "tabId=" + e02, 1, (Object) null);
    }

    public void onResume() {
        com.transsion.home.adapter.filter.a aVar;
        List<Object> data;
        super.onResume();
        View view = this.B;
        if (view != null && jg.c.i(view) && m.f34545a.e() && (aVar = this.f54109g) != null && (data = aVar.getData()) != null && data.isEmpty()) {
            View view2 = this.B;
            if (view2 != null) {
                jg.c.g(view2);
            }
            loadData();
        }
        int e02 = e0();
        boolean isVisible = isVisible();
        k.p((String) null, this, "tabId=" + e02 + " visible=" + isVisible, 1, (Object) null);
    }

    public void startLoading() {
        showLoadingView();
    }

    /* compiled from: source */
    public static final class e implements TabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCFilterFragment f54131a;

        e(UGCFilterFragment uGCFilterFragment) {
            this.f54131a = uGCFilterFragment;
        }

        public void onTabSelected(TabLayout.Tab tab) {
            int i11;
            TabType tabType;
            UGCFilterFragment uGCFilterFragment = this.f54131a;
            if (tab != null) {
                i11 = tab.getPosition();
            } else {
                i11 = 0;
            }
            if (i11 == 0) {
                tabType = TabType.FOR_U;
            } else if (i11 != 1) {
                tabType = TabType.HOTTEST;
            } else {
                tabType = TabType.LATEST;
            }
            uGCFilterFragment.f54115m = tabType;
            if (tab != null) {
                this.f54131a.X0(tab, true);
            }
            hl.b K0 = this.f54131a.f54126x;
            if (K0 != null) {
                K0.e();
            }
            this.f54131a.f54114l = 1;
            this.f54131a.A1(true);
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            if (tab != null) {
                this.f54131a.X0(tab, false);
            }
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }
    }
}
