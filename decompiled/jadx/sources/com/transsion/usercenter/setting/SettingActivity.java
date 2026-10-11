package com.transsion.usercenter.setting;

import ak.g;
import ak.x;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ck.h;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.hisavana.sdk.data.bean.response.ccofig.ClientABTestDTOKt;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.util.networkinfo.NetworkType;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$string;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.laboratory.LaboratoryActivity;
import com.transsion.usercenter.profile.ProfileViewModel;
import com.transsion.usercenter.profile.bean.FissionState;
import com.transsion.usercenter.profile.bean.ProfileInfo;
import com.transsion.usercenter.setting.adapter.d;
import com.transsion.usercenter.setting.bean.UserSettingType;
import com.transsion.usercenter.setting.dialog.LocaleLanguageListDialog;
import com.transsion.usercenterapi.UpdateResultEvent;
import com.transsion.web.api.WebPageIdentity;
import com.transsnet.downloader.dialog.DownloadConfirmDialog;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import fw.h1;
import hj.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import nh.m;
import org.mvel2.ast.ASTNode;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001CB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010)H\u0014¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0006¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020.H\u0016¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\u0006H\u0014¢\u0006\u0004\b2\u0010\u0005J\u0017\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u0014H\u0016¢\u0006\u0004\b4\u0010\u0017J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0005J\u000f\u00106\u001a\u00020\u0002H\u0016¢\u0006\u0004\b6\u00107J)\u0010=\u001a\u00020\u00062\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\b\u0010<\u001a\u0004\u0018\u00010;H\u0014¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\rH\u0016¢\u0006\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001b0J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010T\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001b\u0010Z\u001a\u00020U8BX\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0016\u0010\\\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010SR\u0016\u0010^\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010SR\u001d\u0010c\u001a\u0004\u0018\u00010_8BX\u0002¢\u0006\f\n\u0004\b`\u0010W\u001a\u0004\ba\u0010bR\u001b\u0010g\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\bd\u0010W\u001a\u0004\be\u0010fR\u001b\u0010j\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\bh\u0010W\u001a\u0004\bi\u0010fR\u001b\u0010m\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\bk\u0010W\u001a\u0004\bl\u0010fR\u001b\u0010r\u001a\u00020n8BX\u0002¢\u0006\f\n\u0004\bo\u0010W\u001a\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010SR\u001b\u0010w\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\bu\u0010W\u001a\u0004\bv\u0010fR\u0014\u0010z\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u001b\u0010}\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b{\u0010W\u001a\u0004\b|\u0010fR\u001c\u0010\u0001\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b~\u0010W\u001a\u0004\b\u0010fR\u001e\u0010\u0001\u001a\u00020\u001b8BX\u0002¢\u0006\u000e\n\u0005\b\u0001\u0010W\u001a\u0005\b\u0001\u0010f¨\u0006\u0001"}, d2 = {"Lcom/transsion/usercenter/setting/SettingActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/h1;", "Ldz/a;", "<init>", "()V", "", "h1", "b1", "C0", "initData", "", "size", "", "N0", "(J)Ljava/lang/String;", "r1", "q1", "showLoading", "H0", "Lcom/transsnet/loginapi/bean/UserInfo;", "userInfo", "B0", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "a1", "E0", "A0", "Lvw/b;", "item", "t1", "(Lvw/b;)V", "Z0", "D0", "d1", "G0", "X0", "W0", "c1", "Lkotlinx/coroutines/t1;", "F0", "()Lkotlinx/coroutines/t1;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initView", "", "isStatusDark", "()Z", "isTranslucent", "onDestroy", "user", "onLogin", "onLogout", "V0", "()Lfw/h1;", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "getPageName", "()Ljava/lang/String;", "Lcom/transsion/usercenter/setting/adapter/d;", "a", "Lcom/transsion/usercenter/setting/adapter/d;", "mAdapter", "Lcom/transsion/usercenter/setting/b0;", "b", "Lcom/transsion/usercenter/setting/b0;", "mUserSettingViewModel", "", "c", "Ljava/util/List;", "mDataList", "Lck/h;", "d", "Lck/h;", "mBaseLoadingDialog", "e", "Z", "darkModeFollowSys", "Lcom/transsion/usercenter/profile/ProfileViewModel;", "f", "Lkotlin/Lazy;", "R0", "()Lcom/transsion/usercenter/profile/ProfileViewModel;", "mProfileViewModel", "g", "isRequestBatteryPermission", "h", "isOpenPip", "Lcom/transsnet/loginapi/ILoginApi;", "i", "P0", "()Lcom/transsnet/loginapi/ILoginApi;", "loginApi", "j", "Q0", "()Lvw/b;", "logoutEntity", "k", "U0", "userAgreement", "l", "M0", "fissionStateEntity", "Lcom/transsnet/downloader/dialog/DownloadConfirmDialog;", "m", "S0", "()Lcom/transsnet/downloader/dialog/DownloadConfirmDialog;", "mUserSettingLogoutDialog", "n", "haveBatteryPermission", "o", "L0", "familyModeItem", "p", "Lvw/b;", "downItem", "q", "K0", "autoplayItem", "r", "T0", "pipItem", "s", "O0", "idleDataShareItem", "t", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SettingActivity extends BaseActivity<h1> implements dz.a {

    /* renamed from: t  reason: collision with root package name */
    public static final a f69445t = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private d f69446a;

    /* renamed from: b  reason: collision with root package name */
    private b0 f69447b;

    /* renamed from: c  reason: collision with root package name */
    private List f69448c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private h f69449d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f69450e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f69451f = new ViewModelLazy(Reflection.b(ProfileViewModel.class), new SettingActivity$special$$inlined$viewModels$default$2(this), new SettingActivity$special$$inlined$viewModels$default$1(this), new SettingActivity$special$$inlined$viewModels$default$3((Function0) null, this));

    /* renamed from: g  reason: collision with root package name */
    private boolean f69452g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f69453h = true;

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f69454i = LazyKt.b(new e());

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f69455j = LazyKt.b(new m());

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f69456k = LazyKt.b(new n());

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f69457l = LazyKt.b(new o());

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f69458m = LazyKt.b(new p(this));

    /* renamed from: n  reason: collision with root package name */
    private boolean f69459n;

    /* renamed from: o  reason: collision with root package name */
    private final Lazy f69460o = LazyKt.b(new q(this));

    /* renamed from: p  reason: collision with root package name */
    private final vw.b f69461p = new vw.b(R$string.download_in_background, UserSettingType.DOWNLOAD_SWITCH, (String) null, Integer.valueOf(R$color.white_6), 3, (String) null, false, false, false, false, 996, (DefaultConstructorMarker) null);

    /* renamed from: q  reason: collision with root package name */
    private final Lazy f69462q = LazyKt.b(new r(this));

    /* renamed from: r  reason: collision with root package name */
    private final Lazy f69463r = LazyKt.b(new s(this));

    /* renamed from: s  reason: collision with root package name */
    private final Lazy f69464s = LazyKt.b(new t());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context, FissionState fissionState) {
            Intrinsics.h(context, "context");
            Intent intent = new Intent(context, SettingActivity.class);
            intent.setFlags(ASTNode.DEOP);
            intent.putExtra("fissionState", fissionState);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f69465a;

        /* JADX WARNING: Can't wrap try/catch for region: R(32:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|(2:29|30)|31|33) */
        /* JADX WARNING: Can't wrap try/catch for region: R(33:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|33) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0050 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0064 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0082 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x008c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.transsion.usercenter.setting.bean.UserSettingType[] r0 = com.transsion.usercenter.setting.bean.UserSettingType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.UPDATE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.ABOUT_US     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.PRIVACY_POLICY     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.USER_AGREEMENT     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.LOGOUT     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.LANGUAGE     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.INVITATION     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.DEBUG     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x005a }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.FAMILY_MODE     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.DOWNLOAD_SWITCH     // Catch:{ NoSuchFieldError -> 0x006e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.PIP_SWITCH     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.AUTOPLAY     // Catch:{ NoSuchFieldError -> 0x0082 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0082 }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0082 }
            L_0x0082:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.WATCH_OPTION     // Catch:{ NoSuchFieldError -> 0x008c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008c }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008c }
            L_0x008c:
                com.transsion.usercenter.setting.bean.UserSettingType r1 = com.transsion.usercenter.setting.bean.UserSettingType.PRIVACY_DATA_SETTING     // Catch:{ NoSuchFieldError -> 0x0096 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0096 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0096 }
            L_0x0096:
                f69465a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.setting.SettingActivity.b.<clinit>():void");
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69466a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69466a = function1;
        }

        public final Function a() {
            return this.f69466a;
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
            this.f69466a.invoke(obj);
        }
    }

    private final void A0() {
        if (this.f69452g) {
            this.f69452g = false;
            boolean j11 = com.transsnet.downloader.util.d.f71896a.j(this);
            this.f69459n = j11;
            this.f69461p.p(j11);
            t1(this.f69461p);
            uy.a aVar = new uy.a();
            String name = uy.a.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
        }
    }

    private final void B0(UserInfo userInfo) {
        String str;
        ProfileViewModel R0 = R0();
        if (userInfo != null) {
            str = userInfo.getUserId();
        } else {
            str = null;
        }
        R0.k(str);
    }

    private final void C0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new SettingActivity$checkUpdateByUser$1(this, (Continuation<? super SettingActivity$checkUpdateByUser$1>) null), 3, (Object) null);
    }

    private final void D0() {
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        boolean z10 = !bVar.b().getBoolean("k_UGC_VIDEO_AUTO_PLAY", false);
        K0().p(z10);
        bVar.b().putBoolean("k_UGC_VIDEO_AUTO_PLAY", z10);
        t1(K0());
    }

    private final void E0() {
        this.f69452g = true;
        if (this.f69459n) {
            com.transsnet.downloader.util.d.f71896a.k(this);
            return;
        }
        com.transsnet.downloader.util.d.m(com.transsnet.downloader.util.d.f71896a, this, getPageName(), (Function0) null, 4, (Object) null);
    }

    private final t1 F0() {
        return k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new SettingActivity$clickFamilyMode$1(this, (Continuation<? super SettingActivity$clickFamilyMode$1>) null), 3, (Object) null);
    }

    private final void G0() {
        this.f69453h = !this.f69453h;
        T0().p(this.f69453h);
        com.transsion.baselib.report.launch.b.f1681a.b().putBoolean("k_pip_enable", this.f69453h);
        t1(T0());
    }

    /* access modifiers changed from: private */
    public final void H0() {
        h hVar;
        try {
            h hVar2 = this.f69449d;
            if (hVar2 != null && hVar2.isShowing() && (hVar = this.f69449d) != null) {
                hVar.dismiss();
            }
        } catch (Exception e11) {
            String message = e11.getMessage();
            Log.e("error", "e " + message);
        }
    }

    /* access modifiers changed from: private */
    public static final vw.b I0(SettingActivity settingActivity) {
        return new vw.b(R$string.family_mode, UserSettingType.FAMILY_MODE, settingActivity.getString(R$string.family_mode_tips), Integer.valueOf(R$color.white_6), 3, (String) null, false, false, false, false, 992, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final vw.b J0() {
        return new vw.b(com.transsion.usercenter.R$string.user_setting_invitation_code, UserSettingType.INVITATION, (String) null, Integer.valueOf(R$color.white_6), 0, (String) null, false, false, false, false, 1012, (DefaultConstructorMarker) null);
    }

    private final vw.b K0() {
        return (vw.b) this.f69462q.getValue();
    }

    /* access modifiers changed from: private */
    public final vw.b L0() {
        return (vw.b) this.f69460o.getValue();
    }

    private final vw.b M0() {
        return (vw.b) this.f69457l.getValue();
    }

    private final String N0(long j11) {
        double d11 = ((double) j11) / 1024.0d;
        if (d11 < 0.0d) {
            d11 = 0.0d;
        }
        String[] strArr = {" KB", " MB", " GB"};
        int i11 = 0;
        while (i11 < 3) {
            String str = strArr[i11];
            if (d11 >= 1024.0d) {
                d11 /= 1024.0d;
                i11++;
            } else {
                return MathKt.c(d11) + str;
            }
        }
        return MathKt.c(d11) + " GB";
    }

    private final vw.b O0() {
        return (vw.b) this.f69464s.getValue();
    }

    private final ILoginApi P0() {
        return (ILoginApi) this.f69454i.getValue();
    }

    private final vw.b Q0() {
        return (vw.b) this.f69455j.getValue();
    }

    private final ProfileViewModel R0() {
        return (ProfileViewModel) this.f69451f.getValue();
    }

    private final DownloadConfirmDialog S0() {
        return (DownloadConfirmDialog) this.f69458m.getValue();
    }

    private final vw.b T0() {
        return (vw.b) this.f69463r.getValue();
    }

    private final vw.b U0() {
        return (vw.b) this.f69456k.getValue();
    }

    private final void W0() {
        Navigator.x(TheRouter.c("/profile/setting_privacy_data"), this, (bg.c) null, 2, (Object) null);
    }

    private final void X0() {
        Navigator.x(TheRouter.c("/profile/watch_option"), this, (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final vw.b Y0() {
        return new vw.b(com.transsion.usercenter.R$string.privacy_settings, UserSettingType.PRIVACY_DATA_SETTING, (String) null, Integer.valueOf(R$drawable.bg_radius_bottom_6_color_white_6p), 0, (String) null, false, false, false, false, 1012, (DefaultConstructorMarker) null);
    }

    private final void Z0() {
        K0().p(com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_UGC_VIDEO_AUTO_PLAY", false));
    }

    private final void a1() {
        boolean j11 = com.transsnet.downloader.util.d.f71896a.j(this);
        this.f69459n = j11;
        this.f69461p.p(j11);
    }

    private final void b1() {
        String str;
        UserInfo i11;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(com.blankj.utilcode.util.c.h() + "-" + com.blankj.utilcode.util.c.f());
        ILoginApi P0 = P0();
        String str2 = null;
        if (P0 == null || (i11 = P0.i()) == null) {
            str = null;
        } else {
            str = i11.getUserId();
        }
        sb2.append(" | " + str);
        sb2.append(" | " + Build.VERSION.RELEASE);
        sb2.append(" | " + Build.MODEL);
        NetworkType c11 = m.f34545a.c();
        if (c11 != null) {
            str2 = c11.name();
        }
        sb2.append(" | " + str2);
        com.transsion.transfer.wifi.util.c cVar = com.transsion.transfer.wifi.util.c.f68099a;
        sb2.append(" | " + cVar.c(this));
        sb2.append(" | " + cVar.b());
        ((h1) getMViewBinding()).f73301c.setText(sb2.toString());
    }

    private final void c1() {
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        boolean z10 = bVar.b().getBoolean("k_is_family_mode_badge", true);
        L0().o(z10);
        if (z10) {
            bVar.b().putBoolean("k_is_family_mode_badge", false);
            cx.b bVar2 = new cx.b();
            String name = cx.b.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, bVar2, 0);
        }
        L0().p(bVar.b().getBoolean("k_is_family_mode", false));
        i.f61672a.D(getPageName(), MapsKt.f(TuplesKt.a("opt_type", "family_mode_switch")));
    }

    private final void d1() {
        this.f69453h = com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_pip_enable", true);
        T0().p(this.f69453h);
    }

    /* access modifiers changed from: private */
    public static final void e1(SettingActivity settingActivity, View view) {
        ILoginApi P0 = settingActivity.P0();
        if (P0 != null) {
            P0.j(settingActivity);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit f1(SettingActivity settingActivity, UpdateResultEvent updateResultEvent) {
        Object obj;
        Intrinsics.h(updateResultEvent, "it");
        if (updateResultEvent.getHasUpdate()) {
            Iterator it = settingActivity.f69448c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((vw.b) obj).j() == UserSettingType.UPDATE) {
                    break;
                }
            }
            vw.b bVar = (vw.b) obj;
            if (bVar != null) {
                bVar.q(settingActivity.getString(com.transsion.usercenter.R$string.text_diff_new_version_ready));
            }
            d dVar = settingActivity.f69446a;
            if (dVar != null) {
                dVar.notifyItemChanged(0);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void g1(SettingActivity settingActivity, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        int i12;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof vw.b) {
            UserSettingType j11 = ((vw.b) item).j();
            if (j11 == null) {
                i12 = -1;
            } else {
                i12 = b.f69465a[j11.ordinal()];
            }
            switch (i12) {
                case 1:
                    if (!m.f34545a.e()) {
                        uh.b.f35468a.d(com.transsion.usercenter.R$string.base_net_err);
                        return;
                    }
                    settingActivity.showLoading();
                    settingActivity.C0();
                    return;
                case 2:
                    settingActivity.startActivity(new Intent(settingActivity, SettingAboutUsActivity.class));
                    return;
                case 3:
                    Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", "https://h5-static.aoneroom.com/spa/html/moviebox-privacy-policy.html"), settingActivity, (bg.c) null, 2, (Object) null);
                    return;
                case 4:
                    Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", "https://h5-static.aoneroom.com/spa/html/moviebox-terms-of-use.html"), settingActivity, (bg.c) null, 2, (Object) null);
                    return;
                case 5:
                    settingActivity.r1();
                    return;
                case 6:
                    settingActivity.q1();
                    return;
                case 7:
                    Navigator.w(TheRouter.c("/fission/invitation_code").K("url", "https://h5-static.aoneroom.com/spa/html/moviebox-privacy-policy.html"), settingActivity, 4097, (bg.c) null, 4, (Object) null);
                    return;
                case 8:
                    settingActivity.startActivity(new Intent(settingActivity, LaboratoryActivity.class));
                    return;
                case 9:
                    Navigator.x(TheRouter.c("/profile/setting_notice"), settingActivity, (bg.c) null, 2, (Object) null);
                    return;
                case 10:
                    settingActivity.F0();
                    return;
                case 11:
                    settingActivity.E0();
                    return;
                case 12:
                    settingActivity.G0();
                    return;
                case 13:
                    settingActivity.D0();
                    return;
                case 14:
                    settingActivity.X0();
                    return;
                case 15:
                    settingActivity.W0();
                    return;
                default:
                    return;
            }
        }
    }

    private final void h1() {
        b0 b0Var = (b0) new v0((y0) this).a(b0.class);
        b0Var.f().j(this, new c(new u(this)));
        b0Var.g().j(this, new c(new f(this)));
        b0Var.h().j(this, new c(new g()));
        this.f69447b = b0Var;
        R0().p().j(this, new c(new h(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit i1(SettingActivity settingActivity, Long l11) {
        vw.b bVar = (vw.b) settingActivity.f69448c.get(1);
        Intrinsics.e(l11);
        bVar.m(settingActivity.N0(l11.longValue()));
        bVar.n(false);
        d dVar = settingActivity.f69446a;
        if (dVar != null) {
            dVar.notifyItemChanged(1);
        }
        return Unit.f74408a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x017b, code lost:
        if (r1.a() == true) goto L_0x017f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void initData() {
        /*
            r17 = this;
            r0 = r17
            java.util.List r1 = r0.f69448c
            vw.b r15 = new vw.b
            int r3 = com.transsion.usercenter.R$string.user_setting_title_app
            r13 = 1006(0x3ee, float:1.41E-42)
            r14 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 2
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r2 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1.add(r15)
            java.util.List r1 = r0.f69448c
            int r3 = com.transsion.usercenter.R$string.notifications
            com.transsion.usercenter.setting.bean.UserSettingType r4 = com.transsion.usercenter.setting.bean.UserSettingType.NOTIFICATION
            int r2 = com.transsion.baseui.R$drawable.bg_radius_top_6_color_white_6p
            vw.b r15 = new vw.b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            r13 = 756(0x2f4, float:1.06E-42)
            r7 = 0
            r2 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1.add(r15)
            java.util.List r1 = r0.f69448c
            vw.b r15 = new vw.b
            int r3 = com.transsion.usercenter.R$string.language
            com.transsion.usercenter.setting.bean.UserSettingType r4 = com.transsion.usercenter.setting.bean.UserSettingType.LANGUAGE
            int r2 = com.tn.lib.widget.R$color.white_6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            r13 = 1012(0x3f4, float:1.418E-42)
            r2 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1.add(r15)
            ak.g r1 = ak.g.f50097a
            boolean r2 = r1.b()
            if (r2 == 0) goto L_0x005b
            java.util.List r2 = r0.f69448c
            vw.b r3 = r17.K0()
            r2.add(r3)
        L_0x005b:
            boolean r1 = r1.b()
            if (r1 != 0) goto L_0x0096
            java.util.List r1 = r0.f69448c
            int r3 = com.transsion.baseui.R$string.watch_options
            com.transsion.usercenter.setting.bean.UserSettingType r4 = com.transsion.usercenter.setting.bean.UserSettingType.WATCH_OPTION
            ak.t r2 = ak.t.f50110a
            boolean r2 = r2.b()
            if (r2 == 0) goto L_0x0077
            int r2 = com.transsion.baseui.R$string.streaming_txt
            java.lang.String r2 = r0.getString(r2)
        L_0x0075:
            r8 = r2
            goto L_0x007e
        L_0x0077:
            int r2 = com.transsion.usercenter.R$string.feedback_download
            java.lang.String r2 = r0.getString(r2)
            goto L_0x0075
        L_0x007e:
            int r2 = com.tn.lib.widget.R$color.white_6
            vw.b r15 = new vw.b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            r13 = 980(0x3d4, float:1.373E-42)
            r14 = 0
            r5 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r2 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1.add(r15)
        L_0x0096:
            java.util.List r1 = r0.f69448c
            vw.b r2 = r17.L0()
            r1.add(r2)
            java.util.List r1 = r0.f69448c
            vw.b r2 = r0.f69461p
            r1.add(r2)
            java.util.List r1 = r0.f69448c
            vw.b r2 = r17.T0()
            r1.add(r2)
            java.util.List r1 = r0.f69448c
            vw.b r2 = r17.O0()
            r1.add(r2)
            java.util.List r1 = r0.f69448c
            vw.b r15 = new vw.b
            int r3 = com.transsion.usercenter.R$string.user_setting_title_more
            r13 = 1006(0x3ee, float:1.41E-42)
            r14 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 2
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r2 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1.add(r15)
            java.util.List r1 = r0.f69448c
            int r3 = com.transsion.usercenter.R$string.user_setting_update
            com.transsion.usercenter.setting.bean.UserSettingType r4 = com.transsion.usercenter.setting.bean.UserSettingType.UPDATE
            com.transsion.version.update.UpdateManager$a r2 = com.transsion.version.update.UpdateManager.f69625f
            com.transsion.version.update.UpdateManager r2 = r2.a()
            boolean r2 = r2.g()
            if (r2 == 0) goto L_0x00eb
            int r2 = com.transsion.usercenter.R$string.text_diff_new_version_ready
            java.lang.String r2 = r0.getString(r2)
        L_0x00e9:
            r8 = r2
            goto L_0x00ee
        L_0x00eb:
            java.lang.String r2 = ""
            goto L_0x00e9
        L_0x00ee:
            int r2 = com.transsion.baseui.R$drawable.bg_radius_top_6_color_white_6p
            vw.b r15 = new vw.b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            r13 = 660(0x294, float:9.25E-43)
            r14 = 0
            r5 = 0
            r7 = 0
            r9 = 1
            r10 = 0
            r11 = 0
            r12 = 0
            r2 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1.add(r15)
            android.content.Intent r1 = r17.getIntent()
            java.lang.String r2 = "fissionState"
            java.io.Serializable r1 = r1.getSerializableExtra(r2)
            com.transsion.usercenter.profile.bean.FissionState r1 = (com.transsion.usercenter.profile.bean.FissionState) r1
            r2 = 1
            if (r1 == 0) goto L_0x0130
            boolean r3 = r1.isNew()
            if (r3 != r2) goto L_0x0130
            java.lang.String r1 = r1.getBoundInviteCode()
            if (r1 == 0) goto L_0x0127
            int r1 = r1.length()
            if (r1 != 0) goto L_0x0130
        L_0x0127:
            java.util.List r1 = r0.f69448c
            vw.b r3 = r17.M0()
            r1.add(r3)
        L_0x0130:
            java.util.List r1 = r0.f69448c
            vw.b r15 = new vw.b
            int r4 = com.transsion.usercenter.R$string.user_setting_About_us
            com.transsion.usercenter.setting.bean.UserSettingType r5 = com.transsion.usercenter.setting.bean.UserSettingType.ABOUT_US
            int r3 = com.tn.lib.widget.R$color.white_6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r14 = 1012(0x3f4, float:1.418E-42)
            r16 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r3 = r15
            r2 = r15
            r15 = r16
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1.add(r2)
            java.util.List r1 = r0.f69448c
            vw.b r15 = new vw.b
            int r3 = com.transsion.usercenter.R$string.login_privacy
            com.transsion.usercenter.setting.bean.UserSettingType r4 = com.transsion.usercenter.setting.bean.UserSettingType.PRIVACY_POLICY
            int r2 = com.tn.lib.widget.R$color.white_6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            r13 = 1012(0x3f4, float:1.418E-42)
            r14 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1.add(r15)
            com.transsnet.loginapi.ILoginApi r1 = r17.P0()
            r2 = 0
            if (r1 == 0) goto L_0x017e
            boolean r1 = r1.a()
            r3 = 1
            if (r1 != r3) goto L_0x017e
            goto L_0x017f
        L_0x017e:
            r3 = r2
        L_0x017f:
            java.util.List r1 = r0.f69448c
            vw.b r4 = r17.U0()
            r1.add(r4)
            com.transsnet.loginapi.ILoginApi r1 = r17.P0()
            if (r1 == 0) goto L_0x0191
            r1.g(r0)
        L_0x0191:
            if (r3 == 0) goto L_0x01b7
            vw.b r1 = r17.U0()
            int r2 = com.tn.lib.widget.R$color.white_6
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.l(r2)
            g4.a r1 = r17.getMViewBinding()
            fw.h1 r1 = (fw.h1) r1
            com.tn.lib.widget.TnButton r1 = r1.f73300b
            r2 = 8
            r1.setVisibility(r2)
            java.util.List r1 = r0.f69448c
            vw.b r2 = r17.Q0()
            r1.add(r2)
            goto L_0x01cf
        L_0x01b7:
            vw.b r1 = r17.U0()
            int r3 = com.transsion.baseui.R$drawable.bg_radius_bottom_6_color_white_6p
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.l(r3)
            g4.a r1 = r17.getMViewBinding()
            fw.h1 r1 = (fw.h1) r1
            com.tn.lib.widget.TnButton r1 = r1.f73300b
            r1.setVisibility(r2)
        L_0x01cf:
            com.transsion.usercenter.setting.adapter.d r1 = r0.f69446a
            if (r1 == 0) goto L_0x01d8
            java.util.List r2 = r0.f69448c
            r1.q1(r2)
        L_0x01d8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.setting.SettingActivity.initData():void");
    }

    /* access modifiers changed from: private */
    public static final Unit j1(SettingActivity settingActivity, String str) {
        settingActivity.H0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit k1(Boolean bool) {
        uh.b.f35468a.d(com.transsion.usercenter.R$string.user_setting_clear_cache_success);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit l1(SettingActivity settingActivity, ProfileInfo profileInfo) {
        FissionState fissionState;
        String boundInviteCode;
        if (profileInfo != null) {
            fissionState = profileInfo.getFissionState();
        } else {
            fissionState = null;
        }
        ILoginApi P0 = settingActivity.P0();
        if (P0 != null && P0.a() && fissionState != null && fissionState.isNew() && (((boundInviteCode = fissionState.getBoundInviteCode()) == null || boundInviteCode.length() == 0) && settingActivity.f69448c.size() > 1 && !Intrinsics.c(settingActivity.f69448c.get(1), settingActivity.M0()))) {
            settingActivity.f69448c.add(1, settingActivity.M0());
            d dVar = settingActivity.f69446a;
            if (dVar != null) {
                dVar.notifyItemInserted(1);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi m1() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final vw.b n1() {
        return new vw.b(com.transsion.usercenter.R$string.logout, UserSettingType.LOGOUT, (String) null, Integer.valueOf(R$drawable.bg_radius_bottom_6_color_white_6p), 0, (String) null, false, false, false, false, 1012, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final DownloadConfirmDialog o1(SettingActivity settingActivity) {
        return DownloadConfirmDialog.a.b(DownloadConfirmDialog.f70732i, (String) null, (String) null, settingActivity.getString(com.transsion.usercenter.R$string.logout_tips), (String) null, 11, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final vw.b p1(SettingActivity settingActivity) {
        return new vw.b(com.transsion.usercenter.R$string.auto_activate_miniplayer, UserSettingType.PIP_SWITCH, settingActivity.getString(com.transsion.usercenter.R$string.auto_activate_miniplayer_tips), Integer.valueOf(R$color.white_6), 3, (String) null, false, false, false, false, 992, (DefaultConstructorMarker) null);
    }

    private final void q1() {
        new LocaleLanguageListDialog().k0(this, "LocaleLanguageListDialog");
    }

    private final void r1() {
        S0().s0(new l(this));
        S0().k0(this, "LogoutDialog");
    }

    /* access modifiers changed from: private */
    public static final Unit s1(SettingActivity settingActivity, boolean z10) {
        ILoginApi P0;
        if (z10 && (P0 = settingActivity.P0()) != null) {
            P0.d();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void showLoading() {
        if (this.f69449d == null) {
            this.f69449d = new h(this);
        }
        h hVar = this.f69449d;
        if (hVar != null) {
            hVar.show();
        }
    }

    /* access modifiers changed from: private */
    public final void t1(vw.b bVar) {
        d dVar;
        int indexOf = this.f69448c.indexOf(bVar);
        if (indexOf != -1 && (dVar = this.f69446a) != null) {
            dVar.notifyItemChanged(indexOf, ClientABTestDTOKt.SWITCH);
        }
    }

    /* access modifiers changed from: private */
    public static final vw.b u1() {
        return new vw.b(com.transsion.usercenter.R$string.login_user_agreement, UserSettingType.USER_AGREEMENT, (String) null, Integer.valueOf(R$drawable.bg_radius_bottom_6_color_white_6p), 0, (String) null, false, false, false, false, 1012, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final vw.b z0(SettingActivity settingActivity) {
        return new vw.b(com.transsion.usercenter.R$string.autoplay, UserSettingType.AUTOPLAY, settingActivity.getString(com.transsion.usercenter.R$string.autoplay_tips), Integer.valueOf(R$color.white_6), 3, (String) null, false, false, false, false, 992, (DefaultConstructorMarker) null);
    }

    /* renamed from: V0 */
    public h1 getViewBinding() {
        h1 c11 = h1.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "setting";
    }

    public final void initView() {
        TitleLayout titleLayout = ((h1) getMViewBinding()).f73303e;
        Intrinsics.g(titleLayout, "toolBar");
        jg.c.e(titleLayout);
        b1();
        d dVar = new d((List) null, 1, (DefaultConstructorMarker) null);
        dVar.w1(new i(this));
        this.f69446a = dVar;
        RecyclerView recyclerView = ((h1) getMViewBinding()).f73302d;
        recyclerView.setAdapter(this.f69446a);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        ((h1) getMViewBinding()).f73303e.setTitleText(com.transsion.usercenter.R$string.user_setting);
        ((h1) getMViewBinding()).f73300b.setOnClickListener(new j(this));
        k kVar = new k(this);
        String name = UpdateResultEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, kotlinx.coroutines.y0.c().d(), false, kVar);
        a1();
        d1();
        c1();
        if (g.f50097a.b()) {
            Z0();
        }
    }

    public boolean isStatusDark() {
        if (!this.f69450e || x.f50116a.a()) {
            return false;
        }
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 4097 && i12 == -1) {
            int indexOf = this.f69448c.indexOf(M0());
            if (indexOf >= 0) {
                this.f69448c.remove(indexOf);
            }
            d dVar = this.f69446a;
            if (dVar != null) {
                dVar.notifyItemRemoved(indexOf);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initData();
        h1();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        ILoginApi P0 = P0();
        if (P0 != null) {
            P0.p(this);
        }
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        ((h1) getMViewBinding()).f73300b.setVisibility(8);
        d dVar = this.f69446a;
        if (dVar != null) {
            dVar.p(Q0());
        }
        B0(userInfo);
    }

    public void onLogout() {
        ((h1) getMViewBinding()).f73300b.setVisibility(0);
        this.f69448c.remove(Q0());
        this.f69448c.remove(M0());
        d dVar = this.f69446a;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
        onBackPressed();
    }

    public void onResume() {
        super.onResume();
        A0();
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a.C0800a.c(this, userInfo);
    }
}
