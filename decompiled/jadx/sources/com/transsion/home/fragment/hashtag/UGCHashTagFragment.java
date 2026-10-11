package com.transsion.home.fragment.hashtag;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.util.f;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.gslb.Utils;
import com.transsion.home.R$string;
import com.transsion.home.fragment.hashtag.HashTagPageFragment;
import com.transsion.home.hashtag.HashTagViewModel;
import com.transsion.home.hashtag.model.HashTagTab;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.web.api.WebConstants;
import gl.p;
import hj.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

@SourceDebugExtension
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002&#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001e\u0010(\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010.\u001a\u00020)8BX\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/transsion/home/fragment/hashtag/UGCHashTagFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lgl/p;", "<init>", "()V", "", "", "tabTitles", "", "j0", "(Ljava/util/List;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "h0", "(Landroid/view/LayoutInflater;)Lgl/p;", "lazyLoadData", "onResume", "", "hidden", "onHiddenChanged", "(Z)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;", "a", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;", "mainHasTag", "b", "Ljava/util/List;", "hasTagList", "Lcom/transsion/home/hashtag/HashTagViewModel;", "c", "Lkotlin/Lazy;", "i0", "()Lcom/transsion/home/hashtag/HashTagViewModel;", "viewModel", "Lcom/transsion/home/fragment/hashtag/UGCHashTagFragment$b;", "d", "Lcom/transsion/home/fragment/hashtag/UGCHashTagFragment$b;", "titleUpdateCallback", "e", "Ljava/lang/String;", "fromOptId", "f", "ugcVideoId", "", "g", "I", "tabId", "h", "Z", "hasMarkLoadResult", "i", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCHashTagFragment extends BaseFragment<p> {

    /* renamed from: i  reason: collision with root package name */
    public static final a f54189i = new a((DefaultConstructorMarker) null);

    /* renamed from: j  reason: collision with root package name */
    public static final int f54190j = 8;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public UGCVideoHashTag f54191a;

    /* renamed from: b  reason: collision with root package name */
    private List f54192b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f54193c = FragmentViewModelLazyKt.a(this, Reflection.b(HashTagViewModel.class), new UGCHashTagFragment$special$$inlined$activityViewModels$default$1(this), new UGCHashTagFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: d  reason: collision with root package name */
    private b f54194d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f54195e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String f54196f;

    /* renamed from: g  reason: collision with root package name */
    private int f54197g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f54198h;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCHashTagFragment a(UGCVideoHashTag uGCVideoHashTag, ArrayList arrayList, String str, String str2, int i11) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("hash_tag", uGCVideoHashTag);
            bundle.putParcelableArrayList("hash_tags", arrayList);
            bundle.putString("fromOptId", str);
            bundle.putString("UGCVideoId", str2);
            bundle.putInt("tabId", i11);
            UGCHashTagFragment uGCHashTagFragment = new UGCHashTagFragment();
            uGCHashTagFragment.setArguments(bundle);
            return uGCHashTagFragment;
        }

        public final UGCHashTagFragment b(String str, String str2, String str3, int i11) {
            Bundle bundle = new Bundle();
            bundle.putString("hashtag", str);
            bundle.putString("fromOptId", str2);
            bundle.putString("UGCVideoId", str3);
            bundle.putInt("tabId", i11);
            UGCHashTagFragment uGCHashTagFragment = new UGCHashTagFragment();
            uGCHashTagFragment.setArguments(bundle);
            return uGCHashTagFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public interface b {
        void l(String str);
    }

    /* compiled from: source */
    public static final class d extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCHashTagFragment f54203a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f54204b;

        /* compiled from: source */
        public static final class a implements HashTagPageFragment.b {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ List f54205a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ UGCHashTagFragment f54206b;

            a(List list, UGCHashTagFragment uGCHashTagFragment) {
                this.f54205a = list;
                this.f54206b = uGCHashTagFragment;
            }

            public void a(String str, Long l11, String str2) {
                String str3;
                HashMap g11;
                String str4;
                Intrinsics.h(str, "tabId");
                HashTagTab hashTagTab = (HashTagTab) CollectionsKt.l0(this.f54205a, 0);
                if (hashTagTab != null) {
                    str3 = hashTagTab.getId();
                } else {
                    str3 = null;
                }
                if (Intrinsics.c(str, str3) && !this.f54206b.f54198h) {
                    this.f54206b.f54198h = true;
                    hj.b logViewConfig = this.f54206b.getLogViewConfig();
                    if (logViewConfig != null) {
                        logViewConfig.k(true);
                    }
                    hj.b logViewConfig2 = this.f54206b.getLogViewConfig();
                    if (logViewConfig2 != null && (g11 = logViewConfig2.g()) != null) {
                        if (l11 == null || (str4 = l11.toString()) == null) {
                            str4 = "";
                        }
                        g11.put("load_duration", str4);
                        if (str2 == null) {
                            str2 = "";
                        }
                        g11.put("ops", str2);
                    }
                }
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(UGCHashTagFragment uGCHashTagFragment, List list) {
            super((Fragment) uGCHashTagFragment);
            this.f54203a = uGCHashTagFragment;
            this.f54204b = list;
        }

        /* renamed from: g */
        public HashTagPageFragment createFragment(int i11) {
            String str;
            HashTagPageFragment.a aVar = HashTagPageFragment.f54169o;
            String id2 = ((HashTagTab) this.f54204b.get(i11)).getId();
            String b02 = this.f54203a.f54195e;
            UGCVideoHashTag d02 = this.f54203a.f54191a;
            if (d02 == null || (str = d02.getTitle()) == null) {
                str = "";
            }
            HashTagPageFragment a11 = aVar.a(id2, b02, str, this.f54203a.f54196f);
            a11.F0(new a(this.f54204b, this.f54203a));
            return a11;
        }

        public int getItemCount() {
            return this.f54204b.size();
        }
    }

    /* compiled from: source */
    public static final class e extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f54207a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UGCHashTagFragment f54208b;

        e(List list, UGCHashTagFragment uGCHashTagFragment) {
            this.f54207a = list;
            this.f54208b = uGCHashTagFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            MagicIndicator magicIndicator;
            super.onPageScrollStateChanged(i11);
            p pVar = (p) this.f54208b.getMViewBinding();
            if (pVar != null && (magicIndicator = pVar.f61505c) != null) {
                magicIndicator.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            MagicIndicator magicIndicator;
            super.onPageScrolled(i11, f11, i12);
            p pVar = (p) this.f54208b.getMViewBinding();
            if (pVar != null && (magicIndicator = pVar.f61505c) != null) {
                magicIndicator.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            MagicIndicator magicIndicator;
            super.onPageSelected(i11);
            String id2 = ((HashTagTab) this.f54207a.get(i11)).getId();
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "/home/hashtag", "onPageSelected: position=" + i11 + ", filterId=" + id2, false, 4, (Object) null);
            this.f54208b.i0().w(id2);
            p pVar = (p) this.f54208b.getMViewBinding();
            if (pVar != null && (magicIndicator = pVar.f61505c) != null) {
                magicIndicator.onPageSelected(i11);
            }
        }
    }

    /* access modifiers changed from: private */
    public final HashTagViewModel i0() {
        return (HashTagViewModel) this.f54193c.getValue();
    }

    private final void j0(List list) {
        MagicIndicator magicIndicator;
        CommonNavigator commonNavigator = new CommonNavigator(requireContext());
        commonNavigator.setAdapter(new c(list, this));
        p pVar = (p) getMViewBinding();
        if (pVar != null && (magicIndicator = pVar.f61505c) != null) {
            magicIndicator.setNavigator(commonNavigator);
        }
    }

    /* access modifiers changed from: private */
    public static final void k0(UGCHashTagFragment uGCHashTagFragment) {
        MagicIndicator magicIndicator;
        p pVar = (p) uGCHashTagFragment.getMViewBinding();
        if (pVar != null && (magicIndicator = pVar.f61505c) != null) {
            magicIndicator.onPageSelected(0);
        }
    }

    /* renamed from: h0 */
    public p getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        p c11 = p.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        String str;
        String str2;
        String str3;
        int i11;
        String str4;
        Integer num;
        ViewPager2 viewPager2;
        UGCVideoHashTag uGCVideoHashTag;
        String tag;
        MagicIndicator magicIndicator;
        HashMap g11;
        String str5;
        UGCVideoHashTag uGCVideoHashTag2;
        ArrayList arrayList;
        Intent intent;
        Intent intent2;
        Uri data;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("hashtag");
        } else {
            str = null;
        }
        Bundle arguments2 = getArguments();
        String str6 = "";
        if (arguments2 == null || (str2 = arguments2.getString("fromOptId")) == null) {
            str2 = str6;
        }
        this.f54195e = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str3 = arguments3.getString("UGCVideoId");
        } else {
            str3 = null;
        }
        this.f54196f = str3;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            i11 = arguments4.getInt("tabId", 0);
        } else {
            i11 = 0;
        }
        this.f54197g = i11;
        if (str == null || str.length() == 0) {
            FragmentActivity activity = getActivity();
            if (activity == null || (intent2 = activity.getIntent()) == null || (data = intent2.getData()) == null || (str5 = data.getQueryParameter("hashtag")) == null) {
                FragmentActivity activity2 = getActivity();
                if (activity2 == null || (intent = activity2.getIntent()) == null) {
                    str5 = null;
                } else {
                    str5 = intent.getStringExtra("hashtag");
                }
            }
            if (str5 == null || str5.length() == 0) {
                Bundle arguments5 = getArguments();
                if (arguments5 != null) {
                    uGCVideoHashTag2 = (UGCVideoHashTag) arguments5.getParcelable("hash_tag");
                } else {
                    uGCVideoHashTag2 = null;
                }
                this.f54191a = uGCVideoHashTag2;
                Bundle arguments6 = getArguments();
                if (arguments6 != null) {
                    arrayList = arguments6.getParcelableArrayList("hash_tags");
                } else {
                    arrayList = null;
                }
                this.f54192b = arrayList;
            } else {
                Pair y10 = i0().y(str5);
                this.f54191a = (UGCVideoHashTag) y10.getFirst();
                this.f54192b = (List) y10.getSecond();
            }
        } else {
            Pair y11 = i0().y(str);
            this.f54191a = (UGCVideoHashTag) y11.getFirst();
            this.f54192b = (List) y11.getSecond();
        }
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            g11.put(WebConstants.PAGE_FROM, i.f61672a.i());
            g11.put("from_opt_id", this.f54195e);
        }
        a.C0299a aVar = lg.a.f27369a;
        UGCVideoHashTag uGCVideoHashTag3 = this.f54191a;
        if (uGCVideoHashTag3 != null) {
            str4 = uGCVideoHashTag3.getTitle();
        } else {
            str4 = null;
        }
        List list = this.f54192b;
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, "/home/hashtag", "initView: hashTag=" + str4 + ", hashTags size=" + num, false, 4, (Object) null);
        i0().r(this.f54191a, this.f54192b, this.f54197g, this.f54196f);
        List m11 = i0().m();
        a.C0299a.f(aVar, "/home/hashtag", "initView: filters size=" + m11.size(), false, 4, (Object) null);
        p pVar = (p) getMViewBinding();
        if (pVar != null && (viewPager2 = pVar.f61506d) != null) {
            viewPager2.setAdapter(new d(this, m11));
            Iterable<HashTagTab> iterable = m11;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.v(iterable, 10));
            for (HashTagTab name : iterable) {
                arrayList2.add(name.getName());
            }
            j0(arrayList2);
            viewPager2.registerOnPageChangeCallback(new e(m11, this));
            viewPager2.setUserInputEnabled(true);
            viewPager2.setCurrentItem(0, false);
            p pVar2 = (p) getMViewBinding();
            if (!(pVar2 == null || (magicIndicator = pVar2.f61505c) == null)) {
                magicIndicator.post(new n(this));
            }
            UGCVideoHashTag uGCVideoHashTag4 = this.f54191a;
            if (!((uGCVideoHashTag4 == null || (tag = uGCVideoHashTag4.getTitle()) == null) && ((uGCVideoHashTag = this.f54191a) == null || (tag = uGCVideoHashTag.getTag()) == null))) {
                str6 = tag;
            }
            if (!StringsKt.c0(str6, Utils.SEPARATOR, false, 2, (Object) null)) {
                str6 = getString(R$string.ugc_hashtag_page_title, str6);
                Intrinsics.e(str6);
            }
            b bVar = this.f54194d;
            if (bVar != null) {
                bVar.l(str6);
            }
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b("/home/hashtag", false, 2, (DefaultConstructorMarker) null);
    }

    public void onAttach(Context context) {
        b bVar;
        Intrinsics.h(context, "context");
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity instanceof b) {
            bVar = (b) activity;
        } else {
            bVar = null;
        }
        this.f54194d = bVar;
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
        if (!isResumed()) {
            return;
        }
        if (z10) {
            logPause();
        } else {
            logResume();
        }
    }

    public void onResume() {
        String str;
        super.onResume();
        a.C0299a aVar = lg.a.f27369a;
        UGCVideoHashTag uGCVideoHashTag = this.f54191a;
        if (uGCVideoHashTag != null) {
            str = uGCVideoHashTag.getTitle();
        } else {
            str = null;
        }
        a.C0299a.f(aVar, "/home/hashtag", "resume hashtag: " + str, false, 4, (Object) null);
    }

    public void lazyLoadData() {
    }

    /* compiled from: source */
    public static final class c extends j00.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f54199b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ UGCHashTagFragment f54200c;

        c(List list, UGCHashTagFragment uGCHashTagFragment) {
            this.f54199b = list;
            this.f54200c = uGCHashTagFragment;
        }

        public int a() {
            return this.f54199b.size();
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setMode(1);
            linePagerIndicator.setLineHeight((float) com.blankj.utilcode.util.i.e(2.0f));
            linePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            linePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
            int color = androidx.core.content.b.getColor(context, R$color.text_01);
            linePagerIndicator.setColors(Integer.valueOf(color), Integer.valueOf(color), Integer.valueOf(color));
            return linePagerIndicator;
        }

        public j00.d c(Context context, int i11) {
            Intrinsics.h(context, "context");
            CustomPagerTitleView customPagerTitleView = new CustomPagerTitleView(context, 17, a0.a(10.0f));
            List list = this.f54199b;
            UGCHashTagFragment uGCHashTagFragment = this.f54200c;
            customPagerTitleView.setText((CharSequence) list.get(i11));
            customPagerTitleView.setTextSize(16.0f);
            customPagerTitleView.setOnClickListener(new a(uGCHashTagFragment, i11));
            return customPagerTitleView;
        }

        /* compiled from: source */
        public static final class a extends f {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ UGCHashTagFragment f54201e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ int f54202f;

            a(UGCHashTagFragment uGCHashTagFragment, int i11) {
                this.f54201e = uGCHashTagFragment;
                this.f54202f = i11;
            }

            public void d(View view) {
                MagicIndicator magicIndicator;
                ViewPager2 viewPager2;
                p pVar = (p) this.f54201e.getMViewBinding();
                if (!(pVar == null || (viewPager2 = pVar.f61506d) == null)) {
                    viewPager2.setCurrentItem(this.f54202f, true);
                }
                p pVar2 = (p) this.f54201e.getMViewBinding();
                if (pVar2 != null && (magicIndicator = pVar2.f61505c) != null) {
                    magicIndicator.onPageScrolled(this.f54202f, 0.0f, 0);
                }
            }

            public void c(View view) {
            }
        }
    }
}
