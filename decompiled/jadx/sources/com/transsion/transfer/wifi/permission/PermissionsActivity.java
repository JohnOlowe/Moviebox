package com.transsion.transfer.wifi.permission;

import ak.x;
import android.content.Intent;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.u;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.transfer.R$string;
import com.transsion.transfer.wifi.bean.PermissionState;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kv.c;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J/\u0010$\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\u000e\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0 2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/transsion/transfer/wifi/permission/PermissionsActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lgv/a;", "<init>", "()V", "", "I0", "M0", "J0", "Lcom/transsion/transfer/wifi/permission/PermissionsBean;", "item", "L0", "(Lcom/transsion/transfer/wifi/permission/PermissionsBean;)V", "H0", "()Lgv/a;", "", "i0", "()Ljava/lang/String;", "", "q0", "()Z", "isTranslucent", "isStatusDark", "o0", "p0", "n0", "s0", "retryLoadData", "onDestroy", "onResume", "", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "", "i", "Ljava/util/List;", "mPermissionsList", "Lcom/transsion/transfer/wifi/permission/c;", "j", "Lcom/transsion/transfer/wifi/permission/c;", "permissionsListAdapter", "k", "Ljava/lang/String;", "currentPermissions", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PermissionsActivity extends BaseNewActivity<gv.a> {
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public List f68035i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private c f68036j;

    /* renamed from: k  reason: collision with root package name */
    private String f68037k = "";

    /* compiled from: source */
    public static final class a extends RecyclerView.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView f68038a;

        a(RecyclerView recyclerView) {
            this.f68038a = recyclerView;
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            RecyclerView.Adapter adapter;
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (recyclerView.getAdapter() != null) {
                RecyclerView recyclerView2 = this.f68038a;
                if (childAdapterPosition == 0 || ((adapter = recyclerView2.getAdapter()) != null && adapter.getItemCount() == childAdapterPosition + 1)) {
                    rect.top = a0.a(16.0f);
                } else {
                    rect.top = a0.a(8.0f);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class b extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PermissionsActivity f68039a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(PermissionsActivity permissionsActivity) {
            super(true);
            this.f68039a = permissionsActivity;
        }

        public void handleOnBackPressed() {
            if (d.f68041a.g(this.f68039a.f68035i)) {
                this.f68039a.setResult(-1);
            } else {
                this.f68039a.setResult(0);
            }
            this.f68039a.finish();
        }
    }

    private final void I0() {
        setResult(-1);
        finish();
    }

    private final void J0() {
        RecyclerView recyclerView = ((gv.a) getMViewBinding()).f73688c;
        recyclerView.setLayoutManager(new NpaLinearLayoutManager(this));
        recyclerView.addItemDecoration(new a(recyclerView));
        c cVar = new c();
        cVar.w1(new a(this));
        this.f68036j = cVar;
        ((gv.a) getMViewBinding()).f73688c.setAdapter(this.f68036j);
    }

    /* access modifiers changed from: private */
    public static final void K0(PermissionsActivity permissionsActivity, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof PermissionsBean) {
            permissionsActivity.L0((PermissionsBean) item);
        }
    }

    private final void L0(PermissionsBean permissionsBean) {
        String str;
        PermissionState state = permissionsBean.getState();
        PermissionState permissionState = PermissionState.PERMISSION_REQUEST;
        if (state != permissionState && permissionsBean.getState() != PermissionState.PERMISSION_GRANTED) {
            c cVar = c.f75614a;
            Intent intent = getIntent();
            if (intent != null) {
                str = intent.getAction();
            } else {
                str = null;
            }
            cVar.l(str, permissionsBean.getPermission(), permissionState);
            this.f68037k = permissionsBean.getPermission();
            if (TextUtils.equals("mb.permission.WIFI", permissionsBean.getPermission()) || !ActivityCompat.j(this, permissionsBean.getPermission())) {
                String permission = permissionsBean.getPermission();
                if (Intrinsics.c(permission, "mb.permission.WIFI")) {
                    WifiUtils.f68095a.w(this);
                } else if (Intrinsics.c(permission, "android.permission.WRITE_SETTINGS")) {
                    WifiUtils.f68095a.v(this);
                } else {
                    d dVar = d.f68041a;
                    if (!dVar.f(permissionsBean.getPermission())) {
                        dVar.i(this, permissionsBean.getPermission(), 101);
                    }
                }
            } else {
                g.h(g.f68105a, getClassTag() + " --> itemClick() --> 如果是不再询问，那就直接跳转到设置页面", false, 2, (Object) null);
                d.f68041a.h(this);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void M0() {
        /*
            r4 = this;
            android.content.Intent r0 = r4.getIntent()
            r1 = 0
            if (r0 == 0) goto L_0x000c
            java.lang.String r0 = r0.getAction()
            goto L_0x000d
        L_0x000c:
            r0 = r1
        L_0x000d:
            if (r0 == 0) goto L_0x003d
            int r2 = r0.hashCode()
            r3 = -726963349(0xffffffffd4ab6b6b, float:-5.8899327E12)
            if (r2 == r3) goto L_0x002d
            r3 = -616897536(0xffffffffdb3ae400, float:-5.2605034E16)
            if (r2 == r3) goto L_0x001e
            goto L_0x003d
        L_0x001e:
            java.lang.String r2 = "com.transsion.transfer.wifi.util.send"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x003d
            com.transsion.transfer.wifi.permission.d r0 = com.transsion.transfer.wifi.permission.d.f68041a
            java.util.List r0 = r0.e()
            goto L_0x0042
        L_0x002d:
            java.lang.String r2 = "com.transsion.transfer.wifi.util.receive"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0036
            goto L_0x003d
        L_0x0036:
            com.transsion.transfer.wifi.permission.d r0 = com.transsion.transfer.wifi.permission.d.f68041a
            java.util.List r0 = r0.c()
            goto L_0x0042
        L_0x003d:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x0042:
            r4.f68035i = r0
            java.lang.String r0 = r4.f68037k
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0070
            com.transsion.transfer.wifi.permission.d r0 = com.transsion.transfer.wifi.permission.d.f68041a
            java.lang.String r2 = r4.f68037k
            boolean r0 = r0.f(r2)
            if (r0 == 0) goto L_0x0059
            com.transsion.transfer.wifi.bean.PermissionState r0 = com.transsion.transfer.wifi.bean.PermissionState.PERMISSION_GRANTED
            goto L_0x005b
        L_0x0059:
            com.transsion.transfer.wifi.bean.PermissionState r0 = com.transsion.transfer.wifi.bean.PermissionState.PERMISSION_DENIED
        L_0x005b:
            kv.c r2 = kv.c.f75614a
            android.content.Intent r3 = r4.getIntent()
            if (r3 == 0) goto L_0x0067
            java.lang.String r1 = r3.getAction()
        L_0x0067:
            java.lang.String r3 = r4.f68037k
            r2.l(r1, r3, r0)
            java.lang.String r0 = ""
            r4.f68037k = r0
        L_0x0070:
            com.transsion.transfer.wifi.permission.c r0 = r4.f68036j
            if (r0 == 0) goto L_0x007b
            java.util.List r1 = r4.f68035i
            java.util.Collection r1 = (java.util.Collection) r1
            r0.n1(r1)
        L_0x007b:
            java.util.List r0 = r4.f68035i
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            r1 = 1
        L_0x0084:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x009a
            java.lang.Object r2 = r0.next()
            com.transsion.transfer.wifi.permission.PermissionsBean r2 = (com.transsion.transfer.wifi.permission.PermissionsBean) r2
            com.transsion.transfer.wifi.bean.PermissionState r2 = r2.getState()
            com.transsion.transfer.wifi.bean.PermissionState r3 = com.transsion.transfer.wifi.bean.PermissionState.PERMISSION_DENIED
            if (r2 != r3) goto L_0x0084
            r1 = 0
            goto L_0x0084
        L_0x009a:
            if (r1 == 0) goto L_0x009f
            r4.I0()
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.wifi.permission.PermissionsActivity.M0():void");
    }

    /* renamed from: H0 */
    public gv.a getViewBinding() {
        gv.a c11 = gv.a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String i0() {
        return "";
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    public void o0() {
        TitleLayout titleLayout = ((gv.a) getMViewBinding()).f73689d;
        String string = getResources().getString(R$string.transfer_wifi_preparations);
        Intrinsics.g(string, "getString(...)");
        titleLayout.setTitleText(string);
        J0();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        String str;
        super.onDestroy();
        c cVar = c.f75614a;
        Intent intent = getIntent();
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        cVar.m(str);
    }

    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        boolean z10;
        Intrinsics.h(strArr, "permissions");
        Intrinsics.h(iArr, "grantResults");
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 == 101) {
            if (iArr.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 && iArr[0] == 0) {
                if (d.f68041a.g(this.f68035i)) {
                    I0();
                } else {
                    setResult(0);
                }
            }
        }
    }

    public void onResume() {
        super.onResume();
        M0();
    }

    public void p0() {
        getOnBackPressedDispatcher().i(this, new b(this));
    }

    public boolean q0() {
        return false;
    }

    public void n0() {
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}
