package com.transsnet.downloader.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.noober.background.drawable.DrawableCreator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.b;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsnet.downloader.R$anim;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.s;
import com.transsnet.downloader.bean.SeasonListBean;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jg.c;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import py.j0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J)\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010$R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u0010(¨\u00069"}, d2 = {"Lcom/transsnet/downloader/dialog/DownloadSeasonsSelectFragment;", "Lcom/transsnet/downloader/fragment/DownloadReDetectorBaseFragment;", "Lpy/j0;", "<init>", "()V", "", "season", "", "M0", "(I)V", "N0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;", "seasonList", "O0", "(Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;)V", "Landroid/view/LayoutInflater;", "inflater", "J0", "(Landroid/view/LayoutInflater;)Lpy/j0;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewModel", "initListener", "retryLoadData", "initViewData", "transit", "", "enter", "nextAnim", "Landroid/view/animation/Animation;", "onCreateAnimation", "(IZI)Landroid/view/animation/Animation;", "l", "Lcom/transsion/moviedetailapi/bean/ResourcesSeasonList;", "m", "Ljava/lang/Integer;", "subjectType", "n", "Z", "dialogStyle", "Lcom/transsnet/downloader/adapter/s;", "o", "Lcom/transsnet/downloader/adapter/s;", "seasonAdapter", "", "p", "J", "lastClickTime", "q", "curSeason", "r", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadSeasonsSelectFragment extends DownloadReDetectorBaseFragment<j0> {

    /* renamed from: r  reason: collision with root package name */
    public static final a f70770r = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private ResourcesSeasonList f70771l;

    /* renamed from: m  reason: collision with root package name */
    private Integer f70772m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f70773n = true;

    /* renamed from: o  reason: collision with root package name */
    private s f70774o;

    /* renamed from: p  reason: collision with root package name */
    private long f70775p;

    /* renamed from: q  reason: collision with root package name */
    private Integer f70776q;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadSeasonsSelectFragment a(ResourcesSeasonList resourcesSeasonList, Integer num, boolean z10) {
            DownloadSeasonsSelectFragment downloadSeasonsSelectFragment = new DownloadSeasonsSelectFragment();
            downloadSeasonsSelectFragment.setArguments(d.b(TuplesKt.a("extra_dialog_style", Boolean.valueOf(z10)), TuplesKt.a("extra_subject_id_type", num)));
            downloadSeasonsSelectFragment.O0(resourcesSeasonList);
            return downloadSeasonsSelectFragment;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void K0(DownloadSeasonsSelectFragment downloadSeasonsSelectFragment, View view) {
        downloadSeasonsSelectFragment.N0();
    }

    /* access modifiers changed from: private */
    public static final void L0(DownloadSeasonsSelectFragment downloadSeasonsSelectFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        int i12;
        SeasonListBean seasonListBean;
        List<Object> data;
        List<Object> data2;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        Intrinsics.f(item, "null cannot be cast to non-null type com.transsnet.downloader.bean.SeasonListBean");
        SeasonListBean seasonListBean2 = (SeasonListBean) item;
        if (downloadSeasonsSelectFragment.f70775p == 0 || System.currentTimeMillis() - downloadSeasonsSelectFragment.f70775p > 1000) {
            downloadSeasonsSelectFragment.f70775p = System.currentTimeMillis();
            s sVar = downloadSeasonsSelectFragment.f70774o;
            int i13 = -1;
            if (sVar != null && (data2 = sVar.getData()) != null) {
                Iterator<Object> it = data2.iterator();
                int i14 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Integer num = downloadSeasonsSelectFragment.f70776q;
                    int season = ((SeasonListBean) it.next()).getSeason();
                    if (num != null && num.intValue() == season) {
                        i13 = i14;
                        break;
                    }
                    i14++;
                }
            }
            if (i13 >= 0) {
                s sVar2 = downloadSeasonsSelectFragment.f70774o;
                if (sVar2 == null || (data = sVar2.getData()) == null) {
                    i12 = 0;
                } else {
                    i12 = data.size();
                }
                if (i13 < i12) {
                    s sVar3 = downloadSeasonsSelectFragment.f70774o;
                    if (!(sVar3 == null || (seasonListBean = (SeasonListBean) sVar3.f0(i13)) == null)) {
                        seasonListBean.setSelected(false);
                    }
                    s sVar4 = downloadSeasonsSelectFragment.f70774o;
                    if (sVar4 != null) {
                        sVar4.notifyItemChanged(i13, Boolean.FALSE);
                    }
                }
            }
            seasonListBean2.setSelected(true);
            downloadSeasonsSelectFragment.f70776q = Integer.valueOf(seasonListBean2.getSeason());
            s sVar5 = downloadSeasonsSelectFragment.f70774o;
            if (sVar5 != null) {
                sVar5.notifyItemChanged(i11, Boolean.TRUE);
            }
            downloadSeasonsSelectFragment.M0(seasonListBean2.getSeason());
            downloadSeasonsSelectFragment.N0();
        }
    }

    private final void M0(int i11) {
        b0 z10;
        DownloadResourcesDetectorViewModel s02 = s0();
        if (s02 != null && (z10 = s02.z()) != null) {
            z10.q(Integer.valueOf(i11));
        }
    }

    private final void N0() {
        b0 p11;
        DownloadResourcesDetectorViewModel s02 = s0();
        if (s02 != null && (p11 = s02.p()) != null) {
            p11.q(2);
        }
    }

    /* renamed from: J0 */
    public j0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        j0 c11 = j0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void O0(ResourcesSeasonList resourcesSeasonList) {
        this.f70771l = resourcesSeasonList;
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
        int i13;
        b0 h11;
        a.C0299a.f(lg.a.f27369a, "premium_d", "DownloadSeasonsSelectFragment --> initViewData()", false, 4, (Object) null);
        if (this.f70776q == null) {
            DownloadResourcesDetectorViewModel s02 = s0();
            if (s02 == null || (h11 = s02.h()) == null || (i13 = (Integer) h11.f()) == null) {
                i13 = 1;
            }
            this.f70776q = i13;
        }
        j0 j0Var = (j0) getMViewBinding();
        if (j0Var != null) {
            if (!this.f70773n) {
                j0Var.f76487b.setBackground(new DrawableCreator.Builder().setSolidColor(requireActivity().getResources().getColor(R$color.gray_dark_00)).build());
            }
            j0Var.f76487b.getLayoutParams().height = o0();
            j0Var.f76490e.setOnClickListener(new x(this));
            ResourcesSeasonList resourcesSeasonList = this.f70771l;
            if (resourcesSeasonList == null || (seasons3 = resourcesSeasonList.getSeasons()) == null || seasons3.size() != 1) {
                AppCompatTextView appCompatTextView3 = j0Var.f76492g;
                Intrinsics.g(appCompatTextView3, "tvAllEpisodes");
                c.h(appCompatTextView3);
                AppCompatTextView appCompatTextView4 = j0Var.f76493h;
                Intrinsics.g(appCompatTextView4, "tvTitle");
                c.k(appCompatTextView4);
            } else {
                AppCompatTextView appCompatTextView5 = j0Var.f76492g;
                Intrinsics.g(appCompatTextView5, "tvAllEpisodes");
                c.k(appCompatTextView5);
                AppCompatTextView appCompatTextView6 = j0Var.f76493h;
                Intrinsics.g(appCompatTextView6, "tvTitle");
                c.h(appCompatTextView6);
            }
            Integer num = this.f70772m;
            int value = SubjectType.EDUCATION.getValue();
            String str = null;
            if (num != null && num.intValue() == value) {
                j0 j0Var2 = (j0) getMViewBinding();
                if (!(j0Var2 == null || (appCompatTextView2 = j0Var2.f76492g) == null)) {
                    appCompatTextView2.setText(Utils.a().getString(R$string.download_series_all_lessons));
                }
                AppCompatTextView appCompatTextView7 = j0Var.f76493h;
                Context context = getContext();
                if (context != null) {
                    int i14 = R$string.download_video_detail_units;
                    ResourcesSeasonList resourcesSeasonList2 = this.f70771l;
                    if (resourcesSeasonList2 == null || (seasons2 = resourcesSeasonList2.getSeasons()) == null) {
                        i12 = 1;
                    } else {
                        i12 = seasons2.size();
                    }
                    str = context.getString(i14, new Object[]{String.valueOf(i12)});
                }
                appCompatTextView7.setText(str);
            } else {
                j0 j0Var3 = (j0) getMViewBinding();
                if (!(j0Var3 == null || (appCompatTextView = j0Var3.f76492g) == null)) {
                    appCompatTextView.setText(Utils.a().getString(R$string.download_series_all_episodes));
                }
                AppCompatTextView appCompatTextView8 = j0Var.f76493h;
                Context context2 = getContext();
                if (context2 != null) {
                    int i15 = R$string.download_video_detail_seasons;
                    ResourcesSeasonList resourcesSeasonList3 = this.f70771l;
                    if (resourcesSeasonList3 == null || (seasons = resourcesSeasonList3.getSeasons()) == null) {
                        i11 = 1;
                    } else {
                        i11 = seasons.size();
                    }
                    str = context2.getString(i15, new Object[]{String.valueOf(i11)});
                }
                appCompatTextView8.setText(str);
            }
            RecyclerView recyclerView = j0Var.f76491f;
            Context context3 = getContext();
            if (context3 == null || !b.a(context3)) {
                mVar = new NpaLinearLayoutManager(requireContext(), 1, false);
            } else {
                mVar = new NpaGridLayoutManager(requireContext(), 2);
            }
            recyclerView.setLayoutManager(mVar);
            RecyclerView recyclerView2 = j0Var.f76491f;
            s sVar = new s(this.f70772m);
            this.f70774o = sVar;
            sVar.w1(new y(this));
            recyclerView2.setAdapter(sVar);
        }
        ResourcesSeasonList resourcesSeasonList4 = this.f70771l;
        if (resourcesSeasonList4 != null) {
            ArrayList arrayList = new ArrayList();
            List<ResourcesSeason> seasons4 = resourcesSeasonList4.getSeasons();
            if (seasons4 != null) {
                for (ResourcesSeason resourcesSeason : seasons4) {
                    int se2 = resourcesSeason.getSe();
                    Integer num2 = this.f70776q;
                    int se3 = resourcesSeason.getSe();
                    if (num2 != null && num2.intValue() == se3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    arrayList.add(new SeasonListBean(se2, z10));
                }
            }
            s sVar2 = this.f70774o;
            if (sVar2 != null) {
                sVar2.n1(arrayList);
            }
        }
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        Integer num;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z10 = arguments.getBoolean("extra_dialog_style");
        } else {
            z10 = true;
        }
        this.f70773n = z10;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            num = Integer.valueOf(arguments2.getInt("extra_subject_id_type"));
        } else {
            num = null;
        }
        this.f70772m = num;
    }

    public Animation onCreateAnimation(int i11, boolean z10, int i12) {
        if (z10) {
            return AnimationUtils.loadAnimation(getActivity(), R$anim.enter_bottom_menu);
        }
        return AnimationUtils.loadAnimation(getActivity(), R$anim.exit_bottom_menu);
    }

    public void initListener() {
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
