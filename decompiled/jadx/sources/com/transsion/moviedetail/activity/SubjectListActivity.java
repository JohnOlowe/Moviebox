package com.transsion.moviedetail.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.usercenter.R$id;
import java.io.Serializable;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u000fR$\u0010#\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\nR*\u0010,\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u00102\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u000f\"\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/transsion/moviedetail/activity/SubjectListActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lth/a;", "<init>", "()V", "", "F0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "G0", "()Lth/a;", "", "i0", "()Ljava/lang/String;", "o0", "p0", "n0", "s0", "retryLoadData", "", "isTranslucent", "()Z", "r0", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "getPageName", "i", "Landroid/os/Bundle;", "getParams", "()Landroid/os/Bundle;", "setParams", "params", "Ljava/lang/Class;", "Lcom/transsion/moviedetailapi/AbsSubjectListViewModel;", "j", "Ljava/lang/Class;", "getTypeClass", "()Ljava/lang/Class;", "setTypeClass", "(Ljava/lang/Class;)V", "typeClass", "k", "Ljava/lang/String;", "getMTitle", "setMTitle", "(Ljava/lang/String;)V", "mTitle", "Landroidx/fragment/app/Fragment;", "l", "Landroidx/fragment/app/Fragment;", "mFragment", "m", "a", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubjectListActivity extends BaseNewActivity<th.a> {

    /* renamed from: m  reason: collision with root package name */
    public static final a f55839m = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    private Bundle f55840i;

    /* renamed from: j  reason: collision with root package name */
    private Class f55841j;

    /* renamed from: k  reason: collision with root package name */
    private String f55842k;

    /* renamed from: l  reason: collision with root package name */
    private Fragment f55843l;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context, Bundle bundle, Class cls, String str) {
            Intrinsics.h(context, "context");
            Intrinsics.h(bundle, "params");
            Intrinsics.h(cls, NativeComponentConstants.KEY_COMPONENT_TYPE);
            Intent intent = new Intent(context, SubjectListActivity.class);
            intent.putExtra("subject_params_key", bundle);
            intent.putExtra("view_model_type", cls);
            intent.putExtra("subject_params_title", str);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    private final void F0() {
        SubjectListFragment subjectListFragment;
        Class cls = this.f55841j;
        if (cls == null) {
            finish();
            return;
        }
        Fragment k02 = getSupportFragmentManager().k0("subject_fragment_tag");
        if (k02 instanceof SubjectListFragment) {
            subjectListFragment = (SubjectListFragment) k02;
        } else {
            SubjectListFragment.a aVar = SubjectListFragment.Companion;
            Bundle bundle = this.f55840i;
            if (bundle == null) {
                bundle = new Bundle();
            }
            subjectListFragment = aVar.a(bundle, cls);
        }
        this.f55843l = subjectListFragment;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        w p11 = supportFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        Fragment fragment = this.f55843l;
        if (fragment != null) {
            p11.t(R$id.container, fragment, "subject_fragment_tag");
        }
        p11.j();
    }

    /* renamed from: G0 */
    public th.a getViewBinding() {
        th.a c11 = th.a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "post_list";
    }

    public String i0() {
        return "";
    }

    public boolean isTranslucent() {
        return true;
    }

    public void o0() {
        Class cls;
        if (this.f55841j == null) {
            Intent intent = getIntent();
            Serializable serializableExtra = intent.getSerializableExtra("view_model_type");
            if (serializableExtra instanceof Class) {
                cls = (Class) serializableExtra;
            } else {
                cls = null;
            }
            this.f55841j = cls;
            this.f55840i = intent.getBundleExtra("subject_params_key");
            this.f55842k = intent.getStringExtra("subject_params_title");
        }
        ConstraintLayout b11 = ((th.a) getMViewBinding()).getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        c.e(b11);
        TitleLayout titleLayout = ((th.a) getMViewBinding()).f35408c;
        String str = this.f55842k;
        if (str == null) {
            str = "";
        }
        titleLayout.setTitleText(str);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        F0();
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
        z0();
        if (m.f34545a.e()) {
            x0();
            s0();
            return;
        }
        B0();
    }

    public void s0() {
        F0();
    }

    public void n0() {
    }

    public void p0() {
    }
}
