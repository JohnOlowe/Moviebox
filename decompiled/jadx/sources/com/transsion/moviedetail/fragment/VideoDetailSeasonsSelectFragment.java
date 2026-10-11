package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import cn.v;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.util.b;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsnet.downloader.R$anim;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.s;
import com.transsnet.downloader.bean.SeasonListBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J!\u0010\u000e\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\tJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J2\u0010!\u001a\u00020\u00072#\u0010 \u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001c¢\u0006\u0004\b!\u0010\"J)\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010)R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u0010-R3\u0010:\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/transsion/moviedetail/fragment/VideoDetailSeasonsSelectFragment;", "Lcom/transsion/play/detail/fragment/BaseBottomDialogFragment;", "Lcn/v;", "<init>", "()V", "", "season", "", "t0", "(I)V", "u0", "Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;", "seasonList", "subjectType", "v0", "(Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;Ljava/lang/Integer;)V", "Landroid/view/LayoutInflater;", "inflater", "q0", "(Landroid/view/LayoutInflater;)Lcn/v;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewModel", "initListener", "retryLoadData", "x0", "initViewData", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "index", "callback", "w0", "(Lkotlin/jvm/functions/Function1;)V", "transit", "", "enter", "nextAnim", "Landroid/view/animation/Animation;", "onCreateAnimation", "(IZI)Landroid/view/animation/Animation;", "b", "Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;", "c", "Ljava/lang/Integer;", "Lcom/transsnet/downloader/adapter/s;", "d", "Lcom/transsnet/downloader/adapter/s;", "seasonAdapter", "", "e", "J", "lastClickTime", "f", "curSeason", "g", "Lkotlin/jvm/functions/Function1;", "selSelectCallback", "h", "a", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class VideoDetailSeasonsSelectFragment extends BaseBottomDialogFragment<v> {

    /* renamed from: h  reason: collision with root package name */
    public static final a f56045h = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private ResourcesSeasonList f56046b;

    /* renamed from: c  reason: collision with root package name */
    private Integer f56047c;

    /* renamed from: d  reason: collision with root package name */
    private s f56048d;

    /* renamed from: e  reason: collision with root package name */
    private long f56049e;

    /* renamed from: f  reason: collision with root package name */
    private Integer f56050f;

    /* renamed from: g  reason: collision with root package name */
    private Function1 f56051g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VideoDetailSeasonsSelectFragment a(ResourcesSeasonList resourcesSeasonList, Integer num) {
            VideoDetailSeasonsSelectFragment videoDetailSeasonsSelectFragment = new VideoDetailSeasonsSelectFragment();
            videoDetailSeasonsSelectFragment.v0(resourcesSeasonList, num);
            return videoDetailSeasonsSelectFragment;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void r0(VideoDetailSeasonsSelectFragment videoDetailSeasonsSelectFragment, View view) {
        videoDetailSeasonsSelectFragment.u0();
    }

    /* access modifiers changed from: private */
    public static final void s0(VideoDetailSeasonsSelectFragment videoDetailSeasonsSelectFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        int i12;
        SeasonListBean seasonListBean;
        List<Object> data;
        List<Object> data2;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        Intrinsics.f(item, "null cannot be cast to non-null type com.transsnet.downloader.bean.SeasonListBean");
        SeasonListBean seasonListBean2 = (SeasonListBean) item;
        if (videoDetailSeasonsSelectFragment.f56049e == 0 || System.currentTimeMillis() - videoDetailSeasonsSelectFragment.f56049e > 1000) {
            videoDetailSeasonsSelectFragment.f56049e = System.currentTimeMillis();
            s sVar = videoDetailSeasonsSelectFragment.f56048d;
            int i13 = -1;
            if (sVar != null && (data2 = sVar.getData()) != null) {
                Iterator<Object> it = data2.iterator();
                int i14 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Integer num = videoDetailSeasonsSelectFragment.f56050f;
                    int season = ((SeasonListBean) it.next()).getSeason();
                    if (num != null && num.intValue() == season) {
                        i13 = i14;
                        break;
                    }
                    i14++;
                }
            }
            if (i13 >= 0) {
                s sVar2 = videoDetailSeasonsSelectFragment.f56048d;
                if (sVar2 == null || (data = sVar2.getData()) == null) {
                    i12 = 0;
                } else {
                    i12 = data.size();
                }
                if (i13 < i12) {
                    s sVar3 = videoDetailSeasonsSelectFragment.f56048d;
                    if (!(sVar3 == null || (seasonListBean = (SeasonListBean) sVar3.getItem(i13)) == null)) {
                        seasonListBean.setSelected(false);
                    }
                    s sVar4 = videoDetailSeasonsSelectFragment.f56048d;
                    if (sVar4 != null) {
                        sVar4.notifyItemChanged(i13, Boolean.FALSE);
                    }
                }
            }
            seasonListBean2.setSelected(true);
            videoDetailSeasonsSelectFragment.f56050f = Integer.valueOf(seasonListBean2.getSeason());
            s sVar5 = videoDetailSeasonsSelectFragment.f56048d;
            if (sVar5 != null) {
                sVar5.notifyItemChanged(i11, Boolean.TRUE);
            }
            videoDetailSeasonsSelectFragment.t0(seasonListBean2.getSeason());
            videoDetailSeasonsSelectFragment.u0();
        }
    }

    private final void t0(int i11) {
        Function1 function1 = this.f56051g;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i11));
        }
    }

    private final void u0() {
        l0(true);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        boolean z10;
        RecyclerView.m mVar;
        int i11;
        List<ResourcesSeason> seasons;
        AppCompatTextView appCompatTextView;
        int i12;
        List<ResourcesSeason> seasons2;
        AppCompatTextView appCompatTextView2;
        List<ResourcesSeason> seasons3;
        v vVar = (v) getMViewBinding();
        if (vVar != null) {
            vVar.f50934d.setOnClickListener(new f3(this));
            ResourcesSeasonList resourcesSeasonList = this.f56046b;
            if (resourcesSeasonList == null || (seasons3 = resourcesSeasonList.getSeasons()) == null || seasons3.size() != 1) {
                AppCompatTextView appCompatTextView3 = vVar.f50936f;
                Intrinsics.g(appCompatTextView3, "tvAllEpisodes");
                c.h(appCompatTextView3);
                AppCompatTextView appCompatTextView4 = vVar.f50937g;
                Intrinsics.g(appCompatTextView4, "tvTitle");
                c.k(appCompatTextView4);
            } else {
                AppCompatTextView appCompatTextView5 = vVar.f50936f;
                Intrinsics.g(appCompatTextView5, "tvAllEpisodes");
                c.k(appCompatTextView5);
                AppCompatTextView appCompatTextView6 = vVar.f50937g;
                Intrinsics.g(appCompatTextView6, "tvTitle");
                c.h(appCompatTextView6);
            }
            Integer num = this.f56047c;
            int value = SubjectType.EDUCATION.getValue();
            String str = null;
            if (num != null && num.intValue() == value) {
                v vVar2 = (v) getMViewBinding();
                if (!(vVar2 == null || (appCompatTextView2 = vVar2.f50936f) == null)) {
                    appCompatTextView2.setText(Utils.a().getString(R$string.download_series_all_lessons));
                }
                AppCompatTextView appCompatTextView7 = vVar.f50937g;
                Context context = getContext();
                if (context != null) {
                    int i13 = R$string.download_video_detail_units;
                    ResourcesSeasonList resourcesSeasonList2 = this.f56046b;
                    if (resourcesSeasonList2 == null || (seasons2 = resourcesSeasonList2.getSeasons()) == null) {
                        i12 = 1;
                    } else {
                        i12 = seasons2.size();
                    }
                    str = context.getString(i13, new Object[]{String.valueOf(i12)});
                }
                appCompatTextView7.setText(str);
            } else {
                v vVar3 = (v) getMViewBinding();
                if (!(vVar3 == null || (appCompatTextView = vVar3.f50936f) == null)) {
                    appCompatTextView.setText(Utils.a().getString(R$string.download_series_all_episodes));
                }
                AppCompatTextView appCompatTextView8 = vVar.f50937g;
                Context context2 = getContext();
                if (context2 != null) {
                    int i14 = R$string.download_video_detail_seasons;
                    ResourcesSeasonList resourcesSeasonList3 = this.f56046b;
                    if (resourcesSeasonList3 == null || (seasons = resourcesSeasonList3.getSeasons()) == null) {
                        i11 = 1;
                    } else {
                        i11 = seasons.size();
                    }
                    str = context2.getString(i14, new Object[]{String.valueOf(i11)});
                }
                appCompatTextView8.setText(str);
            }
            RecyclerView recyclerView = vVar.f50935e;
            Context context3 = getContext();
            if (context3 == null || !b.a(context3)) {
                mVar = new NpaLinearLayoutManager(requireContext(), 1, false);
            } else {
                mVar = new NpaGridLayoutManager(requireContext(), 2);
            }
            recyclerView.setLayoutManager(mVar);
            RecyclerView recyclerView2 = vVar.f50935e;
            s sVar = new s(this.f56047c);
            this.f56048d = sVar;
            sVar.w1(new g3(this));
            recyclerView2.setAdapter(sVar);
        }
        ResourcesSeasonList resourcesSeasonList4 = this.f56046b;
        if (resourcesSeasonList4 != null) {
            ArrayList arrayList = new ArrayList();
            List<ResourcesSeason> seasons4 = resourcesSeasonList4.getSeasons();
            if (seasons4 != null) {
                for (ResourcesSeason resourcesSeason : seasons4) {
                    int se2 = resourcesSeason.getSe();
                    Integer num2 = this.f56050f;
                    int se3 = resourcesSeason.getSe();
                    if (num2 != null && num2.intValue() == se3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    arrayList.add(new SeasonListBean(se2, z10));
                }
            }
            s sVar2 = this.f56048d;
            if (sVar2 != null) {
                sVar2.n1(arrayList);
            }
        }
    }

    public Animation onCreateAnimation(int i11, boolean z10, int i12) {
        if (z10) {
            return AnimationUtils.loadAnimation(getActivity(), R$anim.enter_bottom_menu);
        }
        return AnimationUtils.loadAnimation(getActivity(), R$anim.exit_bottom_menu);
    }

    /* renamed from: q0 */
    public v getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        v c11 = v.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void v0(ResourcesSeasonList resourcesSeasonList, Integer num) {
        this.f56046b = resourcesSeasonList;
        this.f56047c = num;
    }

    public final void w0(Function1 function1) {
        this.f56051g = function1;
    }

    public final void x0(int i11) {
        this.f56050f = Integer.valueOf(i11);
    }

    public void initListener() {
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
