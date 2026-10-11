package com.transsion.ugcvideodetail.dialog;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.d;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.y;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qv.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0016\u0010!\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R.\u0010(\u001a\u001c\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00020\"8VX\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/transsion/ugcvideodetail/dialog/UGCImmVideoCommentDialog;", "Lcom/transsion/baseui/dialog/BaseViewBindingDialog;", "Lqv/b;", "<init>", "()V", "", "v0", "()I", "", "t0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "d", "Ljava/lang/String;", "ugcVideoId", "Landroidx/fragment/app/Fragment;", "e", "Landroidx/fragment/app/Fragment;", "commentFragment", "f", "commentId", "g", "I", "commentCount", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "", "n0", "()Lkotlin/jvm/functions/Function3;", "bindingInflater", "h", "a", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCImmVideoCommentDialog extends BaseViewBindingDialog<b> {

    /* renamed from: h  reason: collision with root package name */
    public static final a f68148h = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    private String f68149d;

    /* renamed from: e  reason: collision with root package name */
    private Fragment f68150e;

    /* renamed from: f  reason: collision with root package name */
    private String f68151f = "";

    /* renamed from: g  reason: collision with root package name */
    private int f68152g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCImmVideoCommentDialog a(String str, int i11) {
            UGCImmVideoCommentDialog uGCImmVideoCommentDialog = new UGCImmVideoCommentDialog();
            uGCImmVideoCommentDialog.setArguments(d.b(TuplesKt.a("video_id", str), TuplesKt.a("comment_count", Integer.valueOf(i11))));
            return uGCImmVideoCommentDialog;
        }

        private a() {
        }
    }

    private final void t0() {
        Dialog dialog;
        Window window;
        if (Build.VERSION.SDK_INT >= 35 && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(window.getDecorView(), new d(this, window));
        }
    }

    /* access modifiers changed from: private */
    public static final WindowInsetsCompat u0(UGCImmVideoCommentDialog uGCImmVideoCommentDialog, Window window, View view, WindowInsetsCompat windowInsetsCompat) {
        int i11;
        b bVar;
        ConstraintLayout constraintLayout;
        Intrinsics.h(windowInsetsCompat, "insets");
        if (windowInsetsCompat.isVisible(WindowInsetsCompat.Type.navigationBars())) {
            i11 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).f21406d;
        } else {
            i11 = dk.a.b(8);
        }
        if (!(i11 <= 0 || (bVar = (b) uGCImmVideoCommentDialog.o0()) == null || (constraintLayout = bVar.f76782b) == null)) {
            constraintLayout.setPadding(0, 0, 0, i11);
        }
        ViewCompat.setOnApplyWindowInsetsListener(window.getDecorView(), (OnApplyWindowInsetsListener) null);
        return windowInsetsCompat;
    }

    private final int v0() {
        return (y.c() * 7) / 10;
    }

    /* access modifiers changed from: private */
    public static final void w0(UGCImmVideoCommentDialog uGCImmVideoCommentDialog, View view) {
        uGCImmVideoCommentDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void x0(UGCImmVideoCommentDialog uGCImmVideoCommentDialog, View view) {
        uGCImmVideoCommentDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void y0(UGCImmVideoCommentDialog uGCImmVideoCommentDialog, View view, View view2) {
        ep.a aVar;
        Fragment fragment = uGCImmVideoCommentDialog.f68150e;
        if (fragment instanceof ep.a) {
            aVar = (ep.a) fragment;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.s(view);
            aVar.q();
        }
    }

    public Function3 n0() {
        return UGCImmVideoCommentDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = "";
            String string = arguments.getString("video_id", str);
            this.f68149d = string;
            if (string != null) {
                str = string;
            }
            this.f68151f = str;
            this.f68152g = arguments.getInt("comment_count", 0);
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(com.transsnet.downloader.R$style.BottomShowAnimation);
            window.setGravity(80);
            window.setDimAmount(0.5f);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = -1;
            attributes.height = v0();
            window.setBackgroundDrawable((Drawable) null);
            window.setAttributes(attributes);
        }
        return onCreateDialog;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: androidx.fragment.app.Fragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: androidx.fragment.app.Fragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: androidx.fragment.app.Fragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v9, resolved type: androidx.fragment.app.Fragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: androidx.fragment.app.Fragment} */
    /* JADX WARNING: type inference failed for: r4v4, types: [java.lang.String] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onViewCreated(android.view.View r21, android.os.Bundle r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            java.lang.String r2 = "view"
            kotlin.jvm.internal.Intrinsics.h(r1, r2)
            super.onViewCreated(r21, r22)
            r20.t0()
            g4.a r2 = r20.o0()
            qv.b r2 = (qv.b) r2
            if (r2 == 0) goto L_0x002e
            android.widget.FrameLayout r2 = r2.f76784d
            if (r2 == 0) goto L_0x002e
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            if (r2 == 0) goto L_0x002e
            int r3 = r20.v0()
            r4 = 48
            int r4 = dk.a.b(r4)
            int r3 = r3 - r4
            r2.height = r3
        L_0x002e:
            g4.a r2 = r20.o0()
            qv.b r2 = (qv.b) r2
            if (r2 == 0) goto L_0x0042
            android.widget.ImageView r2 = r2.f76785e
            if (r2 == 0) goto L_0x0042
            com.transsion.ugcvideodetail.dialog.a r3 = new com.transsion.ugcvideodetail.dialog.a
            r3.<init>(r0)
            r2.setOnClickListener(r3)
        L_0x0042:
            g4.a r2 = r20.o0()
            qv.b r2 = (qv.b) r2
            if (r2 == 0) goto L_0x0056
            android.view.View r2 = r2.f76791k
            if (r2 == 0) goto L_0x0056
            com.transsion.ugcvideodetail.dialog.b r3 = new com.transsion.ugcvideodetail.dialog.b
            r3.<init>(r0)
            r2.setOnClickListener(r3)
        L_0x0056:
            g4.a r2 = r20.o0()
            qv.b r2 = (qv.b) r2
            if (r2 == 0) goto L_0x008d
            android.widget.TextView r2 = r2.f76788h
            if (r2 == 0) goto L_0x008d
            int r3 = r0.f68152g
            if (r3 <= 0) goto L_0x0088
            r4 = 99
            if (r3 <= r4) goto L_0x006d
            java.lang.String r3 = "99+"
            goto L_0x0071
        L_0x006d:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L_0x0071:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "("
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = ")"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            goto L_0x008a
        L_0x0088:
            java.lang.String r3 = ""
        L_0x008a:
            r2.setText(r3)
        L_0x008d:
            androidx.fragment.app.Fragment r2 = r20.getParentFragment()
            boolean r3 = r2 instanceof com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment
            r4 = 0
            if (r3 == 0) goto L_0x0099
            com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment r2 = (com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment) r2
            goto L_0x009a
        L_0x0099:
            r2 = r4
        L_0x009a:
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.Class<com.transsion.postdetailapi.IPostDetailApi> r5 = com.transsion.postdetailapi.IPostDetailApi.class
            java.lang.Object r3 = com.therouter.TheRouter.d(r5, r3)
            r5 = r3
            com.transsion.postdetailapi.IPostDetailApi r5 = (com.transsion.postdetailapi.IPostDetailApi) r5
            if (r5 == 0) goto L_0x00e6
            java.lang.String r6 = r0.f68149d
            com.transsion.postdetailapi.CommentTopicType r3 = com.transsion.postdetailapi.CommentTopicType.UGC_VIDEO
            java.lang.String r7 = r3.getValue()
            if (r2 == 0) goto L_0x00b8
            java.lang.String r3 = r2.I0()
            r14 = r3
            goto L_0x00b9
        L_0x00b8:
            r14 = r4
        L_0x00b9:
            if (r2 == 0) goto L_0x00c1
            java.lang.String r3 = r2.H0()
            r15 = r3
            goto L_0x00c2
        L_0x00c1:
            r15 = r4
        L_0x00c2:
            if (r2 == 0) goto L_0x00cb
            java.lang.String r3 = r2.G0()
            r16 = r3
            goto L_0x00cd
        L_0x00cb:
            r16 = r4
        L_0x00cd:
            java.lang.String r3 = r0.f68149d
            if (r2 == 0) goto L_0x00d5
            java.lang.String r4 = r2.C0()
        L_0x00d5:
            r19 = r4
            r8 = 0
            r10 = 1
            r11 = 1
            java.lang.String r12 = ""
            r13 = 0
            java.lang.String r18 = "/ugc_video/immersive_detail"
            r17 = r3
            androidx.fragment.app.Fragment r4 = r5.f(r6, r7, r8, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
        L_0x00e6:
            r0.f68150e = r4
            if (r4 == 0) goto L_0x0104
            androidx.fragment.app.FragmentManager r2 = r20.getChildFragmentManager()
            java.lang.String r3 = "getChildFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.g(r2, r3)
            androidx.fragment.app.w r2 = r2.p()
            java.lang.String r3 = "beginTransaction()"
            kotlin.jvm.internal.Intrinsics.g(r2, r3)
            int r3 = com.transsion.ugcvideodetail.R$id.fl_comment_container
            r2.s(r3, r4)
            r2.i()
        L_0x0104:
            g4.a r2 = r20.o0()
            qv.b r2 = (qv.b) r2
            if (r2 == 0) goto L_0x0118
            com.noober.background.view.BLTextView r2 = r2.f76786f
            if (r2 == 0) goto L_0x0118
            com.transsion.ugcvideodetail.dialog.c r3 = new com.transsion.ugcvideodetail.dialog.c
            r3.<init>(r0, r1)
            r2.setOnClickListener(r3)
        L_0x0118:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.dialog.UGCImmVideoCommentDialog.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
