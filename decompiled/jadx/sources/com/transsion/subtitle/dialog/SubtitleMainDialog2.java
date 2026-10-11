package com.transsion.subtitle.dialog;

import android.app.Application;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.os.d;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.subtitle.R$id;
import com.transsion.subtitle.R$layout;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.fragment.AudioSelectListFragment;
import com.transsion.subtitle.fragment.NoSubtitleTipFragment;
import com.transsion.subtitle.fragment.SubtitleBaseFragment;
import com.transsion.subtitle.fragment.SubtitleOptionsFragment;
import com.transsion.subtitle.fragment.SubtitleSearchDownloadFragment;
import com.transsion.subtitle.fragment.SubtitleSelectListFragment;
import com.transsion.subtitle.fragment.SubtitleSyncAdjustFragment;
import com.transsion.subtitle.h;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.subtitle.helper.SubtitleSearchHelper;
import com.transsion.subtitle.helper.f;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import com.transsnet.downloader.R$style;
import gu.c;
import hj.i;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 \u00012\u00020\u0001:\u0002\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020%H\u0016¢\u0006\u0004\b*\u0010(J-\u0010/\u001a\u0004\u0018\u00010\f2\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\b2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:J#\u0010@\u001a\u00020\b2\u0006\u0010<\u001a\u00020;2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020>0=¢\u0006\u0004\b@\u0010AJ2\u0010G\u001a\u00020\b2#\u0010F\u001a\u001f\u0012\u0013\u0012\u00110>¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(E\u0012\u0004\u0012\u00020\b\u0018\u00010B¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\b2\b\u0010F\u001a\u0004\u0018\u00010I¢\u0006\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010W\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001c\u0010Z\u001a\b\u0012\u0004\u0012\u00020!0=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001c\u0010]\u001a\b\u0012\u0004\u0012\u00020>0[8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010YR\u0016\u0010_\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010VR\u0018\u0010a\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010SR3\u0010d\u001a\u001f\u0012\u0013\u0012\u00110>¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(E\u0012\u0004\u0012\u00020\b\u0018\u00010B8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010f\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010VR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010l\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010SR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010r\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010oR\u0018\u0010v\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010oR\u0018\u0010x\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010oR\u0018\u0010{\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010}\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010SR\u0019\u0010\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010¨\u0006\u0001"}, d2 = {"Lcom/transsion/subtitle/dialog/SubtitleMainDialog2;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Lcom/transsion/subtitle/helper/LocalVideoUiType;", "layerType", "", "playerContainerHeight", "", "H0", "(Lcom/transsion/subtitle/helper/LocalVideoUiType;Ljava/lang/Integer;)V", "initViewModel", "Landroid/view/View;", "view", "y0", "(Landroid/view/View;)V", "E0", "", "type", "w0", "(Ljava/lang/String;)V", "K0", "L0", "M0", "N0", "x0", "t0", "Lcom/transsion/subtitle/fragment/AudioSelectListFragment;", "u0", "()Lcom/transsion/subtitle/fragment/AudioSelectListFragment;", "Landroidx/fragment/app/Fragment;", "v0", "(Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "Lcom/transsion/moviedetailapi/bean/DubsInfo;", "dubsInfo", "D0", "(Lcom/transsion/moviedetailapi/bean/DubsInfo;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "G0", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "", "isOff", "", "Leu/a;", "list", "I0", "(ZLjava/util/List;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "bean", "callback", "J0", "(Lkotlin/jvm/functions/Function1;)V", "Lhu/b;", "F0", "(Lhu/b;)V", "Lcom/transsion/subtitle/viewmodel/SubtitleDownloadViewModel;", "c", "Lcom/transsion/subtitle/viewmodel/SubtitleDownloadViewModel;", "viewModel", "d", "Lcom/transsion/baselib/db/download/DownloadBean;", "e", "Ljava/lang/String;", "pageName", "f", "Z", "isLand", "g", "Ljava/util/List;", "dubs", "", "h", "subtitleDataList", "i", "subtitleIsOff", "j", "searchName", "k", "Lkotlin/jvm/functions/Function1;", "subtitleSelectFromSearch", "l", "isVideoStartCheck", "m", "Lcom/transsion/subtitle/helper/LocalVideoUiType;", "n", "Ljava/lang/Integer;", "o", "fragmentType", "Landroid/widget/FrameLayout;", "p", "Landroid/widget/FrameLayout;", "flAudioContainer", "q", "flSubtitleContainer", "r", "flStyleContainer", "s", "flSearchContainer", "t", "flSyncAdjustContainer", "u", "Lhu/b;", "mCallback", "v", "currentSubtitleType", "w", "Lcom/transsion/moviedetailapi/bean/DubsInfo;", "switchedDubsInfo", "x", "a", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubtitleMainDialog2 extends BaseDialog {

    /* renamed from: x  reason: collision with root package name */
    public static final a f66892x = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private SubtitleDownloadViewModel f66893c;

    /* renamed from: d  reason: collision with root package name */
    private DownloadBean f66894d;

    /* renamed from: e  reason: collision with root package name */
    private String f66895e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f66896f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public List f66897g = CollectionsKt.l();

    /* renamed from: h  reason: collision with root package name */
    private List f66898h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private boolean f66899i = true;

    /* renamed from: j  reason: collision with root package name */
    private String f66900j;

    /* renamed from: k  reason: collision with root package name */
    private Function1 f66901k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f66902l = true;

    /* renamed from: m  reason: collision with root package name */
    private LocalVideoUiType f66903m;

    /* renamed from: n  reason: collision with root package name */
    private Integer f66904n;

    /* renamed from: o  reason: collision with root package name */
    private String f66905o = "SELECT_SUBTITLE";

    /* renamed from: p  reason: collision with root package name */
    private FrameLayout f66906p;

    /* renamed from: q  reason: collision with root package name */
    private FrameLayout f66907q;

    /* renamed from: r  reason: collision with root package name */
    private FrameLayout f66908r;

    /* renamed from: s  reason: collision with root package name */
    private FrameLayout f66909s;

    /* renamed from: t  reason: collision with root package name */
    private FrameLayout f66910t;

    /* renamed from: u  reason: collision with root package name */
    private hu.b f66911u;

    /* renamed from: v  reason: collision with root package name */
    private String f66912v = "";

    /* renamed from: w  reason: collision with root package name */
    private DubsInfo f66913w;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SubtitleMainDialog2 a(boolean z10, boolean z11, List list, DownloadBean downloadBean, String str) {
            Intrinsics.h(list, "dubs");
            SubtitleMainDialog2 subtitleMainDialog2 = new SubtitleMainDialog2();
            subtitleMainDialog2.f66897g = list;
            subtitleMainDialog2.G0(downloadBean);
            subtitleMainDialog2.setArguments(d.b(TuplesKt.a("EXTRA_FRAGMENT_TYPE", "NO_SUBTITLE"), TuplesKt.a("KEY_VIDEO_START_CHECK", Boolean.valueOf(z11)), TuplesKt.a("EXTRA_IS_LAND", Boolean.valueOf(z10)), TuplesKt.a("KEY_PAGE_NAME", str)));
            return subtitleMainDialog2;
        }

        public final SubtitleMainDialog2 b(boolean z10, boolean z11, List list, List list2, DownloadBean downloadBean, LocalVideoUiType localVideoUiType, Integer num, String str) {
            Intrinsics.h(list, "list");
            Intrinsics.h(list2, "dubs");
            Intrinsics.h(localVideoUiType, "layerType");
            SubtitleMainDialog2 subtitleMainDialog2 = new SubtitleMainDialog2();
            subtitleMainDialog2.f66897g = list2;
            subtitleMainDialog2.G0(downloadBean);
            subtitleMainDialog2.I0(z11, list);
            subtitleMainDialog2.H0(localVideoUiType, num);
            subtitleMainDialog2.setArguments(d.b(TuplesKt.a("EXTRA_FRAGMENT_TYPE", "SELECT_SUBTITLE"), TuplesKt.a("EXTRA_IS_LAND", Boolean.valueOf(z10)), TuplesKt.a("KEY_PAGE_NAME", str)));
            if (downloadBean != null) {
                h.f2110a.b().i(downloadBean);
            }
            return subtitleMainDialog2;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f66914a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f66914a = function1;
        }

        public final Function a() {
            return this.f66914a;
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
            this.f66914a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit A0(SubtitleMainDialog2 subtitleMainDialog2, SubtitleDownloadViewModel subtitleDownloadViewModel, String str) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -36909585) {
                if (hashCode != 767768588) {
                    if (hashCode == 1814388055 && str.equals("SUBTITLE_OPTIONS")) {
                        subtitleMainDialog2.L0(str);
                        Intrinsics.e(str);
                        subtitleMainDialog2.f66912v = str;
                        com.transsion.subtitle.a aVar = com.transsion.subtitle.a.f66886a;
                        String simpleName = subtitleDownloadViewModel.getClass().getSimpleName();
                        String str2 = subtitleMainDialog2.f66912v;
                        aVar.a(simpleName + " --> createFragment() --> type = " + str + " --> currentSubtitleType = " + str2);
                        return Unit.f74408a;
                    }
                } else if (str.equals("SUBTITLE_SYNC_ADJUST")) {
                    subtitleMainDialog2.N0(str);
                    Intrinsics.e(str);
                    subtitleMainDialog2.f66912v = str;
                    com.transsion.subtitle.a aVar2 = com.transsion.subtitle.a.f66886a;
                    String simpleName2 = subtitleDownloadViewModel.getClass().getSimpleName();
                    String str22 = subtitleMainDialog2.f66912v;
                    aVar2.a(simpleName2 + " --> createFragment() --> type = " + str + " --> currentSubtitleType = " + str22);
                    return Unit.f74408a;
                }
            } else if (str.equals("DOWNLOAD_SUBTITLE")) {
                subtitleMainDialog2.M0(str);
                Intrinsics.e(str);
                subtitleMainDialog2.f66912v = str;
                com.transsion.subtitle.a aVar22 = com.transsion.subtitle.a.f66886a;
                String simpleName22 = subtitleDownloadViewModel.getClass().getSimpleName();
                String str222 = subtitleMainDialog2.f66912v;
                aVar22.a(simpleName22 + " --> createFragment() --> type = " + str + " --> currentSubtitleType = " + str222);
                return Unit.f74408a;
            }
        }
        Intrinsics.e(str);
        subtitleMainDialog2.K0(str);
        Intrinsics.e(str);
        subtitleMainDialog2.f66912v = str;
        com.transsion.subtitle.a aVar222 = com.transsion.subtitle.a.f66886a;
        String simpleName222 = subtitleDownloadViewModel.getClass().getSimpleName();
        String str2222 = subtitleMainDialog2.f66912v;
        aVar222.a(simpleName222 + " --> createFragment() --> type = " + str + " --> currentSubtitleType = " + str2222);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit B0(SubtitleMainDialog2 subtitleMainDialog2, String str) {
        subtitleMainDialog2.f66900j = str;
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void C0(SubtitleMainDialog2 subtitleMainDialog2, View view) {
        subtitleMainDialog2.dismissAllowingStateLoss();
    }

    private final void D0(DubsInfo dubsInfo) {
        boolean z10;
        String str;
        String str2;
        String str3;
        String str4;
        String lanName;
        String str5 = this.f66895e;
        if (str5 != null && str5.length() != 0) {
            if (dubsInfo != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            DownloadBean downloadBean = this.f66894d;
            String str6 = "";
            if (downloadBean == null || (str = downloadBean.getSubjectId()) == null) {
                str = str6;
            }
            linkedHashMap.put("subject_id", str);
            DownloadBean downloadBean2 = this.f66894d;
            if (downloadBean2 == null || (str2 = downloadBean2.getResourceId()) == null) {
                str2 = str6;
            }
            linkedHashMap.put("resource_id", str2);
            if (dubsInfo == null || (str3 = dubsInfo.getLanCode()) == null) {
                str3 = str6;
            }
            linkedHashMap.put("lan_code", str3);
            if (!(dubsInfo == null || (lanName = dubsInfo.getLanName()) == null)) {
                str6 = lanName;
            }
            linkedHashMap.put("lan_name", str6);
            if (z10) {
                str4 = "1";
            } else {
                str4 = "0";
            }
            linkedHashMap.put("result", str4);
            i iVar = i.f61672a;
            String str7 = this.f66895e;
            Intrinsics.e(str7);
            iVar.s(str7, "audio_switch", linkedHashMap);
        }
    }

    private final void E0() {
        String str;
        String str2;
        DownloadBean downloadBean = this.f66894d;
        if (downloadBean != null) {
            str = downloadBean.getSubjectId();
        } else {
            str = null;
        }
        Application a11 = Utils.a();
        if (a11 != null) {
            str2 = a11.getString(R$string.audio_default);
        } else {
            str2 = null;
        }
        DubsInfo dubsInfo = new DubsInfo(str, str2, (String) null, false);
        dubsInfo.setSelected(true);
        if (this.f66897g.isEmpty()) {
            this.f66897g = CollectionsKt.e(dubsInfo);
        }
    }

    /* access modifiers changed from: private */
    public final void H0(LocalVideoUiType localVideoUiType, Integer num) {
        this.f66903m = localVideoUiType;
        this.f66904n = num;
    }

    private final void K0(String str) {
        w0(str);
        x0();
        t0();
        Fragment k02 = getChildFragmentManager().k0(str);
        if (k02 == null) {
            k02 = v0(str);
        }
        if (k02.isAdded()) {
            getChildFragmentManager().p().y(k02).l();
        } else {
            getChildFragmentManager().p().c(R$id.fl_subtitle_container, k02, str).l();
        }
    }

    private final void L0(String str) {
        w0(str);
        Fragment k02 = getChildFragmentManager().k0(str);
        if (k02 == null) {
            k02 = v0(str);
        }
        if (k02.isAdded()) {
            getChildFragmentManager().p().y(k02).l();
        } else {
            getChildFragmentManager().p().c(R$id.flStyleContainer, k02, str).l();
        }
    }

    private final void M0(String str) {
        SubtitleSearchDownloadFragment subtitleSearchDownloadFragment;
        w0(str);
        Fragment k02 = getChildFragmentManager().k0(str);
        if (k02 == null) {
            k02 = v0(str);
        }
        if (k02 instanceof SubtitleSearchDownloadFragment) {
            subtitleSearchDownloadFragment = (SubtitleSearchDownloadFragment) k02;
        } else {
            subtitleSearchDownloadFragment = null;
        }
        if (subtitleSearchDownloadFragment != null) {
            subtitleSearchDownloadFragment.z0(this.f66901k, this.f66912v);
        }
        if (k02.isAdded()) {
            getChildFragmentManager().p().y(k02).l();
        } else {
            getChildFragmentManager().p().c(R$id.flSearchContainer, k02, str).l();
        }
    }

    private final void N0(String str) {
        w0(str);
        Fragment k02 = getChildFragmentManager().k0(str);
        if (k02 == null) {
            k02 = v0(str);
        }
        if (k02.isAdded()) {
            getChildFragmentManager().p().y(k02).l();
        } else {
            getChildFragmentManager().p().c(R$id.flSyncAdjustContainer, k02, str).l();
        }
    }

    private final void initViewModel() {
        SubtitleDownloadViewModel subtitleDownloadViewModel = (SubtitleDownloadViewModel) new v0((y0) this).a(SubtitleDownloadViewModel.class);
        subtitleDownloadViewModel.h().j(this, new b(new c(this, subtitleDownloadViewModel)));
        subtitleDownloadViewModel.n().j(this, new b(new gu.d(this)));
        this.f66893c = subtitleDownloadViewModel;
    }

    private final void t0() {
        if (!this.f66897g.isEmpty()) {
            Fragment k02 = getChildFragmentManager().k0("SELECT_AUDIO");
            if (k02 == null) {
                k02 = u0();
            }
            if (k02.isAdded()) {
                getChildFragmentManager().p().y(k02).l();
            } else if (this.f66906p != null) {
                getChildFragmentManager().p().c(R$id.fl_audio_container, k02, "SELECT_AUDIO").l();
            }
        }
    }

    private final AudioSelectListFragment u0() {
        AudioSelectListFragment a11 = AudioSelectListFragment.f66922l.a(this.f66897g, this.f66894d, this.f66895e);
        a11.j0(this.f66911u);
        return a11;
    }

    private final Fragment v0(String str) {
        SimpleSubtitleView simpleSubtitleView;
        SimpleSubtitleView simpleSubtitleView2;
        ViewGroup viewGroup;
        switch (str.hashCode()) {
            case -1109352453:
                if (str.equals("SELECT_SUBTITLE")) {
                    SubtitleSelectListFragment a11 = SubtitleSelectListFragment.f66986o.a(this.f66898h, this.f66896f, this.f66894d, this.f66895e);
                    a11.J0(this.f66911u);
                    return a11;
                }
                break;
            case 767768588:
                if (str.equals("SUBTITLE_SYNC_ADJUST")) {
                    SubtitleSyncAdjustFragment subtitleSyncAdjustFragment = new SubtitleSyncAdjustFragment();
                    subtitleSyncAdjustFragment.m0(this.f66911u);
                    return subtitleSyncAdjustFragment;
                }
                break;
            case 1814388055:
                if (str.equals("SUBTITLE_OPTIONS")) {
                    SubtitleOptionsFragment.a aVar = SubtitleOptionsFragment.f66939m;
                    LocalVideoUiType localVideoUiType = this.f66903m;
                    Integer num = this.f66904n;
                    hu.b bVar = this.f66911u;
                    f fVar = null;
                    if (bVar != null) {
                        simpleSubtitleView = bVar.e();
                    } else {
                        simpleSubtitleView = null;
                    }
                    hu.b bVar2 = this.f66911u;
                    if (bVar2 != null) {
                        simpleSubtitleView2 = bVar2.a();
                    } else {
                        simpleSubtitleView2 = null;
                    }
                    hu.b bVar3 = this.f66911u;
                    if (bVar3 != null) {
                        viewGroup = bVar3.getSubtitleViewGroup();
                    } else {
                        viewGroup = null;
                    }
                    hu.b bVar4 = this.f66911u;
                    if (bVar4 != null) {
                        fVar = bVar4.i();
                    }
                    return aVar.a(localVideoUiType, num, simpleSubtitleView, simpleSubtitleView2, viewGroup, fVar, this.f66895e);
                }
                break;
            case 2039663830:
                if (str.equals("NO_SUBTITLE")) {
                    return NoSubtitleTipFragment.f66928j.a(this.f66902l, SubtitleSearchHelper.f2113c.a().e(this.f66894d), this.f66895e);
                }
                break;
        }
        SubtitleSearchDownloadFragment a12 = SubtitleSearchDownloadFragment.f66946p.a(this.f66900j, this.f66894d, this.f66895e);
        a12.z0(this.f66901k, this.f66912v);
        return a12;
    }

    private final void w0(String str) {
        switch (str.hashCode()) {
            case -1109352453:
                if (!str.equals("SELECT_SUBTITLE")) {
                    return;
                }
                break;
            case -36909585:
                if (str.equals("DOWNLOAD_SUBTITLE")) {
                    FrameLayout frameLayout = this.f66907q;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(8);
                    }
                    FrameLayout frameLayout2 = this.f66906p;
                    if (frameLayout2 != null) {
                        frameLayout2.setVisibility(8);
                    }
                    FrameLayout frameLayout3 = this.f66908r;
                    if (frameLayout3 != null) {
                        frameLayout3.setVisibility(8);
                    }
                    FrameLayout frameLayout4 = this.f66910t;
                    if (frameLayout4 != null) {
                        frameLayout4.setVisibility(8);
                    }
                    FrameLayout frameLayout5 = this.f66909s;
                    if (frameLayout5 != null) {
                        frameLayout5.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 767768588:
                if (str.equals("SUBTITLE_SYNC_ADJUST")) {
                    FrameLayout frameLayout6 = this.f66907q;
                    if (frameLayout6 != null) {
                        frameLayout6.setVisibility(8);
                    }
                    FrameLayout frameLayout7 = this.f66906p;
                    if (frameLayout7 != null) {
                        frameLayout7.setVisibility(8);
                    }
                    FrameLayout frameLayout8 = this.f66908r;
                    if (frameLayout8 != null) {
                        frameLayout8.setVisibility(8);
                    }
                    FrameLayout frameLayout9 = this.f66909s;
                    if (frameLayout9 != null) {
                        frameLayout9.setVisibility(8);
                    }
                    FrameLayout frameLayout10 = this.f66910t;
                    if (frameLayout10 != null) {
                        frameLayout10.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 1814388055:
                if (str.equals("SUBTITLE_OPTIONS")) {
                    FrameLayout frameLayout11 = this.f66907q;
                    if (frameLayout11 != null) {
                        frameLayout11.setVisibility(8);
                    }
                    FrameLayout frameLayout12 = this.f66906p;
                    if (frameLayout12 != null) {
                        frameLayout12.setVisibility(8);
                    }
                    FrameLayout frameLayout13 = this.f66909s;
                    if (frameLayout13 != null) {
                        frameLayout13.setVisibility(8);
                    }
                    FrameLayout frameLayout14 = this.f66910t;
                    if (frameLayout14 != null) {
                        frameLayout14.setVisibility(8);
                    }
                    FrameLayout frameLayout15 = this.f66908r;
                    if (frameLayout15 != null) {
                        frameLayout15.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 2039663830:
                if (!str.equals("NO_SUBTITLE")) {
                    return;
                }
                break;
            default:
                return;
        }
        FrameLayout frameLayout16 = this.f66907q;
        if (frameLayout16 != null) {
            frameLayout16.setVisibility(0);
        }
        FrameLayout frameLayout17 = this.f66906p;
        if (frameLayout17 != null) {
            frameLayout17.setVisibility(0);
        }
        FrameLayout frameLayout18 = this.f66908r;
        if (frameLayout18 != null) {
            frameLayout18.setVisibility(8);
        }
        FrameLayout frameLayout19 = this.f66909s;
        if (frameLayout19 != null) {
            frameLayout19.setVisibility(8);
        }
        FrameLayout frameLayout20 = this.f66910t;
        if (frameLayout20 != null) {
            frameLayout20.setVisibility(8);
        }
    }

    private final void x0() {
        List<Fragment> y02 = getChildFragmentManager().y0();
        Intrinsics.g(y02, "getFragments(...)");
        for (Fragment p11 : y02) {
            getChildFragmentManager().p().p(p11).l();
        }
    }

    private final void y0(View view) {
        if (!this.f66896f) {
            fu.a a11 = fu.a.a(view);
            Intrinsics.g(a11, "bind(...)");
            a11.f73092h.setOnClickListener(new gu.b(this));
        }
        K0(this.f66905o);
        this.f66912v = this.f66905o;
    }

    /* access modifiers changed from: private */
    public static final void z0(SubtitleMainDialog2 subtitleMainDialog2, View view) {
        subtitleMainDialog2.dismissAllowingStateLoss();
    }

    public final void F0(hu.b bVar) {
        this.f66911u = bVar;
    }

    public final void G0(DownloadBean downloadBean) {
        this.f66894d = downloadBean;
        E0();
    }

    public final void I0(boolean z10, List list) {
        Intrinsics.h(list, "list");
        this.f66899i = z10;
        this.f66898h.clear();
        this.f66898h.addAll(list);
    }

    public final void J0(Function1 function1) {
        this.f66901k = function1;
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        super.onCreate(bundle);
        if (bundle != null) {
            z10 = bundle.getBoolean("KEY_SAVE_INSTANCE");
        } else {
            z10 = false;
        }
        if (z10) {
            dismissAllowingStateLoss();
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("EXTRA_FRAGMENT_TYPE", "SELECT_SUBTITLE");
            Intrinsics.g(string, "getString(...)");
            this.f66905o = string;
            this.f66896f = arguments.getBoolean("EXTRA_IS_LAND", false);
            this.f66902l = arguments.getBoolean("KEY_VIDEO_START_CHECK", true);
            this.f66895e = arguments.getString("KEY_PAGE_NAME", "");
        }
        setStyle(0, R$style.DownloadBottomDialogTheme);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i11;
        Intrinsics.h(layoutInflater, "inflater");
        if (this.f66896f) {
            i11 = R$layout.dialog_subtitle_main_land;
        } else {
            i11 = R$layout.dialog_subtitle_main_portrait;
        }
        return layoutInflater.inflate(i11, viewGroup, false);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        List<Fragment> y02 = getChildFragmentManager().y0();
        Intrinsics.g(y02, "getFragments(...)");
        for (Fragment fragment : y02) {
            if (fragment instanceof SubtitleBaseFragment) {
                ((SubtitleBaseFragment) fragment).d0();
            }
        }
        D0(this.f66913w);
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("KEY_SAVE_INSTANCE", true);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        int i11;
        int i12;
        int i13;
        int i14;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            if (!this.f66896f) {
                i11 = R$style.BottomShowAnimation;
            } else if (jg.c.f()) {
                i11 = com.tn.lib.widget.R$style.ActionSheetDialogLeft;
            } else {
                i11 = com.tn.lib.widget.R$style.ActionSheetDialogRight;
            }
            window.setWindowAnimations(i11);
            if (!this.f66896f) {
                i12 = 80;
            } else if (jg.c.f()) {
                i12 = GravityCompat.START;
            } else {
                i12 = GravityCompat.END;
            }
            window.setGravity(i12);
            window.setDimAmount(0.0f);
            window.setBackgroundDrawable((Drawable) null);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                if (com.blankj.utilcode.util.d.d(activity)) {
                    i13 = com.blankj.utilcode.util.d.a();
                } else {
                    i13 = 0;
                }
                if (this.f66896f) {
                    i14 = -1;
                } else {
                    i14 = (y.c() - com.blankj.utilcode.util.d.c()) - i13;
                }
                window.setLayout(-1, i14);
            }
            if (this.f66896f) {
                ImmersionBar with = ImmersionBar.with((DialogFragment) this);
                with.hideBar(BarHide.FLAG_HIDE_BAR);
                with.init();
            }
        }
        View findViewById = view.findViewById(R$id.space);
        if (findViewById != null) {
            findViewById.setOnClickListener(new gu.a(this));
        }
        this.f66906p = (FrameLayout) view.findViewById(R$id.fl_audio_container);
        this.f66907q = (FrameLayout) view.findViewById(R$id.fl_subtitle_container);
        this.f66908r = (FrameLayout) view.findViewById(R$id.flStyleContainer);
        this.f66909s = (FrameLayout) view.findViewById(R$id.flSearchContainer);
        this.f66910t = (FrameLayout) view.findViewById(R$id.flSyncAdjustContainer);
        initViewModel();
        y0(view);
    }
}
