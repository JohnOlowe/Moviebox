package com.transsnet.downloader.ugc.dialog;

import ak.o;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.noober.background.view.BLConstraintLayout;
import com.noober.background.view.BLFrameLayout;
import com.noober.background.view.BLLinearLayout;
import com.therouter.TheRouter;
import com.tn.lib.view.StateView;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCategory;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownload;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource;
import com.transsion.web.api.WebConstants;
import com.transsion.wrapperad.view.DownloadMovieAdView;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.R$style;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.ugc.util.UGCDownloadResolutionBean;
import com.transsnet.downloader.ugc.util.h;
import com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel;
import hj.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import py.c1;
import zm.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u001f\u0010\u0017\u001a\u00020\u00052\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00052\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u0011\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b'\u0010(J#\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010-\u001a\u00020\u00052\f\u0010,\u001a\b\u0012\u0004\u0012\u00020)0\fH\u0002¢\u0006\u0004\b-\u0010\u0018J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u001bH\u0002¢\u0006\u0004\b/\u00100J;\u00106\u001a\u00020\u00052\b\u00101\u001a\u0004\u0018\u00010&2\u0006\u00102\u001a\u00020&2\b\u00103\u001a\u0004\u0018\u00010&2\u0006\u00104\u001a\u00020&2\u0006\u00105\u001a\u00020)H\u0002¢\u0006\u0004\b6\u00107J%\u0010;\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u001b2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000509H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u001eH\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00052\u0006\u00101\u001a\u00020&H\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010C\u001a\u00020\u00052\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00052\u0006\u0010E\u001a\u00020AH\u0016¢\u0006\u0004\bF\u0010DJ\u0019\u0010H\u001a\u00020G2\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bH\u0010IJ!\u0010J\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bJ\u0010KJo\u0010R\u001a\u00020\u00052`\u0010Q\u001a\\\u0012\u0013\u0012\u00110\u001b¢\u0006\f\bM\u0012\b\bN\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110&¢\u0006\f\bM\u0012\b\bN\u0012\u0004\b\b(O\u0012\u0013\u0012\u00110)¢\u0006\f\bM\u0012\b\bN\u0012\u0004\b\b(5\u0012\u0013\u0012\u00110\t¢\u0006\f\bM\u0012\b\bN\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u00050L¢\u0006\u0004\bR\u0010SR\u0018\u0010V\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bY\u0010UR\u0018\u0010\\\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010UR\u0018\u0010^\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010UR\u0016\u00102\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010UR\u0016\u0010a\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010UR\u0018\u00103\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010UR\u0018\u0010d\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010UR\u0018\u0010f\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010UR\u0018\u0010h\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010UR\u0016\u0010k\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u001b\u0010q\u001a\u00020l8BX\u0002¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010xRr\u0010|\u001a^\u0012\u0013\u0012\u00110\u001b¢\u0006\f\bM\u0012\b\bN\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110&¢\u0006\f\bM\u0012\b\bN\u0012\u0004\b\b(O\u0012\u0013\u0012\u00110)¢\u0006\f\bM\u0012\b\bN\u0012\u0004\b\b(5\u0012\u0013\u0012\u00110\t¢\u0006\f\bM\u0012\b\bN\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u0005\u0018\u00010L8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u001d\u0010\u0001\u001a\u00020}8BX\u0002¢\u0006\r\n\u0004\b~\u0010n\u001a\u0005\b\u0010\u0001R \u0010\u0001\u001a\u00030\u00018BX\u0002¢\u0006\u000f\n\u0005\b\u0001\u0010n\u001a\u0006\b\u0001\u0010\u0001R4\u0010\u0001\u001a\u001f\u0012\u0005\u0012\u00030\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0001\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\u00018VX\u0004¢\u0006\b\u001a\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsnet/downloader/ugc/dialog/UGCDownloadDialog;", "Lcom/transsion/baseui/dialog/BaseViewBindingDialog;", "Lpy/c1;", "<init>", "()V", "", "initView", "initListener", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDownload;", "", "j1", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDownload;)Z", "", "Q0", "()Ljava/util/List;", "", "R0", "()Ljava/util/Set;", "y1", "initViewModel", "m1", "A1", "list", "q1", "(Ljava/util/List;)V", "currentList", "z1", "", "resolutions", "J0", "Landroid/view/View;", "view", "t1", "(Landroid/view/View;)V", "showLoading", "hideLoading", "k1", "r1", "", "S0", "()Ljava/lang/String;", "Lcom/transsion/baselib/db/download/DownloadBean;", "L0", "(Ljava/util/Set;)Ljava/util/List;", "downloadList", "w1", "count", "o1", "(I)V", "pageName", "pageFrom", "ops", "taskId", "downloadBean", "O0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/baselib/db/download/DownloadBean;)V", "resolution", "Lkotlin/Function0;", "successCallback", "K0", "(ILkotlin/jvm/functions/Function0;)V", "M0", "()Landroid/view/View;", "n1", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "formatSize", "isCancel", "listener", "s1", "(Lkotlin/jvm/functions/Function4;)V", "d", "Ljava/lang/String;", "collectionId", "e", "ugcVideoId", "f", "collectionName", "g", "category", "h", "subjectId", "i", "j", "lastPageFrom", "k", "l", "trackId", "m", "previousTrackId", "n", "previousPageVideoId", "o", "Z", "isImmVerticalVideo", "Lcom/transsnet/downloader/ugc/viewmodel/UGCDownloadViewModel;", "p", "Lkotlin/Lazy;", "U0", "()Lcom/transsnet/downloader/ugc/viewmodel/UGCDownloadViewModel;", "viewModel", "Lcom/transsnet/downloader/ugc/adapter/a;", "q", "Lcom/transsnet/downloader/ugc/adapter/a;", "downloadAdapter", "Lcom/transsnet/downloader/ugc/adapter/b;", "r", "Lcom/transsnet/downloader/ugc/adapter/b;", "epTabAdapter", "s", "Lkotlin/jvm/functions/Function4;", "downloadSuccessListener", "Lcom/transsnet/downloader/manager/g;", "t", "P0", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "Lcom/transsnet/downloader/manager/StartDownloadHelper;", "u", "T0", "()Lcom/transsnet/downloader/manager/StartDownloadHelper;", "startDownloadHelper", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "n0", "()Lkotlin/jvm/functions/Function3;", "bindingInflater", "v", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCDownloadDialog extends BaseViewBindingDialog<c1> {

    /* renamed from: v  reason: collision with root package name */
    public static final a f71610v = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    private String f71611d;

    /* renamed from: e  reason: collision with root package name */
    private String f71612e;

    /* renamed from: f  reason: collision with root package name */
    private String f71613f;

    /* renamed from: g  reason: collision with root package name */
    private String f71614g;

    /* renamed from: h  reason: collision with root package name */
    private String f71615h;

    /* renamed from: i  reason: collision with root package name */
    private String f71616i = "";

    /* renamed from: j  reason: collision with root package name */
    private String f71617j = "";

    /* renamed from: k  reason: collision with root package name */
    private String f71618k;

    /* renamed from: l  reason: collision with root package name */
    private String f71619l;

    /* renamed from: m  reason: collision with root package name */
    private String f71620m;

    /* renamed from: n  reason: collision with root package name */
    private String f71621n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f71622o;

    /* renamed from: p  reason: collision with root package name */
    private final Lazy f71623p;

    /* renamed from: q  reason: collision with root package name */
    private com.transsnet.downloader.ugc.adapter.a f71624q;

    /* renamed from: r  reason: collision with root package name */
    private com.transsnet.downloader.ugc.adapter.b f71625r;

    /* renamed from: s  reason: collision with root package name */
    private Function4 f71626s;

    /* renamed from: t  reason: collision with root package name */
    private final Lazy f71627t;

    /* renamed from: u  reason: collision with root package name */
    private final Lazy f71628u;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCDownloadDialog a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z10) {
            Intrinsics.h(str, "collectionId");
            Intrinsics.h(str5, "lastPageFrom");
            UGCDownloadDialog uGCDownloadDialog = new UGCDownloadDialog();
            uGCDownloadDialog.setArguments(androidx.core.os.d.b(TuplesKt.a("collection_id", str), TuplesKt.a("COLLECTION_NAME", str2), TuplesKt.a("CATEGORY", str3), TuplesKt.a("PAGE_FROM", str4), TuplesKt.a("LAST_PAGE_FROM", str5), TuplesKt.a("OPS", str6), TuplesKt.a("SUBJECT_ID", str7), TuplesKt.a("ugc_video_id", str8), TuplesKt.a("TRACK_ID", str9), TuplesKt.a("PREVIOUS_TRACK_ID", str10), TuplesKt.a("PREVIOUS_PAGE_VIDEO_ID", str11), TuplesKt.a("IS_IMM_VERTICAL_VIDEO", Boolean.valueOf(z10))));
            return uGCDownloadDialog;
        }

        public final UGCDownloadDialog b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10) {
            Intrinsics.h(str, "ugcVideoId");
            Intrinsics.h(str4, "lastPageFrom");
            UGCDownloadDialog uGCDownloadDialog = new UGCDownloadDialog();
            uGCDownloadDialog.setArguments(androidx.core.os.d.b(TuplesKt.a("ugc_video_id", str), TuplesKt.a("CATEGORY", str2), TuplesKt.a("PAGE_FROM", str3), TuplesKt.a("LAST_PAGE_FROM", str4), TuplesKt.a("OPS", str5), TuplesKt.a("SUBJECT_ID", str6), TuplesKt.a("TRACK_ID", str7), TuplesKt.a("PREVIOUS_TRACK_ID", str8), TuplesKt.a("PREVIOUS_PAGE_VIDEO_ID", str9), TuplesKt.a("IS_IMM_VERTICAL_VIDEO", Boolean.valueOf(z10))));
            return uGCDownloadDialog;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements zm.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f71629a;

        b(Function0 function0) {
            this.f71629a = function0;
        }

        public void a(MemberCheckResult memberCheckResult) {
            a.C0734a.f(this, memberCheckResult);
        }

        public void b(MemberCheckResult memberCheckResult) {
            a.C0734a.d(this, memberCheckResult);
        }

        public void c(MemberCheckResult memberCheckResult) {
            a.C0734a.g(this, memberCheckResult);
        }

        public void d(MemberCheckResult memberCheckResult) {
            a.C0734a.e(this, memberCheckResult);
        }

        public void e() {
            a.C0734a.c(this);
            this.f71629a.invoke();
        }

        public void f(MemberCheckResult memberCheckResult) {
            a.C0734a.a(this, memberCheckResult);
        }

        public void onFail(String str) {
            Intrinsics.h(str, "errorMsg");
            a.C0734a.b(this, str);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "co_mem", "DownloadResolutionTabView --> initRvAndAdapter() --> 剧集选择分辨率 -->  " + str, false, 4, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f71630a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f71631b;

        c(int i11, int i12) {
            this.f71630a = i11;
            this.f71631b = i12;
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            int i11;
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                i11 = adapter.getItemCount();
            } else {
                i11 = 0;
            }
            int i12 = i11 - 1;
            if (childAdapterPosition == 0) {
                rect.left = this.f71630a;
                rect.right = this.f71631b;
            } else if (childAdapterPosition == i12) {
                rect.left = this.f71631b;
                rect.right = this.f71630a;
            } else {
                int i13 = this.f71631b;
                rect.left = i13;
                rect.right = i13;
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71632a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71632a = function1;
        }

        public final Function a() {
            return this.f71632a;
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
            this.f71632a.invoke(obj);
        }
    }

    public UGCDownloadDialog() {
        UGCDownloadDialog$special$$inlined$viewModels$default$1 uGCDownloadDialog$special$$inlined$viewModels$default$1 = new UGCDownloadDialog$special$$inlined$viewModels$default$1(this);
        this.f71623p = FragmentViewModelLazyKt.a(this, Reflection.b(UGCDownloadViewModel.class), new UGCDownloadDialog$special$$inlined$viewModels$default$2(uGCDownloadDialog$special$$inlined$viewModels$default$1), new UGCDownloadDialog$special$$inlined$viewModels$default$3(uGCDownloadDialog$special$$inlined$viewModels$default$1, this));
        this.f71627t = LazyKt.b(new s());
        this.f71628u = LazyKt.b(new t());
    }

    private final void A1() {
        AppCompatImageView appCompatImageView;
        boolean z10;
        List Q0 = Q0();
        c1 c1Var = (c1) o0();
        if (c1Var != null && (appCompatImageView = c1Var.f76359j) != null) {
            if (Q0.isEmpty() || R0().size() != Q0.size()) {
                z10 = false;
            } else {
                z10 = true;
            }
            appCompatImageView.setSelected(z10);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v28, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.util.List} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void J0(java.util.List r8) {
        /*
            r7 = this;
            boolean r0 = r8.isEmpty()
            java.lang.String r1 = "1"
            r2 = 0
            if (r0 != 0) goto L_0x0185
            int r0 = r8.size()
            r3 = 1
            if (r0 != r3) goto L_0x0012
            goto L_0x0185
        L_0x0012:
            r0 = r8
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.CollectionsKt.v(r0, r4)
            r3.<init>(r4)
            java.util.Iterator r0 = r0.iterator()
        L_0x0024:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x0049
            java.lang.Object r4 = r0.next()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            java.lang.String r4 = "P"
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.add(r4)
            goto L_0x0024
        L_0x0049:
            java.util.List r0 = kotlin.collections.CollectionsKt.U0(r3)
            com.transsion.baselib.report.launch.b r3 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r3 = r3.b()
            java.lang.String r4 = "download_last_resolution"
            r5 = 0
            int r3 = r3.getInt(r4, r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r3 = r8.indexOf(r3)
            if (r3 >= 0) goto L_0x0065
            r3 = r5
        L_0x0065:
            java.lang.Object r8 = kotlin.collections.CollectionsKt.l0(r8, r3)
            java.lang.Integer r8 = (java.lang.Integer) r8
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r4 = r7.U0()
            androidx.lifecycle.b0 r4 = r4.q()
            r4.q(r8)
            if (r8 == 0) goto L_0x015b
            int r8 = r8.intValue()
            java.lang.String r4 = r7.f71611d
            if (r4 == 0) goto L_0x00ca
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r4 = r7.U0()
            androidx.lifecycle.b0 r4 = r4.s()
            java.lang.Object r4 = r4.f()
            java.util.Map r4 = (java.util.Map) r4
            if (r4 == 0) goto L_0x009b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            java.lang.Object r4 = r4.get(r5)
            java.util.List r4 = (java.util.List) r4
            goto L_0x009c
        L_0x009b:
            r4 = r2
        L_0x009c:
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            if (r5 == 0) goto L_0x00b5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L_0x00a8
            goto L_0x00b5
        L_0x00a8:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r8 = r7.U0()
            androidx.lifecycle.b0 r8 = r8.o()
            r8.q(r4)
            goto L_0x015b
        L_0x00b5:
            r7.showLoading()
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r4 = r7.U0()
            java.lang.String r5 = r7.f71611d
            kotlin.jvm.internal.Intrinsics.e(r5)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r4.F(r5, r2, r1, r8)
            goto L_0x015b
        L_0x00ca:
            java.lang.String r1 = r7.f71612e
            if (r1 == 0) goto L_0x015b
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r1 = r7.U0()
            java.util.Map r1 = r1.u()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r8 = r1.get(r8)
            androidx.lifecycle.b0 r8 = (androidx.lifecycle.b0) r8
            if (r8 == 0) goto L_0x00e9
            java.lang.Object r8 = r8.f()
            java.util.Map r8 = (java.util.Map) r8
            goto L_0x00ea
        L_0x00e9:
            r8 = r2
        L_0x00ea:
            if (r8 == 0) goto L_0x00f5
            java.lang.String r1 = "tab"
            java.lang.Object r8 = r8.get(r1)
            r2 = r8
            java.util.List r2 = (java.util.List) r2
        L_0x00f5:
            r8 = r2
            java.util.Collection r8 = (java.util.Collection) r8
            if (r8 == 0) goto L_0x015b
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L_0x0101
            goto L_0x015b
        L_0x0101:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r8 = r7.U0()
            androidx.lifecycle.b0 r8 = r8.p()
            r8.q(r2)
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r8 = r7.U0()
            androidx.lifecycle.b0 r8 = r8.C()
            java.lang.Object r8 = r8.f()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r8 = kotlin.jvm.internal.Intrinsics.c(r8, r1)
            if (r8 == 0) goto L_0x0154
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r1 = r2.iterator()
        L_0x012b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0148
            java.lang.Object r2 = r1.next()
            r4 = r2
            com.transsion.ugcvideodetail.api.bean.UGCVideoDownload r4 = (com.transsion.ugcvideodetail.api.bean.UGCVideoDownload) r4
            com.transsnet.downloader.ugc.adapter.a r6 = r7.f71624q
            if (r6 == 0) goto L_0x0141
            boolean r4 = r6.E1(r4)
            goto L_0x0142
        L_0x0141:
            r4 = r5
        L_0x0142:
            if (r4 != 0) goto L_0x012b
            r8.add(r2)
            goto L_0x012b
        L_0x0148:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r1 = r7.U0()
            java.util.Set r8 = kotlin.collections.CollectionsKt.W0(r8)
            r1.L(r8)
            goto L_0x015b
        L_0x0154:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r8 = r7.U0()
            r8.N()
        L_0x015b:
            g4.a r8 = r7.o0()
            py.c1 r8 = (py.c1) r8
            if (r8 == 0) goto L_0x016a
            com.noober.background.view.BLLinearLayout r8 = r8.f76353d
            if (r8 == 0) goto L_0x016a
            jg.c.k(r8)
        L_0x016a:
            g4.a r8 = r7.o0()
            py.c1 r8 = (py.c1) r8
            if (r8 == 0) goto L_0x0184
            android.widget.TextView r8 = r8.f76369t
            if (r8 == 0) goto L_0x0184
            java.lang.Object r0 = kotlin.collections.CollectionsKt.l0(r0, r3)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x017f
            goto L_0x0181
        L_0x017f:
            java.lang.String r0 = ""
        L_0x0181:
            r8.setText(r0)
        L_0x0184:
            return
        L_0x0185:
            g4.a r0 = r7.o0()
            py.c1 r0 = (py.c1) r0
            if (r0 == 0) goto L_0x0194
            com.noober.background.view.BLLinearLayout r0 = r0.f76353d
            if (r0 == 0) goto L_0x0194
            jg.c.g(r0)
        L_0x0194:
            java.lang.String r0 = r7.f71611d
            if (r0 == 0) goto L_0x01b7
            r7.showLoading()
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r3 = r7.U0()
            androidx.lifecycle.b0 r3 = r3.q()
            java.lang.Object r4 = kotlin.collections.CollectionsKt.k0(r8)
            r3.q(r4)
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r3 = r7.U0()
            java.lang.Object r8 = kotlin.collections.CollectionsKt.k0(r8)
            java.lang.Integer r8 = (java.lang.Integer) r8
            r3.F(r0, r2, r1, r8)
        L_0x01b7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.dialog.UGCDownloadDialog.J0(java.util.List):void");
    }

    private final void K0(int i11, Function0 function0) {
        boolean z10;
        Class<IMemberApi> cls = IMemberApi.class;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(cls, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.B();
        } else {
            z10 = false;
        }
        if (!z10) {
            function0.invoke();
            return;
        }
        IMemberApi iMemberApi2 = (IMemberApi) TheRouter.d(cls, new Object[0]);
        if (iMemberApi2 != null) {
            iMemberApi2.o(Integer.valueOf(i11), new b(function0));
        }
    }

    private final List L0(Set set) {
        int i11;
        String str;
        String str2;
        String str3;
        Long l11;
        String str4;
        int i12;
        long j11;
        String str5;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        String str6;
        String resolutions;
        Integer v11;
        String url;
        if (this.f71611d != null) {
            i11 = U0().A();
        } else {
            i11 = 1;
        }
        String S0 = S0();
        Iterable<UGCVideoDownload> iterable = set;
        ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
        for (UGCVideoDownload uGCVideoDownload : iterable) {
            UGCVideoDownloadResource resource = uGCVideoDownload.getResource();
            String str7 = "";
            if (resource == null || (url = resource.getUrl()) == null) {
                str = str7;
            } else {
                str = url;
            }
            UGCVideoDownloadResource resource2 = uGCVideoDownload.getResource();
            if (resource2 != null) {
                str2 = resource2.getId();
            } else {
                str2 = null;
            }
            String title = uGCVideoDownload.getTitle();
            Cover cover = uGCVideoDownload.getCover();
            if (cover != null) {
                str3 = cover.getUrl();
            } else {
                str3 = null;
            }
            UGCVideoDownloadResource resource3 = uGCVideoDownload.getResource();
            if (resource3 != null) {
                l11 = resource3.getSize();
            } else {
                l11 = null;
            }
            Cover cover2 = uGCVideoDownload.getCover();
            if (cover2 != null) {
                str4 = cover2.getThumbnail();
            } else {
                str4 = null;
            }
            UGCVideoDownloadResource resource4 = uGCVideoDownload.getResource();
            if (resource4 == null || (resolutions = resource4.getResolutions()) == null || (v11 = StringsKt.v(resolutions)) == null) {
                i12 = 0;
            } else {
                i12 = v11.intValue();
            }
            int i13 = i12;
            UGCVideoDownloadResource resource5 = uGCVideoDownload.getResource();
            if (resource5 != null) {
                j11 = resource5.getDuration();
            } else {
                j11 = 0;
            }
            long j12 = j11 * 1000;
            UGCVideoDownloadResource resource6 = uGCVideoDownload.getResource();
            if (resource6 != null) {
                str5 = resource6.getIdType();
            } else {
                str5 = null;
            }
            String ugcVideoId = uGCVideoDownload.getUgcVideoId();
            int videoUGCPosition = uGCVideoDownload.videoUGCPosition();
            String str8 = this.f71611d;
            String title2 = uGCVideoDownload.getTitle();
            String str9 = this.f71614g;
            if (str9 == null) {
                str9 = uGCVideoDownload.getCategory();
            }
            String str10 = str9;
            UGCVideoCategory cateLev1 = uGCVideoDownload.getCateLev1();
            if (cateLev1 != null) {
                num = cateLev1.getId();
            } else {
                num = null;
            }
            UGCVideoCategory cateLev2 = uGCVideoDownload.getCateLev2();
            if (cateLev2 != null) {
                num2 = cateLev2.getId();
            } else {
                num2 = null;
            }
            UGCVideoCategory cateLev3 = uGCVideoDownload.getCateLev3();
            if (cateLev3 != null) {
                num3 = cateLev3.getId();
            } else {
                num3 = null;
            }
            UGCVideoCategory cateLev4 = uGCVideoDownload.getCateLev4();
            if (cateLev4 != null) {
                num4 = cateLev4.getId();
            } else {
                num4 = null;
            }
            String str11 = this.f71618k;
            String str12 = this.f71616i;
            String str13 = this.f71617j;
            String str14 = this.f71615h;
            String str15 = this.f71619l;
            String str16 = this.f71620m;
            DownloadBean downloadBean = new DownloadBean(str, str2, title, str3, l11, (String) null, (String) null, (String) null, Long.valueOf(j12), (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, i13, 0, 0, 0, 0, 0, 0, str14, str12, str13, (String) null, 0, 0, i11, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, str4, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, str11, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, str5, str8, ugcVideoId, title2, S0, Integer.valueOf(videoUGCPosition), str10, num, num2, num3, num4, str15, this.f71621n, str16, (String) null, false, (String) null, o.f50104a.d(), -940572960, 1071640573, 28672, (DefaultConstructorMarker) null);
            downloadBean.setTaskId(UUID.randomUUID().toString());
            UGCVideoDownloadResource resource7 = uGCVideoDownload.getResource();
            if (resource7 != null) {
                str6 = resource7.getIdType();
            } else {
                str6 = null;
            }
            downloadBean.setSubtitleIdType(str6);
            String pageFrom = downloadBean.getPageFrom();
            String lastPageFrom = downloadBean.getLastPageFrom();
            if (lastPageFrom != null) {
                str7 = lastPageFrom;
            }
            String ops = downloadBean.getOps();
            String taskId = downloadBean.getTaskId();
            Intrinsics.e(taskId);
            DownloadBean downloadBean2 = downloadBean;
            String str17 = ops;
            ArrayList arrayList2 = arrayList;
            String str18 = taskId;
            String str19 = S0;
            O0(pageFrom, str7, str17, str18, downloadBean2);
            lg.a.f27369a.p("download", new String[]{"UGC视频，开始下载: collectionId = " + this.f71611d + ",collectionName：" + str19 + " subjectId = " + downloadBean2.getSubjectId() + ", resourceId = " + downloadBean2.getResourceId() + ", name = " + downloadBean2.getName()}, true);
            arrayList2.add(downloadBean2);
            arrayList = arrayList2;
            S0 = str19;
        }
        return arrayList;
    }

    private final View M0() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        StateView.showData$default(stateView, 2, 6, false, "", (String) null, 16, (Object) null);
        return stateView;
    }

    /* access modifiers changed from: private */
    public static final g N0() {
        return p.f71502a.a(Utils.a());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x00a3, code lost:
        if (r4 == null) goto L_0x00a5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void O0(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, com.transsion.baselib.db.download.DownloadBean r19) {
        /*
            r14 = this;
            java.lang.String r0 = "page_from"
            r1 = r16
            kotlin.Pair r0 = kotlin.TuplesKt.a(r0, r1)
            java.lang.String r1 = "ops"
            r2 = r17
            kotlin.Pair r1 = kotlin.TuplesKt.a(r1, r2)
            java.lang.String r2 = r19.getResourceId()
            java.lang.String r3 = "resource_id"
            kotlin.Pair r2 = kotlin.TuplesKt.a(r3, r2)
            java.lang.String r4 = "task_id"
            r5 = r18
            kotlin.Pair r4 = kotlin.TuplesKt.a(r4, r5)
            java.lang.String r5 = "refer_subject_id"
            java.lang.String r6 = r19.getSubjectId()
            kotlin.Pair r5 = kotlin.TuplesKt.a(r5, r6)
            java.lang.String r6 = "content_id"
            java.lang.String r7 = r19.getUgcVideoId()
            kotlin.Pair r6 = kotlin.TuplesKt.a(r6, r7)
            java.lang.String r7 = "belong_to_collection_id"
            java.lang.String r8 = r19.getUgcVideoCollectionId()
            kotlin.Pair r7 = kotlin.TuplesKt.a(r7, r8)
            java.lang.String r8 = "category_type"
            java.lang.String r9 = r19.getUgcVideoType()
            kotlin.Pair r8 = kotlin.TuplesKt.a(r8, r9)
            java.lang.String r9 = "video_track_id"
            java.lang.String r10 = r19.getUgcVideoTrackId()
            kotlin.Pair r9 = kotlin.TuplesKt.a(r9, r10)
            java.lang.String r10 = "video_parent_content_id"
            java.lang.String r11 = r19.getUgcVideoParentVideoId()
            kotlin.Pair r10 = kotlin.TuplesKt.a(r10, r11)
            java.lang.String r11 = "video_parent_video_track_id"
            java.lang.String r12 = r19.getUgcVideoParentTrackId()
            kotlin.Pair r11 = kotlin.TuplesKt.a(r11, r12)
            r12 = 11
            kotlin.Pair[] r12 = new kotlin.Pair[r12]
            r13 = 0
            r12[r13] = r0
            r0 = 1
            r12[r0] = r1
            r0 = 2
            r12[r0] = r2
            r0 = 3
            r12[r0] = r4
            r0 = 4
            r12[r0] = r5
            r0 = 5
            r12[r0] = r6
            r0 = 6
            r12[r0] = r7
            r0 = 7
            r12[r0] = r8
            r0 = 8
            r12[r0] = r9
            r0 = 9
            r12[r0] = r10
            r0 = 10
            r12[r0] = r11
            java.util.Map r0 = kotlin.collections.MapsKt.l(r12)
            hj.i r1 = hj.i.f61672a
            java.lang.String r2 = "download_click"
            if (r15 == 0) goto L_0x00a5
            boolean r4 = kotlin.text.StringsKt.q0(r15)
            if (r4 != 0) goto L_0x00a2
            r4 = r15
            goto L_0x00a3
        L_0x00a2:
            r4 = 0
        L_0x00a3:
            if (r4 != 0) goto L_0x00a6
        L_0x00a5:
            r4 = r2
        L_0x00a6:
            r1.s(r4, r2, r0)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = r19.getResourceId()
            r0.putString(r3, r1)
            com.transsion.baselib.report.e r1 = com.transsion.baselib.report.e.f1667a
            android.content.Context r3 = r14.getContext()
            r1.l(r2, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.dialog.UGCDownloadDialog.O0(java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.transsion.baselib.db.download.DownloadBean):void");
    }

    private final g P0() {
        return (g) this.f71627t.getValue();
    }

    private final List Q0() {
        List list = (List) U0().p().f();
        if (list == null) {
            return CollectionsKt.l();
        }
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            if (j1((UGCVideoDownload) next)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    private final Set R0() {
        Set set = (Set) U0().x().f();
        if (set != null) {
            ArrayList arrayList = new ArrayList();
            for (Object next : set) {
                if (j1((UGCVideoDownload) next)) {
                    arrayList.add(next);
                }
            }
            Set W0 = CollectionsKt.W0(arrayList);
            if (W0 != null) {
                return W0;
            }
        }
        return SetsKt.f();
    }

    private final String S0() {
        String str = this.f71613f;
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        UGCCollection uGCCollection = (UGCCollection) U0().n().f();
        if (uGCCollection != null) {
            return uGCCollection.getTitle();
        }
        return null;
    }

    private final StartDownloadHelper T0() {
        return (StartDownloadHelper) this.f71628u.getValue();
    }

    private final UGCDownloadViewModel U0() {
        return (UGCDownloadViewModel) this.f71623p.getValue();
    }

    /* access modifiers changed from: private */
    public static final void V0(UGCDownloadDialog uGCDownloadDialog, View view) {
        uGCDownloadDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void W0(UGCDownloadDialog uGCDownloadDialog, View view) {
        Intrinsics.e(view);
        uGCDownloadDialog.t1(view);
    }

    /* access modifiers changed from: private */
    public static final void X0(UGCDownloadDialog uGCDownloadDialog, View view) {
        uGCDownloadDialog.y1();
    }

    /* access modifiers changed from: private */
    public static final void Y0(UGCDownloadDialog uGCDownloadDialog, View view) {
        uGCDownloadDialog.y1();
    }

    /* access modifiers changed from: private */
    public static final void Z0(UGCDownloadDialog uGCDownloadDialog, View view) {
        DownloadMovieAdView downloadMovieAdView;
        uGCDownloadDialog.k1();
        c1 c1Var = (c1) uGCDownloadDialog.o0();
        if (c1Var != null && (downloadMovieAdView = c1Var.f76375z) != null) {
            downloadMovieAdView.download();
        }
    }

    /* access modifiers changed from: private */
    public static final String a1(UGCDownloadDialog uGCDownloadDialog, UGCVideoDownload uGCVideoDownload) {
        Intrinsics.h(uGCVideoDownload, WebConstants.FIELD_ITEM);
        return uGCDownloadDialog.U0().t(uGCVideoDownload);
    }

    /* access modifiers changed from: private */
    public static final void b1(UGCDownloadDialog uGCDownloadDialog, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        UGCVideoDownload uGCVideoDownload;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof UGCVideoDownload) {
                uGCVideoDownload = (UGCVideoDownload) item;
            } else {
                uGCVideoDownload = null;
            }
            if (uGCVideoDownload != null && uGCDownloadDialog.j1(uGCVideoDownload)) {
                uGCDownloadDialog.U0().O(uGCVideoDownload);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void c1(UGCDownloadDialog uGCDownloadDialog, com.transsnet.downloader.ugc.adapter.b bVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        String str;
        String str2;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof String) {
                str = (String) item;
            } else {
                str = null;
            }
            if (str != null && (str2 = uGCDownloadDialog.f71611d) != null) {
                bVar.D1(i11);
                uGCDownloadDialog.U0().I(str2, str, String.valueOf(i11 + 1));
            }
        }
    }

    /* access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0022: MOVE  (r0v13 java.util.Collection) = (r3v0 java.util.List)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    public static final kotlin.Unit d1(com.transsnet.downloader.ugc.dialog.UGCDownloadDialog r2, java.util.List r3) {
        /*
            r2.hideLoading()
            com.transsnet.downloader.ugc.adapter.a r0 = r2.f71624q
            if (r0 == 0) goto L_0x000d
            r1 = r3
            java.util.Collection r1 = (java.util.Collection) r1
            r0.n1(r1)
        L_0x000d:
            com.transsnet.downloader.ugc.adapter.a r0 = r2.f71624q
            if (r0 == 0) goto L_0x0016
            java.util.List r0 = r0.getData()
            goto L_0x0017
        L_0x0016:
            r0 = 0
        L_0x0017:
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x0021
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0037
        L_0x0021:
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x002c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0037
        L_0x002c:
            android.view.View r0 = r2.M0()
            com.transsnet.downloader.ugc.adapter.a r1 = r2.f71624q
            if (r1 == 0) goto L_0x0037
            r1.Y0(r0)
        L_0x0037:
            g4.a r0 = r2.o0()
            py.c1 r0 = (py.c1) r0
            if (r0 == 0) goto L_0x004b
            androidx.recyclerview.widget.RecyclerView r0 = r0.f76365p
            if (r0 == 0) goto L_0x004b
            com.transsnet.downloader.ugc.dialog.h r1 = new com.transsnet.downloader.ugc.dialog.h
            r1.<init>(r2)
            r0.post(r1)
        L_0x004b:
            r2.z1(r3)
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r0 = r2.U0()
            androidx.lifecycle.b0 r0 = r0.C()
            java.lang.Object r0 = r0.f()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            if (r0 == 0) goto L_0x0074
            java.util.List r3 = r2.Q0()
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r0 = r2.U0()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Set r3 = kotlin.collections.CollectionsKt.W0(r3)
            r0.L(r3)
            goto L_0x007a
        L_0x0074:
            r2.m1()
            r2.q1(r3)
        L_0x007a:
            r2.A1()
            kotlin.Unit r2 = kotlin.Unit.f74408a
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.dialog.UGCDownloadDialog.d1(com.transsnet.downloader.ugc.dialog.UGCDownloadDialog, java.util.List):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final void e1(UGCDownloadDialog uGCDownloadDialog) {
        RecyclerView recyclerView;
        c1 c1Var = (c1) uGCDownloadDialog.o0();
        if (c1Var != null && (recyclerView = c1Var.f76365p) != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit f1(UGCDownloadDialog uGCDownloadDialog, List list) {
        RecyclerView recyclerView;
        List list2;
        com.transsnet.downloader.ugc.adapter.b bVar;
        List<Object> data;
        RecyclerView recyclerView2;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            c1 c1Var = (c1) uGCDownloadDialog.o0();
            if (!(c1Var == null || (recyclerView = c1Var.f76366q) == null)) {
                jg.c.g(recyclerView);
            }
            return Unit.f74408a;
        }
        c1 c1Var2 = (c1) uGCDownloadDialog.o0();
        if (!(c1Var2 == null || (recyclerView2 = c1Var2.f76366q) == null)) {
            jg.c.k(recyclerView2);
        }
        com.transsnet.downloader.ugc.adapter.b bVar2 = uGCDownloadDialog.f71625r;
        if (bVar2 == null || (data = bVar2.getData()) == null || (list2 = CollectionsKt.R0(data)) == null) {
            list2 = CollectionsKt.l();
        }
        com.transsnet.downloader.ugc.adapter.b bVar3 = uGCDownloadDialog.f71625r;
        if (bVar3 != null) {
            bVar3.n1(CollectionsKt.U0(collection));
        }
        if (!Intrinsics.c(list2, list) && (bVar = uGCDownloadDialog.f71625r) != null) {
            bVar.D1(0);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit g1(UGCDownloadDialog uGCDownloadDialog, Set set) {
        LinearLayoutCompat linearLayoutCompat;
        float f11;
        c1 c1Var = (c1) uGCDownloadDialog.o0();
        if (!(c1Var == null || (linearLayoutCompat = c1Var.f76352c) == null)) {
            Collection collection = set;
            if (collection == null || collection.isEmpty()) {
                f11 = 0.5f;
            } else {
                f11 = 1.0f;
            }
            linearLayoutCompat.setAlpha(f11);
        }
        Set y10 = uGCDownloadDialog.U0().y();
        com.transsnet.downloader.ugc.adapter.a aVar = uGCDownloadDialog.f71624q;
        if (aVar != null) {
            aVar.H1(y10);
        }
        uGCDownloadDialog.A1();
        uGCDownloadDialog.m1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h1(UGCDownloadDialog uGCDownloadDialog, String str) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        if (str == null || str.length() == 0) {
            c1 c1Var = (c1) uGCDownloadDialog.o0();
            if (!(c1Var == null || (appCompatTextView = c1Var.f76367r) == null)) {
                appCompatTextView.setText(Utils.a().getString(R$string.str_download));
            }
        } else {
            c1 c1Var2 = (c1) uGCDownloadDialog.o0();
            if (!(c1Var2 == null || (appCompatTextView2 = c1Var2.f76367r) == null)) {
                appCompatTextView2.setText(Utils.a().getString(R$string.str_download) + " · " + str);
            }
        }
        return Unit.f74408a;
    }

    private final void hideLoading() {
        BLFrameLayout bLFrameLayout;
        c1 c1Var = (c1) o0();
        if (c1Var != null && (bLFrameLayout = c1Var.f76357h) != null) {
            jg.c.g(bLFrameLayout);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit i1(UGCDownloadDialog uGCDownloadDialog, List list) {
        Intrinsics.e(list);
        uGCDownloadDialog.J0(list);
        return Unit.f74408a;
    }

    private final void initListener() {
        LinearLayoutCompat linearLayoutCompat;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        BLLinearLayout bLLinearLayout;
        ImageView imageView;
        c1 c1Var = (c1) o0();
        if (!(c1Var == null || (imageView = c1Var.f76360k) == null)) {
            imageView.setOnClickListener(new n(this));
        }
        c1 c1Var2 = (c1) o0();
        if (!(c1Var2 == null || (bLLinearLayout = c1Var2.f76353d) == null)) {
            bLLinearLayout.setOnClickListener(new o(this));
        }
        c1 c1Var3 = (c1) o0();
        if (!(c1Var3 == null || (appCompatTextView = c1Var3.f76371v) == null)) {
            appCompatTextView.setOnClickListener(new p(this));
        }
        c1 c1Var4 = (c1) o0();
        if (!(c1Var4 == null || (appCompatImageView = c1Var4.f76359j) == null)) {
            appCompatImageView.setOnClickListener(new q(this));
        }
        c1 c1Var5 = (c1) o0();
        if (c1Var5 != null && (linearLayoutCompat = c1Var5.f76352c) != null) {
            linearLayoutCompat.setOnClickListener(new r(this));
        }
    }

    private final void initView() {
        DownloadMovieAdView downloadMovieAdView;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        BLConstraintLayout bLConstraintLayout;
        ViewGroup.LayoutParams layoutParams;
        int i11;
        int height = requireActivity().getWindow().getDecorView().getHeight();
        c1 c1Var = (c1) o0();
        if (!(c1Var == null || (bLConstraintLayout = c1Var.f76354e) == null || (layoutParams = bLConstraintLayout.getLayoutParams()) == null)) {
            int e11 = height - ((y.e() * 9) / 16);
            if (Build.VERSION.SDK_INT >= 35) {
                i11 = com.blankj.utilcode.util.d.a();
            } else {
                i11 = 0;
            }
            layoutParams.height = e11 - i11;
        }
        com.transsnet.downloader.ugc.adapter.b bVar = new com.transsnet.downloader.ugc.adapter.b(new ArrayList());
        bVar.w1(new a(this, bVar));
        this.f71625r = bVar;
        c1 c1Var2 = (c1) o0();
        if (!(c1Var2 == null || (recyclerView2 = c1Var2.f76366q) == null)) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
            recyclerView2.setAdapter(this.f71625r);
            recyclerView2.addItemDecoration(new c(dk.a.b(12), dk.a.b(8)));
        }
        com.transsnet.downloader.ugc.adapter.a aVar = new com.transsnet.downloader.ugc.adapter.a();
        aVar.F1(new l(this));
        aVar.w1(new m(this));
        this.f71624q = aVar;
        c1 c1Var3 = (c1) o0();
        if (!(c1Var3 == null || (recyclerView = c1Var3.f76365p) == null)) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.f71624q);
        }
        c1 c1Var4 = (c1) o0();
        if (c1Var4 != null && (downloadMovieAdView = c1Var4.f76375z) != null) {
            DownloadMovieAdView.loadAd$default(downloadMovieAdView, (String) null, 1, (Object) null);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v24, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void initViewModel() {
        /*
            r5 = this;
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r0 = r5.U0()
            androidx.lifecycle.b0 r0 = r0.p()
            com.transsnet.downloader.ugc.dialog.b r1 = new com.transsnet.downloader.ugc.dialog.b
            r1.<init>(r5)
            com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$d r2 = new com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$d
            r2.<init>(r1)
            r0.j(r5, r2)
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r0 = r5.U0()
            androidx.lifecycle.b0 r0 = r0.o()
            com.transsnet.downloader.ugc.dialog.c r1 = new com.transsnet.downloader.ugc.dialog.c
            r1.<init>(r5)
            com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$d r2 = new com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$d
            r2.<init>(r1)
            r0.j(r5, r2)
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r0 = r5.U0()
            androidx.lifecycle.LiveData r0 = r0.x()
            com.transsnet.downloader.ugc.dialog.d r1 = new com.transsnet.downloader.ugc.dialog.d
            r1.<init>(r5)
            com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$d r2 = new com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$d
            r2.<init>(r1)
            r0.j(r5, r2)
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r0 = r5.U0()
            androidx.lifecycle.LiveData r0 = r0.B()
            com.transsnet.downloader.ugc.dialog.e r1 = new com.transsnet.downloader.ugc.dialog.e
            r1.<init>(r5)
            com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$d r2 = new com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$d
            r2.<init>(r1)
            r0.j(r5, r2)
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r0 = r5.U0()
            androidx.lifecycle.LiveData r0 = r0.w()
            com.transsnet.downloader.ugc.dialog.f r1 = new com.transsnet.downloader.ugc.dialog.f
            r1.<init>(r5)
            com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$d r2 = new com.transsnet.downloader.ugc.dialog.UGCDownloadDialog$d
            r2.<init>(r1)
            r0.j(r5, r2)
            java.lang.String r0 = r5.f71611d
            if (r0 == 0) goto L_0x00d8
            r5.showLoading()
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r0 = r5.U0()
            java.lang.String r1 = r5.f71611d
            kotlin.jvm.internal.Intrinsics.e(r1)
            r0.E(r1)
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r0 = r5.U0()
            androidx.lifecycle.LiveData r0 = r0.w()
            java.lang.Object r0 = r0.f()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L_0x00fa
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x00fa
            com.transsion.baselib.report.launch.b r1 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r1 = r1.b()
            java.lang.String r2 = "download_last_resolution"
            r3 = 0
            int r1 = r1.getInt(r2, r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r1 = r0.indexOf(r1)
            if (r1 >= 0) goto L_0x00ad
            goto L_0x00ae
        L_0x00ad:
            r3 = r1
        L_0x00ae:
            java.lang.Object r1 = kotlin.collections.CollectionsKt.l0(r0, r3)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 != 0) goto L_0x00bd
            java.lang.Object r0 = kotlin.collections.CollectionsKt.k0(r0)
            r1 = r0
            java.lang.Integer r1 = (java.lang.Integer) r1
        L_0x00bd:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r0 = r5.U0()
            androidx.lifecycle.b0 r0 = r0.q()
            r0.q(r1)
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r0 = r5.U0()
            java.lang.String r2 = r5.f71611d
            kotlin.jvm.internal.Intrinsics.e(r2)
            r3 = 0
            java.lang.String r4 = "1"
            r0.F(r2, r3, r4, r1)
            goto L_0x00fa
        L_0x00d8:
            java.lang.String r0 = r5.f71612e
            if (r0 == 0) goto L_0x00fa
            g4.a r0 = r5.o0()
            py.c1 r0 = (py.c1) r0
            if (r0 == 0) goto L_0x00eb
            androidx.recyclerview.widget.RecyclerView r0 = r0.f76366q
            if (r0 == 0) goto L_0x00eb
            jg.c.g(r0)
        L_0x00eb:
            r5.showLoading()
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r0 = r5.U0()
            java.lang.String r1 = r5.f71612e
            kotlin.jvm.internal.Intrinsics.e(r1)
            r0.G(r1)
        L_0x00fa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.dialog.UGCDownloadDialog.initViewModel():void");
    }

    private final boolean j1(UGCVideoDownload uGCVideoDownload) {
        boolean z10;
        com.transsnet.downloader.ugc.adapter.a aVar = this.f71624q;
        if (aVar != null) {
            z10 = aVar.E1(uGCVideoDownload);
        } else {
            z10 = false;
        }
        return !z10;
    }

    private final void k1() {
        UGCVideoDownloadResource resource;
        String resolutions;
        Integer v11;
        Set set = (Set) U0().x().f();
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(com.tn.lib.widget.R$string.no_network_toast);
            return;
        }
        Collection collection = set;
        if (collection == null || collection.isEmpty()) {
            uh.b.f35468a.d(R$string.download_unselected_tips);
            return;
        }
        int i11 = 0;
        if (this.f71611d != null) {
            Integer num = (Integer) U0().q().f();
            if (num != null) {
                i11 = num.intValue();
            }
        } else {
            UGCVideoDownload uGCVideoDownload = (UGCVideoDownload) CollectionsKt.j0(set);
            if (!(uGCVideoDownload == null || (resource = uGCVideoDownload.getResource()) == null || (resolutions = resource.getResolutions()) == null || (v11 = StringsKt.v(resolutions)) == null)) {
                i11 = v11.intValue();
            }
        }
        K0(i11, new g(this, set));
    }

    /* access modifiers changed from: private */
    public static final Unit l1(UGCDownloadDialog uGCDownloadDialog, Set set) {
        uGCDownloadDialog.r1();
        List L0 = uGCDownloadDialog.L0(set);
        uGCDownloadDialog.w1(L0);
        uGCDownloadDialog.o1(L0.size());
        return Unit.f74408a;
    }

    private final void m1() {
        Set set = (Set) U0().x().f();
        if (set != null) {
            ArrayList arrayList = new ArrayList();
            for (Object next : set) {
                if (j1((UGCVideoDownload) next)) {
                    arrayList.add(next);
                }
            }
            Set W0 = CollectionsKt.W0(arrayList);
            if (W0.size() != set.size()) {
                U0().L(W0);
            }
        }
    }

    private final void n1(String str) {
        i.f61672a.r(str, MapsKt.f(TuplesKt.a("dialog_name", "download")));
    }

    private final void o1(int i11) {
        ProgressBar progressBar;
        long min = Math.min(((long) ((i11 / 20) * 100)) + 300, 2000);
        c1 c1Var = (c1) o0();
        if (c1Var != null && (progressBar = c1Var.f76364o) != null) {
            progressBar.postDelayed(new k(this, i11), min);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Integer} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003c A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0041 A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004c A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0051 A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0058 A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005f A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0067 A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x006e A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0074 A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0078 A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0093 A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x009f A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00a6 A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ae A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b5 A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00bd A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00c4 A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00cc A[Catch:{ all -> 0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x017f A[Catch:{ all -> 0x0032 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void p1(com.transsnet.downloader.ugc.dialog.UGCDownloadDialog r96, int r97) {
        /*
            r0 = r96
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0032 }
            java.lang.String r76 = r96.S0()     // Catch:{ all -> 0x0032 }
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r1 = r96.U0()     // Catch:{ all -> 0x0032 }
            androidx.lifecycle.LiveData r1 = r1.x()     // Catch:{ all -> 0x0032 }
            java.lang.Object r1 = r1.f()     // Catch:{ all -> 0x0032 }
            java.util.Set r1 = (java.util.Set) r1     // Catch:{ all -> 0x0032 }
            java.lang.String r7 = ""
            r2 = 0
            if (r1 == 0) goto L_0x0179
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch:{ all -> 0x0032 }
            java.lang.Object r1 = kotlin.collections.CollectionsKt.j0(r1)     // Catch:{ all -> 0x0032 }
            com.transsion.ugcvideodetail.api.bean.UGCVideoDownload r1 = (com.transsion.ugcvideodetail.api.bean.UGCVideoDownload) r1     // Catch:{ all -> 0x0032 }
            if (r1 == 0) goto L_0x0179
            com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource r3 = r1.getResource()     // Catch:{ all -> 0x0032 }
            if (r3 == 0) goto L_0x0035
            java.lang.String r3 = r3.getUrl()     // Catch:{ all -> 0x0032 }
            if (r3 != 0) goto L_0x0036
            goto L_0x0035
        L_0x0032:
            r0 = move-exception
            goto L_0x0196
        L_0x0035:
            r3 = r7
        L_0x0036:
            com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource r4 = r1.getResource()     // Catch:{ all -> 0x0032 }
            if (r4 == 0) goto L_0x0041
            java.lang.String r4 = r4.getId()     // Catch:{ all -> 0x0032 }
            goto L_0x0042
        L_0x0041:
            r4 = r2
        L_0x0042:
            java.lang.String r5 = r1.getTitle()     // Catch:{ all -> 0x0032 }
            com.transsion.moviedetailapi.bean.Cover r6 = r1.getCover()     // Catch:{ all -> 0x0032 }
            if (r6 == 0) goto L_0x0051
            java.lang.String r6 = r6.getUrl()     // Catch:{ all -> 0x0032 }
            goto L_0x0052
        L_0x0051:
            r6 = r2
        L_0x0052:
            com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource r8 = r1.getResource()     // Catch:{ all -> 0x0032 }
            if (r8 == 0) goto L_0x005f
            java.lang.Long r8 = r8.getSize()     // Catch:{ all -> 0x0032 }
            r40 = r8
            goto L_0x0061
        L_0x005f:
            r40 = r2
        L_0x0061:
            com.transsion.moviedetailapi.bean.Cover r8 = r1.getCover()     // Catch:{ all -> 0x0032 }
            if (r8 == 0) goto L_0x006e
            java.lang.String r8 = r8.getThumbnail()     // Catch:{ all -> 0x0032 }
            r54 = r8
            goto L_0x0070
        L_0x006e:
            r54 = r2
        L_0x0070:
            java.lang.String r8 = r0.f71612e     // Catch:{ all -> 0x0032 }
            if (r8 == 0) goto L_0x0078
            r8 = 1
        L_0x0075:
            r73 = r8
            goto L_0x0081
        L_0x0078:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r8 = r96.U0()     // Catch:{ all -> 0x0032 }
            int r8 = r8.A()     // Catch:{ all -> 0x0032 }
            goto L_0x0075
        L_0x0081:
            java.lang.String r74 = r1.getUgcVideoId()     // Catch:{ all -> 0x0032 }
            int r8 = r1.videoUGCPosition()     // Catch:{ all -> 0x0032 }
            java.lang.String r15 = r0.f71611d     // Catch:{ all -> 0x0032 }
            java.lang.String r75 = r1.getTitle()     // Catch:{ all -> 0x0032 }
            java.lang.String r9 = r0.f71614g     // Catch:{ all -> 0x0032 }
            if (r9 != 0) goto L_0x0097
            java.lang.String r9 = r1.getCategory()     // Catch:{ all -> 0x0032 }
        L_0x0097:
            r78 = r9
            com.transsion.ugcvideodetail.api.bean.UGCVideoCategory r9 = r1.getCateLev1()     // Catch:{ all -> 0x0032 }
            if (r9 == 0) goto L_0x00a6
            java.lang.Integer r9 = r9.getId()     // Catch:{ all -> 0x0032 }
            r79 = r9
            goto L_0x00a8
        L_0x00a6:
            r79 = r2
        L_0x00a8:
            com.transsion.ugcvideodetail.api.bean.UGCVideoCategory r9 = r1.getCateLev2()     // Catch:{ all -> 0x0032 }
            if (r9 == 0) goto L_0x00b5
            java.lang.Integer r9 = r9.getId()     // Catch:{ all -> 0x0032 }
            r80 = r9
            goto L_0x00b7
        L_0x00b5:
            r80 = r2
        L_0x00b7:
            com.transsion.ugcvideodetail.api.bean.UGCVideoCategory r9 = r1.getCateLev3()     // Catch:{ all -> 0x0032 }
            if (r9 == 0) goto L_0x00c4
            java.lang.Integer r9 = r9.getId()     // Catch:{ all -> 0x0032 }
            r81 = r9
            goto L_0x00c6
        L_0x00c4:
            r81 = r2
        L_0x00c6:
            com.transsion.ugcvideodetail.api.bean.UGCVideoCategory r9 = r1.getCateLev4()     // Catch:{ all -> 0x0032 }
            if (r9 == 0) goto L_0x00d0
            java.lang.Integer r2 = r9.getId()     // Catch:{ all -> 0x0032 }
        L_0x00d0:
            r82 = r2
            java.lang.String r86 = r1.getEpTitle()     // Catch:{ all -> 0x0032 }
            java.lang.String r1 = r0.f71619l     // Catch:{ all -> 0x0032 }
            java.lang.String r2 = r0.f71620m     // Catch:{ all -> 0x0032 }
            java.lang.String r13 = r0.f71621n     // Catch:{ all -> 0x0032 }
            boolean r14 = r0.f71622o     // Catch:{ all -> 0x0032 }
            com.transsion.baselib.db.download.DownloadBean r94 = new com.transsion.baselib.db.download.DownloadBean     // Catch:{ all -> 0x0032 }
            java.lang.Integer r77 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0032 }
            r92 = 49152(0xc000, float:6.8877E-41)
            r93 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r16 = 0
            r84 = r13
            r87 = r14
            r13 = r16
            r16 = 0
            r83 = r15
            r15 = r16
            r17 = 0
            r18 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r39 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r49 = 0
            r50 = 0
            r52 = 0
            r53 = 0
            r55 = 0
            r56 = 0
            r57 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r64 = 0
            r65 = 0
            r66 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r70 = 0
            r71 = 0
            r72 = 0
            r88 = 0
            r89 = 0
            r90 = -32
            r91 = 2147479549(0x7fffeffd, float:NaN)
            r85 = r2
            r2 = r94
            r95 = r7
            r7 = r40
            r40 = r73
            r73 = r83
            r83 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r39, r40, r41, r42, r43, r45, r46, r47, r49, r50, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93)     // Catch:{ all -> 0x0032 }
            r2 = r94
            goto L_0x017b
        L_0x0179:
            r95 = r7
        L_0x017b:
            kotlin.jvm.functions.Function4 r1 = r0.f71626s     // Catch:{ all -> 0x0032 }
            if (r1 == 0) goto L_0x018d
            java.lang.Integer r3 = java.lang.Integer.valueOf(r97)     // Catch:{ all -> 0x0032 }
            if (r2 != 0) goto L_0x0186
            goto L_0x0190
        L_0x0186:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0032 }
            r5 = r95
            r1.invoke(r3, r5, r2, r4)     // Catch:{ all -> 0x0032 }
        L_0x018d:
            r96.dismissAllowingStateLoss()     // Catch:{ all -> 0x0032 }
        L_0x0190:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0032 }
            kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0032 }
            goto L_0x019f
        L_0x0196:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            kotlin.Result.m1constructorimpl(r0)
        L_0x019f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.dialog.UGCDownloadDialog.p1(com.transsnet.downloader.ugc.dialog.UGCDownloadDialog, int):void");
    }

    private final void q1(List list) {
        UGCVideoDownload uGCVideoDownload;
        String str;
        Object obj;
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            Collection collection2 = (Set) U0().x().f();
            if (collection2 == null || collection2.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object next : list) {
                    if (j1((UGCVideoDownload) next)) {
                        arrayList.add(next);
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (this.f71611d == null || (str = this.f71612e) == null || str.length() == 0) {
                        uGCVideoDownload = (UGCVideoDownload) CollectionsKt.k0(arrayList);
                    } else {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            if (Intrinsics.c(((UGCVideoDownload) obj).getUgcVideoId(), this.f71612e)) {
                                break;
                            }
                        }
                        uGCVideoDownload = (UGCVideoDownload) obj;
                        if (uGCVideoDownload == null) {
                            uGCVideoDownload = (UGCVideoDownload) CollectionsKt.k0(arrayList);
                        }
                    }
                    if (uGCVideoDownload != null) {
                        U0().L(SetsKt.d(uGCVideoDownload));
                    }
                }
            }
        }
    }

    private final void r1() {
        c1 c1Var = (c1) o0();
        if (c1Var != null) {
            View view = c1Var.f76374y;
            Intrinsics.g(view, "vContentGap");
            jg.c.k(view);
            AppCompatImageView appCompatImageView = c1Var.f76358i;
            Intrinsics.g(appCompatImageView, "ivBtnDownloadIcon");
            jg.c.g(appCompatImageView);
            AppCompatTextView appCompatTextView = c1Var.f76367r;
            Intrinsics.g(appCompatTextView, "tvBtnDownload");
            jg.c.g(appCompatTextView);
            ProgressBar progressBar = c1Var.f76364o;
            Intrinsics.g(progressBar, "progressBarBtnDownload");
            jg.c.k(progressBar);
        }
    }

    private final void showLoading() {
        BLFrameLayout bLFrameLayout;
        c1 c1Var = (c1) o0();
        if (c1Var != null && (bLFrameLayout = c1Var.f76357h) != null) {
            jg.c.k(bLFrameLayout);
        }
    }

    private final void t1(View view) {
        boolean z10;
        List list = (List) U0().w().f();
        if (list != null) {
            Integer num = (Integer) U0().q().f();
            Iterable<Number> iterable = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
            for (Number intValue : iterable) {
                int intValue2 = intValue.intValue();
                UGCDownloadResolutionBean uGCDownloadResolutionBean = new UGCDownloadResolutionBean(intValue2, intValue2 + "P");
                if (num != null && intValue2 == num.intValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                uGCDownloadResolutionBean.setSelected(z10);
                arrayList.add(uGCDownloadResolutionBean);
            }
            h.b(view, CollectionsKt.U0(arrayList), new i(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit u1(UGCDownloadDialog uGCDownloadDialog, UGCDownloadResolutionBean uGCDownloadResolutionBean) {
        Intrinsics.h(uGCDownloadResolutionBean, WebConstants.FIELD_ITEM);
        int content = uGCDownloadResolutionBean.getContent();
        Integer num = (Integer) uGCDownloadDialog.U0().q().f();
        if (num != null && content == num.intValue()) {
            return Unit.f74408a;
        }
        uGCDownloadDialog.K0(content, new j(uGCDownloadDialog, uGCDownloadResolutionBean, content, num));
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v21, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.util.List} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit v1(com.transsnet.downloader.ugc.dialog.UGCDownloadDialog r5, com.transsnet.downloader.ugc.util.UGCDownloadResolutionBean r6, int r7, java.lang.Integer r8) {
        /*
            g4.a r0 = r5.o0()
            py.c1 r0 = (py.c1) r0
            if (r0 == 0) goto L_0x0013
            android.widget.TextView r0 = r0.f76369t
            if (r0 == 0) goto L_0x0013
            java.lang.String r6 = r6.getName()
            r0.setText(r6)
        L_0x0013:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r6 = r5.U0()
            androidx.lifecycle.b0 r6 = r6.q()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r6.q(r0)
            java.lang.String r6 = r5.f71611d
            java.lang.String r0 = "tab"
            r1 = 0
            if (r6 == 0) goto L_0x013e
            if (r8 == 0) goto L_0x0039
            int r6 = r8.intValue()
            if (r6 == r7) goto L_0x0039
            com.transsnet.downloader.ugc.adapter.b r6 = r5.f71625r
            if (r6 == 0) goto L_0x0039
            r8 = 0
            r6.D1(r8)
        L_0x0039:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r6 = r5.U0()
            java.util.Map r6 = r6.u()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            java.lang.Object r6 = r6.get(r8)
            androidx.lifecycle.b0 r6 = (androidx.lifecycle.b0) r6
            if (r6 == 0) goto L_0x0054
            java.lang.Object r6 = r6.f()
            java.util.Map r6 = (java.util.Map) r6
            goto L_0x0055
        L_0x0054:
            r6 = r1
        L_0x0055:
            java.lang.String r8 = "1"
            if (r6 == 0) goto L_0x0129
            boolean r2 = r6.isEmpty()
            if (r2 == 0) goto L_0x0061
            goto L_0x0129
        L_0x0061:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r2 = r5.U0()
            androidx.lifecycle.b0 r2 = r2.s()
            java.lang.Object r2 = r2.f()
            java.util.Map r2 = (java.util.Map) r2
            if (r2 == 0) goto L_0x007c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object r2 = r2.get(r3)
            java.util.List r2 = (java.util.List) r2
            goto L_0x007d
        L_0x007c:
            r2 = r1
        L_0x007d:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r3 = r5.U0()
            androidx.lifecycle.b0 r3 = r3.o()
            if (r2 != 0) goto L_0x008c
            java.util.List r4 = kotlin.collections.CollectionsKt.l()
            goto L_0x008d
        L_0x008c:
            r4 = r2
        L_0x008d:
            r3.q(r4)
            if (r2 == 0) goto L_0x009d
            java.lang.Object r2 = kotlin.collections.CollectionsKt.k0(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L_0x009b
            goto L_0x009d
        L_0x009b:
            r0 = r2
            goto L_0x00ab
        L_0x009d:
            java.util.Set r2 = r6.keySet()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.lang.Object r2 = kotlin.collections.CollectionsKt.j0(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L_0x009b
        L_0x00ab:
            java.lang.Object r6 = r6.get(r0)
            java.util.List r6 = (java.util.List) r6
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x0114
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x00bd
            goto L_0x0114
        L_0x00bd:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r7 = r5.U0()
            androidx.lifecycle.b0 r7 = r7.p()
            r7.q(r6)
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r7 = r5.U0()
            androidx.lifecycle.b0 r7 = r7.C()
            java.lang.Object r7 = r7.f()
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r8)
            if (r7 == 0) goto L_0x010b
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
        L_0x00e7:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L_0x00fe
            java.lang.Object r8 = r6.next()
            r0 = r8
            com.transsion.ugcvideodetail.api.bean.UGCVideoDownload r0 = (com.transsion.ugcvideodetail.api.bean.UGCVideoDownload) r0
            boolean r0 = r5.j1(r0)
            if (r0 == 0) goto L_0x00e7
            r7.add(r8)
            goto L_0x00e7
        L_0x00fe:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r5 = r5.U0()
            java.util.Set r6 = kotlin.collections.CollectionsKt.W0(r7)
            r5.L(r6)
            goto L_0x01c7
        L_0x010b:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r5 = r5.U0()
            r5.N()
            goto L_0x01c7
        L_0x0114:
            r5.showLoading()
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r6 = r5.U0()
            java.lang.String r5 = r5.f71611d
            kotlin.jvm.internal.Intrinsics.e(r5)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.F(r5, r1, r8, r7)
            goto L_0x01c7
        L_0x0129:
            r5.showLoading()
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r6 = r5.U0()
            java.lang.String r5 = r5.f71611d
            kotlin.jvm.internal.Intrinsics.e(r5)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.F(r5, r1, r8, r7)
            goto L_0x01c7
        L_0x013e:
            java.lang.String r6 = r5.f71612e
            if (r6 == 0) goto L_0x01c7
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r6 = r5.U0()
            java.util.Map r6 = r6.u()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object r6 = r6.get(r7)
            androidx.lifecycle.b0 r6 = (androidx.lifecycle.b0) r6
            if (r6 == 0) goto L_0x015d
            java.lang.Object r6 = r6.f()
            java.util.Map r6 = (java.util.Map) r6
            goto L_0x015e
        L_0x015d:
            r6 = r1
        L_0x015e:
            if (r6 == 0) goto L_0x0167
            java.lang.Object r6 = r6.get(r0)
            r1 = r6
            java.util.List r1 = (java.util.List) r1
        L_0x0167:
            r6 = r1
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto L_0x01c7
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x0173
            goto L_0x01c7
        L_0x0173:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r6 = r5.U0()
            androidx.lifecycle.b0 r6 = r6.p()
            r6.q(r1)
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r6 = r5.U0()
            androidx.lifecycle.b0 r6 = r6.C()
            java.lang.Object r6 = r6.f()
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r7)
            if (r6 == 0) goto L_0x01c0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r7 = r1.iterator()
        L_0x019d:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x01b4
            java.lang.Object r8 = r7.next()
            r0 = r8
            com.transsion.ugcvideodetail.api.bean.UGCVideoDownload r0 = (com.transsion.ugcvideodetail.api.bean.UGCVideoDownload) r0
            boolean r0 = r5.j1(r0)
            if (r0 == 0) goto L_0x019d
            r6.add(r8)
            goto L_0x019d
        L_0x01b4:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r5 = r5.U0()
            java.util.Set r6 = kotlin.collections.CollectionsKt.W0(r6)
            r5.L(r6)
            goto L_0x01c7
        L_0x01c0:
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r5 = r5.U0()
            r5.N()
        L_0x01c7:
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.dialog.UGCDownloadDialog.v1(com.transsnet.downloader.ugc.dialog.UGCDownloadDialog, com.transsnet.downloader.ugc.util.UGCDownloadResolutionBean, int, java.lang.Integer):kotlin.Unit");
    }

    private final void w1(List list) {
        P0().D(list);
        T0().f(list);
        t1 unused = k.d(v.a(this), y0.b(), (CoroutineStart) null, new UGCDownloadDialog$startDownload$1(list, (Continuation<? super UGCDownloadDialog$startDownload$1>) null), 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final StartDownloadHelper x1() {
        return new StartDownloadHelper();
    }

    private final void y1() {
        List Q0 = Q0();
        if (!Q0.isEmpty()) {
            if (R0().size() == Q0.size()) {
                U0().K(false);
                U0().C().q(Boolean.FALSE);
                return;
            }
            U0().L(CollectionsKt.W0(Q0));
            U0().C().q(Boolean.TRUE);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004d, code lost:
        if (r6 == null) goto L_0x004f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void z1(java.util.List r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L_0x004f
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L_0x000d:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L_0x0049
            java.lang.Object r1 = r6.next()
            com.transsion.ugcvideodetail.api.bean.UGCVideoDownload r1 = (com.transsion.ugcvideodetail.api.bean.UGCVideoDownload) r1
            com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource r2 = r1.getResource()
            r3 = 0
            if (r2 == 0) goto L_0x0043
            java.lang.String r2 = r2.getId()
            if (r2 == 0) goto L_0x0043
            int r4 = r2.length()
            if (r4 != 0) goto L_0x002d
            r2 = r3
        L_0x002d:
            if (r2 == 0) goto L_0x0043
            com.transsnet.downloader.manager.DownloadEsHelper$a r4 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r4 = r4.a()
            com.transsion.baselib.db.download.DownloadBean r2 = r4.q(r2)
            if (r2 == 0) goto L_0x0043
            com.transsnet.downloader.ugc.viewmodel.UGCDownloadViewModel r2 = r5.U0()
            java.lang.String r3 = r2.t(r1)
        L_0x0043:
            if (r3 == 0) goto L_0x000d
            r0.add(r3)
            goto L_0x000d
        L_0x0049:
            java.util.Set r6 = kotlin.collections.CollectionsKt.W0(r0)
            if (r6 != 0) goto L_0x0053
        L_0x004f:
            java.util.Set r6 = kotlin.collections.SetsKt.f()
        L_0x0053:
            com.transsnet.downloader.ugc.adapter.a r0 = r5.f71624q
            if (r0 == 0) goto L_0x005a
            r0.G1(r6)
        L_0x005a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.dialog.UGCDownloadDialog.z1(java.util.List):void");
    }

    public Function3 n0() {
        return UGCDownloadDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String string;
        super.onCreate(bundle);
        boolean z11 = false;
        if (bundle != null) {
            z10 = bundle.getBoolean("key_download_save_instance");
        } else {
            z10 = false;
        }
        if (z10) {
            dismissAllowingStateLoss();
            return;
        }
        setStyle(0, R$style.DownloadBottomDialogTheme);
        Bundle arguments = getArguments();
        String str10 = null;
        if (arguments != null) {
            str = arguments.getString("collection_id");
        } else {
            str = null;
        }
        this.f71611d = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("COLLECTION_NAME");
        } else {
            str2 = null;
        }
        this.f71613f = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            str3 = arguments3.getString("CATEGORY");
        } else {
            str3 = null;
        }
        this.f71614g = str3;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str4 = arguments4.getString("SUBJECT_ID");
        } else {
            str4 = null;
        }
        this.f71615h = str4;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            str5 = arguments5.getString("ugc_video_id");
        } else {
            str5 = null;
        }
        this.f71612e = str5;
        Bundle arguments6 = getArguments();
        String str11 = "";
        if (arguments6 == null || (str6 = arguments6.getString("PAGE_FROM")) == null) {
            str6 = str11;
        }
        this.f71616i = str6;
        Bundle arguments7 = getArguments();
        if (!(arguments7 == null || (string = arguments7.getString("LAST_PAGE_FROM")) == null)) {
            str11 = string;
        }
        this.f71617j = str11;
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            str7 = arguments8.getString("OPS");
        } else {
            str7 = null;
        }
        this.f71618k = str7;
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            str8 = arguments9.getString("TRACK_ID");
        } else {
            str8 = null;
        }
        this.f71619l = str8;
        Bundle arguments10 = getArguments();
        if (arguments10 != null) {
            str9 = arguments10.getString("PREVIOUS_TRACK_ID");
        } else {
            str9 = null;
        }
        this.f71620m = str9;
        Bundle arguments11 = getArguments();
        if (arguments11 != null) {
            str10 = arguments11.getString("PREVIOUS_PAGE_VIDEO_ID");
        }
        this.f71621n = str10;
        Bundle arguments12 = getArguments();
        if (arguments12 != null) {
            z11 = arguments12.getBoolean("IS_IMM_VERTICAL_VIDEO");
        }
        this.f71622o = z11;
        n1(this.f71616i);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.BottomShowAnimation);
            window.setGravity(80);
            window.setDimAmount(0.5f);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = -1;
            window.setBackgroundDrawable((Drawable) null);
            window.setAttributes(attributes);
        }
        return onCreateDialog;
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("key_download_save_instance", true);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        initListener();
        initView();
        initViewModel();
    }

    public final void s1(Function4 function4) {
        Intrinsics.h(function4, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f71626s = function4;
    }
}
