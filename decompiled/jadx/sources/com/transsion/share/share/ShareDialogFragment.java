package com.transsion.share.share;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.PermissionUtils;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.share.R$id;
import com.transsion.share.R$layout;
import com.transsion.share.R$mipmap;
import com.transsion.share.R$string;
import com.transsion.share.R$style;
import com.transsion.share.bean.PostType;
import com.transsion.share.bean.ShareBean;
import com.transsion.share.bean.ShareType;
import com.transsion.share.share.a;
import hj.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kr.e;
import kr.f;
import kr.g;
import kr.h;
import kr.j;
import kr.o;
import kr.p;
import lg.a;
import nh.m;

@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 \u00012\u00020\u0001:\u0001WB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J;\u0010\"\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010\u00162\b\u0010!\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0016H\u0002¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\u0016H\u0002¢\u0006\u0004\b+\u0010)J#\u0010.\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00162\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0016H\u0002¢\u0006\u0004\b0\u0010)J!\u00104\u001a\u00020\u00062\u0006\u00102\u001a\u0002012\b\u00103\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0003¢\u0006\u0004\b6\u0010\u0003J\u0015\u00109\u001a\u00020\u00062\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u00020\u00062\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J!\u0010?\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010B\u001a\u00020A2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010\u0003J/\u0010I\u001a\u00020\u00062\u0006\u0010F\u001a\u00020E2\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u00152\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010\u0003J\u000f\u0010L\u001a\u00020\u0006H\u0016¢\u0006\u0004\bL\u0010\u0003J\u0017\u0010O\u001a\u00020\u00062\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bO\u0010PJ!\u0010S\u001a\u00020\u00062\b\u0010R\u001a\u0004\u0018\u00010Q2\b\u00103\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0006H\u0016¢\u0006\u0004\bU\u0010\u0003R\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010d\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010f\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010cR\u0016\u0010h\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010cR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010o\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0018\u0010s\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010nR\u0018\u0010u\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010nR\u0018\u0010x\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u001d\u0010~\u001a\u0004\u0018\u00010y8BX\u0002¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R\u001a\u0010\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010nR\u0018\u0010\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010nR\u0018\u0010\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010nR\u0018\u0010\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010n¨\u0006\u0001"}, d2 = {"Lcom/transsion/share/share/ShareDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "Landroid/view/View;", "view", "", "B0", "(Landroid/view/View;)V", "", "Ljr/a;", "q0", "()Ljava/util/List;", "initViewModel", "shareData", "w0", "(Ljr/a;)V", "Lcom/transsion/share/bean/ShareBean;", "shareBean", "A0", "(Lcom/transsion/share/bean/ShareBean;)V", "", "", "permissions", "", "r0", "([Ljava/lang/String;)Z", "M0", "pkg", "Landroid/app/Activity;", "activity", "shortUrl", "desc", "title", "H0", "(Ljava/lang/String;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/transsion/share/bean/ShareType;", "shareType", "u0", "(Lcom/transsion/share/bean/ShareType;)Lcom/transsion/share/bean/ShareBean;", "o0", "()Ljava/lang/String;", "p0", "n0", "action", "failMsg", "s0", "(Ljava/lang/String;Ljava/lang/String;)V", "v0", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "tag", "L0", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "x0", "Lcom/transsion/share/share/a;", "callback", "G0", "(Lcom/transsion/share/share/a;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onDestroy", "", "requestCode", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onResume", "onPause", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroid/content/Context;", "context", "K0", "(Landroid/content/Context;Ljava/lang/String;)V", "onStart", "Lir/b;", "a", "Lir/b;", "actionViewModel", "Landroidx/recyclerview/widget/RecyclerView;", "b", "Landroidx/recyclerview/widget/RecyclerView;", "shareList", "", "c", "J", "shareDataStartTime", "d", "Z", "isDelete", "e", "isDownload", "f", "isCheckOut", "Lcom/transsion/share/bean/PostType;", "g", "Lcom/transsion/share/bean/PostType;", "postType", "h", "Ljava/lang/String;", "authorId", "i", "reportType", "j", "ops", "k", "downloadName", "l", "Lcom/transsion/share/share/a;", "shareItemCallback", "Lhj/b;", "m", "Lkotlin/Lazy;", "getLogViewConfig", "()Lhj/b;", "logViewConfig", "n", "Ljr/a;", "mShareData", "o", "mSubjectId", "p", "mShareTitle", "q", "mShareScore", "r", "mSource", "s", "ShareLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShareDialogFragment extends DialogFragment {

    /* renamed from: s  reason: collision with root package name */
    public static final a f64753s = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private ir.b f64754a;

    /* renamed from: b  reason: collision with root package name */
    private RecyclerView f64755b;

    /* renamed from: c  reason: collision with root package name */
    private long f64756c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f64757d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f64758e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f64759f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public PostType f64760g;

    /* renamed from: h  reason: collision with root package name */
    private String f64761h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public String f64762i;

    /* renamed from: j  reason: collision with root package name */
    private String f64763j;

    /* renamed from: k  reason: collision with root package name */
    private String f64764k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public a f64765l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f64766m = LazyKt.b(new kr.d());
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public jr.a f64767n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public String f64768o = "";

    /* renamed from: p  reason: collision with root package name */
    private String f64769p = "";

    /* renamed from: q  reason: collision with root package name */
    private String f64770q = "";

    /* renamed from: r  reason: collision with root package name */
    private String f64771r = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ShareDialogFragment b(a aVar, PostType postType, String str, String str2, String str3, String str4, String str5, boolean z10, boolean z11, boolean z12, String str6, String str7, String str8, int i11, Object obj) {
            String str9;
            String str10;
            boolean z13;
            boolean z14;
            boolean z15;
            String str11;
            String str12;
            int i12 = i11;
            if ((i12 & 16) != 0) {
                str9 = "";
            } else {
                str9 = str4;
            }
            if ((i12 & 32) != 0) {
                str10 = "";
            } else {
                str10 = str5;
            }
            if ((i12 & 64) != 0) {
                z13 = false;
            } else {
                z13 = z10;
            }
            if ((i12 & 128) != 0) {
                z14 = false;
            } else {
                z14 = z11;
            }
            if ((i12 & 256) != 0) {
                z15 = false;
            } else {
                z15 = z12;
            }
            if ((i12 & 1024) != 0) {
                str11 = "";
            } else {
                str11 = str7;
            }
            if ((i12 & 2048) != 0) {
                str12 = "";
            } else {
                str12 = str8;
            }
            return aVar.a(postType, str, str2, str3, str9, str10, z13, z14, z15, str6, str11, str12);
        }

        public final ShareDialogFragment a(PostType postType, String str, String str2, String str3, String str4, String str5, boolean z10, boolean z11, boolean z12, String str6, String str7, String str8) {
            PostType postType2 = postType;
            String str9 = str3;
            String str10 = str6;
            Intrinsics.h(postType, "postType");
            Intrinsics.h(str3, "reportType");
            Intrinsics.h(str10, EventConstants.KEY_SOURCE);
            ShareDialogFragment shareDialogFragment = new ShareDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("postType", postType);
            String str11 = str;
            bundle.putString("subjectId", str);
            boolean z13 = z11;
            bundle.putBoolean("subject_delete", z11);
            boolean z14 = z10;
            bundle.putBoolean("subject_download", z10);
            bundle.putBoolean("subject_checkout", z12);
            String str12 = str4;
            bundle.putString("share_title", str4);
            String str13 = str5;
            bundle.putString("share_score", str5);
            bundle.putString(EventConstants.KEY_SOURCE, str10);
            String str14 = str2;
            bundle.putString("author_id", str2);
            bundle.putString("report_type", str3);
            bundle.putString("ops", str7);
            bundle.putString("download_name", str8);
            shareDialogFragment.setArguments(bundle);
            return shareDialogFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f64772a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f64773b;

        /* JADX WARNING: Can't wrap try/catch for region: R(31:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|43) */
        /* JADX WARNING: Can't wrap try/catch for region: R(32:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|43) */
        /* JADX WARNING: Can't wrap try/catch for region: R(34:0|(2:1|2)|3|5|6|7|9|10|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|43) */
        /* JADX WARNING: Can't wrap try/catch for region: R(36:0|1|2|3|5|6|7|9|10|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|43) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0056 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x005e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0066 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0076 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x007f */
        static {
            /*
                com.transsion.share.bean.ShareType[] r0 = com.transsion.share.bean.ShareType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.transsion.share.bean.ShareType r2 = com.transsion.share.bean.ShareType.DELETE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.transsion.share.bean.ShareType r3 = com.transsion.share.bean.ShareType.DOWNLOAD     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.transsion.share.bean.ShareType r4 = com.transsion.share.bean.ShareType.COPY_LINK     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                r4 = 4
                com.transsion.share.bean.ShareType r5 = com.transsion.share.bean.ShareType.WHATSAPP     // Catch:{ NoSuchFieldError -> 0x002b }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                r5 = 5
                com.transsion.share.bean.ShareType r6 = com.transsion.share.bean.ShareType.TELEGRAM     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                r6 = 6
                com.transsion.share.bean.ShareType r7 = com.transsion.share.bean.ShareType.CHECKOUT     // Catch:{ NoSuchFieldError -> 0x003d }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r0[r7] = r6     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                f64772a = r0
                com.transsion.share.bean.PostType[] r0 = com.transsion.share.bean.PostType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.share.bean.PostType r7 = com.transsion.share.bean.PostType.POST_TYPE     // Catch:{ NoSuchFieldError -> 0x004e }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r0[r7] = r1     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                com.transsion.share.bean.PostType r1 = com.transsion.share.bean.PostType.SUBJECT_TYPE     // Catch:{ NoSuchFieldError -> 0x0056 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0056 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0056 }
            L_0x0056:
                com.transsion.share.bean.PostType r1 = com.transsion.share.bean.PostType.GROUP_TYPE     // Catch:{ NoSuchFieldError -> 0x005e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x005e }
            L_0x005e:
                com.transsion.share.bean.PostType r1 = com.transsion.share.bean.PostType.STAFF_TYPE     // Catch:{ NoSuchFieldError -> 0x0066 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0066 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x0066 }
            L_0x0066:
                com.transsion.share.bean.PostType r1 = com.transsion.share.bean.PostType.SHORT_TV_TYPE     // Catch:{ NoSuchFieldError -> 0x006e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                com.transsion.share.bean.PostType r1 = com.transsion.share.bean.PostType.LIVE_TYPE     // Catch:{ NoSuchFieldError -> 0x0076 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0076 }
                r0[r1] = r6     // Catch:{ NoSuchFieldError -> 0x0076 }
            L_0x0076:
                com.transsion.share.bean.PostType r1 = com.transsion.share.bean.PostType.UGC_VIDEO     // Catch:{ NoSuchFieldError -> 0x007f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x007f }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x007f }
            L_0x007f:
                com.transsion.share.bean.PostType r1 = com.transsion.share.bean.PostType.UGC_SHORT_TV     // Catch:{ NoSuchFieldError -> 0x0089 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0089 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0089 }
            L_0x0089:
                f64773b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.share.share.ShareDialogFragment.b.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class c implements kr.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShareDialogFragment f64774a;

        c(ShareDialogFragment shareDialogFragment) {
            this.f64774a = shareDialogFragment;
        }

        public void a(jr.a aVar) {
            Intrinsics.h(aVar, "shareData");
            this.f64774a.f64767n = aVar;
            if (aVar.c() == ShareType.DELETE) {
                if (!m.f34545a.e()) {
                    hr.a aVar2 = hr.a.f73775a;
                    String string = this.f64774a.getString(R$string.player_no_network_tip2);
                    Intrinsics.g(string, "getString(...)");
                    aVar2.f(string);
                    return;
                }
                a k02 = this.f64774a.f64765l;
                if (k02 != null) {
                    k02.a(this.f64774a.f64768o, this.f64774a.f64760g);
                }
                ShareDialogFragment.t0(this.f64774a, RequestParameters.SUBRESOURCE_DELETE, (String) null, 2, (Object) null);
                this.f64774a.dismiss();
            } else if (aVar.c() == ShareType.DOWNLOAD) {
                if (Build.VERSION.SDK_INT >= 29) {
                    this.f64774a.w0(aVar);
                    return;
                }
                ShareDialogFragment shareDialogFragment = this.f64774a;
                o oVar = o.f75602a;
                if (shareDialogFragment.r0(oVar.c())) {
                    this.f64774a.w0(aVar);
                } else {
                    this.f64774a.requestPermissions(oVar.c(), 11);
                }
            } else if (aVar.c() == ShareType.CHECKOUT) {
                a k03 = this.f64774a.f64765l;
                if (k03 != null) {
                    k03.d(this.f64774a.f64768o);
                }
                ShareDialogFragment.t0(this.f64774a, "checkout", (String) null, 2, (Object) null);
                this.f64774a.dismiss();
            } else if (aVar.c() == ShareType.REPORT) {
                ShareDialogFragment.t0(this.f64774a, "report", (String) null, 2, (Object) null);
                hr.a aVar3 = hr.a.f73775a;
                Context requireContext = this.f64774a.requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                aVar3.e(requireContext, this.f64774a.f64762i, this.f64774a.f64768o, this.f64774a.f64765l);
                this.f64774a.dismiss();
            } else {
                this.f64774a.w0(aVar);
            }
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f64775a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f64775a = function1;
        }

        public final Function a() {
            return this.f64775a;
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
            this.f64775a.invoke(obj);
        }
    }

    public ShareDialogFragment() {
        super(R$layout.player_share_dialog);
    }

    private final void A0(ShareBean shareBean) {
        ShareType shareType;
        int i11;
        Object obj;
        FragmentActivity activity;
        FragmentActivity activity2;
        if (shareBean != null) {
            shareType = shareBean.getShareType();
        } else {
            shareType = null;
        }
        if (shareType == null) {
            i11 = -1;
        } else {
            i11 = b.f64772a[shareType.ordinal()];
        }
        switch (i11) {
            case 1:
                a aVar = this.f64765l;
                if (aVar != null) {
                    a.C0741a.a(aVar, this.f64768o, (PostType) null, 2, (Object) null);
                }
                t0(this, "delete ", (String) null, 2, (Object) null);
                dismiss();
                return;
            case 2:
                a aVar2 = this.f64765l;
                if (aVar2 != null) {
                    aVar2.c(shareBean.getDownUrl(), shareBean.getTitle(), "", shareBean.getCoverUrl());
                }
                t0(this, "download", (String) null, 2, (Object) null);
                dismiss();
                return;
            case 3:
                String shortUrl = shareBean.getShortUrl();
                if (shortUrl != null) {
                    ClipData newPlainText = ClipData.newPlainText("Simple test", shortUrl);
                    Context context = getContext();
                    if (context != null) {
                        obj = context.getSystemService("clipboard");
                    } else {
                        obj = null;
                    }
                    Intrinsics.f(obj, "null cannot be cast to non-null type android.content.ClipboardManager");
                    ((ClipboardManager) obj).setPrimaryClip(newPlainText);
                    hr.a aVar3 = hr.a.f73775a;
                    String string = getString(R$string.player_copy_link_success);
                    Intrinsics.g(string, "getString(...)");
                    aVar3.f(string);
                    dismiss();
                }
                a aVar4 = this.f64765l;
                if (aVar4 != null) {
                    aVar4.e(this.f64768o);
                }
                t0(this, "copylink", (String) null, 2, (Object) null);
                return;
            case 4:
                String shortUrl2 = shareBean.getShortUrl();
                if (!(shortUrl2 == null || (activity = getActivity()) == null)) {
                    H0("com.whatsapp", activity, shortUrl2, shareBean.getDesc(), shareBean.getTitle());
                }
                a aVar5 = this.f64765l;
                if (aVar5 != null) {
                    aVar5.e(this.f64768o);
                }
                t0(this, "whatsup", (String) null, 2, (Object) null);
                return;
            case 5:
                String shortUrl3 = shareBean.getShortUrl();
                if (!(shortUrl3 == null || (activity2 = getActivity()) == null)) {
                    H0("org.telegram.messenger", activity2, shortUrl3, shareBean.getDesc(), shareBean.getTitle());
                }
                a aVar6 = this.f64765l;
                if (aVar6 != null) {
                    aVar6.e(this.f64768o);
                }
                t0(this, "Telegram", (String) null, 2, (Object) null);
                return;
            case 6:
                a aVar7 = this.f64765l;
                if (aVar7 != null) {
                    aVar7.d(this.f64768o);
                }
                t0(this, "checkout", (String) null, 2, (Object) null);
                return;
            default:
                return;
        }
    }

    private final void B0(View view) {
        View findViewById = view.findViewById(R$id.iv_close);
        if (findViewById != null) {
            findViewById.setOnClickListener(new g(this));
        }
        this.f64755b = (RecyclerView) view.findViewById(R$id.share_list);
        kr.c cVar = new kr.c(q0());
        RecyclerView recyclerView = this.f64755b;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 0, false));
            recyclerView.setAdapter(cVar);
        }
        cVar.k(new c(this));
    }

    /* access modifiers changed from: private */
    public static final void C0(ShareDialogFragment shareDialogFragment, View view) {
        shareDialogFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public static final Unit D0(ShareDialogFragment shareDialogFragment, ShareBean shareBean) {
        ShareBean shareBean2;
        ShareType c11;
        if (shareBean == null) {
            jr.a aVar = shareDialogFragment.f64767n;
            if (aVar == null || (c11 = aVar.c()) == null) {
                shareBean2 = null;
            } else {
                shareBean2 = shareDialogFragment.u0(c11);
            }
            shareDialogFragment.A0(shareBean2);
            return Unit.f74408a;
        }
        shareDialogFragment.A0(shareBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final hj.b E0() {
        return new hj.b("share_panel", false, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final void F0(ShareDialogFragment shareDialogFragment) {
        shareDialogFragment.x0();
    }

    private final void H0(String str, Activity activity, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str3)) {
            str2 = str3 + "\n" + str2;
        }
        if (!TextUtils.isEmpty(str4)) {
            str2 = str4 + "\n" + str2;
        }
        if (TextUtils.equals(str, "com.whatsapp")) {
            p.f75606a.d(activity, str2, new e(this));
        } else if (TextUtils.equals(str, "org.telegram.messenger")) {
            p.f75606a.c(activity, str2, new f(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit I0(ShareDialogFragment shareDialogFragment, boolean z10) {
        if (z10) {
            shareDialogFragment.dismissAllowingStateLoss();
        } else {
            hr.a aVar = hr.a.f73775a;
            String string = shareDialogFragment.getString(R$string.tip_app_not_install);
            Intrinsics.g(string, "getString(...)");
            aVar.f(string);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit J0(ShareDialogFragment shareDialogFragment, boolean z10) {
        if (z10) {
            shareDialogFragment.dismissAllowingStateLoss();
        } else {
            hr.a aVar = hr.a.f73775a;
            String string = shareDialogFragment.getString(R$string.tip_app_not_install);
            Intrinsics.g(string, "getString(...)");
            aVar.f(string);
        }
        return Unit.f74408a;
    }

    private final void L0(FragmentManager fragmentManager, String str) {
        try {
            fragmentManager.g0();
            if (isAdded()) {
                return;
            }
            if (fragmentManager.k0(str) == null) {
                show(fragmentManager, str);
            }
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    private final void M0() {
        String str = "\"" + hr.a.f73775a.b() + "\"";
        String string = getString(R$string.permission_deny_down_tip, str, "\"" + getString(R$string.system_settings) + "\"");
        Intrinsics.g(string, "getString(...)");
        o oVar = o.f75602a;
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        oVar.f(requireContext, "", string, new j(this));
    }

    /* access modifiers changed from: private */
    public static final Unit N0(ShareDialogFragment shareDialogFragment) {
        o oVar = o.f75602a;
        FragmentActivity activity = shareDialogFragment.getActivity();
        if (activity == null) {
            return Unit.f74408a;
        }
        o.j(oVar, activity, 0, 2, (Object) null);
        return Unit.f74408a;
    }

    private final hj.b getLogViewConfig() {
        return (hj.b) this.f64766m.getValue();
    }

    private final void initViewModel() {
        ir.b bVar = (ir.b) new v0((y0) this).a(ir.b.class);
        bVar.g().j(getViewLifecycleOwner(), new d(new h(this)));
        this.f64754a = bVar;
    }

    private final String n0() {
        int i11;
        PostType postType = this.f64760g;
        if (postType == null) {
            i11 = -1;
        } else {
            i11 = b.f64773b[postType.ordinal()];
        }
        switch (i11) {
            case 1:
                return "/post/detail";
            case 2:
                return "/movie/detail";
            case 3:
                return "/room/detail";
            case 4:
                return "/movie/staff";
            case 5:
                return "/shorts/detail";
            case 6:
                return "/live/detail";
            case 7:
                return "/ugc_video/detail";
            case 8:
                return "/ugc_shorts/detail";
            default:
                return "";
        }
    }

    private final String o0() {
        int i11;
        PostType postType = this.f64760g;
        if (postType == null) {
            i11 = -1;
        } else {
            i11 = b.f64773b[postType.ordinal()];
        }
        String str = null;
        if (i11 == 1) {
            Context context = getContext();
            if (context != null) {
                str = context.getString(R$string.share_long_link_post_s);
            }
            Intrinsics.e(str);
            return str;
        } else if (i11 == 2) {
            Context context2 = getContext();
            if (context2 != null) {
                str = context2.getString(R$string.share_long_link_sub_no_duration, new Object[]{this.f64769p, this.f64770q});
            }
            Intrinsics.e(str);
            return str;
        } else if (i11 != 3) {
            return "";
        } else {
            Context context3 = getContext();
            if (context3 != null) {
                str = context3.getString(R$string.share_long_link_group_s);
            }
            Intrinsics.e(str);
            return str;
        }
    }

    private final String p0() {
        String str;
        String c11 = hr.a.f73775a.c();
        if (TextUtils.isEmpty(c11)) {
            c11 = "0";
        }
        String b11 = vg.a.f27554a.b();
        String n02 = n0();
        Context context = getContext();
        if (context != null) {
            str = context.getPackageName();
        } else {
            str = null;
        }
        String str2 = b11 + "?type=" + n02 + "&package_name=" + str + "&id=" + this.f64768o + "&uid=" + c11;
        a.C0299a.f(lg.a.f27369a, "ShareDialogFragment", "share long link:" + str2, false, 4, (Object) null);
        return str2;
    }

    private final List q0() {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        ShareType shareType = ShareType.WHATSAPP;
        int i11 = R$mipmap.share_ic_whatsapp;
        String string = getString(R$string.player_whatsapp);
        Intrinsics.g(string, "getString(...)");
        arrayList.add(new jr.a(shareType, i11, string));
        ShareType shareType2 = ShareType.TELEGRAM;
        int i12 = R$mipmap.share_ic_telegram;
        String string2 = getString(R$string.player_telegram);
        Intrinsics.g(string2, "getString(...)");
        arrayList.add(new jr.a(shareType2, i12, string2));
        ShareType shareType3 = ShareType.COPY_LINK;
        int i13 = R$mipmap.share_ic_copy_link;
        String string3 = getString(R$string.share_copy_link);
        Intrinsics.g(string3, "getString(...)");
        arrayList.add(new jr.a(shareType3, i13, string3));
        if (this.f64758e) {
            String str3 = this.f64764k;
            if (str3 == null || str3.length() == 0) {
                str2 = getString(R$string.player_download);
            } else {
                str2 = this.f64764k;
                if (str2 == null) {
                    str2 = getString(R$string.player_download);
                    Intrinsics.g(str2, "getString(...)");
                }
            }
            Intrinsics.e(str2);
            arrayList.add(new jr.a(ShareType.DOWNLOAD, R$mipmap.share_ic_download, str2));
        }
        if (this.f64757d) {
            ShareType shareType4 = ShareType.DELETE;
            int i14 = R$mipmap.share_ic_delete;
            String string4 = getString(R$string.player_delete);
            Intrinsics.g(string4, "getString(...)");
            arrayList.add(new jr.a(shareType4, i14, string4));
        }
        if (this.f64759f) {
            ShareType shareType5 = ShareType.CHECKOUT;
            int i15 = R$mipmap.share_ic_checkout;
            String string5 = getString(R$string.player_check_out);
            Intrinsics.g(string5, "getString(...)");
            arrayList.add(new jr.a(shareType5, i15, string5));
        }
        if (!(Intrinsics.c(hr.a.f73775a.c(), this.f64761h) || (str = this.f64762i) == null || str.length() == 0)) {
            ShareType shareType6 = ShareType.REPORT;
            int i16 = R$mipmap.share_ic_report;
            String string6 = getString(R$string.player_report);
            Intrinsics.g(string6, "getString(...)");
            arrayList.add(new jr.a(shareType6, i16, string6));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final boolean r0(String[] strArr) {
        return PermissionUtils.s((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    private final void s0(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", str);
        if (str2 != null) {
            String str3 = (String) hashMap.put("fail_msg", str2);
        }
        hashMap.put(v0(), this.f64768o);
        String str4 = this.f64763j;
        if (str4 == null) {
            str4 = "";
        }
        hashMap.put("ops", str4);
        i.f61672a.p("share_panel", hashMap);
    }

    static /* synthetic */ void t0(ShareDialogFragment shareDialogFragment, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "";
        }
        shareDialogFragment.s0(str, str2);
    }

    private final ShareBean u0(ShareType shareType) {
        ShareBean shareBean = new ShareBean();
        shareBean.setShareType(shareType);
        shareBean.setShortUrl(p0());
        shareBean.setDesc(o0());
        return shareBean;
    }

    private final String v0() {
        String str = this.f64771r;
        switch (str.hashCode()) {
            case -1348386821:
                if (!str.equals("UGCVideoDetail")) {
                    return "post_id";
                }
                return "ugc_video_id";
            case 584244349:
                if (!str.equals("subjectdetail")) {
                    return "post_id";
                }
                return "subject_id";
            case 1232204688:
                if (!str.equals("groupdetail")) {
                    return "post_id";
                }
                return "group_id";
            case 2036233184:
                if (!str.equals("usercenter")) {
                    return "post_id";
                }
                return "host_uid";
            case 2092022001:
                str.equals("postdetail");
                return "post_id";
            default:
                return "post_id";
        }
    }

    /* access modifiers changed from: private */
    public final void w0(jr.a aVar) {
        String str;
        String str2;
        if (aVar != null) {
            m mVar = m.f34545a;
            if (!mVar.e() && (aVar.c() == ShareType.DELETE || aVar.c() == ShareType.DOWNLOAD)) {
                hr.a aVar2 = hr.a.f73775a;
                String string = getString(R$string.player_no_network_tip2);
                Intrinsics.g(string, "getString(...)");
                aVar2.f(string);
            } else if (!mVar.e()) {
                A0(u0(aVar.c()));
            } else {
                this.f64756c = System.currentTimeMillis();
                Bundle arguments = getArguments();
                String str3 = "";
                if (arguments == null || (str = arguments.getString("subjectId")) == null) {
                    str = str3;
                }
                this.f64768o = str;
                String c11 = hr.a.f73775a.c();
                if (TextUtils.isEmpty(c11)) {
                    c11 = "0";
                }
                if (aVar.c() == ShareType.TELEGRAM) {
                    str3 = "Telegram";
                } else if (aVar.c() == ShareType.WHATSAPP) {
                    str3 = "WhatsApp";
                }
                String str4 = str3;
                ir.b bVar = this.f64754a;
                if (bVar != null) {
                    ShareType c12 = aVar.c();
                    String n02 = n0();
                    String str5 = this.f64768o;
                    if (c11 == null) {
                        str2 = "0";
                    } else {
                        str2 = c11;
                    }
                    bVar.h(c12, n02, str5, str2, str4);
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x009e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void x0() {
        /*
            r11 = this;
            android.app.Dialog r0 = r11.getDialog()
            if (r0 == 0) goto L_0x00c8
            android.view.Window r0 = r0.getWindow()
            if (r0 != 0) goto L_0x000e
            goto L_0x00c8
        L_0x000e:
            android.view.View r0 = r0.getDecorView()
            if (r0 != 0) goto L_0x0015
            return
        L_0x0015:
            android.view.View r1 = r11.getView()
            if (r1 != 0) goto L_0x001c
            return
        L_0x001c:
            android.content.Context r2 = r11.requireContext()
            java.lang.String r3 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r3)
            int r2 = com.blankj.utilcode.util.d.a()
            boolean r3 = r1 instanceof android.view.ViewGroup
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L_0x0056
            r6 = r1
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r6.setFitsSystemWindows(r5)
            android.graphics.drawable.Drawable r7 = r6.getBackground()
            if (r7 != 0) goto L_0x0056
            int r7 = r6.getChildCount()
            if (r7 <= 0) goto L_0x0046
            android.view.View r7 = r6.getChildAt(r5)
            goto L_0x0047
        L_0x0046:
            r7 = r4
        L_0x0047:
            if (r7 == 0) goto L_0x0053
            android.graphics.drawable.Drawable r7 = r7.getBackground()
            if (r7 == 0) goto L_0x0053
            r6.setBackground(r7)
            goto L_0x0056
        L_0x0053:
            r1.setBackgroundColor(r5)
        L_0x0056:
            kr.k r6 = new kr.k
            r6.<init>(r2, r1)
            androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(r0, r6)
            if (r2 <= 0) goto L_0x00bb
            if (r3 == 0) goto L_0x0078
            r6 = r1
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            int r7 = r6.getChildCount()
            if (r7 <= 0) goto L_0x0078
            android.view.View r6 = r6.getChildAt(r5)
            boolean r7 = r6 instanceof android.view.ViewGroup
            if (r7 == 0) goto L_0x0076
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            goto L_0x007d
        L_0x0076:
            r6 = r4
            goto L_0x007d
        L_0x0078:
            if (r3 == 0) goto L_0x0076
            r6 = r1
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
        L_0x007d:
            if (r6 == 0) goto L_0x009c
            int r7 = r6.getPaddingLeft()
            int r8 = r6.getPaddingTop()
            int r9 = r6.getPaddingRight()
            int r10 = r6.getPaddingBottom()
            if (r10 >= r2) goto L_0x0092
            goto L_0x0093
        L_0x0092:
            r2 = r10
        L_0x0093:
            int r10 = r6.getPaddingBottom()
            if (r10 == r2) goto L_0x009c
            r6.setPadding(r7, r8, r9, r2)
        L_0x009c:
            if (r3 == 0) goto L_0x00bb
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            android.graphics.drawable.Drawable r2 = r1.getBackground()
            if (r2 != 0) goto L_0x00bb
            int r2 = r1.getChildCount()
            if (r2 <= 0) goto L_0x00b0
            android.view.View r4 = r1.getChildAt(r5)
        L_0x00b0:
            if (r4 == 0) goto L_0x00bb
            android.graphics.drawable.Drawable r2 = r4.getBackground()
            if (r2 == 0) goto L_0x00bb
            r1.setBackground(r2)
        L_0x00bb:
            androidx.core.view.ViewCompat.requestApplyInsets(r0)
            kr.l r1 = new kr.l
            r1.<init>(r0)
            r2 = 100
            r0.postDelayed(r1, r2)
        L_0x00c8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.share.share.ShareDialogFragment.x0():void");
    }

    /* JADX WARNING: type inference failed for: r5v2, types: [android.view.View] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final androidx.core.view.WindowInsetsCompat y0(int r4, android.view.View r5, android.view.View r6, androidx.core.view.WindowInsetsCompat r7) {
        /*
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.h(r6, r0)
            java.lang.String r0 = "insets"
            kotlin.jvm.internal.Intrinsics.h(r7, r0)
            int r0 = androidx.core.view.WindowInsetsCompat.Type.navigationBars()
            z0.c r0 = r7.getInsets(r0)
            java.lang.String r1 = "getInsets(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            int r2 = androidx.core.view.WindowInsetsCompat.Type.systemGestures()
            z0.c r2 = r7.getInsets(r2)
            kotlin.jvm.internal.Intrinsics.g(r2, r1)
            int r0 = r0.f21406d
            r1 = 0
            if (r0 <= 0) goto L_0x0029
        L_0x0027:
            r4 = r0
            goto L_0x0032
        L_0x0029:
            int r0 = r2.f21406d
            if (r0 <= 0) goto L_0x002e
            goto L_0x0027
        L_0x002e:
            if (r4 <= 0) goto L_0x0031
            goto L_0x0032
        L_0x0031:
            r4 = r1
        L_0x0032:
            r6.setPadding(r1, r1, r1, r1)
            if (r4 <= 0) goto L_0x0075
            boolean r6 = r5 instanceof android.view.ViewGroup
            r0 = 0
            if (r6 == 0) goto L_0x0051
            r2 = r5
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            int r3 = r2.getChildCount()
            if (r3 <= 0) goto L_0x0051
            android.view.View r5 = r2.getChildAt(r1)
            boolean r6 = r5 instanceof android.view.ViewGroup
            if (r6 == 0) goto L_0x0056
            r0 = r5
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x0056
        L_0x0051:
            if (r6 == 0) goto L_0x0056
            r0 = r5
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
        L_0x0056:
            if (r0 == 0) goto L_0x0075
            int r5 = r0.getPaddingLeft()
            int r6 = r0.getPaddingTop()
            int r1 = r0.getPaddingRight()
            int r2 = r0.getPaddingBottom()
            if (r2 >= r4) goto L_0x006b
            goto L_0x006c
        L_0x006b:
            r4 = r2
        L_0x006c:
            int r2 = r0.getPaddingBottom()
            if (r2 == r4) goto L_0x0075
            r0.setPadding(r5, r6, r1, r4)
        L_0x0075:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.share.share.ShareDialogFragment.y0(int, android.view.View, android.view.View, androidx.core.view.WindowInsetsCompat):androidx.core.view.WindowInsetsCompat");
    }

    /* access modifiers changed from: private */
    public static final void z0(View view) {
        ViewCompat.requestApplyInsets(view);
    }

    public final void G0(a aVar) {
        Intrinsics.h(aVar, "callback");
        this.f64765l = aVar;
    }

    public final void K0(Context context, String str) {
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
                try {
                    FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                    Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                    L0(supportFragmentManager, str);
                } catch (IllegalStateException e11) {
                    e11.printStackTrace();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.shareDialogTheme);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.share_dialog_animations);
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

    public void onDestroy() {
        super.onDestroy();
    }

    public void onPause() {
        super.onPause();
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && logViewConfig.d()) {
            i.f61672a.B(logViewConfig);
        }
    }

    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        Intrinsics.h(strArr, "permissions");
        Intrinsics.h(iArr, "grantResults");
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 != 11) {
            return;
        }
        if (o.f75602a.k(iArr)) {
            jr.a aVar = this.f64767n;
            if (aVar != null) {
                w0(aVar);
                return;
            }
            return;
        }
        M0();
    }

    public void onResume() {
        super.onResume();
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.o(SystemClock.elapsedRealtime());
            if (logViewConfig.c()) {
                i.f61672a.C(logViewConfig);
            }
        }
    }

    public void onStart() {
        Dialog dialog;
        Window window;
        super.onStart();
        if (Build.VERSION.SDK_INT >= 35 && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            WindowCompat.setDecorFitsSystemWindows(window, false);
            window.setNavigationBarColor(0);
            window.setStatusBarColor(0);
            window.getDecorView().post(new kr.i(this));
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        boolean z10;
        boolean z11;
        boolean z12;
        String str;
        Serializable serializable;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("subject_delete")) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f64757d = z10;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || !arguments2.getBoolean("subject_download")) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.f64758e = z11;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || !arguments3.getBoolean("subject_checkout")) {
            z12 = false;
        } else {
            z12 = true;
        }
        this.f64759f = z12;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (str = arguments4.getString("subjectId")) == null) {
            str = "";
        }
        this.f64768o = str;
        Bundle arguments5 = getArguments();
        String str8 = null;
        if (arguments5 != null) {
            serializable = arguments5.getSerializable("postType");
        } else {
            serializable = null;
        }
        this.f64760g = (PostType) serializable;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            str2 = arguments6.getString("share_title");
        } else {
            str2 = null;
        }
        this.f64769p = String.valueOf(str2);
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            str3 = arguments7.getString("share_score");
        } else {
            str3 = null;
        }
        this.f64770q = String.valueOf(str3);
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            str4 = arguments8.getString(EventConstants.KEY_SOURCE);
        } else {
            str4 = null;
        }
        this.f64771r = String.valueOf(str4);
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            str5 = arguments9.getString("author_id");
        } else {
            str5 = null;
        }
        this.f64761h = str5;
        Bundle arguments10 = getArguments();
        if (arguments10 != null) {
            str6 = arguments10.getString("report_type");
        } else {
            str6 = null;
        }
        this.f64762i = str6;
        Bundle arguments11 = getArguments();
        if (arguments11 != null) {
            str7 = arguments11.getString("ops");
        } else {
            str7 = null;
        }
        this.f64763j = str7;
        Bundle arguments12 = getArguments();
        if (arguments12 != null) {
            str8 = arguments12.getString("download_name");
        }
        this.f64764k = str8;
        B0(view);
        initViewModel();
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (logViewConfig2 != null) {
            logViewConfig2.l(false);
        }
    }
}
