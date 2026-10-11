package com.transsnet.downloader.fragment;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.n;
import com.blankj.utilcode.util.y;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.R$string;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.util.DocumentsUtils;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import f.h;
import f.j;
import g4.a;
import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import my.b;
import my.f;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0005J\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0005J!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0004¢\u0006\u0004\b \u0010\u0005R\"\u0010'\u001a\n \"*\u0004\u0018\u00010!0!8\u0004X\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00102\u001a\u00020\u001b8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u00104R\"\u00108\u001a\u00020\u001b8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b5\u00101\u001a\u0004\b6\u0010\u001f\"\u0004\b7\u00104R\u0016\u0010:\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010$R\u0016\u0010<\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00101R\u0016\u0010>\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00101R\u001b\u0010D\u001a\u00020?8DX\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR$\u0010L\u001a\u0004\u0018\u00010E8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR4\u0010S\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020! \"*\n\u0012\u0004\u0012\u00020!\u0018\u00010N0N0M8\u0004X\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\"\u0010V\u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010T0T0M8\u0002X\u0004¢\u0006\u0006\n\u0004\bU\u0010P¨\u0006W"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadReDetectorBaseFragment;", "Lg4/a;", "T", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "<init>", "()V", "", "v0", "x0", "w0", "y0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m0", "", "q0", "()I", "o0", "", "downloadSze", "", "u0", "(J)Z", "G0", "()Z", "F0", "", "kotlin.jvm.PlatformType", "a", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;", "b", "Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;", "s0", "()Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;", "E0", "(Lcom/transsnet/downloader/viewmodel/DownloadResourcesDetectorViewModel;)V", "viewModel", "c", "Z", "isRequestPermissionSetting", "D0", "(Z)V", "d", "t0", "C0", "isRequestPermissionFirst", "e", "curSDRootPath", "f", "isDocumentTreePermissionChecked", "g", "isDocumentTreePermissionGranted", "Lcom/transsnet/downloader/manager/g;", "h", "Lkotlin/Lazy;", "p0", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "Lmy/b;", "i", "Lmy/b;", "getCurPathInfo", "()Lmy/b;", "B0", "(Lmy/b;)V", "curPathInfo", "Landroidx/activity/result/b;", "", "j", "Landroidx/activity/result/b;", "r0", "()Landroidx/activity/result/b;", "requestStoragePermission", "Landroid/content/Intent;", "k", "permissionDocumentBeforeQ", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class DownloadReDetectorBaseFragment<T extends a> extends PageStatusFragment<T> {

    /* renamed from: a  reason: collision with root package name */
    private final String f70956a = getClass().getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private DownloadResourcesDetectorViewModel f70957b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f70958c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f70959d = true;

    /* renamed from: e  reason: collision with root package name */
    private String f70960e = "";

    /* renamed from: f  reason: collision with root package name */
    private boolean f70961f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f70962g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f70963h = LazyKt.b(new r1());

    /* renamed from: i  reason: collision with root package name */
    private b f70964i;

    /* renamed from: j  reason: collision with root package name */
    private final androidx.activity.result.b f70965j;

    /* renamed from: k  reason: collision with root package name */
    private final androidx.activity.result.b f70966k;

    public DownloadReDetectorBaseFragment() {
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new h(), new s1(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f70965j = registerForActivityResult;
        androidx.activity.result.b registerForActivityResult2 = registerForActivityResult(new j(), new t1(this));
        Intrinsics.g(registerForActivityResult2, "registerForActivityResult(...)");
        this.f70966k = registerForActivityResult2;
    }

    /* access modifiers changed from: private */
    public static final void A0(DownloadReDetectorBaseFragment downloadReDetectorBaseFragment, Map map) {
        Intrinsics.h(map, "permissions");
        boolean z10 = true;
        for (Map.Entry entry : map.entrySet()) {
            a.C0299a aVar = lg.a.f27369a;
            String str = downloadReDetectorBaseFragment.f70956a;
            Intrinsics.g(str, "TAG");
            Object value = entry.getValue();
            a.C0299a.f(aVar, str, "registerForActivityResult Granted = " + value, false, 4, (Object) null);
            if (!((Boolean) entry.getValue()).booleanValue()) {
                z10 = false;
            }
        }
        if (z10) {
            a.C0299a aVar2 = lg.a.f27369a;
            String str2 = downloadReDetectorBaseFragment.f70956a;
            Intrinsics.g(str2, "TAG");
            a.C0299a.f(aVar2, str2, "授权成功", false, 4, (Object) null);
            downloadReDetectorBaseFragment.x0();
            return;
        }
        a.C0299a aVar3 = lg.a.f27369a;
        String str3 = downloadReDetectorBaseFragment.f70956a;
        Intrinsics.g(str3, "TAG");
        a.C0299a.f(aVar3, str3, "授权失败", false, 4, (Object) null);
        downloadReDetectorBaseFragment.w0();
    }

    /* access modifiers changed from: private */
    public static final g n0() {
        return p.f71502a.a(Utils.a());
    }

    /* access modifiers changed from: private */
    public static final void z0(DownloadReDetectorBaseFragment downloadReDetectorBaseFragment, ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            if (activityResult.getData() != null) {
                Intent data = activityResult.getData();
                Intrinsics.e(data);
                if (data.getData() != null) {
                    a.C0299a aVar = lg.a.f27369a;
                    String str = downloadReDetectorBaseFragment.f70956a;
                    Intrinsics.g(str, "TAG");
                    Intent data2 = activityResult.getData();
                    Intrinsics.e(data2);
                    Uri data3 = data2.getData();
                    a.C0299a.f(aVar, str, "onStoragePermissionGranted------- uri = " + data3, false, 4, (Object) null);
                    DocumentsUtils documentsUtils = DocumentsUtils.f71871a;
                    Application a11 = Utils.a();
                    String str2 = downloadReDetectorBaseFragment.f70960e;
                    Intent data4 = activityResult.getData();
                    Intrinsics.e(data4);
                    Uri data5 = data4.getData();
                    Intrinsics.e(data5);
                    documentsUtils.m(a11, str2, data5);
                    FragmentActivity requireActivity = downloadReDetectorBaseFragment.requireActivity();
                    String packageName = downloadReDetectorBaseFragment.requireActivity().getPackageName();
                    Intent data6 = activityResult.getData();
                    Intrinsics.e(data6);
                    Uri data7 = data6.getData();
                    Intrinsics.e(data7);
                    requireActivity.grantUriPermission(packageName, data7, 3);
                    ContentResolver contentResolver = downloadReDetectorBaseFragment.requireActivity().getContentResolver();
                    Intent data8 = activityResult.getData();
                    Intrinsics.e(data8);
                    Uri data9 = data8.getData();
                    Intrinsics.e(data9);
                    contentResolver.takePersistableUriPermission(data9, 3);
                    downloadReDetectorBaseFragment.f70962g = true;
                    downloadReDetectorBaseFragment.v0();
                    return;
                }
            }
            downloadReDetectorBaseFragment.f70962g = false;
        }
    }

    /* access modifiers changed from: protected */
    public final void B0(b bVar) {
        this.f70964i = bVar;
    }

    /* access modifiers changed from: protected */
    public final void C0(boolean z10) {
        this.f70959d = z10;
    }

    /* access modifiers changed from: protected */
    public final void D0(boolean z10) {
        this.f70958c = z10;
    }

    /* access modifiers changed from: protected */
    public final void E0(DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel) {
        this.f70957b = downloadResourcesDetectorViewModel;
    }

    /* access modifiers changed from: protected */
    public final void F0() {
        try {
            Intent intent = null;
            if (Build.VERSION.SDK_INT >= 24) {
                FragmentActivity activity = getActivity();
                Intrinsics.e(activity);
                StorageVolume a11 = ((StorageManager) activity.getSystemService(StorageManager.class)).getStorageVolume(new File(this.f70960e));
                if (a11 != null) {
                    intent = a11.createAccessIntent((String) null);
                }
            }
            if (intent == null) {
                intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
            }
            this.f70966k.a(intent);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* access modifiers changed from: protected */
    public final boolean G0() {
        int i11 = Build.VERSION.SDK_INT;
        if (this.f70961f) {
            return !this.f70962g;
        }
        this.f70961f = true;
        if (i11 <= 28) {
            String str = "";
            for (f fVar : DownloadSDCardUtil.f2278a.b()) {
                if (fVar.c()) {
                    str = fVar.b();
                    this.f70960e = str;
                }
            }
            a.C0299a aVar = lg.a.f27369a;
            String str2 = this.f70956a;
            Intrinsics.g(str2, "TAG");
            a.C0299a.f(aVar, str2, "onStoragePermissionGranted，1  sdRootPath = " + str, false, 4, (Object) null);
            if (str.length() > 0) {
                DocumentsUtils documentsUtils = DocumentsUtils.f71871a;
                Application a11 = Utils.a();
                Intrinsics.g(a11, "getApp(...)");
                boolean d11 = documentsUtils.d(a11, str);
                String str3 = this.f70956a;
                Intrinsics.g(str3, "TAG");
                a.C0299a.f(aVar, str3, " check other permission, showOpenDocumentTree = " + d11, false, 4, (Object) null);
                if (d11) {
                    this.f70962g = false;
                    return true;
                }
            }
        }
        this.f70962g = true;
        return false;
    }

    /* access modifiers changed from: protected */
    public final String getTAG() {
        return this.f70956a;
    }

    public void m0() {
        DownloadReDetectorMainDialog downloadReDetectorMainDialog;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof DownloadReDetectorMainDialog) {
            downloadReDetectorMainDialog = (DownloadReDetectorMainDialog) parentFragment;
        } else {
            downloadReDetectorMainDialog = null;
        }
        if (downloadReDetectorMainDialog != null) {
            downloadReDetectorMainDialog.dismissAllowingStateLoss();
        }
    }

    public int o0() {
        int i11;
        int i12 = getResources().getDisplayMetrics().heightPixels;
        int i13 = Build.VERSION.SDK_INT;
        int i14 = 0;
        if (i13 >= 35) {
            i11 = d.c();
        } else {
            i11 = 0;
        }
        if (i13 >= 35) {
            i14 = d.a();
        }
        return ((i12 - i11) - i14) - ((y.e() * 9) / 16);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f70959d = com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("download_root_path_permission_first", true);
    }

    public void onStart() {
        super.onStart();
        if (this.f70958c) {
            this.f70958c = false;
            y0();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        DownloadReDetectorMainDialog downloadReDetectorMainDialog;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof DownloadReDetectorMainDialog) {
            downloadReDetectorMainDialog = (DownloadReDetectorMainDialog) parentFragment;
        } else {
            downloadReDetectorMainDialog = null;
        }
        if (downloadReDetectorMainDialog != null) {
            this.f70957b = (DownloadResourcesDetectorViewModel) new v0((y0) downloadReDetectorMainDialog).a(DownloadResourcesDetectorViewModel.class);
        }
        super.onViewCreated(view, bundle);
    }

    /* access modifiers changed from: protected */
    public final g p0() {
        return (g) this.f70963h.getValue();
    }

    public int q0() {
        return o0() - a0.a(116.0f);
    }

    /* access modifiers changed from: protected */
    public final androidx.activity.result.b r0() {
        return this.f70965j;
    }

    /* access modifiers changed from: protected */
    public final DownloadResourcesDetectorViewModel s0() {
        return this.f70957b;
    }

    /* access modifiers changed from: protected */
    public final boolean t0() {
        return this.f70959d;
    }

    public boolean u0(long j11) {
        long j12;
        long j13;
        b bVar = this.f70964i;
        if (bVar == null) {
            DownloadEsHelper.a aVar = DownloadEsHelper.f2194m;
            aVar.a().i();
            String t11 = aVar.a().t();
            if (t11.length() == 0) {
                return false;
            }
            try {
                j12 = n.j(t11);
            } catch (Throwable unused) {
                return false;
            }
        } else {
            Intrinsics.e(bVar);
            j12 = bVar.a();
        }
        Long y10 = p0().y();
        if (y10 != null) {
            j13 = y10.longValue();
        } else {
            j13 = 0;
        }
        if (j11 + j13 < j12) {
            return false;
        }
        uh.b.f35468a.d(R$string.insufficient_storage_available);
        lg.a.f27369a.o("--- 可用存储空间不足，释放空间并重试 ---", true);
        return true;
    }

    public void v0() {
    }

    public void w0() {
    }

    public void x0() {
    }

    public void y0() {
    }
}
