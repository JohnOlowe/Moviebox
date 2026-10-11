package com.transsion.subtitle.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.SubtitleLanguageMapBean;
import com.transsion.baseui.widget.EditTextWithClear;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.view.SubtitleSearchTabTitleView;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u001d\u0010\u000e\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J:\u0010&\u001a\u00020\u00072#\u0010#\u001a\u001f\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001e2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R \u0010=\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020:098\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R$\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u00105¨\u0006H"}, d2 = {"Lcom/transsion/subtitle/fragment/SubtitleSearchDownloadFragment;", "Lcom/transsion/subtitle/fragment/SubtitleBaseFragment;", "Lfu/f;", "<init>", "()V", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "", "y0", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "initViewModel", "", "Lcom/transsion/baselib/db/download/SubtitleLanguageMapBean;", "tabs", "x0", "(Ljava/util/List;)V", "r0", "t0", "Landroid/view/LayoutInflater;", "inflater", "s0", "(Landroid/view/LayoutInflater;)Lfu/f;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initView", "lazyLoadData", "Lkotlin/Function1;", "Leu/a;", "Lkotlin/ParameterName;", "name", "bean", "callback", "", "type", "z0", "(Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "Lnet/lucode/hackware/magicindicator/buildins/commonnavigator/CommonNavigator;", "g", "Lnet/lucode/hackware/magicindicator/buildins/commonnavigator/CommonNavigator;", "commonNavigator", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "h", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "vpAdapter", "", "i", "I", "selectTabIndex", "j", "Ljava/lang/String;", "searchName", "k", "Lcom/transsion/baselib/db/download/DownloadBean;", "", "Lcom/transsion/subtitle/fragment/SubtitleSearchResultListFragment;", "l", "Ljava/util/Map;", "fragmentList", "m", "Lkotlin/jvm/functions/Function1;", "subtitleSelectCallback", "", "n", "Z", "isFeedbackShown", "o", "p", "a", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubtitleSearchDownloadFragment extends SubtitleBaseFragment<fu.f> {

    /* renamed from: p  reason: collision with root package name */
    public static final a f66946p = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    private CommonNavigator f66947g;

    /* renamed from: h  reason: collision with root package name */
    private FragmentStateAdapter f66948h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f66949i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f66950j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public DownloadBean f66951k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final Map f66952l = new LinkedHashMap();
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public Function1 f66953m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f66954n;

    /* renamed from: o  reason: collision with root package name */
    private String f66955o = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SubtitleSearchDownloadFragment a(String str, DownloadBean downloadBean, String str2) {
            SubtitleSearchDownloadFragment subtitleSearchDownloadFragment = new SubtitleSearchDownloadFragment();
            subtitleSearchDownloadFragment.y0(downloadBean);
            subtitleSearchDownloadFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("EXTRA_NAME", str), TuplesKt.a("KEY_PAGE_NAME", str2)));
            return subtitleSearchDownloadFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class c extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubtitleSearchDownloadFragment f66960a;

        c(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
            this.f66960a = subtitleSearchDownloadFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            MagicIndicator magicIndicator;
            super.onPageScrollStateChanged(i11);
            fu.f fVar = (fu.f) this.f66960a.getMViewBinding();
            if (fVar != null && (magicIndicator = fVar.f73116e) != null) {
                magicIndicator.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            MagicIndicator magicIndicator;
            super.onPageScrolled(i11, f11, i12);
            fu.f fVar = (fu.f) this.f66960a.getMViewBinding();
            if (fVar != null && (magicIndicator = fVar.f73116e) != null) {
                magicIndicator.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            MagicIndicator magicIndicator;
            super.onPageSelected(i11);
            fu.f fVar = (fu.f) this.f66960a.getMViewBinding();
            if (!(fVar == null || (magicIndicator = fVar.f73116e) == null)) {
                magicIndicator.onPageSelected(i11);
            }
            this.f66960a.f66949i = i11;
        }
    }

    /* compiled from: source */
    public static final class e implements TextView.OnEditorActionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubtitleSearchDownloadFragment f66962a;

        e(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
            this.f66962a = subtitleSearchDownloadFragment;
        }

        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            CharSequence charSequence;
            if (i11 != 0 && i11 != 3) {
                return false;
            }
            if (textView != null) {
                charSequence = textView.getText();
            } else {
                charSequence = null;
            }
            if (charSequence == null || charSequence.length() == 0) {
                uh.b.f35468a.e(Utils.a().getString(R$string.subtitle_search_empty_tips));
                return true;
            }
            SubtitleSearchResultListFragment subtitleSearchResultListFragment = (SubtitleSearchResultListFragment) this.f66962a.f66952l.get(Integer.valueOf(this.f66962a.f66949i));
            if (subtitleSearchResultListFragment != null) {
                subtitleSearchResultListFragment.Q0(this.f66962a.f66950j);
            }
            if (textView != null) {
                KeyboardUtils.e(textView);
            }
            return true;
        }
    }

    /* compiled from: source */
    public static final class f extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubtitleSearchDownloadFragment f66963a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f66964b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, List list) {
            super((Fragment) subtitleSearchDownloadFragment);
            this.f66963a = subtitleSearchDownloadFragment;
            this.f66964b = list;
        }

        /* access modifiers changed from: private */
        public static final Unit h(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
            if (subtitleSearchDownloadFragment.f66954n) {
                return Unit.f74408a;
            }
            return Unit.f74408a;
        }

        public Fragment createFragment(int i11) {
            SubtitleSearchResultListFragment a11 = SubtitleSearchResultListFragment.f66966r.a(this.f66963a.f66951k, (SubtitleLanguageMapBean) this.f66964b.get(i11), this.f66963a.f66950j, this.f66963a.getPageName());
            SubtitleSearchDownloadFragment subtitleSearchDownloadFragment = this.f66963a;
            subtitleSearchDownloadFragment.f66952l.put(Integer.valueOf(i11), a11);
            a11.U0(subtitleSearchDownloadFragment.f66953m);
            a11.T0(new h(subtitleSearchDownloadFragment));
            return a11;
        }

        public int getItemCount() {
            return this.f66964b.size();
        }
    }

    /* compiled from: source */
    static final class g implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f66965a;

        g(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f66965a = function1;
        }

        public final Function a() {
            return this.f66965a;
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
            this.f66965a.invoke(obj);
        }
    }

    private final void initViewModel() {
        b0 j11;
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            a.C0299a.f(aVar, tag, "initViewModel ", false, 4, (Object) null);
            SubtitleDownloadViewModel b02 = b0();
            if (!(b02 == null || (j11 = b02.j()) == null)) {
                j11.j(parentFragment, new g(new g(this)));
            }
            SubtitleDownloadViewModel b03 = b0();
            if (b03 != null) {
                b03.i();
            }
        }
    }

    private final void r0(List list) {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        MagicIndicator magicIndicator;
        Context context = getContext();
        if (context != null) {
            CommonNavigator commonNavigator = new CommonNavigator(context);
            commonNavigator.setFollowTouch(true);
            commonNavigator.setAdapter(new b(list, this));
            this.f66947g = commonNavigator;
            fu.f fVar = (fu.f) getMViewBinding();
            if (!(fVar == null || (magicIndicator = fVar.f73116e) == null)) {
                magicIndicator.setNavigator(this.f66947g);
            }
            t0();
            fu.f fVar2 = (fu.f) getMViewBinding();
            if (!(fVar2 == null || (viewPager22 = fVar2.f73120i) == null)) {
                viewPager22.registerOnPageChangeCallback(new c(this));
            }
            fu.f fVar3 = (fu.f) getMViewBinding();
            if (fVar3 != null && (viewPager2 = fVar3.f73120i) != null) {
                viewPager2.setCurrentItem(this.f66949i, false);
            }
        }
    }

    private final void t0() {
        int i11;
        LinearLayout titleContainer;
        View childAt;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout titleContainer2;
        CommonNavigator commonNavigator = this.f66947g;
        if (commonNavigator == null || (titleContainer2 = commonNavigator.getTitleContainer()) == null) {
            i11 = 0;
        } else {
            i11 = titleContainer2.getChildCount();
        }
        if (i11 > 0) {
            for (int i12 = 0; i12 < i11; i12++) {
                CommonNavigator commonNavigator2 = this.f66947g;
                if (!(commonNavigator2 == null || (titleContainer = commonNavigator2.getTitleContainer()) == null || (childAt = titleContainer.getChildAt(i12)) == null)) {
                    ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                    if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                        layoutParams = (LinearLayout.LayoutParams) layoutParams2;
                    } else {
                        layoutParams = null;
                    }
                    if (layoutParams == null) {
                        layoutParams = new LinearLayout.LayoutParams(-2, a0.a(30.0f));
                    }
                    layoutParams.height = a0.a(30.0f);
                    if (i12 == 0) {
                        layoutParams.setMarginStart(a0.a(16.0f));
                    }
                    layoutParams.setMarginEnd(a0.a(8.0f));
                    childAt.setLayoutParams(layoutParams);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, View view) {
        b0 h11;
        SubtitleDownloadViewModel b02 = subtitleSearchDownloadFragment.b0();
        if (b02 != null && (h11 = b02.h()) != null) {
            h11.q(subtitleSearchDownloadFragment.f66955o);
        }
    }

    /* access modifiers changed from: private */
    public static final void v0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, View view) {
        String str = subtitleSearchDownloadFragment.f66950j;
        if (str == null || str.length() == 0) {
            uh.b.f35468a.e(Utils.a().getString(R$string.subtitle_search_empty_tips));
            return;
        }
        SubtitleSearchResultListFragment subtitleSearchResultListFragment = (SubtitleSearchResultListFragment) subtitleSearchDownloadFragment.f66952l.get(Integer.valueOf(subtitleSearchDownloadFragment.f66949i));
        if (subtitleSearchResultListFragment != null) {
            subtitleSearchResultListFragment.Q0(subtitleSearchDownloadFragment.f66950j);
        }
        if (view != null) {
            KeyboardUtils.e(view);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit w0(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, List list) {
        a.C0299a aVar = lg.a.f27369a;
        String tag = subtitleSearchDownloadFragment.getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        int size = list.size();
        a.C0299a.f(aVar, tag, "get languages list success, size = " + size + " ", false, 4, (Object) null);
        ArrayList arrayList = new ArrayList();
        Intrinsics.e(list);
        arrayList.addAll(list);
        com.transsion.subtitle.helper.e.d(arrayList);
        subtitleSearchDownloadFragment.x0(arrayList);
        return Unit.f74408a;
    }

    private final void x0(List list) {
        ViewPager2 viewPager2;
        this.f66948h = new f(this, list);
        fu.f fVar = (fu.f) getMViewBinding();
        if (!(fVar == null || (viewPager2 = fVar.f73120i) == null)) {
            viewPager2.setAdapter(this.f66948h);
        }
        r0(list);
    }

    /* access modifiers changed from: private */
    public final void y0(DownloadBean downloadBean) {
        this.f66951k = downloadBean;
    }

    public void initView(View view, Bundle bundle) {
        EditTextWithClear editTextWithClear;
        TextView textView;
        EditTextWithClear editTextWithClear2;
        AppCompatImageView appCompatImageView;
        fu.f fVar;
        EditTextWithClear editTextWithClear3;
        EditTextWithClear editTextWithClear4;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (c0()) {
            int a11 = a0.a(12.0f);
            int a12 = a0.a(5.0f);
            fu.f fVar2 = (fu.f) getMViewBinding();
            if (!(fVar2 == null || (editTextWithClear4 = fVar2.f73113b) == null)) {
                editTextWithClear4.setPadding(a11 * 3, a12, a11, a12);
            }
        }
        initViewModel();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f66950j = arguments.getString("EXTRA_NAME", "");
        }
        String str = this.f66950j;
        if (!(str == null || str.length() == 0 || (fVar = (fu.f) getMViewBinding()) == null || (editTextWithClear3 = fVar.f73113b) == null)) {
            editTextWithClear3.setText(this.f66950j);
        }
        fu.f fVar3 = (fu.f) getMViewBinding();
        if (!(fVar3 == null || (appCompatImageView = fVar3.f73114c) == null)) {
            appCompatImageView.setOnClickListener(new e(this));
        }
        fu.f fVar4 = (fu.f) getMViewBinding();
        if (!(fVar4 == null || (editTextWithClear2 = fVar4.f73113b) == null)) {
            editTextWithClear2.addTextChangedListener(new d(this));
        }
        fu.f fVar5 = (fu.f) getMViewBinding();
        if (!(fVar5 == null || (textView = fVar5.f73118g) == null)) {
            textView.setOnClickListener(new f(this));
        }
        fu.f fVar6 = (fu.f) getMViewBinding();
        if (fVar6 != null && (editTextWithClear = fVar6.f73113b) != null) {
            editTextWithClear.setOnEditorActionListener(new e(this));
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        e0("dialog_subtitle_search");
    }

    /* renamed from: s0 */
    public fu.f getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        fu.f c11 = fu.f.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void z0(Function1 function1, String str) {
        Intrinsics.h(str, NativeComponentConstants.KEY_COMPONENT_TYPE);
        this.f66953m = function1;
        this.f66955o = str;
    }

    public void lazyLoadData() {
    }

    /* compiled from: source */
    public static final class b extends j00.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f66956b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ SubtitleSearchDownloadFragment f66957c;

        b(List list, SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
            this.f66956b = list;
            this.f66957c = subtitleSearchDownloadFragment;
        }

        public int a() {
            return this.f66956b.size();
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(0);
            return linePagerIndicator;
        }

        public j00.d c(Context context, int i11) {
            Intrinsics.h(context, "context");
            SubtitleSearchTabTitleView subtitleSearchTabTitleView = new SubtitleSearchTabTitleView(context);
            List list = this.f66956b;
            SubtitleSearchDownloadFragment subtitleSearchDownloadFragment = this.f66957c;
            subtitleSearchTabTitleView.setTextWithString(((SubtitleLanguageMapBean) list.get(i11)).getLanName());
            subtitleSearchTabTitleView.setOnClickListener(new a(subtitleSearchDownloadFragment, i11));
            return subtitleSearchTabTitleView;
        }

        /* compiled from: source */
        public static final class a extends com.transsion.baseui.util.f {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ SubtitleSearchDownloadFragment f66958e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ int f66959f;

            a(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment, int i11) {
                this.f66958e = subtitleSearchDownloadFragment;
                this.f66959f = i11;
            }

            public void d(View view) {
                ViewPager2 viewPager2;
                fu.f fVar = (fu.f) this.f66958e.getMViewBinding();
                if (fVar != null && (viewPager2 = fVar.f73120i) != null) {
                    viewPager2.setCurrentItem(this.f66959f, true);
                }
            }

            public void c(View view) {
            }
        }
    }

    /* compiled from: source */
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubtitleSearchDownloadFragment f66961a;

        public d(SubtitleSearchDownloadFragment subtitleSearchDownloadFragment) {
            this.f66961a = subtitleSearchDownloadFragment;
        }

        public void afterTextChanged(Editable editable) {
            this.f66961a.f66950j = String.valueOf(editable);
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
