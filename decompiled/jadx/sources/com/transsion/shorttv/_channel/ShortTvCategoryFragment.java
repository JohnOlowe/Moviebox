package com.transsion.shorttv._channel;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.AppBarLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv._channel.a;
import com.transsion.shorttv._channel.model.ShortTvCategoryBean;
import com.transsion.shorttv._channel.model.ShortTvCategoryItemBean;
import com.transsion.shorttv._channel.ui.activity.ShortTvCategoryActivity;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvCategoryViewModel;
import com.transsion.shorttv.base.fragment.PageStatusFragment;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.Pager;
import com.transsion.shorttv.bean.PlayUrl;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.SkuInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.SubjectDl;
import com.transsion.shorttv.bean.Trailer;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import ej.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;
import mr.c;
import mr.e;
import mr.g;
import mr.h;
import mr.i;
import mr.j;
import ms.v;
import nh.m;
import r6.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 L2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0018H\u0016¢\u0006\u0004\b \u0010\u001aJ!\u0010%\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\tH\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u0010\u0004R\u0016\u00104\u001a\u0002018\u0002@\u0002X.¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010G\u001a\u00020B8BX\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006N"}, d2 = {"Lcom/transsion/shorttv/_channel/ShortTvCategoryFragment;", "Lcom/transsion/shorttv/base/fragment/PageStatusFragment;", "Lms/v;", "<init>", "()V", "Lcom/transsion/shorttv/_channel/model/ShortTvCategoryItemBean;", "categoryItemBean", "", "position", "", "v0", "(Lcom/transsion/shorttv/_channel/model/ShortTvCategoryItemBean;I)V", "reload", "Lcom/transsion/shorttv/_channel/model/ShortTvCategoryBean;", "categoryBean", "I0", "(Lcom/transsion/shorttv/_channel/model/ShortTvCategoryBean;)V", "loadMore", "loadData", "", "isExpand", "u0", "(Z)V", "G0", "", "getPageName", "()Ljava/lang/String;", "initAd", "Landroid/view/LayoutInflater;", "inflater", "x0", "(Landroid/view/LayoutInflater;)Lms/v;", "getPageStateLayoutTitle", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initViewData", "(Landroid/view/View;Landroid/os/Bundle;)V", "initViewModel", "loadDefaultData", "initListener", "retryLoadData", "onPause", "onDestroyView", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDestroy", "Lcom/transsion/shorttv/_channel/ui/viewmodel/ShortTvCategoryViewModel;", "i", "Lcom/transsion/shorttv/_channel/ui/viewmodel/ShortTvCategoryViewModel;", "viewModel", "Lcom/transsion/shorttv/_channel/ui/adapter/b;", "j", "Lcom/transsion/shorttv/_channel/ui/adapter/b;", "mAdapter", "k", "Ljava/lang/String;", "categoryType", "l", "showType", "Lxr/b;", "m", "Lxr/b;", "mExposureHelper", "Ltr/a;", "n", "Lkotlin/Lazy;", "w0", "()Ltr/a;", "categoryDotHelper", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "o", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "v3ListManager", "p", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvCategoryFragment extends PageStatusFragment<v> {

    /* renamed from: p  reason: collision with root package name */
    public static final a f64780p = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    private ShortTvCategoryViewModel f64781i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public com.transsion.shorttv._channel.ui.adapter.b f64782j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public String f64783k;

    /* renamed from: l  reason: collision with root package name */
    private String f64784l;

    /* renamed from: m  reason: collision with root package name */
    private xr.b f64785m;

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f64786n = LazyKt.b(new mr.a());

    /* renamed from: o  reason: collision with root package name */
    private BiddingListManager f64787o;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Fragment a(String str, String str2) {
            Bundle a11 = d.a();
            a11.putString("category_type", str);
            if (str2 == null) {
                str2 = "1";
            }
            a11.putString("showType", str2);
            ShortTvCategoryFragment shortTvCategoryFragment = new ShortTvCategoryFragment();
            shortTvCategoryFragment.setArguments(a11);
            return shortTvCategoryFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements xr.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvCategoryFragment f64788a;

        b(ShortTvCategoryFragment shortTvCategoryFragment) {
            this.f64788a = shortTvCategoryFragment;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            ShortTvCategoryItemBean shortTvCategoryItemBean;
            String str;
            String str2;
            Subject subject;
            Boolean hasResource;
            Subject subject2;
            Subject subject3;
            List<Object> data;
            com.transsion.shorttv._channel.ui.adapter.b r02 = this.f64788a.f64782j;
            boolean z10 = false;
            if (r02 == null || (data = r02.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i11 < i12) {
                com.transsion.shorttv._channel.ui.adapter.b r03 = this.f64788a.f64782j;
                String str3 = null;
                if (r03 != null) {
                    shortTvCategoryItemBean = (ShortTvCategoryItemBean) r03.getItem(i11);
                } else {
                    shortTvCategoryItemBean = null;
                }
                tr.a p02 = this.f64788a.w0();
                String s02 = this.f64788a.getPageName();
                if (shortTvCategoryItemBean == null || (subject3 = shortTvCategoryItemBean.getSubject()) == null) {
                    str = null;
                } else {
                    str = subject3.getSubjectId();
                }
                if (shortTvCategoryItemBean == null || (subject2 = shortTvCategoryItemBean.getSubject()) == null) {
                    str2 = null;
                } else {
                    str2 = subject2.getOps();
                }
                Integer valueOf = Integer.valueOf(i11);
                if (shortTvCategoryItemBean != null) {
                    str3 = shortTvCategoryItemBean.getItemType();
                }
                String str4 = str3;
                if (!(shortTvCategoryItemBean == null || (subject = shortTvCategoryItemBean.getSubject()) == null || (hasResource = subject.getHasResource()) == null)) {
                    z10 = hasResource.booleanValue();
                }
                p02.a(s02, str, str2, valueOf, str4, z10, this.f64788a.f64783k);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(ShortTvCategoryFragment shortTvCategoryFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            shortTvCategoryFragment.loadMore();
            return;
        }
        fs.b.f73077a.d(R$string.short_tv_no_network_toast);
        v vVar = (v) shortTvCategoryFragment.getMViewBinding();
        if (vVar != null && (recyclerView = vVar.f75942e) != null) {
            recyclerView.postDelayed(new h(shortTvCategoryFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void B0(ShortTvCategoryFragment shortTvCategoryFragment) {
        f h02;
        com.transsion.shorttv._channel.ui.adapter.b bVar = shortTvCategoryFragment.f64782j;
        if (bVar != null && (h02 = bVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof ShortTvCategoryItemBean) {
            tr.b.c(((ShortTvCategoryItemBean) item).getSubject());
        }
    }

    /* access modifiers changed from: private */
    public static final void D0(ShortTvCategoryFragment shortTvCategoryFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        ShortTvCategoryItemBean shortTvCategoryItemBean;
        List<Object> data;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!ds.d.f72915a.a(view.getId(), 2000)) {
            com.transsion.shorttv._channel.ui.adapter.b bVar = shortTvCategoryFragment.f64782j;
            if (bVar == null || (data = bVar.getData()) == null) {
                shortTvCategoryItemBean = null;
            } else {
                shortTvCategoryItemBean = (ShortTvCategoryItemBean) CollectionsKt.l0(data, i11);
            }
            if (shortTvCategoryItemBean != null && view.getId() == R$id.ll_download) {
                shortTvCategoryFragment.v0(shortTvCategoryItemBean, i11);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void E0(ShortTvCategoryFragment shortTvCategoryFragment, v vVar, AppBarLayout appBarLayout, int i11) {
        if (shortTvCategoryFragment.getContext() != null) {
            if (Math.abs(i11) >= appBarLayout.getTotalScrollRange()) {
                vVar.f75943f.setBackgroundColor(androidx.core.content.b.getColor(shortTvCategoryFragment.requireContext(), R$color.short_tv_bg));
                vVar.f75940c.setImageTintList(ColorStateList.valueOf(androidx.core.content.b.getColor(shortTvCategoryFragment.requireContext(), R$color.short_tv_white)));
                AppCompatTextView appCompatTextView = vVar.f75944g;
                Intrinsics.g(appCompatTextView, "tvTitle");
                yr.b.e(appCompatTextView);
                AppCompatTextView appCompatTextView2 = vVar.f75945h;
                Intrinsics.g(appCompatTextView2, "tvTitleExpand");
                yr.b.b(appCompatTextView2);
                shortTvCategoryFragment.u0(true);
                return;
            }
            vVar.f75943f.setBackgroundColor(androidx.core.content.b.getColor(shortTvCategoryFragment.requireContext(), R$color.short_tv_transparent));
            vVar.f75940c.setImageTintList(ColorStateList.valueOf(androidx.core.content.b.getColor(shortTvCategoryFragment.requireContext(), R$color.short_tv_white)));
            AppCompatTextView appCompatTextView3 = vVar.f75944g;
            Intrinsics.g(appCompatTextView3, "tvTitle");
            yr.b.b(appCompatTextView3);
            AppCompatTextView appCompatTextView4 = vVar.f75945h;
            Intrinsics.g(appCompatTextView4, "tvTitleExpand");
            yr.b.e(appCompatTextView4);
            shortTvCategoryFragment.u0(false);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit F0(ShortTvCategoryFragment shortTvCategoryFragment, BaseDto baseDto) {
        String str;
        Integer num;
        HashMap g11;
        boolean z10;
        List<Object> data;
        boolean z11;
        com.transsion.shorttv._channel.ui.adapter.b bVar;
        f h02;
        Pager pager;
        f h03;
        com.transsion.shorttv._channel.ui.adapter.b bVar2;
        f h04;
        ShortTvCategoryBean shortTvCategoryBean;
        List<ShortTvCategoryItemBean> list;
        a.C0299a aVar = lg.a.f27369a;
        String str2 = null;
        if (baseDto != null) {
            str = baseDto.getCode();
        } else {
            str = null;
        }
        if (baseDto == null || (shortTvCategoryBean = (ShortTvCategoryBean) baseDto.getData()) == null || (list = shortTvCategoryBean.getList()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(list.size());
        }
        a.C0299a.f(aVar, "CategoryFragment", "return code=" + str + " size=" + num, false, 4, (Object) null);
        if (baseDto == null) {
            return Unit.f74408a;
        }
        shortTvCategoryFragment.showContentView();
        com.transsion.shorttv._channel.ui.adapter.b bVar3 = shortTvCategoryFragment.f64782j;
        if (!(bVar3 == null || (h03 = bVar3.h0()) == null || !h03.r() || (bVar2 = shortTvCategoryFragment.f64782j) == null || (h04 = bVar2.h0()) == null)) {
            h04.s();
        }
        if (Intrinsics.c(baseDto.getCode(), "0")) {
            ShortTvCategoryBean shortTvCategoryBean2 = (ShortTvCategoryBean) baseDto.getData();
            if (shortTvCategoryBean2 == null || (pager = shortTvCategoryBean2.getPager()) == null) {
                z11 = false;
            } else {
                z11 = Intrinsics.c(pager.getHasMore(), Boolean.FALSE);
            }
            if (!(!z11 || (bVar = shortTvCategoryFragment.f64782j) == null || (h02 = bVar.h0()) == null)) {
                f.u(h02, false, 1, (Object) null);
            }
            shortTvCategoryFragment.I0((ShortTvCategoryBean) baseDto.getData());
            hj.b logViewConfig = shortTvCategoryFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            hj.b logViewConfig2 = shortTvCategoryFragment.getLogViewConfig();
            if (logViewConfig2 != null) {
                ShortTvCategoryBean shortTvCategoryBean3 = (ShortTvCategoryBean) baseDto.getData();
                if (shortTvCategoryBean3 != null) {
                    str2 = shortTvCategoryBean3.getOps();
                }
                logViewConfig2.n(str2);
            }
        } else {
            com.transsion.shorttv._channel.ui.adapter.b bVar4 = shortTvCategoryFragment.f64782j;
            if (bVar4 == null || (data = bVar4.getData()) == null || data.size() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                PageStatusFragment.c0(shortTvCategoryFragment, false, 1, (Object) null);
            }
        }
        hj.b logViewConfig3 = shortTvCategoryFragment.getLogViewConfig();
        if (!(logViewConfig3 == null || (g11 = logViewConfig3.g()) == null)) {
            g11.put("category_type", shortTvCategoryFragment.f64783k);
        }
        return Unit.f74408a;
    }

    private final void G0() {
        i iVar = new i(this);
        String name = AddToDownloadEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, iVar);
    }

    /* access modifiers changed from: private */
    public static final Unit H0(ShortTvCategoryFragment shortTvCategoryFragment, AddToDownloadEvent addToDownloadEvent) {
        com.transsion.shorttv._channel.ui.adapter.b bVar;
        List<Object> data;
        String str;
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            com.transsion.shorttv._channel.ui.adapter.b bVar2 = shortTvCategoryFragment.f64782j;
            int i11 = -1;
            if (bVar2 != null && (data = bVar2.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Subject subject = ((ShortTvCategoryItemBean) it.next()).getSubject();
                    if (subject != null) {
                        str = subject.getSubjectId();
                    } else {
                        str = null;
                    }
                    if (Intrinsics.c(str, addToDownloadEvent.getSubjectId())) {
                        i11 = i12;
                        break;
                    }
                    i12++;
                }
            }
            if (i11 >= 0 && (bVar = shortTvCategoryFragment.f64782j) != null) {
                bVar.notifyItemChanged(i11);
            }
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void I0(ShortTvCategoryBean shortTvCategoryBean) {
        v vVar;
        List<Object> data;
        ShortTvCategoryItemBean shortTvCategoryItemBean;
        String str;
        Subject subject;
        Cover cover;
        String thumbnail;
        Subject subject2;
        Cover cover2;
        List<Object> data2;
        com.transsion.shorttv._channel.ui.adapter.b bVar;
        if (shortTvCategoryBean != null && (vVar = (v) getMViewBinding()) != null) {
            vVar.f75944g.setText(shortTvCategoryBean.getDesc());
            vVar.f75945h.setText(shortTvCategoryBean.getDesc());
            List<ShortTvCategoryItemBean> list = shortTvCategoryBean.getList();
            if (!(list == null || (bVar = this.f64782j) == null)) {
                bVar.q(list);
            }
            com.transsion.shorttv._channel.ui.adapter.b bVar2 = this.f64782j;
            if (bVar2 != null && (data = bVar2.getData()) != null && (!data.isEmpty())) {
                com.transsion.shorttv._channel.ui.adapter.b bVar3 = this.f64782j;
                if (bVar3 == null || (data2 = bVar3.getData()) == null) {
                    shortTvCategoryItemBean = null;
                } else {
                    shortTvCategoryItemBean = (ShortTvCategoryItemBean) data2.get(0);
                }
                f.a aVar = ej.f.f61182a;
                Context requireContext = requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                f.b m11 = aVar.m(requireContext);
                String str2 = "";
                if (shortTvCategoryItemBean == null || (subject2 = shortTvCategoryItemBean.getSubject()) == null || (cover2 = subject2.getCover()) == null || (str = cover2.getUrl()) == null) {
                    str = str2;
                }
                f.b g11 = m11.g(str);
                if (!(shortTvCategoryItemBean == null || (subject = shortTvCategoryItemBean.getSubject()) == null || (cover = subject.getCover()) == null || (thumbnail = cover.getThumbnail()) == null)) {
                    str2 = thumbnail;
                }
                f.b l11 = g11.l(str2);
                AppCompatImageView appCompatImageView = vVar.f75941d;
                Intrinsics.g(appCompatImageView, "ivCover");
                l11.d(appCompatImageView);
            }
        }
    }

    /* access modifiers changed from: private */
    public final String getPageName() {
        return "category";
    }

    private final void initAd() {
        RecyclerView recyclerView;
        BiddingListManager biddingListManager = new BiddingListManager();
        v vVar = (v) getMViewBinding();
        if (vVar != null) {
            recyclerView = vVar.f75942e;
        } else {
            recyclerView = null;
        }
        biddingListManager.F(recyclerView);
        biddingListManager.A(androidx.lifecycle.v.a(this));
        biddingListManager.G("PlayListScene");
        biddingListManager.z(new j(this));
        this.f64787o = biddingListManager;
    }

    private final void loadData() {
        ShortTvCategoryViewModel shortTvCategoryViewModel = this.f64781i;
        if (shortTvCategoryViewModel == null) {
            Intrinsics.z("viewModel");
            shortTvCategoryViewModel = null;
        }
        String str = this.f64783k;
        if (str == null) {
            str = "Nollywood";
        }
        shortTvCategoryViewModel.i(str);
    }

    private final void loadMore() {
        loadData();
    }

    private final void reload() {
        if (m.f34545a.e()) {
            loadDefaultData();
            return;
        }
        showLoadingView();
        showNoNetworkViewDelayed();
    }

    /* access modifiers changed from: private */
    public static final tr.a t0() {
        return new tr.a();
    }

    private final void u0(boolean z10) {
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            if (activity instanceof ShortTvCategoryActivity) {
                ((ShortTvCategoryActivity) activity).Z(z10);
            }
        }
    }

    private final void v0(ShortTvCategoryItemBean shortTvCategoryItemBean, int i11) {
        String str;
        boolean z10;
        Boolean hasResource;
        Context context = getContext();
        if (context != null) {
            Subject subject = shortTvCategoryItemBean.getSubject();
            ns.a.b(ns.a.f76053a, (FragmentActivity) context, "playlist", a.a(subject, this.f64783k), "download_subject", true, subject, (String) null, Boolean.TRUE, 64, (Object) null);
            tr.a w02 = w0();
            String str2 = null;
            if (subject != null) {
                str = subject.getSubjectId();
            } else {
                str = null;
            }
            if (subject != null) {
                str2 = subject.getOps();
            }
            String str3 = str2;
            Integer valueOf = Integer.valueOf(i11);
            String itemType = shortTvCategoryItemBean.getItemType();
            if (subject == null || (hasResource = subject.getHasResource()) == null) {
                z10 = false;
            } else {
                z10 = hasResource.booleanValue();
            }
            w02.b("playlist", "download_subject", str, str3, valueOf, itemType, z10, this.f64783k);
        }
    }

    /* access modifiers changed from: private */
    public final tr.a w0() {
        return (tr.a) this.f64786n.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit y0(ShortTvCategoryFragment shortTvCategoryFragment, int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        List<Object> data;
        ShortTvCategoryFragment shortTvCategoryFragment2 = shortTvCategoryFragment;
        int i13 = i11;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "current");
        if (biddingNativeManager2 != null) {
            ShortTvCategoryItemBean shortTvCategoryItemBean = new ShortTvCategoryItemBean((Integer) null, (String) null, new Subject((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (String) null, (List) null, (String) null, (String) null, (Long) null, false, (Integer) null, (PlayUrl) null, 0, 0, (List) null, 0, (SkuInfo) null, 0, (Set) null, -1, 1073741823, (DefaultConstructorMarker) null), 3, (DefaultConstructorMarker) null);
            Subject subject = shortTvCategoryItemBean.getSubject();
            if (subject != null) {
                subject.setNonAdDelegate(biddingNativeManager2);
            }
            com.transsion.shorttv._channel.ui.adapter.b bVar = shortTvCategoryFragment2.f64782j;
            if (bVar == null || (data = bVar.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i13 < i12) {
                com.transsion.shorttv._channel.ui.adapter.b bVar2 = shortTvCategoryFragment2.f64782j;
                if (bVar2 != null) {
                    bVar2.n(i13, shortTvCategoryItemBean);
                }
            } else {
                com.transsion.shorttv._channel.ui.adapter.b bVar3 = shortTvCategoryFragment2.f64782j;
                if (bVar3 != null) {
                    bVar3.p(shortTvCategoryItemBean);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void z0(ShortTvCategoryFragment shortTvCategoryFragment, View view) {
        FragmentActivity activity = shortTvCategoryFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Bundle arguments = getArguments();
        String str = null;
        this.f64783k = arguments != null ? arguments.getString("category_type") : null;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("showType");
        }
        this.f64784l = str;
        ArrayList arrayList = new ArrayList();
        v vVar = (v) getMViewBinding();
        if (vVar != null) {
            vVar.f75940c.setOnClickListener(new c(this));
            RecyclerView recyclerView = vVar.f75942e;
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            xr.b bVar = new xr.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
            bVar.l(2);
            recyclerView.addOnScrollListener(bVar);
            this.f64785m = bVar;
            com.transsion.shorttv._channel.ui.adapter.b bVar2 = new com.transsion.shorttv._channel.ui.adapter.b(arrayList, getPageName(), this.f64785m, this.f64784l);
            bVar2.h0().z(true);
            bVar2.h0().y(true);
            bVar2.h0().D(new mr.d(this));
            bVar2.w1(new e());
            bVar2.l(R$id.ll_download);
            bVar2.s1(new mr.f(this));
            this.f64782j = bVar2;
            recyclerView.setAdapter(bVar2);
            vVar.f75939b.addOnOffsetChangedListener((AppBarLayout.g) new g(this, vVar));
        }
        initAd();
    }

    public void initViewModel() {
        ShortTvCategoryViewModel shortTvCategoryViewModel = (ShortTvCategoryViewModel) new v0((androidx.lifecycle.y0) this).a(ShortTvCategoryViewModel.class);
        this.f64781i = shortTvCategoryViewModel;
        if (shortTvCategoryViewModel == null) {
            Intrinsics.z("viewModel");
            shortTvCategoryViewModel = null;
        }
        shortTvCategoryViewModel.j().j(this, new a.C0742a(new mr.b(this)));
        G0();
    }

    public void loadDefaultData() {
        if (m.f34545a.e()) {
            showLoadingView();
            loadData();
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.f64787o;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void onDestroyView() {
        ShortTvCategoryViewModel shortTvCategoryViewModel = this.f64781i;
        if (shortTvCategoryViewModel == null) {
            Intrinsics.z("viewModel");
            shortTvCategoryViewModel = null;
        }
        shortTvCategoryViewModel.o(1);
        ShortTvCategoryViewModel shortTvCategoryViewModel2 = this.f64781i;
        if (shortTvCategoryViewModel2 == null) {
            Intrinsics.z("viewModel");
            shortTvCategoryViewModel2 = null;
        }
        shortTvCategoryViewModel2.j().q((Object) null);
        super.onDestroyView();
    }

    public void onPause() {
        super.onPause();
        xr.b bVar = this.f64785m;
        if (bVar != null) {
            bVar.e();
        }
    }

    public void retryLoadData() {
        List<Object> data;
        com.transsion.shorttv._channel.ui.adapter.b bVar = this.f64782j;
        if (bVar == null || (data = bVar.getData()) == null || data.size() != 0) {
            com.transsion.shorttv._channel.ui.adapter.b bVar2 = this.f64782j;
            if (bVar2 != null && bVar2.h0().i() == LoadMoreStatus.Fail) {
                bVar2.h0().w();
                return;
            }
            return;
        }
        reload();
    }

    /* renamed from: x0 */
    public v getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        v c11 = v.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }

    public void initViewData() {
        Toolbar toolbar;
        v vVar = (v) getMViewBinding();
        if (!(vVar == null || (toolbar = vVar.f75943f) == null)) {
            tr.b.a(toolbar);
        }
        pageStateFitStatusBar();
    }
}
