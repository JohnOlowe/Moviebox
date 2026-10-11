package com.transsnet.downloader.fragment;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$style;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadDialogShowEvent;
import java.io.Serializable;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 i2\u00020\u0001:\u0001jB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014Jo\u0010 \u001a\u00020\u00042`\u0010\u001f\u001a\\\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00040\u0015¢\u0006\u0004\b \u0010!J0\u0010%\u001a\u00020\u00042!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110#¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00040\"¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0003J\u0017\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b)\u0010\u0011J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J!\u00104\u001a\u00020\u00042\u0006\u00102\u001a\u0002012\b\u00103\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010;R\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010;R\u0018\u0010K\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010;R\u0016\u0010M\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010;R\u0016\u0010O\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010;R\u0018\u0010Q\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010;R\u0018\u0010S\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010;R\u0018\u0010U\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010;R\u0016\u0010X\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010WR\u0016\u0010\\\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010WRr\u0010_\u001a^\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010^R3\u0010b\u001a\u001f\u0012\u0013\u0012\u00110#¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010>¨\u0006k"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadReDetectorMainDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "initViewModel", "", "type", "B0", "(I)V", "t0", "Landroidx/fragment/app/Fragment;", "s0", "(I)Landroidx/fragment/app/Fragment;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "count", "", "formatSize", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "", "isCancel", "listener", "z0", "(Lkotlin/jvm/functions/Function4;)V", "Lkotlin/Function1;", "Lmy/b;", "info", "A0", "(Lkotlin/jvm/functions/Function1;)V", "onDestroy", "outState", "onSaveInstanceState", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Landroidx/fragment/app/FragmentManager;", "manager", "tag", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "c", "Ljava/lang/String;", "resourceFrom", "d", "I", "basePageType", "e", "curPageType", "f", "linkUrl", "Lcom/transsion/moviedetailapi/bean/Subject;", "g", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "h", "subjectId", "i", "groupId", "j", "pageFrom", "k", "lastPageFrom", "l", "ops", "m", "targetResourceId", "n", "moduleName", "o", "Z", "scroll2Download", "p", "dialogStyle", "q", "animationExecuteDownload", "r", "Lkotlin/jvm/functions/Function4;", "analysingSuccessListener", "s", "Lkotlin/jvm/functions/Function1;", "pathSelectListener", "Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;", "t", "Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;", "viewModel", "u", "season", "v", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadReDetectorMainDialog extends BaseDialog {

    /* renamed from: v  reason: collision with root package name */
    public static final a f71001v = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private String f71002c;

    /* renamed from: d  reason: collision with root package name */
    private int f71003d = 1;

    /* renamed from: e  reason: collision with root package name */
    private int f71004e = 1;

    /* renamed from: f  reason: collision with root package name */
    private String f71005f;

    /* renamed from: g  reason: collision with root package name */
    private Subject f71006g;

    /* renamed from: h  reason: collision with root package name */
    private String f71007h;

    /* renamed from: i  reason: collision with root package name */
    private String f71008i;

    /* renamed from: j  reason: collision with root package name */
    private String f71009j = "";

    /* renamed from: k  reason: collision with root package name */
    private String f71010k = "";

    /* renamed from: l  reason: collision with root package name */
    private String f71011l;

    /* renamed from: m  reason: collision with root package name */
    private String f71012m;

    /* renamed from: n  reason: collision with root package name */
    private String f71013n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f71014o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f71015p = true;

    /* renamed from: q  reason: collision with root package name */
    private boolean f71016q;

    /* renamed from: r  reason: collision with root package name */
    private Function4 f71017r;

    /* renamed from: s  reason: collision with root package name */
    private Function1 f71018s;

    /* renamed from: t  reason: collision with root package name */
    private DownloadResourcesDetectorViewModel f71019t;

    /* renamed from: u  reason: collision with root package name */
    private int f71020u;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadReDetectorMainDialog a(String str, String str2, Subject subject, String str3, String str4, String str5, String str6, String str7, int i11, boolean z10) {
            DownloadReDetectorMainDialog downloadReDetectorMainDialog = new DownloadReDetectorMainDialog();
            if (subject != null) {
                Integer subjectType = subject.getSubjectType();
                int value = SubjectType.EDUCATION.getValue();
                if (subjectType != null) {
                    int intValue = subjectType.intValue();
                }
            }
            downloadReDetectorMainDialog.setArguments(d.b(TuplesKt.a("extra_download_page_type", 2), TuplesKt.a("extra_page_from", str), TuplesKt.a("extra_last_page_from", str2), TuplesKt.a("extra_group_id", str3), TuplesKt.a("extra_subject", subject), TuplesKt.a("extra_ops", str4), TuplesKt.a("extra_resource", str5), TuplesKt.a("extra_target_resource_id", str6), TuplesKt.a("extra_module_name", str7), TuplesKt.a("extra_season", Integer.valueOf(i11)), TuplesKt.a("extra_dialog_style", Boolean.valueOf(z10))));
            return downloadReDetectorMainDialog;
        }

        public final DownloadReDetectorMainDialog b(String str, String str2, String str3, Subject subject, String str4, String str5, String str6) {
            Intrinsics.h(str5, "resourceFrom");
            DownloadReDetectorMainDialog downloadReDetectorMainDialog = new DownloadReDetectorMainDialog();
            downloadReDetectorMainDialog.setArguments(d.b(TuplesKt.a("extra_download_page_type", 3), TuplesKt.a("extra_page_from", str2), TuplesKt.a("extra_last_page_from", str3), TuplesKt.a("extra_subject", subject), TuplesKt.a("extra_link_url", str), TuplesKt.a("extra_ops", str4), TuplesKt.a("extra_resource", str5), TuplesKt.a("extra_module_name", str6)));
            return downloadReDetectorMainDialog;
        }

        public final DownloadReDetectorMainDialog c() {
            DownloadReDetectorMainDialog downloadReDetectorMainDialog = new DownloadReDetectorMainDialog();
            downloadReDetectorMainDialog.setArguments(d.b(TuplesKt.a("extra_download_page_type", 4)));
            return downloadReDetectorMainDialog;
        }

        public final DownloadReDetectorMainDialog d(String str, String str2) {
            Intrinsics.h(str, "resourceFrom");
            DownloadReDetectorMainDialog downloadReDetectorMainDialog = new DownloadReDetectorMainDialog();
            downloadReDetectorMainDialog.setArguments(d.b(TuplesKt.a("extra_download_page_type", 1), TuplesKt.a("extra_resource", str), TuplesKt.a("extra_module_name", str2)));
            return downloadReDetectorMainDialog;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71021a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71021a = function1;
        }

        public final Function a() {
            return this.f71021a;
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
            this.f71021a.invoke(obj);
        }
    }

    public DownloadReDetectorMainDialog() {
        super(R$layout.dialog_download_res_main);
    }

    private final void B0(int i11) {
        String str;
        String str2 = "download_ana_single_resources";
        switch (i11) {
            case 2:
                str2 = "download_ana_series";
                break;
            case 3:
                str2 = "download_ana_animation";
                break;
            case 4:
                str2 = "download_path_setting";
                break;
            case 5:
                str2 = "download_short_tv";
                break;
            case 6:
                str2 = "download_short_tv_ad";
                break;
            case 7:
                str2 = "download_edu";
                break;
            case 8:
                str2 = "season_list";
                break;
            case 9:
                str2 = "audio_track";
                break;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "DownloadReDetectorMainDialog", "showFragment tag = " + str2, false, 4, (Object) null);
        boolean z10 = true;
        if (this.f71003d == 3 && (str = this.f71005f) != null && str.length() != 0 && (i11 == 1 || i11 == 2 || i11 == 7)) {
            this.f71003d = i11;
        }
        this.f71004e = i11;
        if (i11 == 3 || i11 == 6) {
            z10 = false;
        }
        setCancelable(z10);
        t0();
        Fragment k02 = getChildFragmentManager().k0(str2);
        if (k02 == null) {
            k02 = s0(i11);
        }
        if (k02.isAdded()) {
            getChildFragmentManager().p().y(k02).l();
        } else {
            getChildFragmentManager().p().c(R$id.fl_container, k02, str2).l();
        }
    }

    private final void initViewModel() {
        DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel = (DownloadResourcesDetectorViewModel) new v0((y0) this).a(DownloadResourcesDetectorViewModel.class);
        downloadResourcesDetectorViewModel.p().j(this, new b(new a3(this)));
        downloadResourcesDetectorViewModel.m().j(this, new b(new b3(this)));
        downloadResourcesDetectorViewModel.B().j(this, new b(new c3(this)));
        this.f71019t = downloadResourcesDetectorViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: com.transsion.moviedetailapi.bean.DubsInfoData} */
    /* JADX WARNING: type inference failed for: r0v0 */
    /* JADX WARNING: type inference failed for: r0v12 */
    /* JADX WARNING: type inference failed for: r0v13 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final androidx.fragment.app.Fragment s0(int r11) {
        /*
            r10 = this;
            r0 = 0
            switch(r11) {
                case 2: goto L_0x00a4;
                case 3: goto L_0x0089;
                case 4: goto L_0x0080;
                case 5: goto L_0x0069;
                case 6: goto L_0x0062;
                case 7: goto L_0x004b;
                case 8: goto L_0x0028;
                case 9: goto L_0x000e;
                default: goto L_0x0004;
            }
        L_0x0004:
            com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment$a r11 = com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment.f71080p
            java.lang.String r0 = r10.f71013n
            com.transsnet.downloader.fragment.DownloadReDetectorSingleResFragment r11 = r11.a(r0)
            goto L_0x00bc
        L_0x000e:
            com.transsnet.downloader.dialog.DownloadAudioTrackSelectDialog$a r11 = com.transsnet.downloader.dialog.DownloadAudioTrackSelectDialog.f70726q
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r1 = r10.f71019t
            if (r1 == 0) goto L_0x0020
            androidx.lifecycle.b0 r1 = r1.n()
            if (r1 == 0) goto L_0x0020
            java.lang.Object r0 = r1.f()
            com.transsion.moviedetailapi.bean.DubsInfoData r0 = (com.transsion.moviedetailapi.bean.DubsInfoData) r0
        L_0x0020:
            boolean r1 = r10.f71015p
            com.transsnet.downloader.dialog.DownloadAudioTrackSelectDialog r11 = r11.a(r0, r1)
            goto L_0x00bc
        L_0x0028:
            com.transsnet.downloader.dialog.DownloadSeasonsSelectFragment$a r11 = com.transsnet.downloader.dialog.DownloadSeasonsSelectFragment.f70770r
            com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel r1 = r10.f71019t
            if (r1 == 0) goto L_0x003b
            androidx.lifecycle.b0 r1 = r1.y()
            if (r1 == 0) goto L_0x003b
            java.lang.Object r1 = r1.f()
            com.transsion.moviedetailapi.bean.ResourcesSeasonList r1 = (com.transsion.moviedetailapi.bean.ResourcesSeasonList) r1
            goto L_0x003c
        L_0x003b:
            r1 = r0
        L_0x003c:
            com.transsion.moviedetailapi.bean.Subject r2 = r10.f71006g
            if (r2 == 0) goto L_0x0044
            java.lang.Integer r0 = r2.getSubjectType()
        L_0x0044:
            boolean r2 = r10.f71015p
            com.transsnet.downloader.dialog.DownloadSeasonsSelectFragment r11 = r11.a(r1, r0, r2)
            goto L_0x00bc
        L_0x004b:
            com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment$a r0 = com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment.H
            java.lang.String r1 = r10.f71009j
            java.lang.String r2 = r10.f71010k
            com.transsion.moviedetailapi.bean.Subject r3 = r10.f71006g
            java.lang.String r4 = r10.f71008i
            java.lang.String r5 = r10.f71011l
            java.lang.String r6 = r10.f71012m
            java.lang.String r7 = r10.f71013n
            int r8 = r10.f71020u
            com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment r11 = r0.a(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x00bc
        L_0x0062:
            com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment$a r11 = com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment.f71048q
            com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment r11 = r11.a()
            goto L_0x00bc
        L_0x0069:
            com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$a r0 = com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment.N
            java.lang.String r1 = r10.f71009j
            java.lang.String r2 = r10.f71010k
            com.transsion.moviedetailapi.bean.Subject r3 = r10.f71006g
            java.lang.String r4 = r10.f71007h
            java.lang.String r5 = r10.f71008i
            java.lang.String r6 = r10.f71011l
            java.lang.String r7 = r10.f71013n
            boolean r8 = r10.f71014o
            com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment r11 = r0.a(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x00bc
        L_0x0080:
            com.transsnet.downloader.fragment.DownloadReDetectorPathSettingFragment$a r11 = com.transsnet.downloader.fragment.DownloadReDetectorPathSettingFragment.f71041q
            int r0 = r10.f71003d
            com.transsnet.downloader.fragment.DownloadReDetectorPathSettingFragment r11 = r11.a(r0)
            goto L_0x00bc
        L_0x0089:
            com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment$a r0 = com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment.f70941z
            java.lang.String r1 = r10.f71005f
            com.transsion.moviedetailapi.bean.Subject r2 = r10.f71006g
            java.lang.String r3 = r10.f71009j
            java.lang.String r4 = r10.f71010k
            java.lang.String r5 = r10.f71011l
            java.lang.String r6 = r10.f71002c
            boolean r11 = r10.f71016q
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r11)
            java.lang.String r8 = r10.f71013n
            com.transsnet.downloader.fragment.DownloadReDetectorAnalysingFragment r11 = r0.a(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x00bc
        L_0x00a4:
            com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment$a r0 = com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment.O
            java.lang.String r1 = r10.f71009j
            java.lang.String r2 = r10.f71010k
            com.transsion.moviedetailapi.bean.Subject r3 = r10.f71006g
            java.lang.String r4 = r10.f71008i
            java.lang.String r5 = r10.f71011l
            java.lang.String r6 = r10.f71012m
            java.lang.String r7 = r10.f71013n
            int r8 = r10.f71020u
            boolean r9 = r10.f71015p
            com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment r11 = r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L_0x00bc:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadReDetectorMainDialog.s0(int):androidx.fragment.app.Fragment");
    }

    private final void t0() {
        List<Fragment> y02 = getChildFragmentManager().y0();
        Intrinsics.g(y02, "getFragments(...)");
        for (Fragment p11 : y02) {
            getChildFragmentManager().p().p(p11).l();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit u0(DownloadReDetectorMainDialog downloadReDetectorMainDialog, Integer num) {
        Intrinsics.e(num);
        downloadReDetectorMainDialog.B0(num.intValue());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit v0(DownloadReDetectorMainDialog downloadReDetectorMainDialog, Boolean bool) {
        b0 i11;
        DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel = downloadReDetectorMainDialog.f71019t;
        if (!(downloadResourcesDetectorViewModel == null || (i11 = downloadResourcesDetectorViewModel.i()) == null)) {
            i11.j(downloadReDetectorMainDialog, new b(new d3(downloadReDetectorMainDialog)));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit w0(DownloadReDetectorMainDialog downloadReDetectorMainDialog, com.transsnet.downloader.viewmodel.b bVar) {
        String str;
        String str2;
        DownloadBean b11 = bVar.b();
        Subject subject = downloadReDetectorMainDialog.f71006g;
        String str3 = null;
        if (subject != null) {
            str = subject.getGenre();
        } else {
            str = null;
        }
        b11.setGenre(str);
        DownloadBean b12 = bVar.b();
        Subject subject2 = downloadReDetectorMainDialog.f71006g;
        if (subject2 != null) {
            str2 = subject2.currentDubLandName();
        } else {
            str2 = null;
        }
        b12.setCurrentDubLanName(str2);
        DownloadBean b13 = bVar.b();
        Subject subject3 = downloadReDetectorMainDialog.f71006g;
        if (subject3 != null) {
            str3 = subject3.currentDubLandCode();
        }
        b13.setCurrentDubLanCode(str3);
        Function4 function4 = downloadReDetectorMainDialog.f71017r;
        if (function4 != null) {
            function4.invoke(Integer.valueOf(bVar.a()), bVar.c(), bVar.b(), Boolean.valueOf(bVar.d()));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit x0(DownloadReDetectorMainDialog downloadReDetectorMainDialog, my.b bVar) {
        Function1 function1;
        if (!(bVar == null || (function1 = downloadReDetectorMainDialog.f71018s) == null)) {
            function1.invoke(bVar);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final boolean y0(DownloadReDetectorMainDialog downloadReDetectorMainDialog, DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        if (i11 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        int i12 = downloadReDetectorMainDialog.f71004e;
        if (i12 == 3) {
            a.C0299a.f(lg.a.f27369a, "DownloadReDetectorMainDialog", "back click~  anima do nothing", false, 4, (Object) null);
            return true;
        }
        if (i12 != downloadReDetectorMainDialog.f71003d) {
            a.C0299a.f(lg.a.f27369a, "DownloadReDetectorMainDialog", "back click~ show base", false, 4, (Object) null);
            downloadReDetectorMainDialog.B0(downloadReDetectorMainDialog.f71003d);
        } else {
            a.C0299a.f(lg.a.f27369a, "DownloadReDetectorMainDialog", "back click~ dismiss", false, 4, (Object) null);
            downloadReDetectorMainDialog.dismissAllowingStateLoss();
        }
        return true;
    }

    public final void A0(Function1 function1) {
        Intrinsics.h(function1, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f71018s = function1;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("download_main_dialog", false);
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        dismiss();
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        String str;
        int i11;
        String str2;
        String str3;
        String str4;
        Serializable serializable;
        String str5;
        String str6;
        String str7;
        boolean z11;
        String str8;
        boolean z12;
        String string;
        super.onCreate(bundle);
        int i12 = 0;
        if (bundle != null) {
            z10 = bundle.getBoolean("key_download_save_instance");
        } else {
            z10 = false;
        }
        if (z10) {
            dismissAllowingStateLoss();
            return;
        }
        a.C0299a.f(lg.a.f27369a, "premium_d", "DownloadReDetectorMainDialog --> onCreate()", false, 4, (Object) null);
        setStyle(0, R$style.DownloadBottomDialogTheme);
        Bundle arguments = getArguments();
        String str9 = "";
        if (arguments == null || (str = arguments.getString("extra_resource")) == null) {
            str = str9;
        }
        this.f71002c = str;
        Bundle arguments2 = getArguments();
        boolean z13 = true;
        if (arguments2 != null) {
            i11 = arguments2.getInt("extra_download_page_type");
        } else {
            i11 = 1;
        }
        this.f71003d = i11;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (str2 = arguments3.getString("extra_page_from")) == null) {
            str2 = str9;
        }
        this.f71009j = str2;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (str3 = arguments4.getString("extra_last_page_from")) == null) {
            str3 = str9;
        }
        this.f71010k = str3;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (str4 = arguments5.getString("extra_group_id")) == null) {
            str4 = str9;
        }
        this.f71008i = str4;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            serializable = arguments6.getSerializable("extra_subject");
        } else {
            serializable = null;
        }
        this.f71006g = (Subject) serializable;
        Bundle arguments7 = getArguments();
        if (arguments7 == null || (str5 = arguments7.getString("extra_link_url")) == null) {
            str5 = str9;
        }
        this.f71005f = str5;
        Bundle arguments8 = getArguments();
        if (arguments8 == null || (str6 = arguments8.getString("extra_ops")) == null) {
            str6 = str9;
        }
        this.f71011l = str6;
        Bundle arguments9 = getArguments();
        if (arguments9 == null || (str7 = arguments9.getString("extra_target_resource_id")) == null) {
            str7 = str9;
        }
        this.f71012m = str7;
        Bundle arguments10 = getArguments();
        if (arguments10 != null) {
            z11 = arguments10.getBoolean("extra_download_execute_download", false);
        } else {
            z11 = false;
        }
        this.f71016q = z11;
        Bundle arguments11 = getArguments();
        if (arguments11 == null || (str8 = arguments11.getString("extra_module_name")) == null) {
            str8 = str9;
        }
        this.f71013n = str8;
        Bundle arguments12 = getArguments();
        if (!(arguments12 == null || (string = arguments12.getString("extra_subject_id")) == null)) {
            str9 = string;
        }
        this.f71007h = str9;
        Bundle arguments13 = getArguments();
        if (arguments13 != null) {
            z12 = arguments13.getBoolean("extra_download_scroll_to_download", false);
        } else {
            z12 = false;
        }
        this.f71014o = z12;
        Bundle arguments14 = getArguments();
        if (arguments14 != null) {
            i12 = arguments14.getInt("extra_season");
        }
        this.f71020u = i12;
        Bundle arguments15 = getArguments();
        if (arguments15 != null) {
            z13 = arguments15.getBoolean("extra_dialog_style");
        }
        this.f71015p = z13;
        initViewModel();
        B0(this.f71003d);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        float f11;
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.BottomShowAnimation);
            window.setGravity(80);
            if (this.f71015p) {
                f11 = 0.5f;
            } else {
                f11 = 0.0f;
            }
            window.setDimAmount(f11);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = -1;
            window.setBackgroundDrawable((Drawable) null);
            window.setAttributes(attributes);
        }
        onCreateDialog.setOnKeyListener(new z2(this));
        return onCreateDialog;
    }

    public void onDestroy() {
        DownloadListManager.a aVar = DownloadListManager.f2287m;
        aVar.a().Y((b0) null);
        aVar.a().b0((b0) null);
        super.onDestroy();
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        DownloadDialogShowEvent downloadDialogShowEvent = new DownloadDialogShowEvent(false);
        String name = DownloadDialogShowEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, downloadDialogShowEvent, 0);
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("key_download_save_instance", true);
    }

    public void show(FragmentManager fragmentManager, String str) {
        Intrinsics.h(fragmentManager, "manager");
        super.show(fragmentManager, str);
        DownloadDialogShowEvent downloadDialogShowEvent = new DownloadDialogShowEvent(true);
        String name = DownloadDialogShowEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, downloadDialogShowEvent, 0);
    }

    public final void z0(Function4 function4) {
        Intrinsics.h(function4, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f71017r = function4;
    }
}
