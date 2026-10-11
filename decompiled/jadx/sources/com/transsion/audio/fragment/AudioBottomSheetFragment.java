package com.transsion.audio.fragment;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.i;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.transsion.audio.R$layout;
import com.transsion.audio.R$string;
import com.transsion.audio.adapter.dialog.ClearTipsDialog;
import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.audio.viewmodel.SubjectListViewModel;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.widget.RoomSimplePagerTitleView;
import com.transsion.room.api.IAudioApi;
import com.transsnet.downloader.bean.DownloadListBean;
import java.util.Collection;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00132\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R \u00106\u001a\f\u0012\u0006\u0012\u0004\u0018\u000103\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R \u0010:\u001a\f\u0012\u0006\u0012\u0004\u0018\u000107\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001b\u0010D\u001a\u00020?8FX\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001d\u0010I\u001a\u0004\u0018\u00010E8BX\u0002¢\u0006\f\n\u0004\bF\u0010A\u001a\u0004\bG\u0010H¨\u0006L"}, d2 = {"Lcom/transsion/audio/fragment/AudioBottomSheetFragment;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "E0", "Landroid/view/View;", "view", "H0", "(Landroid/view/View;)V", "Lcom/transsnet/downloader/bean/DownloadListBean;", "subjectInfo", "G0", "(Lcom/transsnet/downloader/bean/DownloadListBean;)V", "C0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "D0", "()I", "c", "I", "mSelectTabIndex", "Lcom/tn/lib/view/GradientLinePagerIndicator;", "d", "Lcom/tn/lib/view/GradientLinePagerIndicator;", "linePagerIndicator", "Lnet/lucode/hackware/magicindicator/buildins/commonnavigator/CommonNavigator;", "e", "Lnet/lucode/hackware/magicindicator/buildins/commonnavigator/CommonNavigator;", "commonNavigator", "Lcom/transsion/audio/fragment/SubjectListFragment;", "f", "Lcom/transsion/audio/fragment/SubjectListFragment;", "subjectListFragment", "Lcom/transsion/audio/fragment/RecentListFragment;", "g", "Lcom/transsion/audio/fragment/RecentListFragment;", "recentListFragment", "Lbj/a;", "h", "Lbj/a;", "mBindView", "", "", "i", "[Ljava/lang/String;", "titleData", "Lcom/transsion/baseui/widget/RoomSimplePagerTitleView;", "j", "[Lcom/transsion/baseui/widget/RoomSimplePagerTitleView;", "titleViews", "Lcom/transsion/audio/adapter/c;", "k", "Lcom/transsion/audio/adapter/c;", "mAdapter", "Lcom/transsion/audio/viewmodel/SubjectListViewModel;", "l", "Lkotlin/Lazy;", "getSubjectListViewModel", "()Lcom/transsion/audio/viewmodel/SubjectListViewModel;", "subjectListViewModel", "Lcom/transsion/room/api/IAudioApi;", "m", "getMAudioApi", "()Lcom/transsion/room/api/IAudioApi;", "mAudioApi", "n", "a", "Audio_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class AudioBottomSheetFragment extends BaseDialog {

    /* renamed from: n  reason: collision with root package name */
    public static final a f52131n = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f52132c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public GradientLinePagerIndicator f52133d;

    /* renamed from: e  reason: collision with root package name */
    private CommonNavigator f52134e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public SubjectListFragment f52135f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public RecentListFragment f52136g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public bj.a f52137h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public String[] f52138i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public RoomSimplePagerTitleView[] f52139j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public com.transsion.audio.adapter.c f52140k;

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f52141l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f52142m = LazyKt.b(new d());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AudioBottomSheetFragment a(AudioBean audioBean) {
            Intrinsics.h(audioBean, "audioBean");
            AudioBottomSheetFragment audioBottomSheetFragment = new AudioBottomSheetFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("field_item", audioBean);
            audioBottomSheetFragment.setArguments(bundle);
            return audioBottomSheetFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class c extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AudioBottomSheetFragment f52146a;

        c(AudioBottomSheetFragment audioBottomSheetFragment) {
            this.f52146a = audioBottomSheetFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            MagicIndicator magicIndicator;
            super.onPageScrollStateChanged(i11);
            bj.a t02 = this.f52146a.f52137h;
            if (t02 != null && (magicIndicator = t02.f50289e) != null) {
                magicIndicator.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            MagicIndicator magicIndicator;
            super.onPageScrolled(i11, f11, i12);
            bj.a t02 = this.f52146a.f52137h;
            if (t02 != null && (magicIndicator = t02.f50289e) != null) {
                magicIndicator.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            AppCompatImageView appCompatImageView;
            AppCompatImageView appCompatImageView2;
            MagicIndicator magicIndicator;
            super.onPageSelected(i11);
            bj.a t02 = this.f52146a.f52137h;
            if (!(t02 == null || (magicIndicator = t02.f50289e) == null)) {
                magicIndicator.onPageSelected(i11);
            }
            this.f52146a.f52132c = i11;
            RoomSimplePagerTitleView[] x02 = this.f52146a.f52139j;
            if (x02 == null || i11 != x02.length - 1) {
                bj.a t03 = this.f52146a.f52137h;
                if (t03 != null && (appCompatImageView = t03.f50286b) != null) {
                    appCompatImageView.setVisibility(8);
                    return;
                }
                return;
            }
            bj.a t04 = this.f52146a.f52137h;
            if (t04 != null && (appCompatImageView2 = t04.f50286b) != null) {
                appCompatImageView2.setVisibility(0);
            }
        }
    }

    /* compiled from: source */
    public static final class d extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AudioBottomSheetFragment f52147a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f52148b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(AudioBottomSheetFragment audioBottomSheetFragment, String str) {
            super((Fragment) audioBottomSheetFragment);
            this.f52147a = audioBottomSheetFragment;
            this.f52148b = str;
        }

        public Fragment createFragment(int i11) {
            String[] w02 = this.f52147a.f52138i;
            if (w02 == null || i11 != w02.length - 1) {
                this.f52147a.f52135f = SubjectListFragment.f52160q.b(this.f52148b);
                SubjectListFragment v02 = this.f52147a.f52135f;
                Intrinsics.e(v02);
                return v02;
            }
            this.f52147a.f52136g = new RecentListFragment();
            RecentListFragment u02 = this.f52147a.f52136g;
            Intrinsics.e(u02);
            return u02;
        }

        public int getItemCount() {
            String[] w02 = this.f52147a.f52138i;
            if (w02 != null) {
                return w02.length;
            }
            return 0;
        }
    }

    /* compiled from: source */
    public static final class e implements aj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ClearTipsDialog f52149a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AudioBottomSheetFragment f52150b;

        e(ClearTipsDialog clearTipsDialog, AudioBottomSheetFragment audioBottomSheetFragment) {
            this.f52149a = clearTipsDialog;
            this.f52150b = audioBottomSheetFragment;
        }

        public void a() {
            com.transsion.audio.adapter.c s02 = this.f52150b.f52140k;
            if (s02 != null) {
                s02.n1((Collection<Object>) null);
            }
            HistoryListManager.f52262e.b().n();
            this.f52150b.dismissAllowingStateLoss();
        }

        public void b() {
            this.f52149a.dismissAllowingStateLoss();
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f52151a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f52151a = function1;
        }

        public final Function a() {
            return this.f52151a;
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
            this.f52151a.invoke(obj);
        }
    }

    public AudioBottomSheetFragment() {
        super(R$layout.fragment_bottom_dialog_audio);
        AudioBottomSheetFragment$special$$inlined$viewModels$default$1 audioBottomSheetFragment$special$$inlined$viewModels$default$1 = new AudioBottomSheetFragment$special$$inlined$viewModels$default$1(this);
        this.f52141l = FragmentViewModelLazyKt.a(this, Reflection.b(SubjectListViewModel.class), new AudioBottomSheetFragment$special$$inlined$viewModels$default$2(audioBottomSheetFragment$special$$inlined$viewModels$default$1), new AudioBottomSheetFragment$special$$inlined$viewModels$default$3(audioBottomSheetFragment$special$$inlined$viewModels$default$1, this));
    }

    private final void C0() {
        ViewPager2 viewPager2;
        MagicIndicator magicIndicator;
        CommonNavigator commonNavigator = new CommonNavigator(requireContext());
        this.f52134e = commonNavigator;
        commonNavigator.setAdapter(new b(this));
        bj.a aVar = this.f52137h;
        if (!(aVar == null || (magicIndicator = aVar.f50289e) == null)) {
            magicIndicator.setNavigator(this.f52134e);
        }
        bj.a aVar2 = this.f52137h;
        if (aVar2 != null && (viewPager2 = aVar2.f50291g) != null) {
            viewPager2.registerOnPageChangeCallback(new c(this));
        }
    }

    private final void E0() {
        HistoryListManager.f52262e.b().v().j(this, new f(new c(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit F0(AudioBottomSheetFragment audioBottomSheetFragment, DownloadListBean downloadListBean) {
        audioBottomSheetFragment.G0(downloadListBean);
        return Unit.f74408a;
    }

    private final void G0(DownloadListBean downloadListBean) {
        String str;
        Integer num;
        String str2;
        ViewPager2 viewPager2;
        String valueOf;
        String str3 = null;
        if (downloadListBean != null) {
            str = downloadListBean.getSubjectTitle();
        } else {
            str = null;
        }
        if (downloadListBean != null) {
            num = downloadListBean.getTotalEpisode();
        } else {
            num = null;
        }
        if (downloadListBean != null) {
            str2 = downloadListBean.getSubjectId();
        } else {
            str2 = null;
        }
        int i11 = 0;
        if (downloadListBean != null) {
            this.f52138i = new String[2];
            if (str != null && str.length() > 27) {
                String substring = str.substring(0, 27);
                Intrinsics.g(substring, "substring(...)");
                str = substring + "...";
            }
            if (num != null) {
                int intValue = num.intValue();
                if (intValue > 0) {
                    valueOf = str + "(" + intValue + ")";
                } else {
                    valueOf = String.valueOf(str);
                }
                str3 = valueOf;
            }
            String[] strArr = this.f52138i;
            if (strArr != null) {
                strArr[0] = str3;
            }
            if (strArr != null) {
                strArr[1] = getString(R$string.str_recently);
            }
        } else {
            String[] strArr2 = new String[1];
            this.f52138i = strArr2;
            strArr2[0] = getString(R$string.str_recently);
        }
        String[] strArr3 = this.f52138i;
        if (strArr3 != null) {
            i11 = strArr3.length;
        }
        this.f52139j = new RoomSimplePagerTitleView[i11];
        bj.a aVar = this.f52137h;
        if (!(aVar == null || (viewPager2 = aVar.f50291g) == null)) {
            viewPager2.setAdapter(new d(this, str2));
        }
        C0();
    }

    private final void H0(View view) {
        TextView textView;
        AppCompatImageView appCompatImageView;
        bj.a a11 = bj.a.a(view);
        this.f52137h = a11;
        if (!(a11 == null || (appCompatImageView = a11.f50286b) == null)) {
            appCompatImageView.setOnClickListener(new a(this));
        }
        bj.a aVar = this.f52137h;
        if (aVar != null && (textView = aVar.f50290f) != null) {
            textView.setOnClickListener(new b(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void I0(AudioBottomSheetFragment audioBottomSheetFragment, View view) {
        ClearTipsDialog a11 = ClearTipsDialog.f52123g.a();
        FragmentManager childFragmentManager = audioBottomSheetFragment.getChildFragmentManager();
        Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
        a11.show(childFragmentManager, "dialog");
        a11.s0(new e(a11, audioBottomSheetFragment));
    }

    /* access modifiers changed from: private */
    public static final void J0(AudioBottomSheetFragment audioBottomSheetFragment, View view) {
        audioBottomSheetFragment.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final IAudioApi mAudioApi_delegate$lambda$0() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    public final int D0() {
        int i11 = getResources().getDisplayMetrics().heightPixels;
        return i11 - (i11 / 3);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(requireContext, getTheme());
        Window window = cVar.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.BaseBottomDialogAnimation);
        }
        Window window2 = cVar.getWindow();
        if (window2 != null) {
            window2.setGravity(80);
            window2.setDimAmount(0.5f);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = com.transsion.baseui.util.a.f52697a.b(requireContext);
            attributes.height = D0();
            window2.setBackgroundDrawable((Drawable) null);
            window2.setAttributes(attributes);
        }
        return cVar;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        H0(view);
        E0();
    }

    /* compiled from: source */
    public static final class b extends j00.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AudioBottomSheetFragment f52143b;

        b(AudioBottomSheetFragment audioBottomSheetFragment) {
            this.f52143b = audioBottomSheetFragment;
        }

        public int a() {
            String[] w02 = this.f52143b.f52138i;
            if (w02 != null) {
                return w02.length;
            }
            return 0;
        }

        public j00.c b(Context context) {
            ViewParent viewParent;
            if (this.f52143b.f52133d != null) {
                GradientLinePagerIndicator r02 = this.f52143b.f52133d;
                ViewGroup viewGroup = null;
                if (r02 != null) {
                    viewParent = r02.getParent();
                } else {
                    viewParent = null;
                }
                if (viewParent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewParent;
                }
                if (viewGroup != null) {
                    viewGroup.removeView(this.f52143b.f52133d);
                }
                GradientLinePagerIndicator r03 = this.f52143b.f52133d;
                Intrinsics.e(r03);
                return r03;
            }
            AudioBottomSheetFragment audioBottomSheetFragment = this.f52143b;
            Context requireContext = this.f52143b.requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator(requireContext);
            AudioBottomSheetFragment audioBottomSheetFragment2 = this.f52143b;
            gradientLinePagerIndicator.setMode(2);
            gradientLinePagerIndicator.setLineHeight((float) i.e(3.0f));
            gradientLinePagerIndicator.setLineWidth((float) i.e(24.0f));
            gradientLinePagerIndicator.setRoundRadius((float) i.e(1.0f));
            gradientLinePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            gradientLinePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
            gradientLinePagerIndicator.setColors(androidx.core.content.b.getColor(audioBottomSheetFragment2.requireContext(), R$color.brand_gradient_start), androidx.core.content.b.getColor(audioBottomSheetFragment2.requireContext(), R$color.brand_gradient_center), androidx.core.content.b.getColor(audioBottomSheetFragment2.requireContext(), R$color.brand_gradient_end));
            audioBottomSheetFragment.f52133d = gradientLinePagerIndicator;
            GradientLinePagerIndicator r04 = this.f52143b.f52133d;
            Intrinsics.e(r04);
            return r04;
        }

        public j00.d c(Context context, int i11) {
            RoomSimplePagerTitleView roomSimplePagerTitleView;
            String str;
            RoomSimplePagerTitleView[] x02 = this.f52143b.f52139j;
            if (x02 != null) {
                roomSimplePagerTitleView = x02[i11];
            } else {
                roomSimplePagerTitleView = null;
            }
            if (roomSimplePagerTitleView != null) {
                ViewParent parent = roomSimplePagerTitleView.getParent();
                Intrinsics.f(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(roomSimplePagerTitleView);
                String[] w02 = this.f52143b.f52138i;
                if (w02 == null || (str = w02[i11]) == null) {
                    str = "";
                }
                roomSimplePagerTitleView.setText(str);
                return roomSimplePagerTitleView;
            }
            Context requireContext = this.f52143b.requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            RoomSimplePagerTitleView roomSimplePagerTitleView2 = new RoomSimplePagerTitleView(requireContext);
            AudioBottomSheetFragment audioBottomSheetFragment = this.f52143b;
            roomSimplePagerTitleView2.setSingleLine(false);
            String[] w03 = audioBottomSheetFragment.f52138i;
            if (w03 != null) {
                roomSimplePagerTitleView2.setText(w03[i11]);
            }
            roomSimplePagerTitleView2.setOnClickListener(new a(audioBottomSheetFragment, i11));
            RoomSimplePagerTitleView[] x03 = this.f52143b.f52139j;
            if (x03 != null) {
                x03[i11] = roomSimplePagerTitleView2;
            }
            return roomSimplePagerTitleView2;
        }

        /* compiled from: source */
        public static final class a extends com.transsion.baseui.util.f {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ AudioBottomSheetFragment f52144e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ int f52145f;

            a(AudioBottomSheetFragment audioBottomSheetFragment, int i11) {
                this.f52144e = audioBottomSheetFragment;
                this.f52145f = i11;
            }

            public void d(View view) {
                ViewPager2 viewPager2;
                bj.a t02 = this.f52144e.f52137h;
                if (t02 != null && (viewPager2 = t02.f50291g) != null) {
                    viewPager2.setCurrentItem(this.f52145f, true);
                }
            }

            public void c(View view) {
            }
        }
    }
}
