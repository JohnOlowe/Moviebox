package com.transsion.shorttv.ui.fragment;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.o;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.fragment.PageStatusFragment;
import com.transsion.shorttv.base.widget.NpaGridLayoutManager;
import com.transsion.shorttv.base.widget.SafeRecyclerView;
import com.transsion.shorttv.base.widget.StateView;
import com.transsion.shorttv.base.widget.k;
import com.transsion.shorttv.bean.BannerBean;
import com.transsion.shorttv.bean.BannerData;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.CustomData;
import com.transsion.shorttv.bean.Image;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.OperatingResp;
import com.transsion.shorttv.bean.Pager;
import com.transsion.shorttv.bean.PlayListItem;
import com.transsion.shorttv.bean.PlayUrl;
import com.transsion.shorttv.bean.RankingData;
import com.transsion.shorttv.bean.RankingListData;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTVRespData;
import com.transsion.shorttv.bean.ShortTvItemType;
import com.transsion.shorttv.bean.SingleImagePage;
import com.transsion.shorttv.bean.SkuInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.SubjectDl;
import com.transsion.shorttv.bean.Trailer;
import com.transsion.shorttv.ui.adapter.ShortTVBannerAdapter;
import com.transsion.shorttv.ui.widget.ShortTVBannerView;
import com.transsion.shorttv.ui.widget.ShortTVDiscoverHeaderView;
import com.transsion.shorttv.ui.widget.ShortTVFavoriteView;
import com.transsion.shorttv.ui.widget.ShortTvCategoryView;
import com.transsion.shorttv.ui.widget.ShortTvLoadMoreView;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import lh.a;
import ms.q0;
import ms.x;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002Û\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u0019\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u0019\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J\u001f\u0010$\u001a\u00020\u00052\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00052\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\"H\u0002¢\u0006\u0004\b(\u0010%J'\u0010.\u001a\u00020\u00052\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0005H\u0002¢\u0006\u0004\b0\u0010\u0004J\u0017\u00102\u001a\u00020\u00052\u0006\u00101\u001a\u00020)H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020)2\u0006\u0010\u000b\u001a\u00020#H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0005H\u0002¢\u0006\u0004\b7\u0010\u0004J\u000f\u00108\u001a\u00020\u0005H\u0002¢\u0006\u0004\b8\u0010\u0004J\u001f\u0010<\u001a\u00020\u00052\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\u0010H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0005H\u0002¢\u0006\u0004\b>\u0010\u0004J\u0017\u0010A\u001a\u00020\u00022\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0005H\u0016¢\u0006\u0004\bF\u0010\u0004J\u000f\u0010G\u001a\u00020\u0005H\u0016¢\u0006\u0004\bG\u0010\u0004J\r\u0010H\u001a\u00020\u0005¢\u0006\u0004\bH\u0010\u0004J\u000f\u0010I\u001a\u00020\u0005H\u0016¢\u0006\u0004\bI\u0010\u0004J\u000f\u0010J\u001a\u00020\u0005H\u0016¢\u0006\u0004\bJ\u0010\u0004J)\u0010O\u001a\u00020\u00052\u0006\u0010L\u001a\u00020K2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050M¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0005H\u0016¢\u0006\u0004\bQ\u0010\u0004J\u000f\u0010R\u001a\u00020\u0005H\u0016¢\u0006\u0004\bR\u0010\u0004J/\u0010U\u001a\u00020\u00052\u000e\u0010S\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010T\u001a\u00020\u0010H\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0005H\u0016¢\u0006\u0004\bW\u0010\u0004J\u0017\u0010Z\u001a\u00020Y2\u0006\u0010X\u001a\u00020\u0010H\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020)H\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020YH\u0016¢\u0006\u0004\b^\u0010_J\u0011\u0010`\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\b`\u0010_J\u000f\u0010a\u001a\u00020)H\u0016¢\u0006\u0004\ba\u0010]J\u0017\u0010c\u001a\u00020\u00052\u0006\u0010b\u001a\u00020\u0010H\u0016¢\u0006\u0004\bc\u0010\u0013J\u000f\u0010d\u001a\u00020\u0005H\u0016¢\u0006\u0004\bd\u0010\u0004J\u000f\u0010e\u001a\u00020\u0005H\u0016¢\u0006\u0004\be\u0010\u0004J\u000f\u0010f\u001a\u00020CH\u0016¢\u0006\u0004\bf\u0010EJ\u000f\u0010g\u001a\u00020CH\u0016¢\u0006\u0004\bg\u0010EJ\u000f\u0010i\u001a\u00020hH\u0016¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u0005H\u0016¢\u0006\u0004\bk\u0010\u0004R\"\u0010p\u001a\n l*\u0004\u0018\u00010C0C8\u0004X\u0004¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010ER$\u0010x\u001a\u0004\u0018\u00010q8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\"\u0010}\u001a\u00020C8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\by\u0010n\u001a\u0004\bz\u0010E\"\u0004\b{\u0010|R*\u0010\u0001\u001a\u0004\u0018\u00010~8\u0004@\u0004X\u000e¢\u0006\u0017\n\u0005\b\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R!\u0010\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u00020\u00108\u0004@\u0004X\u000e¢\u0006\u0016\n\u0006\b\u0001\u0010\u0001\u001a\u0005\b\u0001\u0010\u0015\"\u0005\b\u0001\u0010\u0013R'\u0010\u0001\u001a\u00020\u00108\u0004@\u0004X\u000e¢\u0006\u0016\n\u0006\b\u0001\u0010\u0001\u001a\u0005\b\u0001\u0010\u0015\"\u0005\b\u0001\u0010\u0013R\u0019\u0010\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u0010\u0012\u0004\u0012\u00020C\u0012\u0005\u0012\u00030\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010£\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R!\u0010®\u0001\u001a\u00030ª\u00018BX\u0002¢\u0006\u0010\n\u0006\b«\u0001\u0010\u0001\u001a\u0006\b¬\u0001\u0010­\u0001R\u0019\u0010°\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010\u0001R\u001a\u0010´\u0001\u001a\u00030±\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u0019\u0010¶\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010\u0001R\u0017\u0010¸\u0001\u001a\u00020)8\u0002X\u0004¢\u0006\b\n\u0006\b·\u0001\u0010\u0001RH\u0010Á\u0001\u001a!\u0012\u0015\u0012\u00130\u0010¢\u0006\u000e\b¹\u0001\u0012\t\bº\u0001\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0005\u0018\u00010M8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R'\u0010Æ\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0005\u0018\u00010M8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010¼\u0001R\u0017\u0010È\u0001\u001a\u00020\u00108\u0002XD¢\u0006\b\n\u0006\bÇ\u0001\u0010\u0001R'\u0010Ì\u0001\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\bÉ\u0001\u0010\u0001\u001a\u0005\bÊ\u0001\u0010\u0015\"\u0005\bË\u0001\u0010\u0013R\u0019\u0010Î\u0001\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010\u0001R\u0018\u0010Ò\u0001\u001a\u00030Ï\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001c\u0010Ö\u0001\u001a\u0005\u0018\u00010Ó\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u0016\u0010Ø\u0001\u001a\u00020\u00108BX\u0004¢\u0006\u0007\u001a\u0005\b×\u0001\u0010\u0015R\u0016\u0010Ú\u0001\u001a\u00020)8BX\u0004¢\u0006\u0007\u001a\u0005\bÙ\u0001\u0010]¨\u0006Ü\u0001"}, d2 = {"Lcom/transsion/shorttv/ui/fragment/ShortTVDiscoverFragment;", "Lcom/transsion/shorttv/base/fragment/PageStatusFragment;", "Lms/x;", "<init>", "()V", "", "Y0", "Lcom/transsion/shorttv/bean/OperatingResp;", "M0", "(Lcom/transsion/shorttv/bean/OperatingResp;)Lcom/transsion/shorttv/bean/OperatingResp;", "Lcom/transsion/shorttv/bean/ShortTVRespData;", "data", "C1", "(Lcom/transsion/shorttv/bean/ShortTVRespData;)V", "z1", "(Lcom/transsion/shorttv/bean/OperatingResp;)V", "", "isBanner", "L0", "(Z)V", "W0", "()Z", "s1", "I0", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "K0", "(Landroidx/recyclerview/widget/RecyclerView;)V", "loadMore", "isRefresh", "k1", "j1", "H0", "t1", "", "Lcom/transsion/shorttv/bean/BannerData;", "v1", "(Ljava/util/List;)V", "Lcom/transsion/shorttv/bean/OperateItem;", "ops", "A1", "", "fromPosition", "toPosition", "", "positionOffset", "n1", "(IIF)V", "l1", "dy", "o1", "(I)V", "position", "m1", "(ILcom/transsion/shorttv/bean/BannerData;)V", "showLoading", "hideLoading", "Lcom/transsion/shorttv/bean/Subject;", "subject", "isDownloadView", "p1", "(Lcom/transsion/shorttv/bean/Subject;Z)V", "initAd", "Landroid/view/LayoutInflater;", "inflater", "V0", "(Landroid/view/LayoutInflater;)Lms/x;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "u1", "onStart", "initListener", "Landroidx/recyclerview/widget/RecyclerView$r;", "pageScrollListener", "Lkotlin/Function1;", "onLoaderSuccess", "B1", "(Landroidx/recyclerview/widget/RecyclerView$r;Lkotlin/jvm/functions/Function1;)V", "retryLoadData", "r1", "list", "hasMore", "E1", "(Ljava/util/List;ZZ)V", "D1", "isShowTitleLayout", "Landroid/view/View;", "getEmptyView", "(Z)Landroid/view/View;", "getScreenType", "()I", "getNoNetworkView", "()Landroid/view/View;", "getLoadingView", "T0", "hidden", "onHiddenChanged", "onResume", "onPause", "getPageName", "R0", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDestroy", "kotlin.jvm.PlatformType", "i", "Ljava/lang/String;", "getTAG", "TAG", "Lcom/transsion/shorttv/ui/adapter/h;", "j", "Lcom/transsion/shorttv/ui/adapter/h;", "S0", "()Lcom/transsion/shorttv/ui/adapter/h;", "setListAdapter", "(Lcom/transsion/shorttv/ui/adapter/h;)V", "listAdapter", "k", "getNextPage", "setNextPage", "(Ljava/lang/String;)V", "nextPage", "Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "l", "Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "getViewModel", "()Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "setViewModel", "(Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;)V", "viewModel", "Lss/a;", "m", "Lkotlin/Lazy;", "U0", "()Lss/a;", "recReport", "Lcom/transsion/shorttv/ui/widget/ShortTVFavoriteView;", "n", "Lcom/transsion/shorttv/ui/widget/ShortTVFavoriteView;", "favoriteHeaderView", "o", "Z", "isFirstStart", "setFirstStart", "p", "isFirstPageChange", "setFirstPageChange", "q", "I", "tabId", "", "Landroid/view/ViewGroup;", "r", "Ljava/util/Map;", "headerViewList", "Lms/q0;", "s", "Lms/q0;", "bannerBinding", "Lcom/transsion/shorttv/ui/adapter/ShortTVBannerAdapter;", "t", "Lcom/transsion/shorttv/ui/adapter/ShortTVBannerAdapter;", "bannerAdapter", "u", "Lcom/transsion/shorttv/bean/OperatingResp;", "curOperatingResp", "Lcom/transsion/shorttv/utils/a;", "v", "O0", "()Lcom/transsion/shorttv/utils/a;", "bannerDotHelper", "w", "bannerCurPosition", "", "x", "J", "bannerBrowseTime", "y", "hasAddedBanner", "z", "statusBarHeight", "Lkotlin/ParameterName;", "name", "A", "Lkotlin/jvm/functions/Function1;", "getListener", "()Lkotlin/jvm/functions/Function1;", "setListener", "(Lkotlin/jvm/functions/Function1;)V", "listener", "B", "Landroidx/recyclerview/widget/RecyclerView$r;", "subTabScrollListener", "C", "subTabLoadSuccessListener", "D", "mockServerNoBanner", "E", "getHasSlideOutBanner", "y1", "hasSlideOutBanner", "F", "mDy", "Lxr/b;", "G", "Lxr/b;", "exposureHelper", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "H", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "v3ListManager", "Q0", "hasTopTabs", "N0", "adjustNoBannerTopMarginPx", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class ShortTVDiscoverFragment extends PageStatusFragment<x> {
    public static final a I = new a((DefaultConstructorMarker) null);
    private Function1 A;
    private RecyclerView.r B;
    private Function1 C;
    private final boolean D;
    private boolean E;
    private int F;
    private final xr.b G = new xr.b(0.6f, new d(this), false, 4, (DefaultConstructorMarker) null);
    private BiddingListManager H;

    /* renamed from: i  reason: collision with root package name */
    private final String f65465i = getClass().getSimpleName();

    /* renamed from: j  reason: collision with root package name */
    private com.transsion.shorttv.ui.adapter.h f65466j;

    /* renamed from: k  reason: collision with root package name */
    private String f65467k = "1";

    /* renamed from: l  reason: collision with root package name */
    private ShortTvViewModel f65468l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f65469m = LazyKt.b(new a());

    /* renamed from: n  reason: collision with root package name */
    private ShortTVFavoriteView f65470n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f65471o = true;

    /* renamed from: p  reason: collision with root package name */
    private boolean f65472p = true;

    /* renamed from: q  reason: collision with root package name */
    private int f65473q = 13;

    /* renamed from: r  reason: collision with root package name */
    private Map f65474r = new LinkedHashMap();

    /* renamed from: s  reason: collision with root package name */
    private q0 f65475s;

    /* renamed from: t  reason: collision with root package name */
    private ShortTVBannerAdapter f65476t;

    /* renamed from: u  reason: collision with root package name */
    private OperatingResp f65477u;

    /* renamed from: v  reason: collision with root package name */
    private final Lazy f65478v = LazyKt.b(new j(this));
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public int f65479w = -1;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public long f65480x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f65481y;

    /* renamed from: z  reason: collision with root package name */
    private final int f65482z = com.blankj.utilcode.util.d.c();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ShortTVDiscoverFragment b(a aVar, boolean z10, Bundle bundle, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                bundle = null;
            }
            return aVar.a(z10, bundle);
        }

        public final ShortTVDiscoverFragment a(boolean z10, Bundle bundle) {
            Bundle bundle2;
            ShortTVDiscoverFragment shortTVDiscoverFragment = new ShortTVDiscoverFragment();
            if (bundle == null) {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("arg_has_top_tabs", z10);
            shortTVDiscoverFragment.setArguments(bundle2);
            return shortTVDiscoverFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f65483a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.transsion.shorttv.bean.ShortTvItemType[] r0 = com.transsion.shorttv.bean.ShortTvItemType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.shorttv.bean.ShortTvItemType r1 = com.transsion.shorttv.bean.ShortTvItemType.FILTER     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.shorttv.bean.ShortTvItemType r1 = com.transsion.shorttv.bean.ShortTvItemType.APPOINTMENT_LIST     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.shorttv.bean.ShortTvItemType r1 = com.transsion.shorttv.bean.ShortTvItemType.CUSTOM_DATA     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.shorttv.bean.ShortTvItemType r1 = com.transsion.shorttv.bean.ShortTvItemType.OP_SUBJECTS_MOVIE     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.shorttv.bean.ShortTvItemType r1 = com.transsion.shorttv.bean.ShortTvItemType.PLAY_LIST     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f65483a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment.b.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverFragment f65484a;

        c(ShortTVDiscoverFragment shortTVDiscoverFragment) {
            this.f65484a = shortTVDiscoverFragment;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            if (i12 > 0) {
                this.f65484a.K0(recyclerView);
            }
        }
    }

    /* compiled from: source */
    public static final class d implements xr.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverFragment f65485a;

        d(ShortTVDiscoverFragment shortTVDiscoverFragment) {
            this.f65485a = shortTVDiscoverFragment;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            xs.a aVar;
            Subject b11;
            List<Object> data;
            List<Object> data2;
            com.transsion.shorttv.ui.adapter.h S0 = this.f65485a.S0();
            if (S0 == null || (data2 = S0.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i12 > i11) {
                com.transsion.shorttv.ui.adapter.h S02 = this.f65485a.S0();
                if (S02 == null || (data = S02.getData()) == null) {
                    aVar = null;
                } else {
                    aVar = (xs.a) data.get(i11);
                }
                if (aVar != null && aVar.d() == 1 && (b11 = aVar.b()) != null) {
                    ShortTVDiscoverFragment shortTVDiscoverFragment = this.f65485a;
                    shortTVDiscoverFragment.U0().a(shortTVDiscoverFragment.getPageName(), b11, i11, Long.valueOf(j11), shortTVDiscoverFragment.R0());
                }
            }
        }
    }

    /* compiled from: source */
    public static final class e extends DiffUtil.e {
        e() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(xs.a aVar, xs.a aVar2) {
            String str;
            Intrinsics.h(aVar, "oldItem");
            Intrinsics.h(aVar2, "newItem");
            if (aVar.d() != 1 || aVar2.d() != 1) {
                return false;
            }
            Subject b11 = aVar.b();
            String str2 = null;
            if (b11 != null) {
                str = b11.getSubjectId();
            } else {
                str = null;
            }
            Subject b12 = aVar2.b();
            if (b12 != null) {
                str2 = b12.getSubjectId();
            }
            return Intrinsics.c(str, str2);
        }

        /* renamed from: b */
        public boolean areItemsTheSame(xs.a aVar, xs.a aVar2) {
            String str;
            Intrinsics.h(aVar, "oldItem");
            Intrinsics.h(aVar2, "newItem");
            if (aVar.d() != aVar2.d()) {
                return false;
            }
            if (aVar.d() != 1) {
                return Intrinsics.c(aVar, aVar2);
            }
            Subject b11 = aVar.b();
            String str2 = null;
            if (b11 != null) {
                str = b11.getSubjectId();
            } else {
                str = null;
            }
            Subject b12 = aVar2.b();
            if (b12 != null) {
                str2 = b12.getSubjectId();
            }
            return Intrinsics.c(str, str2);
        }
    }

    /* compiled from: source */
    public static final class f extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverFragment f65486e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ SafeRecyclerView f65487f;

        f(ShortTVDiscoverFragment shortTVDiscoverFragment, SafeRecyclerView safeRecyclerView) {
            this.f65486e = shortTVDiscoverFragment;
            this.f65487f = safeRecyclerView;
        }

        public int f(int i11) {
            BiddingNativeManager biddingNativeManager;
            boolean z10;
            xs.a aVar;
            Subject b11;
            com.transsion.shorttv.ui.adapter.h S0 = this.f65486e.S0();
            if (S0 == null || (aVar = (xs.a) S0.f0(i11)) == null || (b11 = aVar.b()) == null) {
                biddingNativeManager = null;
            } else {
                biddingNativeManager = b11.getNonAdDelegate();
            }
            if (biddingNativeManager != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            Context context = this.f65487f.getContext();
            Intrinsics.g(context, "getContext(...)");
            if (!ds.a.a(context) || z10) {
                return 2;
            }
            return 1;
        }
    }

    /* compiled from: source */
    public static final class g extends RecyclerView.l {
        g() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (recyclerView.getAdapter() == null) {
                return;
            }
            if (childAdapterPosition == 0) {
                rect.top = a0.a(0.0f);
            } else {
                rect.top = a0.a(16.0f);
            }
        }
    }

    /* compiled from: source */
    public static final class h extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        private int f65488a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverFragment f65489b;

        h(ShortTVDiscoverFragment shortTVDiscoverFragment) {
            this.f65489b = shortTVDiscoverFragment;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            x xVar;
            SafeRecyclerView safeRecyclerView;
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            if (i11 == 0 && (xVar = (x) this.f65489b.getMViewBinding()) != null && (safeRecyclerView = xVar.f75950b) != null && !safeRecyclerView.canScrollVertically(-1)) {
                ShortTVDiscoverFragment shortTVDiscoverFragment = this.f65489b;
                shortTVDiscoverFragment.L0(shortTVDiscoverFragment.W0());
                this.f65489b.y1(false);
                this.f65488a = 0;
            }
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            this.f65489b.o1(i12);
        }
    }

    /* compiled from: source */
    static final class i implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f65490a;

        i(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f65490a = function1;
        }

        public final Function a() {
            return this.f65490a;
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
            this.f65490a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class j extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVDiscoverFragment f65491a;

        j(ShortTVDiscoverFragment shortTVDiscoverFragment) {
            this.f65491a = shortTVDiscoverFragment;
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            ShortTVDiscoverFragment shortTVDiscoverFragment = this.f65491a;
            shortTVDiscoverFragment.n1(i11, shortTVDiscoverFragment.f65479w, f11);
        }

        public void onPageSelected(int i11) {
            if (this.f65491a.isResumed()) {
                this.f65491a.l1();
                this.f65491a.f65480x = System.currentTimeMillis();
            }
            this.f65491a.f65479w = i11;
        }
    }

    private final void A1(List list) {
        Context context;
        int i11;
        boolean z10;
        OperateItem operateItem;
        boolean z11;
        List<OperateItem> I0;
        int i12;
        com.transsion.shorttv.ui.adapter.h hVar;
        int i13;
        Object obj;
        if (isAdded() && !isDetached() && !isRemoving() && (context = getContext()) != null) {
            boolean a11 = ds.a.a(context);
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f65465i;
            Intrinsics.g(str, "TAG");
            a.C0299a.f(aVar, str, "setOtherOps ---", false, 4, (Object) null);
            String str2 = ShortTvItemType.FILTER.getValue() + "_";
            Iterator it = CollectionsKt.R0(this.f65474r.entrySet()).iterator();
            while (true) {
                i11 = 2;
                Unit unit = null;
                z10 = false;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                ViewGroup viewGroup = (ViewGroup) entry.getValue();
                if (!StringsKt.W(str3, str2, false, 2, (Object) null)) {
                    try {
                        Result.Companion companion = Result.Companion;
                        com.transsion.shorttv.ui.adapter.h hVar2 = this.f65466j;
                        if (hVar2 != null) {
                            hVar2.J0(viewGroup);
                            unit = Unit.f74408a;
                        }
                        Result.m1constructorimpl(unit);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        Result.m1constructorimpl(ResultKt.a(th2));
                    }
                    this.f65474r.remove(str3);
                }
            }
            if (list != null) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (Intrinsics.c(((OperateItem) obj).getType(), ShortTvItemType.FILTER.getValue())) {
                        break;
                    }
                }
                operateItem = (OperateItem) obj;
            } else {
                operateItem = null;
            }
            if (operateItem == null) {
                z11 = true;
            } else {
                if (list != null) {
                    Iterable iterable = list;
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        Iterator it3 = iterable.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (Intrinsics.c(((OperateItem) it3.next()).getType(), ShortTvItemType.FILTER.getValue())) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        z11 = true;
                    }
                }
                z11 = false;
            }
            Iterable keySet = this.f65474r.keySet();
            if (!(keySet instanceof Collection) || !((Collection) keySet).isEmpty()) {
                Iterator it4 = keySet.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        if (StringsKt.W((String) it4.next(), str2, false, 2, (Object) null)) {
                            z10 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z11 && !z10) {
                String str4 = ShortTvItemType.FILTER + "_1";
                if (this.f65481y) {
                    i13 = 2;
                } else {
                    i13 = 1;
                }
                com.transsion.shorttv.ui.adapter.h hVar3 = this.f65466j;
                if (hVar3 != null) {
                    ShortTvCategoryView shortTvCategoryView = new ShortTvCategoryView(context);
                    this.f65474r.put(str4, shortTvCategoryView);
                    BaseQuickAdapter.y(hVar3, shortTvCategoryView, i13, 0, 4, (Object) null);
                }
            }
            if (list != null && (I0 = CollectionsKt.I0(list, new ShortTVDiscoverFragment$setOtherOperation$$inlined$sortedBy$1())) != null) {
                for (OperateItem operateItem2 : I0) {
                    ShortTvItemType.a aVar2 = ShortTvItemType.Companion;
                    String type = operateItem2.getType();
                    if (type == null) {
                        type = "";
                    }
                    ShortTvItemType a12 = aVar2.a(type);
                    a.C0299a aVar3 = lg.a.f27369a;
                    String str5 = this.f65465i;
                    Intrinsics.g(str5, "TAG");
                    a.C0299a.f(aVar3, str5, "setOtherOps --type:" + a12 + "_" + operateItem2.getPosition() + "， " + operateItem2.getTitle(), false, 4, (Object) null);
                    if (a12 == null) {
                        i12 = -1;
                    } else {
                        i12 = b.f65483a[a12.ordinal()];
                    }
                    if ((i12 == i11 || i12 == 3 || i12 == 4 || i12 == 5) && (hVar = this.f65466j) != null) {
                        xs.a aVar4 = r3;
                        xs.a aVar5 = new xs.a(0, (View) null, (Subject) null, operateItem2, this.f65473q, a11, 6, (DefaultConstructorMarker) null);
                        hVar.p(aVar4);
                    }
                    i11 = 2;
                }
            }
        }
    }

    private final void C1(ShortTVRespData shortTVRespData) {
        String str;
        Integer num;
        boolean z10;
        Boolean hasMore;
        r6.f h02;
        com.transsion.shorttv.ui.adapter.h hVar;
        r6.f h03;
        com.transsion.shorttv.ui.adapter.h hVar2;
        List<Object> data;
        if (shortTVRespData != null) {
            Pager pager = shortTVRespData.getPager();
            if (pager == null || (str = pager.getNextPage()) == null) {
                str = "1";
            }
            this.f65467k = str;
            a.C0299a aVar = lg.a.f27369a;
            String str2 = this.f65465i;
            Intrinsics.g(str2, "TAG");
            String str3 = this.f65467k;
            List<Subject> items = shortTVRespData.getItems();
            Boolean bool = null;
            if (items != null) {
                num = Integer.valueOf(items.size());
            } else {
                num = null;
            }
            Pager pager2 = shortTVRespData.getPager();
            if (pager2 != null) {
                bool = pager2.getHasMore();
            }
            a.C0299a.f(aVar, str2, "updateTreadingList,nextPage :" + str3 + ", size:" + num + ", hasMore:" + bool, false, 4, (Object) null);
            List<Subject> items2 = shortTVRespData.getItems();
            boolean isRefresh = shortTVRespData.isRefresh();
            Pager pager3 = shortTVRespData.getPager();
            if (pager3 == null || (hasMore = pager3.getHasMore()) == null) {
                z10 = false;
            } else {
                z10 = hasMore.booleanValue();
            }
            E1(items2, isRefresh, z10);
        } else if (this.f65475s != null || !this.f65474r.isEmpty() || (hVar2 = this.f65466j) == null || (data = hVar2.getData()) == null || !data.isEmpty()) {
            com.transsion.shorttv.ui.adapter.h hVar3 = this.f65466j;
            if (hVar3 != null && (h02 = hVar3.h0()) != null && h02.r() && (hVar = this.f65466j) != null && (h03 = hVar.h0()) != null) {
                h03.v();
            }
        } else {
            D1();
        }
    }

    /* access modifiers changed from: private */
    public static final void F1(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        com.transsion.shorttv.ui.adapter.h hVar = shortTVDiscoverFragment.f65466j;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: private */
    public static final void G1(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        com.transsion.shorttv.ui.adapter.h hVar = shortTVDiscoverFragment.f65466j;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
    }

    private final void H0() {
        Context context;
        if (this.f65470n == null && (context = getContext()) != null) {
            ShortTVFavoriteView shortTVFavoriteView = new ShortTVFavoriteView(this, "collection", U0(), context);
            this.f65470n = shortTVFavoriteView;
            if (this.f65481y) {
                com.transsion.shorttv.ui.adapter.h hVar = this.f65466j;
                if (hVar != null) {
                    Intrinsics.e(shortTVFavoriteView);
                    BaseQuickAdapter.y(hVar, shortTVFavoriteView, 2, 0, 4, (Object) null);
                    return;
                }
                return;
            }
            com.transsion.shorttv.ui.adapter.h hVar2 = this.f65466j;
            if (hVar2 != null) {
                Intrinsics.e(shortTVFavoriteView);
                BaseQuickAdapter.y(hVar2, shortTVFavoriteView, 1, 0, 4, (Object) null);
            }
        }
    }

    private final void I0() {
        SafeRecyclerView safeRecyclerView;
        x xVar = (x) getMViewBinding();
        if (xVar != null && (safeRecyclerView = xVar.f75950b) != null) {
            safeRecyclerView.addOnScrollListener(new c(this));
        }
    }

    /* access modifiers changed from: private */
    public static final com.transsion.shorttv.utils.a J0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        return new com.transsion.shorttv.utils.a(shortTVDiscoverFragment.getPageName());
    }

    /* access modifiers changed from: private */
    public final void K0(RecyclerView recyclerView) {
        RecyclerView.m mVar;
        com.transsion.shorttv.ui.adapter.h hVar;
        LinearLayout Z;
        if (recyclerView != null) {
            mVar = recyclerView.getLayoutManager();
        } else {
            mVar = null;
        }
        if ((mVar instanceof LinearLayoutManager) && ((LinearLayoutManager) mVar).findFirstVisibleItemPosition() == 0 && (hVar = this.f65466j) != null && (Z = hVar.Z()) != null) {
            int childCount = Z.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = Z.getChildAt(i11);
                if ((childAt instanceof ShortTVDiscoverHeaderView) && childAt.getVisibility() == 0) {
                    ((ShortTVDiscoverHeaderView) childAt).clearExposureCache();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void L0(boolean z10) {
        int i11;
        x xVar;
        View view;
        if (!z10 || !W0()) {
            i11 = androidx.core.content.b.getColor(requireContext(), R$color.short_tv_bg_02);
            ImmersionBar with = ImmersionBar.with((Fragment) this);
            with.statusBarDarkFont(!ds.g.f72918a.a());
            with.init();
        } else {
            ImmersionBar with2 = ImmersionBar.with((Fragment) this);
            i11 = 0;
            with2.statusBarDarkFont(false);
            with2.init();
        }
        if (!lr.c.f75639a.b().d().a() && (xVar = (x) getMViewBinding()) != null && (view = xVar.f75955g) != null) {
            view.setBackgroundColor(i11);
        }
    }

    private final OperatingResp M0(OperatingResp operatingResp) {
        OperateItem operateItem;
        BannerBean banner;
        Collection banners;
        List<OperateItem> items = operatingResp.getItems();
        if (items == null || (operateItem = (OperateItem) CollectionsKt.l0(items, 0)) == null || (banner = operateItem.getBanner()) == null || (banners = banner.getBanners()) == null || banners.isEmpty()) {
            return operatingResp;
        }
        OperateItem copy$default = OperateItem.copy$default(operateItem, (String) null, (String) null, (Integer) null, (String) null, BannerBean.copy$default(banner, (Boolean) null, (List) null, (String) null, false, (String) null, 29, (Object) null), (List) null, (List) null, (CustomData) null, (PlayListItem) null, (Subject) null, (String) null, (SingleImagePage) null, (List) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (BiddingNativeManager) null, (String) null, (String) null, (String) null, 2097135, (Object) null);
        List U0 = CollectionsKt.U0(items);
        U0.set(0, copy$default);
        OperatingResp copy$default2 = OperatingResp.copy$default(operatingResp, U0, (String) null, (String) null, (String) null, 14, (Object) null);
        copy$default2.setCache(operatingResp.isCache());
        return copy$default2;
    }

    private final int N0() {
        return yr.a.a(lr.c.f75639a.b().d().d());
    }

    private final com.transsion.shorttv.utils.a O0() {
        return (com.transsion.shorttv.utils.a) this.f65478v.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit P0(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        String f11;
        shortTVDiscoverFragment.retryLoadData();
        hj.b logViewConfig = shortTVDiscoverFragment.getLogViewConfig();
        if (!(logViewConfig == null || (f11 = logViewConfig.f()) == null)) {
            k.b(f11);
        }
        return Unit.f74408a;
    }

    private final boolean Q0() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("arg_has_top_tabs", true)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final ss.a U0() {
        return (ss.a) this.f65469m.getValue();
    }

    /* access modifiers changed from: private */
    public final boolean W0() {
        ShortTVBannerAdapter shortTVBannerAdapter = this.f65476t;
        if (shortTVBannerAdapter == null) {
            return false;
        }
        Intrinsics.e(shortTVBannerAdapter);
        if (shortTVBannerAdapter.getData().size() > 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final Unit X0(ShortTVDiscoverFragment shortTVDiscoverFragment, int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        int i13;
        List<Object> data;
        ShortTVDiscoverFragment shortTVDiscoverFragment2 = shortTVDiscoverFragment;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "wrapperNativeManager");
        if (biddingNativeManager2 != null) {
            Subject subject = new Subject((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (String) null, (List) null, (String) null, (String) null, (Long) null, false, (Integer) null, (PlayUrl) null, 0, 0, (List) null, 0, (SkuInfo) null, 0, (Set) null, -1, 1073741823, (DefaultConstructorMarker) null);
            subject.setNonAdDelegate(biddingNativeManager2);
            com.transsion.shorttv.ui.adapter.h hVar = shortTVDiscoverFragment2.f65466j;
            if (hVar == null || (data = hVar.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            Context context = shortTVDiscoverFragment.getContext();
            if (context == null || !ds.a.a(context) || i11 % 2 == 0) {
                i13 = i11;
            } else {
                i13 = i11 - 1;
            }
            if (i13 <= i12) {
                com.transsion.shorttv.ui.adapter.h hVar2 = shortTVDiscoverFragment2.f65466j;
                if (hVar2 != null) {
                    hVar2.n(i13, new xs.a(1, (View) null, subject, (OperateItem) null, 0, false, 58, (DefaultConstructorMarker) null));
                }
            } else {
                com.transsion.shorttv.ui.adapter.h hVar3 = shortTVDiscoverFragment2.f65466j;
                if (hVar3 != null) {
                    hVar3.n(i12, new xs.a(1, (View) null, subject, (OperateItem) null, 0, false, 58, (DefaultConstructorMarker) null));
                }
            }
        }
        return Unit.f74408a;
    }

    private final void Y0() {
        SwipeRefreshLayout swipeRefreshLayout;
        SafeRecyclerView safeRecyclerView;
        com.transsion.shorttv.ui.adapter.h hVar = new com.transsion.shorttv.ui.adapter.h(getPageName(), true);
        hVar.h0().C(new ShortTvLoadMoreView());
        hVar.h0().z(true);
        hVar.h0().y(true);
        hVar.h0().E(3);
        hVar.h0().D(new m(this));
        hVar.R0(new e());
        hVar.w1(new n(this));
        hVar.l(R$id.btn_download);
        hVar.s1(new o(this, true));
        this.f65466j = hVar;
        x xVar = (x) getMViewBinding();
        if (!(xVar == null || (safeRecyclerView = xVar.f75950b) == null)) {
            NpaGridLayoutManager npaGridLayoutManager = new NpaGridLayoutManager(safeRecyclerView.getContext(), 2);
            npaGridLayoutManager.d0(new f(this, safeRecyclerView));
            safeRecyclerView.setLayoutManager(npaGridLayoutManager);
            safeRecyclerView.setAdapter(this.f65466j);
            safeRecyclerView.setItemAnimator((RecyclerView.j) null);
            safeRecyclerView.addOnScrollListener(this.G);
            I0();
            safeRecyclerView.addItemDecoration(new g());
        }
        x xVar2 = (x) getMViewBinding();
        if (xVar2 != null && (swipeRefreshLayout = xVar2.f75951c) != null) {
            int a11 = a0.a(30.0f);
            int i11 = this.f65482z + a11;
            swipeRefreshLayout.setProgressViewOffset(false, i11, (a11 * 2) + i11);
            swipeRefreshLayout.setOnRefreshListener(new p(swipeRefreshLayout, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void Z0(SwipeRefreshLayout swipeRefreshLayout, ShortTVDiscoverFragment shortTVDiscoverFragment) {
        if (!m.f34545a.e()) {
            fs.b.f73077a.d(R$string.short_tv_no_network_toast);
            swipeRefreshLayout.setRefreshing(false);
            return;
        }
        shortTVDiscoverFragment.r1();
    }

    /* access modifiers changed from: private */
    public static final void a1(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        shortTVDiscoverFragment.loadMore();
    }

    /* access modifiers changed from: private */
    public static final void b1(ShortTVDiscoverFragment shortTVDiscoverFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        xs.a aVar;
        Subject b11;
        List<Object> data;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        com.transsion.shorttv.ui.adapter.h hVar = shortTVDiscoverFragment.f65466j;
        if (hVar == null || (data = hVar.getData()) == null) {
            aVar = null;
        } else {
            aVar = (xs.a) CollectionsKt.l0(data, i11);
        }
        if (aVar != null && (b11 = aVar.b()) != null) {
            shortTVDiscoverFragment.U0().c(shortTVDiscoverFragment.getPageName(), b11, i11, shortTVDiscoverFragment.R0());
            shortTVDiscoverFragment.p1(b11, false);
        }
    }

    /* access modifiers changed from: private */
    public static final void c1(ShortTVDiscoverFragment shortTVDiscoverFragment, boolean z10, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        xs.a aVar;
        Subject b11;
        List<Object> data;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        com.transsion.shorttv.ui.adapter.h hVar = shortTVDiscoverFragment.f65466j;
        if (hVar == null || (data = hVar.getData()) == null) {
            aVar = null;
        } else {
            aVar = (xs.a) CollectionsKt.l0(data, i11);
        }
        if (aVar != null && (b11 = aVar.b()) != null) {
            shortTVDiscoverFragment.U0().c(shortTVDiscoverFragment.getPageName(), b11, i11, shortTVDiscoverFragment.R0());
            shortTVDiscoverFragment.p1(b11, z10);
        }
    }

    /* access modifiers changed from: private */
    public static final void d1(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        int i11;
        SafeRecyclerView safeRecyclerView;
        if (shortTVDiscoverFragment.isAdded()) {
            x xVar = (x) shortTVDiscoverFragment.getMViewBinding();
            if (xVar == null || (safeRecyclerView = xVar.f75950b) == null) {
                i11 = 0;
            } else {
                i11 = safeRecyclerView.computeVerticalScrollOffset();
            }
            shortTVDiscoverFragment.F = 0;
            shortTVDiscoverFragment.o1(i11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit e1(ShortTVDiscoverFragment shortTVDiscoverFragment, OperatingResp operatingResp) {
        shortTVDiscoverFragment.hideLoading();
        if (shortTVDiscoverFragment.D) {
            if (operatingResp != null) {
                operatingResp = shortTVDiscoverFragment.M0(operatingResp);
            } else {
                operatingResp = null;
            }
        }
        shortTVDiscoverFragment.z1(operatingResp);
        if (operatingResp == null || !operatingResp.isCache()) {
            shortTVDiscoverFragment.k1(true);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit f1(ShortTVDiscoverFragment shortTVDiscoverFragment, ShortTVRespData shortTVRespData) {
        shortTVDiscoverFragment.hideLoading();
        shortTVDiscoverFragment.C1(shortTVRespData);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit g1(ShortTVDiscoverFragment shortTVDiscoverFragment, ShortTVRespData shortTVRespData) {
        List<Subject> list;
        if (shortTVRespData != null) {
            list = shortTVRespData.getItems();
        } else {
            list = null;
        }
        if (list != null) {
            List<Subject> items = shortTVRespData.getItems();
            Intrinsics.e(items);
            if (!items.isEmpty()) {
                a.C0299a aVar = lg.a.f27369a;
                String str = shortTVDiscoverFragment.f65465i;
                Intrinsics.g(str, "TAG");
                a.C0299a.f(aVar, str, "addHeaderView, has Favorite", false, 4, (Object) null);
                shortTVDiscoverFragment.H0();
                return Unit.f74408a;
            }
        }
        a.C0299a aVar2 = lg.a.f27369a;
        String str2 = shortTVDiscoverFragment.f65465i;
        Intrinsics.g(str2, "TAG");
        a.C0299a.z(aVar2, str2, "addHeaderView, has no Favorite", false, 4, (Object) null);
        shortTVDiscoverFragment.t1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void h1(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        LoadMoreStatus loadMoreStatus;
        r6.f h02;
        com.transsion.shorttv.ui.adapter.h hVar = shortTVDiscoverFragment.f65466j;
        if (hVar == null || (h02 = hVar.h0()) == null) {
            loadMoreStatus = null;
        } else {
            loadMoreStatus = h02.i();
        }
        if (loadMoreStatus != LoadMoreStatus.End) {
            a.C0299a aVar = lg.a.f27369a;
            String str = shortTVDiscoverFragment.f65465i;
            Intrinsics.g(str, "TAG");
            a.C0299a.f(aVar, str, "load more， loadData", false, 4, (Object) null);
            shortTVDiscoverFragment.k1(false);
        }
    }

    private final void hideLoading() {
        showContentView();
    }

    /* access modifiers changed from: private */
    public static final void i1(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        r6.f h02;
        com.transsion.shorttv.ui.adapter.h hVar = shortTVDiscoverFragment.f65466j;
        if (hVar != null && (h02 = hVar.h0()) != null) {
            h02.v();
        }
    }

    private final void initAd() {
        SafeRecyclerView safeRecyclerView;
        BiddingListManager biddingListManager = new BiddingListManager();
        x xVar = (x) getMViewBinding();
        if (xVar != null) {
            safeRecyclerView = xVar.f75950b;
        } else {
            safeRecyclerView = null;
        }
        biddingListManager.F(safeRecyclerView);
        biddingListManager.A(v.a(this));
        biddingListManager.G("ShortTvDiscoverMostTrendingScene");
        biddingListManager.z(new l(this));
        this.H = biddingListManager;
    }

    private final void j1() {
        ShortTvViewModel shortTvViewModel = this.f65468l;
        if (shortTvViewModel != null) {
            shortTvViewModel.h0(this.f65473q);
        }
    }

    private final void k1(boolean z10) {
        ShortTvViewModel shortTvViewModel = this.f65468l;
        if (shortTvViewModel != null) {
            shortTvViewModel.r0(this.f65467k, 8, z10);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x008a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l1() {
        /*
            r22 = this;
            r0 = r22
            int r1 = r0.f65479w
            if (r1 < 0) goto L_0x009f
            com.transsion.shorttv.ui.adapter.ShortTVBannerAdapter r2 = r0.f65476t
            if (r2 == 0) goto L_0x0015
            java.util.List r2 = r2.getData()
            if (r2 == 0) goto L_0x0015
            int r2 = r2.size()
            goto L_0x0016
        L_0x0015:
            r2 = 0
        L_0x0016:
            if (r1 < r2) goto L_0x001a
            goto L_0x009f
        L_0x001a:
            long r1 = r0.f65480x
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x0025
        L_0x0022:
            r16 = r3
            goto L_0x002e
        L_0x0025:
            long r1 = java.lang.System.currentTimeMillis()
            long r3 = r0.f65480x
            long r3 = r1 - r3
            goto L_0x0022
        L_0x002e:
            com.transsion.shorttv.ui.adapter.ShortTVBannerAdapter r1 = r0.f65476t
            if (r1 == 0) goto L_0x009f
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto L_0x009f
            int r2 = r0.f65479w
            java.lang.Object r1 = r1.get(r2)
            com.transsion.shorttv.bean.BannerData r1 = (com.transsion.shorttv.bean.BannerData) r1
            if (r1 == 0) goto L_0x009f
            com.transsion.shorttv.utils.a r5 = r22.O0()
            java.lang.String r6 = r22.getPageName()
            com.transsion.shorttv.bean.ShortTvItemType r2 = com.transsion.shorttv.bean.ShortTvItemType.BANNER
            java.lang.String r8 = r2.getValue()
            java.lang.String r9 = r1.getSubjectId()
            java.lang.String r3 = r1.getOps()
            r4 = 0
            if (r3 != 0) goto L_0x006f
            com.transsion.shorttv.bean.Subject r3 = r1.getSubject()
            if (r3 == 0) goto L_0x0066
            java.lang.String r3 = r3.getOps()
            goto L_0x0067
        L_0x0066:
            r3 = r4
        L_0x0067:
            if (r3 != 0) goto L_0x006f
            java.lang.String r2 = r2.getValue()
            r11 = r2
            goto L_0x0070
        L_0x006f:
            r11 = r3
        L_0x0070:
            java.lang.Boolean r12 = r1.getHasResource()
            java.lang.String r13 = r1.getDeepLink()
            int r2 = r0.f65479w
            java.lang.Integer r14 = java.lang.Integer.valueOf(r2)
            com.transsion.shorttv.bean.Image r2 = r1.getImage()
            if (r2 == 0) goto L_0x008a
            java.lang.String r2 = r2.getUrl()
            r15 = r2
            goto L_0x008b
        L_0x008a:
            r15 = r4
        L_0x008b:
            boolean r1 = r1.getBuiltIn()
            java.lang.Boolean r18 = java.lang.Boolean.valueOf(r1)
            r20 = 4112(0x1010, float:5.762E-42)
            r21 = 0
            java.lang.String r7 = "opt"
            r10 = 0
            r19 = 0
            com.transsion.shorttv.utils.a.b(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r18, r19, r20, r21)
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment.l1():void");
    }

    private final void loadMore() {
        SafeRecyclerView safeRecyclerView;
        SafeRecyclerView safeRecyclerView2;
        r6.f h02;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f65465i;
        Intrinsics.g(str, "TAG");
        a.C0299a.f(aVar, str, "loadMore", false, 4, (Object) null);
        if (m.f34545a.e()) {
            com.transsion.shorttv.ui.adapter.h hVar = this.f65466j;
            if (!(hVar == null || (h02 = hVar.h0()) == null)) {
                h02.w();
            }
            x xVar = (x) getMViewBinding();
            if (xVar != null && (safeRecyclerView2 = xVar.f75950b) != null) {
                safeRecyclerView2.postDelayed(new d(this), 300);
                return;
            }
            return;
        }
        fs.b.f73077a.d(R$string.short_tv_no_network_toast);
        x xVar2 = (x) getMViewBinding();
        if (xVar2 != null && (safeRecyclerView = xVar2.f75950b) != null) {
            safeRecyclerView.postDelayed(new e(this), 500);
        }
    }

    private final void m1(int i11, BannerData bannerData) {
        String ops = bannerData.getOps();
        String str = null;
        if (ops == null) {
            Subject subject = bannerData.getSubject();
            if (subject != null) {
                ops = subject.getOps();
            } else {
                ops = null;
            }
            if (ops == null) {
                ops = ShortTvItemType.BANNER.getValue();
            }
        }
        com.transsion.shorttv.utils.a O0 = O0();
        String pageName = getPageName();
        String value = ShortTvItemType.BANNER.getValue();
        String subjectId = bannerData.getSubjectId();
        Boolean hasResource = bannerData.getHasResource();
        String deepLink = bannerData.getDeepLink();
        Integer valueOf = Integer.valueOf(i11);
        Image image = bannerData.getImage();
        if (image != null) {
            str = image.getUrl();
        }
        com.transsion.shorttv.utils.a.d(O0, pageName, "opt", value, subjectId, (String) null, ops, hasResource, (Boolean) null, deepLink, valueOf, str, Boolean.valueOf(bannerData.getBuiltIn()), (String) null, 4240, (Object) null);
        String deepLink2 = bannerData.getDeepLink();
        if (deepLink2 != null) {
            Uri a11 = zr.a.f77579a.a(Uri.parse(deepLink2 + "&ops=" + ops));
            if (a11 != null) {
                ds.c.j(a11);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void n1(int i11, int i12, float f11) {
        BannerData bannerData;
        Image image;
        String averageHueDark;
        Image image2;
        String averageHueDark2;
        int i13;
        View view;
        View view2;
        SwipeRefreshLayout swipeRefreshLayout;
        View view3;
        int i14;
        View view4;
        View view5;
        List data;
        List data2;
        ShortTVBannerAdapter shortTVBannerAdapter = this.f65476t;
        BannerData bannerData2 = null;
        if (shortTVBannerAdapter == null || (data2 = shortTVBannerAdapter.getData()) == null) {
            bannerData = null;
        } else {
            bannerData = (BannerData) data2.get(i11);
        }
        ShortTVBannerAdapter shortTVBannerAdapter2 = this.f65476t;
        if (!(shortTVBannerAdapter2 == null || (data = shortTVBannerAdapter2.getData()) == null)) {
            bannerData2 = (BannerData) data.get(i12);
        }
        if (bannerData != null && (image = bannerData.getImage()) != null && (averageHueDark = image.getAverageHueDark()) != null && bannerData2 != null && (image2 = bannerData2.getImage()) != null && (averageHueDark2 = image2.getAverageHueDark()) != null) {
            if (i11 == i12) {
                i13 = Color.parseColor(averageHueDark);
            } else {
                i13 = i00.a.a(f11, Color.parseColor(averageHueDark), Color.parseColor(averageHueDark2));
            }
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{i13, 0});
            if (!lr.c.f75639a.b().d().a()) {
                q0 q0Var = this.f65475s;
                if (q0Var != null && (view5 = q0Var.f75903d) != null) {
                    view5.setBackground(gradientDrawable);
                    return;
                }
                return;
            }
            x xVar = (x) getMViewBinding();
            if (!(xVar == null || (view3 = xVar.f75952d) == null)) {
                ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                if (layoutParams != null) {
                    q0 q0Var2 = this.f65475s;
                    if (q0Var2 == null || (view4 = q0Var2.f75903d) == null) {
                        i14 = 1;
                    } else {
                        i14 = view4.getHeight();
                    }
                    layoutParams.height = i14;
                    view3.setLayoutParams(layoutParams);
                    view3.setBackground(gradientDrawable);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            x xVar2 = (x) getMViewBinding();
            if (!(xVar2 == null || (swipeRefreshLayout = xVar2.f75951c) == null)) {
                ViewGroup.LayoutParams layoutParams2 = swipeRefreshLayout.getLayoutParams();
                if (layoutParams2 != null) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams2;
                    bVar.setMargins(0, yr.a.a(74), 0, 0);
                    swipeRefreshLayout.setLayoutParams(bVar);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
            }
            q0 q0Var3 = this.f65475s;
            if (!(q0Var3 == null || (view2 = q0Var3.f75905f) == null)) {
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = 0;
                    view2.setLayoutParams(layoutParams3);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            q0 q0Var4 = this.f65475s;
            if (q0Var4 != null && (view = q0Var4.f75904e) != null) {
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                if (layoutParams4 != null) {
                    layoutParams4.height = yr.a.a(4);
                    view.setLayoutParams(layoutParams4);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
    }

    /* access modifiers changed from: private */
    public final void o1(int i11) {
        if (i11 == 0) {
            this.F = 0;
        } else {
            this.F += i11;
        }
        if (Math.abs(this.F) > ((y.e() * 9) / 16) / 2) {
            if (!this.E) {
                L0(false);
                this.E = true;
            }
        } else if (this.E) {
            L0(true);
            this.E = false;
        }
    }

    private final void p1(Subject subject, boolean z10) {
        Context context = getContext();
        if (context != null) {
            ns.a.b(ns.a.f76053a, (FragmentActivity) context, getPageName(), subject.getOps(), "download_subject", z10, subject, (String) null, (Boolean) null, PsExtractor.AUDIO_STREAM, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final ss.a q1() {
        return new ss.a();
    }

    private final void s1(boolean z10) {
        int i11;
        Space space;
        View view;
        Space space2;
        View view2;
        Space space3;
        View view3;
        int i12;
        int i13 = 0;
        if (z10) {
            x xVar = (x) getMViewBinding();
            if (!(xVar == null || (view3 = xVar.f75954f) == null)) {
                ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                if (layoutParams != null) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                    if (this.B != null) {
                        i12 = 0;
                    } else {
                        i12 = this.f65482z;
                    }
                    bVar.height = i12;
                    view3.setLayoutParams(bVar);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
            }
            x xVar2 = (x) getMViewBinding();
            if (xVar2 != null && (space3 = xVar2.f75953e) != null) {
                ViewGroup.LayoutParams layoutParams2 = space3.getLayoutParams();
                if (layoutParams2 != null) {
                    ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
                    if (this.B != null) {
                        i13 = yr.a.a(90);
                    }
                    bVar2.height = i13;
                    space3.setLayoutParams(bVar2);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        } else if (!Q0() || !lr.c.f75639a.b().d().a()) {
            if (Q0()) {
                i11 = 0;
            } else {
                i11 = this.f65482z;
            }
            x xVar3 = (x) getMViewBinding();
            if (!(xVar3 == null || (view = xVar3.f75954f) == null)) {
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                if (layoutParams3 != null) {
                    ConstraintLayout.b bVar3 = (ConstraintLayout.b) layoutParams3;
                    bVar3.height = i11;
                    view.setLayoutParams(bVar3);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
            }
            x xVar4 = (x) getMViewBinding();
            if (xVar4 != null && (space = xVar4.f75953e) != null) {
                ViewGroup.LayoutParams layoutParams4 = space.getLayoutParams();
                if (layoutParams4 != null) {
                    ConstraintLayout.b bVar4 = (ConstraintLayout.b) layoutParams4;
                    bVar4.height = 0;
                    space.setLayoutParams(bVar4);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        } else {
            x xVar5 = (x) getMViewBinding();
            if (!(xVar5 == null || (view2 = xVar5.f75954f) == null)) {
                ViewGroup.LayoutParams layoutParams5 = view2.getLayoutParams();
                if (layoutParams5 != null) {
                    ConstraintLayout.b bVar5 = (ConstraintLayout.b) layoutParams5;
                    bVar5.height = this.f65482z + N0();
                    view2.setLayoutParams(bVar5);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
            }
            x xVar6 = (x) getMViewBinding();
            if (xVar6 != null && (space2 = xVar6.f75953e) != null) {
                ViewGroup.LayoutParams layoutParams6 = space2.getLayoutParams();
                if (layoutParams6 != null) {
                    ConstraintLayout.b bVar6 = (ConstraintLayout.b) layoutParams6;
                    bVar6.height = 0;
                    space2.setLayoutParams(bVar6);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
    }

    private final void showLoading() {
        showLoadingView();
    }

    private final void t1() {
        ShortTVFavoriteView shortTVFavoriteView = this.f65470n;
        if (shortTVFavoriteView != null) {
            com.transsion.shorttv.ui.adapter.h hVar = this.f65466j;
            if (hVar != null) {
                Intrinsics.e(shortTVFavoriteView);
                hVar.J0(shortTVFavoriteView);
            }
            this.f65470n = null;
        }
    }

    private final void v1(List list) {
        ViewGroup.LayoutParams layoutParams;
        int i11;
        View view;
        View view2;
        if (this.f65475s != null) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f65465i;
            Intrinsics.g(str, "TAG");
            a.C0299a.f(aVar, str, "set banner data", false, 4, (Object) null);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            ShortTVBannerAdapter shortTVBannerAdapter = this.f65476t;
            if (shortTVBannerAdapter != null) {
                shortTVBannerAdapter.setData(arrayList);
                return;
            }
            return;
        }
        a.C0299a aVar2 = lg.a.f27369a;
        String str2 = this.f65465i;
        Intrinsics.g(str2, "TAG");
        a.C0299a.f(aVar2, str2, "add banner HeaderView", false, 4, (Object) null);
        if (getContext() != null) {
            q0 c11 = q0.c(LayoutInflater.from(getContext()));
            this.f65475s = c11;
            if (c11 == null || (view2 = c11.f75904e) == null) {
                layoutParams = null;
            } else {
                layoutParams = view2.getLayoutParams();
            }
            if (this.B != null) {
                if (layoutParams != null) {
                    layoutParams.height = this.f65482z + a0.a(50.0f);
                }
            } else if (layoutParams != null) {
                layoutParams.height = this.f65482z + a0.a(10.0f);
            }
            q0 q0Var = this.f65475s;
            if (!(q0Var == null || (view = q0Var.f75904e) == null)) {
                view.setLayoutParams(layoutParams);
            }
            q0 q0Var2 = this.f65475s;
            Intrinsics.e(q0Var2);
            ShortTVBannerView shortTVBannerView = q0Var2.f75901b;
            shortTVBannerView.getWindowVisibility();
            ShortTVBannerAdapter shortTVBannerAdapter2 = new ShortTVBannerAdapter();
            shortTVBannerAdapter2.k(new h(this));
            this.f65476t = shortTVBannerAdapter2;
            shortTVBannerView.setAutoTurningTime(4000);
            shortTVBannerView.setPagerScrollDuration(1000);
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            if (ds.a.a(requireContext)) {
                i11 = 3;
            } else {
                i11 = 1;
            }
            shortTVBannerView.setPageMargin(a0.a(((float) i11) * 44.0f), a0.a(16.0f));
            shortTVBannerView.addPageTransformer(new com.to.aboomy.pager2banner.b());
            shortTVBannerView.setOuterPageChangeListener(new j(this));
            shortTVBannerView.setAdapter(this.f65476t);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list);
            ShortTVBannerAdapter shortTVBannerAdapter3 = this.f65476t;
            Intrinsics.e(shortTVBannerAdapter3);
            shortTVBannerAdapter3.setData(arrayList2);
            shortTVBannerView.post(new i(this));
            com.transsion.shorttv.ui.adapter.h hVar = this.f65466j;
            if (hVar != null) {
                q0 q0Var3 = this.f65475s;
                Intrinsics.e(q0Var3);
                ConstraintLayout constraintLayout = q0Var3.f75902c;
                Intrinsics.g(constraintLayout, "root");
                BaseQuickAdapter.y(hVar, constraintLayout, 0, 0, 4, (Object) null);
            }
            this.f65481y = true;
        }
    }

    /* access modifiers changed from: private */
    public static final Unit w1(ShortTVDiscoverFragment shortTVDiscoverFragment, View view, int i11, BannerData bannerData) {
        Intrinsics.h(view, "<unused var>");
        Intrinsics.h(bannerData, WebConstants.FIELD_ITEM);
        shortTVDiscoverFragment.m1(i11, bannerData);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void x1(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        shortTVDiscoverFragment.n1(0, 0, 0.0f);
    }

    private final void z1(OperatingResp operatingResp) {
        String str;
        SwipeRefreshLayout swipeRefreshLayout;
        SwipeRefreshLayout swipeRefreshLayout2;
        SwipeRefreshLayout swipeRefreshLayout3;
        String str2;
        OperateItem operateItem;
        String str3;
        Integer num;
        int i11;
        SwipeRefreshLayout swipeRefreshLayout4;
        SwipeRefreshLayout swipeRefreshLayout5;
        SwipeRefreshLayout swipeRefreshLayout6;
        List<OperateItem> items;
        OperateItem operateItem2;
        com.transsion.shorttv.ui.adapter.h hVar;
        List<Object> data;
        if (isAdded() && !isDetached() && !isRemoving()) {
            if (operatingResp != null) {
                OperatingResp operatingResp2 = this.f65477u;
                List list = null;
                if (operatingResp2 != null) {
                    str = operatingResp2.getVersion();
                } else {
                    str = null;
                }
                if (!Intrinsics.c(str, operatingResp.getVersion())) {
                    a.C0299a aVar = lg.a.f27369a;
                    String str4 = this.f65465i;
                    Intrinsics.g(str4, "TAG");
                    OperatingResp operatingResp3 = this.f65477u;
                    if (operatingResp3 != null) {
                        str2 = operatingResp3.getVersion();
                    } else {
                        str2 = null;
                    }
                    a.C0299a.r(aVar, str4, new String[]{"setOperationListData oldVs:" + str2 + ", newVs:" + operatingResp.getVersion()}, false, 4, (Object) null);
                    List<OperateItem> items2 = operatingResp.getItems();
                    if (!(items2 == null || (operateItem = (OperateItem) CollectionsKt.l0(items2, 0)) == null)) {
                        OperatingResp operatingResp4 = this.f65477u;
                        if (operatingResp4 == null || (items = operatingResp4.getItems()) == null || (operateItem2 = (OperateItem) CollectionsKt.l0(items, 0)) == null) {
                            str3 = null;
                        } else {
                            str3 = operateItem2.getMd5();
                        }
                        a.C0406a aVar2 = lh.a.f34404a;
                        String j11 = o.j(operateItem);
                        Intrinsics.g(j11, "toJson(...)");
                        String d11 = aVar2.d(j11);
                        operateItem.setMd5(d11);
                        String str5 = this.f65465i;
                        Intrinsics.g(str5, "TAG");
                        List<BannerData> banners = operatingResp.getBanners();
                        if (banners != null) {
                            num = Integer.valueOf(banners.size());
                        } else {
                            num = null;
                        }
                        a.C0299a.f(aVar, str5, "banner size: " + num, false, 4, (Object) null);
                        List<BannerData> banners2 = operatingResp.getBanners();
                        if (banners2 == null || !(!banners2.isEmpty())) {
                            L0(false);
                            Function1 function1 = this.A;
                            if (function1 != null) {
                                function1.invoke(Boolean.FALSE);
                            }
                            s1(false);
                            if (!Q0() || !lr.c.f75639a.b().d().a()) {
                                if (Q0()) {
                                    i11 = 0;
                                } else {
                                    i11 = this.f65482z;
                                }
                                x xVar = (x) getMViewBinding();
                                if (!(xVar == null || (swipeRefreshLayout4 = xVar.f75951c) == null)) {
                                    ViewGroup.LayoutParams layoutParams = swipeRefreshLayout4.getLayoutParams();
                                    if (layoutParams != null) {
                                        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                                        bVar.setMargins(0, i11, 0, 0);
                                        swipeRefreshLayout4.setLayoutParams(bVar);
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                    }
                                }
                            } else {
                                int N0 = this.f65482z + N0();
                                x xVar2 = (x) getMViewBinding();
                                if (!(xVar2 == null || (swipeRefreshLayout5 = xVar2.f75951c) == null)) {
                                    ViewGroup.LayoutParams layoutParams2 = swipeRefreshLayout5.getLayoutParams();
                                    if (layoutParams2 != null) {
                                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
                                        bVar2.setMargins(0, N0, 0, 0);
                                        swipeRefreshLayout5.setLayoutParams(bVar2);
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                    }
                                }
                            }
                        } else if (!Intrinsics.c(str3, d11)) {
                            List<BannerData> banners3 = operatingResp.getBanners();
                            Intrinsics.e(banners3);
                            v1(banners3);
                            L0(true);
                            s1(true);
                            Function1 function12 = this.A;
                            if (function12 != null) {
                                function12.invoke(Boolean.TRUE);
                            }
                            x xVar3 = (x) getMViewBinding();
                            if (!(xVar3 == null || (swipeRefreshLayout6 = xVar3.f75951c) == null)) {
                                ViewGroup.LayoutParams layoutParams3 = swipeRefreshLayout6.getLayoutParams();
                                if (layoutParams3 != null) {
                                    ConstraintLayout.b bVar3 = (ConstraintLayout.b) layoutParams3;
                                    bVar3.setMargins(0, a0.a(0.0f), 0, 0);
                                    swipeRefreshLayout6.setLayoutParams(bVar3);
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                }
                            }
                        }
                    }
                    A1(operatingResp.getItems());
                    this.f65477u = operatingResp;
                } else {
                    a.C0299a aVar3 = lg.a.f27369a;
                    String str6 = this.f65465i;
                    Intrinsics.g(str6, "TAG");
                    a.C0299a.r(aVar3, str6, new String[]{"setOperationListData, version same:" + operatingResp.getVersion()}, false, 4, (Object) null);
                }
                x xVar4 = (x) getMViewBinding();
                if (xVar4 == null || (swipeRefreshLayout2 = xVar4.f75951c) == null || !swipeRefreshLayout2.isRefreshing()) {
                    Function1 function13 = this.C;
                    if (function13 != null) {
                        function13.invoke(Boolean.valueOf(W0()));
                    }
                } else {
                    x xVar5 = (x) getMViewBinding();
                    if (!(xVar5 == null || (swipeRefreshLayout3 = xVar5.f75951c) == null)) {
                        swipeRefreshLayout3.setRefreshing(false);
                    }
                }
                ShortTVBannerAdapter shortTVBannerAdapter = this.f65476t;
                if (shortTVBannerAdapter != null) {
                    list = shortTVBannerAdapter.getData();
                }
                Collection collection = list;
                if ((collection == null || collection.isEmpty()) && Q0() && lr.c.f75639a.b().d().a()) {
                    int N02 = this.f65482z + N0();
                    x xVar6 = (x) getMViewBinding();
                    if (xVar6 != null && (swipeRefreshLayout = xVar6.f75951c) != null) {
                        ViewGroup.LayoutParams layoutParams4 = swipeRefreshLayout.getLayoutParams();
                        if (layoutParams4 != null) {
                            ConstraintLayout.b bVar4 = (ConstraintLayout.b) layoutParams4;
                            bVar4.setMargins(0, N02, 0, 0);
                            swipeRefreshLayout.setLayoutParams(bVar4);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                }
            } else if (this.f65475s == null && this.f65474r.isEmpty() && (hVar = this.f65466j) != null && (data = hVar.getData()) != null && data.isEmpty()) {
                D1();
            }
        }
    }

    public final void B1(RecyclerView.r rVar, Function1 function1) {
        Intrinsics.h(rVar, "pageScrollListener");
        Intrinsics.h(function1, "onLoaderSuccess");
        this.B = rVar;
        this.C = function1;
    }

    public void D1() {
        if (!m.f34545a.e()) {
            showNoNetworkView(false);
        } else {
            PageStatusFragment.c0(this, false, 1, (Object) null);
        }
    }

    public void E1(List list, boolean z10, boolean z11) {
        SwipeRefreshLayout swipeRefreshLayout;
        x xVar;
        SwipeRefreshLayout swipeRefreshLayout2;
        r6.f h02;
        r6.f h03;
        com.transsion.shorttv.ui.adapter.h hVar;
        r6.f h04;
        List<Object> data;
        Iterator<Object> it;
        SafeRecyclerView safeRecyclerView;
        List<Object> data2;
        Collection collection;
        List<Object> data3;
        SwipeRefreshLayout swipeRefreshLayout3;
        r6.f h05;
        r6.f h06;
        com.transsion.shorttv.ui.adapter.h hVar2;
        r6.f h07;
        Iterator<Object> it2;
        SafeRecyclerView safeRecyclerView2;
        List<Object> data4;
        Collection collection2;
        List<Object> data5;
        SwipeRefreshLayout swipeRefreshLayout4;
        x xVar2;
        SwipeRefreshLayout swipeRefreshLayout5;
        List<Object> list2;
        List<Object> data6;
        Subject subject;
        SwipeRefreshLayout swipeRefreshLayout6;
        x xVar3 = (x) getMViewBinding();
        if (!(xVar3 == null || (swipeRefreshLayout6 = xVar3.f75951c) == null)) {
            swipeRefreshLayout6.setEnabled(true);
        }
        if (z10) {
            BiddingListManager biddingListManager = this.H;
            if (biddingListManager != null) {
                biddingListManager.y();
            }
            if (!(list == null || (subject = (Subject) CollectionsKt.k0(list)) == null)) {
                subject.setShowTitle(true);
            }
        }
        Collection collection3 = list;
        if (collection3 == null || collection3.isEmpty()) {
            if (z10) {
                hj.b logViewConfig = getLogViewConfig();
                if (logViewConfig != null) {
                    logViewConfig.k(true);
                }
                com.transsion.shorttv.ui.adapter.h hVar3 = this.f65466j;
                if (hVar3 == null || (data3 = hVar3.getData()) == null) {
                    it = null;
                } else {
                    it = data3.iterator();
                }
                while (it != null && it.hasNext()) {
                    if (((xs.a) it.next()).d() == 1) {
                        it.remove();
                    }
                }
                com.transsion.shorttv.ui.adapter.h hVar4 = this.f65466j;
                if (!(hVar4 == null || (data2 = hVar4.getData()) == null)) {
                    if (list != null) {
                        Iterable<Subject> iterable = list;
                        collection = new ArrayList(CollectionsKt.v(iterable, 10));
                        for (Subject aVar : iterable) {
                            collection.add(new xs.a(1, (View) null, aVar, (OperateItem) null, 0, false, 58, (DefaultConstructorMarker) null));
                        }
                    } else {
                        collection = CollectionsKt.l();
                    }
                    data2.addAll(collection);
                }
                x xVar4 = (x) getMViewBinding();
                if (!(xVar4 == null || (safeRecyclerView = xVar4.f75950b) == null)) {
                    safeRecyclerView.post(new f(this));
                }
            }
            com.transsion.shorttv.ui.adapter.h hVar5 = this.f65466j;
            if (hVar5 == null || (data = hVar5.getData()) == null || !data.isEmpty()) {
                if (z11) {
                    com.transsion.shorttv.ui.adapter.h hVar6 = this.f65466j;
                    if (!(hVar6 == null || (h03 = hVar6.h0()) == null || !h03.r() || (hVar = this.f65466j) == null || (h04 = hVar.h0()) == null)) {
                        h04.s();
                    }
                } else {
                    com.transsion.shorttv.ui.adapter.h hVar7 = this.f65466j;
                    if (!(hVar7 == null || (h02 = hVar7.h0()) == null)) {
                        r6.f.u(h02, false, 1, (Object) null);
                    }
                }
            } else if (z10) {
                Intrinsics.c(getPageName(), "minitv_explore");
            }
            x xVar5 = (x) getMViewBinding();
            if (xVar5 != null && (swipeRefreshLayout = xVar5.f75951c) != null && swipeRefreshLayout.isRefreshing() && (xVar = (x) getMViewBinding()) != null && (swipeRefreshLayout2 = xVar.f75951c) != null) {
                swipeRefreshLayout2.setRefreshing(false);
                return;
            }
            return;
        }
        com.transsion.shorttv.ui.adapter.h hVar8 = this.f65466j;
        if ((hVar8 == null || (data6 = hVar8.getData()) == null || !data6.isEmpty()) && !z10) {
            com.transsion.shorttv.ui.adapter.h hVar9 = this.f65466j;
            if (hVar9 == null || (list2 = hVar9.getData()) == null) {
                list2 = CollectionsKt.l();
            }
            ArrayList<Subject> arrayList = new ArrayList<>();
            for (Object next : list) {
                Subject subject2 = (Subject) next;
                Iterable iterable2 = list2;
                if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                    Iterator it3 = iterable2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (Intrinsics.c(((xs.a) it3.next()).b(), subject2)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                arrayList.add(next);
            }
            if (arrayList.isEmpty()) {
                a.C0299a aVar2 = lg.a.f27369a;
                String str = this.f65465i;
                Intrinsics.g(str, "TAG");
                a.C0299a.f(aVar2, str, "updateList 全部去重了", false, 4, (Object) null);
                return;
            }
            com.transsion.shorttv.ui.adapter.h hVar10 = this.f65466j;
            if (hVar10 != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt.v(arrayList, 10));
                for (Subject aVar3 : arrayList) {
                    arrayList2.add(new xs.a(1, (View) null, aVar3, (OperateItem) null, 0, false, 58, (DefaultConstructorMarker) null));
                }
                hVar10.q(arrayList2);
            }
        } else {
            x xVar6 = (x) getMViewBinding();
            if (!(xVar6 == null || (swipeRefreshLayout4 = xVar6.f75951c) == null || !swipeRefreshLayout4.isRefreshing() || (xVar2 = (x) getMViewBinding()) == null || (swipeRefreshLayout5 = xVar2.f75951c) == null)) {
                swipeRefreshLayout5.setRefreshing(false);
            }
            hj.b logViewConfig2 = getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.k(true);
            }
            com.transsion.shorttv.ui.adapter.h hVar11 = this.f65466j;
            if (hVar11 == null || (data5 = hVar11.getData()) == null) {
                it2 = null;
            } else {
                it2 = data5.iterator();
            }
            while (it2 != null && it2.hasNext()) {
                if (((xs.a) it2.next()).d() == 1) {
                    it2.remove();
                }
            }
            com.transsion.shorttv.ui.adapter.h hVar12 = this.f65466j;
            if (!(hVar12 == null || (data4 = hVar12.getData()) == null)) {
                if (list != null) {
                    Iterable<Subject> iterable3 = list;
                    collection2 = new ArrayList(CollectionsKt.v(iterable3, 10));
                    for (Subject aVar4 : iterable3) {
                        collection2.add(new xs.a(1, (View) null, aVar4, (OperateItem) null, 0, false, 58, (DefaultConstructorMarker) null));
                    }
                } else {
                    collection2 = CollectionsKt.l();
                }
                data4.addAll(collection2);
            }
            x xVar7 = (x) getMViewBinding();
            if (!(xVar7 == null || (safeRecyclerView2 = xVar7.f75950b) == null)) {
                safeRecyclerView2.post(new g(this));
            }
        }
        if (z11) {
            com.transsion.shorttv.ui.adapter.h hVar13 = this.f65466j;
            if (!(hVar13 == null || (h06 = hVar13.h0()) == null || !h06.r() || (hVar2 = this.f65466j) == null || (h07 = hVar2.h0()) == null)) {
                h07.s();
            }
        } else {
            com.transsion.shorttv.ui.adapter.h hVar14 = this.f65466j;
            if (!(hVar14 == null || (h05 = hVar14.h0()) == null)) {
                r6.f.u(h05, false, 1, (Object) null);
            }
        }
        if (!W0() && !Q0()) {
            L0(false);
            Function1 function1 = this.A;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            s1(false);
            x xVar8 = (x) getMViewBinding();
            if (xVar8 != null && (swipeRefreshLayout3 = xVar8.f75951c) != null) {
                ViewGroup.LayoutParams layoutParams = swipeRefreshLayout3.getLayoutParams();
                if (layoutParams != null) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                    bVar.setMargins(0, this.f65482z, 0, 0);
                    swipeRefreshLayout3.setLayoutParams(bVar);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
    }

    public String R0() {
        return "most_trending";
    }

    /* access modifiers changed from: protected */
    public final com.transsion.shorttv.ui.adapter.h S0() {
        return this.f65466j;
    }

    public int T0() {
        return R$layout.short_tv_layout_skeleton_drawing_discover;
    }

    /* renamed from: V0 */
    public x getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        x c11 = x.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public View getEmptyView(boolean z10) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        stateView.retry(new c(this));
        stateView.showData(4, getScreenType(), false, getPageStateLayoutTitle(), getEmptyDescText());
        return stateView;
    }

    public View getLoadingView() {
        View inflate = LayoutInflater.from(requireContext()).inflate(T0(), getFlStateView(), false);
        View findViewById = inflate.findViewById(R$id.v_bar_space);
        if (this.B != null) {
            View findViewById2 = inflate.findViewById(R$id.v_title);
            Intrinsics.g(findViewById2, "findViewById(...)");
            ViewGroup.LayoutParams layoutParams = findViewById2.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.topMargin = a0.a(10.0f);
                findViewById2.setLayoutParams(bVar);
                int a11 = this.f65482z + a0.a(32.0f);
                Intrinsics.e(findViewById);
                ViewGroup.LayoutParams layoutParams2 = findViewById.getLayoutParams();
                if (layoutParams2 != null) {
                    ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
                    bVar2.height = a11;
                    findViewById.setLayoutParams(bVar2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        } else {
            Intrinsics.e(findViewById);
            ViewGroup.LayoutParams layoutParams3 = findViewById.getLayoutParams();
            if (layoutParams3 != null) {
                ConstraintLayout.b bVar3 = (ConstraintLayout.b) layoutParams3;
                bVar3.height = this.f65482z;
                findViewById.setLayoutParams(bVar3);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        return inflate;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0017, code lost:
        if (r0 == null) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View getNoNetworkView() {
        /*
            r5 = this;
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r5.f65468l
            if (r0 == 0) goto L_0x0019
            qs.l r0 = r0.E0()
            if (r0 == 0) goto L_0x0019
            android.content.Context r1 = r5.requireContext()
            java.lang.String r2 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            android.view.View r0 = r0.a(r1)
            if (r0 != 0) goto L_0x001d
        L_0x0019:
            android.view.View r0 = super.getNoNetworkView()
        L_0x001d:
            int r1 = r0.getPaddingStart()
            int r2 = r0.getPaddingTop()
            int r3 = r5.f65482z
            int r2 = r2 + r3
            r3 = 1108082688(0x420c0000, float:35.0)
            int r3 = com.blankj.utilcode.util.a0.a(r3)
            int r2 = r2 + r3
            int r3 = r0.getPaddingEnd()
            int r4 = r0.getPaddingBottom()
            r0.setPadding(r1, r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment.getNoNetworkView():android.view.View");
    }

    public String getPageName() {
        return "minitv_explore";
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public int getScreenType() {
        return 4;
    }

    public void initListener() {
        SafeRecyclerView safeRecyclerView;
        SafeRecyclerView safeRecyclerView2;
        SafeRecyclerView safeRecyclerView3;
        if (this.B != null) {
            x xVar = (x) getMViewBinding();
            if (!(xVar == null || (safeRecyclerView3 = xVar.f75950b) == null)) {
                RecyclerView.r rVar = this.B;
                Intrinsics.e(rVar);
                safeRecyclerView3.addOnScrollListener(rVar);
            }
        } else {
            x xVar2 = (x) getMViewBinding();
            if (!(xVar2 == null || (safeRecyclerView2 = xVar2.f75950b) == null)) {
                safeRecyclerView2.addOnScrollListener(new h(this));
            }
        }
        x xVar3 = (x) getMViewBinding();
        if (xVar3 != null && (safeRecyclerView = xVar3.f75950b) != null) {
            safeRecyclerView.post(new k(this));
        }
    }

    public void initViewData() {
        int i11;
        Space space;
        View view;
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt("tab_id", this.f65473q);
        } else {
            i11 = this.f65473q;
        }
        this.f65473q = i11;
        x xVar = (x) getMViewBinding();
        if (!(xVar == null || (view = xVar.f75954f) == null)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.height = this.f65482z;
                view.setLayoutParams(bVar);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        x xVar2 = (x) getMViewBinding();
        if (!(xVar2 == null || (space = xVar2.f75953e) == null)) {
            ViewGroup.LayoutParams layoutParams2 = space.getLayoutParams();
            if (layoutParams2 != null) {
                ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
                bVar2.height = 0;
                space.setLayoutParams(bVar2);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        Y0();
        initAd();
    }

    public void initViewModel() {
        ShortTvViewModel shortTvViewModel;
        ShortTvViewModel shortTvViewModel2;
        b0 c02;
        b0 K0;
        b0 i02;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f65465i;
        Intrinsics.g(str, "TAG");
        a.C0299a.f(aVar, str, "initViewModel " + this, false, 4, (Object) null);
        ShortTvViewModel shortTvViewModel3 = (ShortTvViewModel) new v0((y0) this).a(ShortTvViewModel.class);
        this.f65468l = shortTvViewModel3;
        if (!(shortTvViewModel3 == null || (i02 = shortTvViewModel3.i0()) == null)) {
            i02.j(this, new i(new q(this)));
        }
        ShortTvViewModel shortTvViewModel4 = this.f65468l;
        if (!(shortTvViewModel4 == null || (K0 = shortTvViewModel4.K0()) == null)) {
            K0.j(this, new i(new r(this)));
        }
        if (!(!lr.c.f75639a.b().c() || (shortTvViewModel2 = this.f65468l) == null || (c02 = shortTvViewModel2.c0()) == null)) {
            c02.j(this, new i(new b(this)));
        }
        t1();
        showLoading();
        Context context = getContext();
        if (!(context == null || (shortTvViewModel = this.f65468l) == null)) {
            shortTvViewModel.P0(context);
        }
        r1();
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.H;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void onHiddenChanged(boolean z10) {
        SafeRecyclerView safeRecyclerView;
        super.onHiddenChanged(z10);
        if (isResumed() && z10) {
            this.G.e();
            x xVar = (x) getMViewBinding();
            if (xVar != null) {
                safeRecyclerView = xVar.f75950b;
            } else {
                safeRecyclerView = null;
            }
            K0(safeRecyclerView);
        }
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
        SafeRecyclerView safeRecyclerView;
        ShortTVBannerView shortTVBannerView;
        ShortTVBannerView shortTVBannerView2;
        super.onPause();
        l1();
        this.G.e();
        x xVar = (x) getMViewBinding();
        if (xVar != null) {
            safeRecyclerView = xVar.f75950b;
        } else {
            safeRecyclerView = null;
        }
        K0(safeRecyclerView);
        q0 q0Var = this.f65475s;
        if (q0Var != null && (shortTVBannerView = q0Var.f75901b) != null && shortTVBannerView.isAttachedToWindow()) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f65465i;
            Intrinsics.g(str, "TAG");
            a.C0299a.f(aVar, str, "onPause banner stopTurning", false, 4, (Object) null);
            q0 q0Var2 = this.f65475s;
            if (q0Var2 != null && (shortTVBannerView2 = q0Var2.f75901b) != null) {
                shortTVBannerView2.stopTurning();
            }
        }
    }

    public void onResume() {
        ShortTVBannerView shortTVBannerView;
        ShortTVBannerView shortTVBannerView2;
        super.onResume();
        this.f65480x = System.currentTimeMillis();
        q0 q0Var = this.f65475s;
        if (q0Var != null && (shortTVBannerView = q0Var.f75901b) != null && shortTVBannerView.isAttachedToWindow()) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f65465i;
            Intrinsics.g(str, "TAG");
            a.C0299a.f(aVar, str, "onResume banner startTurning", false, 4, (Object) null);
            q0 q0Var2 = this.f65475s;
            if (q0Var2 != null && (shortTVBannerView2 = q0Var2.f75901b) != null) {
                shortTVBannerView2.startTurning();
            }
        }
    }

    public void onStart() {
        ShortTvViewModel shortTvViewModel;
        super.onStart();
        if (isVisible()) {
            if (this.f65471o) {
                this.f65471o = false;
            } else if (lr.c.f75639a.b().c() && (shortTvViewModel = this.f65468l) != null) {
                shortTvViewModel.o0();
            }
        }
    }

    public void r1() {
        ShortTvViewModel shortTvViewModel;
        j1();
        if (lr.c.f75639a.b().c() && (shortTvViewModel = this.f65468l) != null) {
            shortTvViewModel.o0();
        }
        this.f65467k = "1";
    }

    public void retryLoadData() {
        List<Object> data;
        com.transsion.shorttv.ui.adapter.h hVar = this.f65466j;
        if (hVar == null || (data = hVar.getData()) == null || data.size() != 0) {
            com.transsion.shorttv.ui.adapter.h hVar2 = this.f65466j;
            if (hVar2 != null && hVar2.h0().i() == LoadMoreStatus.Fail) {
                hVar2.h0().w();
                return;
            }
            return;
        }
        showLoading();
        r1();
    }

    public final void u1() {
        SafeRecyclerView safeRecyclerView;
        x xVar = (x) getMViewBinding();
        if (xVar != null && (safeRecyclerView = xVar.f75950b) != null) {
            safeRecyclerView.smoothScrollToPosition(0);
        }
    }

    public final void y1(boolean z10) {
        this.E = z10;
    }
}
