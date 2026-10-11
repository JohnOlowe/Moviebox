package com.transsion.usercenter.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import bx.d;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.R$mipmap;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.profile.bean.CoverUrl;
import ej.f;
import fw.m1;
import jg.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oh.h;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 >2\u00020\u0001:\u00028;B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJI\u0010\u0016\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010 \u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\r2\b\b\u0001\u0010$\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&J~\u0010/\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u00062\b\b\u0002\u0010)\u001a\u00020(2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00102!\u0010.\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\r0*¢\u0006\u0004\b/\u00100Ji\u00103\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u00062\b\b\u0002\u0010)\u001a\u00020(2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u0001012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u0001012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u0001012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u0001012\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\r02¢\u0006\u0004\b3\u00104JM\u00105\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u001f2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\r02¢\u0006\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/transsion/usercenter/widget/MyRoomView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "amount", "", "n", "(Ljava/lang/Integer;)V", "", "ivUrl1", "ivUrl2", "ivUrl3", "ivUrl4", "placeHolder", "p", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Landroid/widget/ImageView;", "imageView", "m", "(Landroid/widget/ImageView;Ljava/lang/String;I)V", "type", "l", "(I)I", "Lcom/transsion/usercenter/widget/MyRoomView$b;", "r", "(Lcom/transsion/usercenter/widget/MyRoomView$b;Lcom/transsion/usercenter/widget/MyRoomView$b;Lcom/transsion/usercenter/widget/MyRoomView$b;)V", "resetUserUi", "()V", "titleId", "setTitle", "(I)V", "layoutType", "", "isSelf", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "clickType", "itemClick", "showMyRoomData", "(IZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lcom/transsion/usercenter/profile/bean/CoverUrl;", "Lkotlin/Function0;", "showCollectionData", "(IZLjava/lang/Integer;Lcom/transsion/usercenter/profile/bean/CoverUrl;Lcom/transsion/usercenter/profile/bean/CoverUrl;Lcom/transsion/usercenter/profile/bean/CoverUrl;Lcom/transsion/usercenter/profile/bean/CoverUrl;Lkotlin/jvm/functions/Function0;)V", "showDownloadsData", "(ILjava/lang/Integer;Lcom/transsion/usercenter/widget/MyRoomView$b;Lcom/transsion/usercenter/widget/MyRoomView$b;Lcom/transsion/usercenter/widget/MyRoomView$b;Lkotlin/jvm/functions/Function0;)V", "Lfw/m1;", "a", "Lfw/m1;", "mViewBinding", "b", "I", "mLayoutType", "Companion", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MyRoomView extends ConstraintLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int LAYOUT_TYPE_DOWNLOADS = 2;
    public static final int LAYOUT_TYPE_MY_ROOM = 1;
    public static final int LAYOUT_TYPE_WATCHER_LATER = 3;
    public static final int ON_CLICK_TYPE_BTN = 5;
    public static final int ON_CLICK_TYPE_ITEM = 4;

    /* renamed from: a  reason: collision with root package name */
    private m1 f69615a;

    /* renamed from: b  reason: collision with root package name */
    private int f69616b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private String f69617a;

        /* renamed from: b  reason: collision with root package name */
        private int f69618b;

        public b(String str, int i11) {
            this.f69617a = str;
            this.f69618b = i11;
        }

        public final int a() {
            return this.f69618b;
        }

        public final String b() {
            return this.f69617a;
        }

        public final void c(String str) {
            this.f69617a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.c(this.f69617a, bVar.f69617a) && this.f69618b == bVar.f69618b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i11;
            String str = this.f69617a;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            return (i11 * 31) + this.f69618b;
        }

        public String toString() {
            String str = this.f69617a;
            int i11 = this.f69618b;
            return "MyViewDownloads(url=" + str + ", type=" + i11 + ")";
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MyRoomView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f69616b = 1;
        View.inflate(context, R$layout.view_my_room_layout, this);
        this.f69615a = m1.a(this);
    }

    private final int l(int i11) {
        if (i11 == 1) {
            return R$mipmap.default_audio_ic_9_16;
        }
        if (i11 != 2) {
            return R$drawable.profile_shape_dotted_line_img;
        }
        return R$mipmap.ic_default_video;
    }

    private final void m(ImageView imageView, String str, int i11) {
        if (imageView != null) {
            f.a aVar = f.f61182a;
            Context context = imageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            if (str == null) {
                str = "";
            }
            f.b i12 = m11.g(str).i(i11);
            h hVar = h.f34729a;
            Context context2 = imageView.getContext();
            Intrinsics.g(context2, "getContext(...)");
            f.b m12 = i12.m(hVar.a(context2, 26.0f));
            Context context3 = imageView.getContext();
            Intrinsics.g(context3, "getContext(...)");
            m12.c(hVar.a(context3, 26.0f)).d(imageView);
        }
    }

    private final void n(Integer num) {
        AppCompatTextView appCompatTextView;
        m1 m1Var = this.f69615a;
        if (m1Var != null && (appCompatTextView = m1Var.f73433i) != null) {
            appCompatTextView.setText(com.transsion.baseui.util.h.f52710a.a(String.valueOf(num)));
        }
    }

    /* access modifiers changed from: private */
    public static final void o(Function0 function0, View view) {
        function0.invoke();
    }

    private final void p(String str, String str2, String str3, String str4, int i11) {
        ShapeableImageView shapeableImageView;
        ShapeableImageView shapeableImageView2;
        ShapeableImageView shapeableImageView3;
        m1 m1Var = this.f69615a;
        ShapeableImageView shapeableImageView4 = null;
        if (m1Var != null) {
            shapeableImageView = m1Var.f73429e;
        } else {
            shapeableImageView = null;
        }
        m(shapeableImageView, str, i11);
        m1 m1Var2 = this.f69615a;
        if (m1Var2 != null) {
            shapeableImageView2 = m1Var2.f73430f;
        } else {
            shapeableImageView2 = null;
        }
        m(shapeableImageView2, str2, i11);
        m1 m1Var3 = this.f69615a;
        if (m1Var3 != null) {
            shapeableImageView3 = m1Var3.f73431g;
        } else {
            shapeableImageView3 = null;
        }
        m(shapeableImageView3, str3, i11);
        m1 m1Var4 = this.f69615a;
        if (m1Var4 != null) {
            shapeableImageView4 = m1Var4.f73432h;
        }
        m(shapeableImageView4, str4, i11);
    }

    static /* synthetic */ void q(MyRoomView myRoomView, String str, String str2, String str3, String str4, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = "";
        }
        if ((i12 & 2) != 0) {
            str2 = "";
        }
        if ((i12 & 4) != 0) {
            str3 = "";
        }
        if ((i12 & 8) != 0) {
            str4 = "";
        }
        if ((i12 & 16) != 0) {
            i11 = R$drawable.profile_shape_dotted_line_img;
        }
        myRoomView.p(str, str2, str3, str4, i11);
    }

    private final void r(b bVar, b bVar2, b bVar3) {
        ShapeableImageView shapeableImageView;
        String b11;
        ShapeableImageView shapeableImageView2;
        String str;
        String str2;
        int i11;
        ShapeableImageView shapeableImageView3;
        String str3;
        String str4;
        int i12;
        m1 m1Var = this.f69615a;
        int i13 = 3;
        String str5 = "ivUrl1?.url";
        String str6 = null;
        if (!(m1Var == null || (shapeableImageView3 = m1Var.f73429e) == null)) {
            if (bVar != null) {
                str3 = bVar.b();
            } else {
                str3 = null;
            }
            if (TextUtils.isEmpty(str3) && bVar != null) {
                bVar.c("ivUrl1.url");
            }
            f.a aVar = f.f61182a;
            Context context = shapeableImageView3.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            if (bVar == null || (str4 = bVar.b()) == null) {
                str4 = str5;
            }
            f.b g11 = m11.g(str4);
            if (bVar != null) {
                i12 = bVar.a();
            } else {
                i12 = 3;
            }
            f.b i14 = g11.i(l(i12));
            h hVar = h.f34729a;
            Context context2 = shapeableImageView3.getContext();
            Intrinsics.g(context2, "getContext(...)");
            f.b m12 = i14.m(hVar.a(context2, 26.0f));
            Context context3 = shapeableImageView3.getContext();
            Intrinsics.g(context3, "getContext(...)");
            m12.c(hVar.a(context3, 26.0f)).d(shapeableImageView3);
        }
        m1 m1Var2 = this.f69615a;
        if (!(m1Var2 == null || (shapeableImageView2 = m1Var2.f73430f) == null)) {
            if (bVar2 != null) {
                str = bVar2.b();
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str) && bVar2 != null) {
                bVar2.c("ivUrl2.url");
            }
            f.a aVar2 = f.f61182a;
            Context context4 = shapeableImageView2.getContext();
            Intrinsics.g(context4, "getContext(...)");
            f.b m13 = aVar2.m(context4);
            if (bVar2 == null || (str2 = bVar2.b()) == null) {
                str2 = str5;
            }
            f.b g12 = m13.g(str2);
            if (bVar2 != null) {
                i11 = bVar2.a();
            } else {
                i11 = 3;
            }
            f.b i15 = g12.i(l(i11));
            h hVar2 = h.f34729a;
            Context context5 = shapeableImageView2.getContext();
            Intrinsics.g(context5, "getContext(...)");
            f.b m14 = i15.m(hVar2.a(context5, 26.0f));
            Context context6 = shapeableImageView2.getContext();
            Intrinsics.g(context6, "getContext(...)");
            m14.c(hVar2.a(context6, 26.0f)).d(shapeableImageView2);
        }
        m1 m1Var3 = this.f69615a;
        if (m1Var3 != null && (shapeableImageView = m1Var3.f73431g) != null) {
            if (bVar3 != null) {
                str6 = bVar3.b();
            }
            if (TextUtils.isEmpty(str6) && bVar3 != null) {
                bVar3.c("ivUrl3.url");
            }
            f.a aVar3 = f.f61182a;
            Context context7 = shapeableImageView.getContext();
            Intrinsics.g(context7, "getContext(...)");
            f.b m15 = aVar3.m(context7);
            if (!(bVar3 == null || (b11 = bVar3.b()) == null)) {
                str5 = b11;
            }
            f.b g13 = m15.g(str5);
            if (bVar3 != null) {
                i13 = bVar3.a();
            }
            f.b i16 = g13.i(l(i13));
            h hVar3 = h.f34729a;
            Context context8 = shapeableImageView.getContext();
            Intrinsics.g(context8, "getContext(...)");
            f.b m16 = i16.m(hVar3.a(context8, 26.0f));
            Context context9 = shapeableImageView.getContext();
            Intrinsics.g(context9, "getContext(...)");
            m16.c(hVar3.a(context9, 26.0f)).d(shapeableImageView);
        }
    }

    /* access modifiers changed from: private */
    public static final void s(Function0 function0, View view) {
        function0.invoke();
    }

    public static /* synthetic */ void showCollectionData$default(MyRoomView myRoomView, int i11, boolean z10, Integer num, CoverUrl coverUrl, CoverUrl coverUrl2, CoverUrl coverUrl3, CoverUrl coverUrl4, Function0 function0, int i12, Object obj) {
        boolean z11;
        Integer num2;
        CoverUrl coverUrl5;
        CoverUrl coverUrl6;
        CoverUrl coverUrl7;
        CoverUrl coverUrl8;
        if ((i12 & 2) != 0) {
            z11 = false;
        } else {
            z11 = z10;
        }
        if ((i12 & 4) != 0) {
            num2 = 0;
        } else {
            num2 = num;
        }
        if ((i12 & 8) != 0) {
            coverUrl5 = null;
        } else {
            coverUrl5 = coverUrl;
        }
        if ((i12 & 16) != 0) {
            coverUrl6 = null;
        } else {
            coverUrl6 = coverUrl2;
        }
        if ((i12 & 32) != 0) {
            coverUrl7 = null;
        } else {
            coverUrl7 = coverUrl3;
        }
        if ((i12 & 64) != 0) {
            coverUrl8 = null;
        } else {
            coverUrl8 = coverUrl4;
        }
        myRoomView.showCollectionData(i11, z11, num2, coverUrl5, coverUrl6, coverUrl7, coverUrl8, function0);
    }

    public static /* synthetic */ void showDownloadsData$default(MyRoomView myRoomView, int i11, Integer num, b bVar, b bVar2, b bVar3, Function0 function0, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            num = 0;
        }
        myRoomView.showDownloadsData(i11, num, bVar, bVar2, bVar3, function0);
    }

    public static /* synthetic */ void showMyRoomData$default(MyRoomView myRoomView, int i11, boolean z10, Integer num, String str, String str2, String str3, String str4, Function1 function1, int i12, Object obj) {
        boolean z11;
        Integer num2;
        String str5;
        String str6;
        String str7;
        String str8;
        if ((i12 & 2) != 0) {
            z11 = false;
        } else {
            z11 = z10;
        }
        if ((i12 & 4) != 0) {
            num2 = 0;
        } else {
            num2 = num;
        }
        if ((i12 & 8) != 0) {
            str5 = "";
        } else {
            str5 = str;
        }
        if ((i12 & 16) != 0) {
            str6 = "";
        } else {
            str6 = str2;
        }
        if ((i12 & 32) != 0) {
            str7 = "";
        } else {
            str7 = str3;
        }
        if ((i12 & 64) != 0) {
            str8 = "";
        } else {
            str8 = str4;
        }
        myRoomView.showMyRoomData(i11, z11, num2, str5, str6, str7, str8, function1);
    }

    /* access modifiers changed from: private */
    public static final void t(Function1 function1, View view) {
        function1.invoke(4);
    }

    /* access modifiers changed from: private */
    public static final void u(Function1 function1, View view) {
        function1.invoke(5);
    }

    public final void resetUserUi() {
        ViewParent viewParent;
        ConstraintLayout constraintLayout;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        TnTextView tnTextView;
        TnTextView tnTextView2;
        ShapeableImageView shapeableImageView;
        ShapeableImageView shapeableImageView2;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        ShapeableImageView shapeableImageView3;
        ShapeableImageView shapeableImageView4;
        TnTextView tnTextView3;
        ShapeableImageView shapeableImageView5;
        m1 m1Var = this.f69615a;
        if (!(m1Var == null || (shapeableImageView5 = m1Var.f73432h) == null)) {
            c.k(shapeableImageView5);
        }
        m1 m1Var2 = this.f69615a;
        ViewGroup.LayoutParams layoutParams4 = null;
        if (m1Var2 == null || (tnTextView3 = m1Var2.f73434j) == null) {
            viewParent = null;
        } else {
            viewParent = tnTextView3.getParent();
        }
        if (viewParent instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) viewParent;
        } else {
            constraintLayout = null;
        }
        if (constraintLayout != null) {
            ViewGroup.LayoutParams layoutParams5 = constraintLayout.getLayoutParams();
            Intrinsics.f(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            layoutParams5.width = dk.a.b(162);
            constraintLayout.setLayoutParams(layoutParams5);
        }
        m1 m1Var3 = this.f69615a;
        if (m1Var3 == null || (shapeableImageView4 = m1Var3.f73432h) == null) {
            layoutParams = null;
        } else {
            layoutParams = shapeableImageView4.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        bVar.setMarginEnd(dk.a.b(32));
        m1 m1Var4 = this.f69615a;
        if (!(m1Var4 == null || (shapeableImageView3 = m1Var4.f73432h) == null)) {
            shapeableImageView3.setLayoutParams(bVar);
        }
        m1 m1Var5 = this.f69615a;
        if (m1Var5 == null || (appCompatTextView2 = m1Var5.f73433i) == null) {
            layoutParams2 = null;
        } else {
            layoutParams2 = appCompatTextView2.getLayoutParams();
        }
        Intrinsics.f(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
        bVar2.f9228t = -1;
        bVar2.f9208j = -1;
        int i11 = R$id.ivPlaceholder4;
        bVar2.f9226s = i11;
        bVar2.f9206i = i11;
        bVar2.f9212l = i11;
        bVar2.f9232v = 0;
        bVar2.topMargin = 0;
        m1 m1Var6 = this.f69615a;
        if (!(m1Var6 == null || (appCompatTextView = m1Var6.f73433i) == null)) {
            appCompatTextView.setLayoutParams(bVar2);
        }
        m1 m1Var7 = this.f69615a;
        if (m1Var7 == null || (shapeableImageView2 = m1Var7.f73429e) == null) {
            layoutParams3 = null;
        } else {
            layoutParams3 = shapeableImageView2.getLayoutParams();
        }
        Intrinsics.f(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar3 = (ConstraintLayout.b) layoutParams3;
        bVar3.f9208j = R$id.tvTitle;
        bVar3.topMargin = dk.a.b(12);
        m1 m1Var8 = this.f69615a;
        if (!(m1Var8 == null || (shapeableImageView = m1Var8.f73429e) == null)) {
            shapeableImageView.setLayoutParams(bVar3);
        }
        m1 m1Var9 = this.f69615a;
        if (!(m1Var9 == null || (tnTextView2 = m1Var9.f73426b) == null)) {
            layoutParams4 = tnTextView2.getLayoutParams();
        }
        Intrinsics.f(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar4 = (ConstraintLayout.b) layoutParams4;
        bVar4.f9208j = R$id.tvTitle;
        m1 m1Var10 = this.f69615a;
        if (m1Var10 != null && (tnTextView = m1Var10.f73426b) != null) {
            tnTextView.setLayoutParams(bVar4);
        }
    }

    public final void setTitle(int i11) {
        TnTextView tnTextView;
        m1 m1Var = this.f69615a;
        if (m1Var != null && (tnTextView = m1Var.f73434j) != null) {
            tnTextView.setTextById(i11);
        }
    }

    public final void showCollectionData(int i11, boolean z10, Integer num, CoverUrl coverUrl, CoverUrl coverUrl2, CoverUrl coverUrl3, CoverUrl coverUrl4, Function0<Unit> function0) {
        ShapeableImageView shapeableImageView;
        String str;
        int i12;
        ShapeableImageView shapeableImageView2;
        String str2;
        int i13;
        ShapeableImageView shapeableImageView3;
        String str3;
        int i14;
        ShapeableImageView shapeableImageView4;
        int i15;
        ConstraintLayout constraintLayout;
        Intrinsics.h(function0, "itemClick");
        this.f69616b = i11;
        n(num);
        m1 m1Var = this.f69615a;
        String str4 = null;
        if (m1Var != null) {
            shapeableImageView = m1Var.f73429e;
        } else {
            shapeableImageView = null;
        }
        if (coverUrl != null) {
            str = coverUrl.getCoverUrl();
        } else {
            str = null;
        }
        if (coverUrl == null || coverUrl.getType() != 1) {
            i12 = R$drawable.profile_shape_dotted_line_img;
        } else {
            i12 = com.transsion.usercenter.R$mipmap.profile_staff_avatar_empty;
        }
        m(shapeableImageView, str, i12);
        m1 m1Var2 = this.f69615a;
        if (m1Var2 != null) {
            shapeableImageView2 = m1Var2.f73430f;
        } else {
            shapeableImageView2 = null;
        }
        if (coverUrl2 != null) {
            str2 = coverUrl2.getCoverUrl();
        } else {
            str2 = null;
        }
        if (coverUrl2 == null || coverUrl2.getType() != 1) {
            i13 = R$drawable.profile_shape_dotted_line_img;
        } else {
            i13 = com.transsion.usercenter.R$mipmap.profile_staff_avatar_empty;
        }
        m(shapeableImageView2, str2, i13);
        m1 m1Var3 = this.f69615a;
        if (m1Var3 != null) {
            shapeableImageView3 = m1Var3.f73431g;
        } else {
            shapeableImageView3 = null;
        }
        if (coverUrl3 != null) {
            str3 = coverUrl3.getCoverUrl();
        } else {
            str3 = null;
        }
        if (coverUrl3 == null || coverUrl3.getType() != 1) {
            i14 = R$drawable.profile_shape_dotted_line_img;
        } else {
            i14 = com.transsion.usercenter.R$mipmap.profile_staff_avatar_empty;
        }
        m(shapeableImageView3, str3, i14);
        m1 m1Var4 = this.f69615a;
        if (m1Var4 != null) {
            shapeableImageView4 = m1Var4.f73432h;
        } else {
            shapeableImageView4 = null;
        }
        if (coverUrl4 != null) {
            str4 = coverUrl4.getCoverUrl();
        }
        if (coverUrl4 == null || coverUrl4.getType() != 1) {
            i15 = R$drawable.profile_shape_dotted_line_img;
        } else {
            i15 = com.transsion.usercenter.R$mipmap.profile_staff_avatar_empty;
        }
        m(shapeableImageView4, str4, i15);
        m1 m1Var5 = this.f69615a;
        if (m1Var5 != null && (constraintLayout = m1Var5.f73427c) != null) {
            constraintLayout.setOnClickListener(new bx.b(function0));
        }
    }

    public final void showDownloadsData(int i11, Integer num, b bVar, b bVar2, b bVar3, Function0<Unit> function0) {
        ConstraintLayout constraintLayout;
        Intrinsics.h(function0, "itemClick");
        this.f69616b = i11;
        n(num);
        r(bVar, bVar2, bVar3);
        m1 m1Var = this.f69615a;
        if (m1Var != null && (constraintLayout = m1Var.f73427c) != null) {
            constraintLayout.setOnClickListener(new bx.a(function0));
        }
    }

    public final void showMyRoomData(int i11, boolean z10, Integer num, String str, String str2, String str3, String str4, Function1<? super Integer, Unit> function1) {
        TnTextView tnTextView;
        ConstraintLayout constraintLayout;
        Group group;
        TnTextView tnTextView2;
        Group group2;
        TnTextView tnTextView3;
        Group group3;
        TnTextView tnTextView4;
        TnTextView tnTextView5;
        Integer num2 = num;
        Function1<? super Integer, Unit> function12 = function1;
        Intrinsics.h(function12, "itemClick");
        this.f69616b = i11;
        m1 m1Var = this.f69615a;
        if (!(m1Var == null || (tnTextView5 = m1Var.f73426b) == null)) {
            tnTextView5.setTextById(R$string.profile_add_room);
        }
        n(num);
        if (num2 == null || num.intValue() != 0) {
            q(this, str, str2, str3, str4, 0, 16, (Object) null);
            m1 m1Var2 = this.f69615a;
            if (!(m1Var2 == null || (tnTextView2 = m1Var2.f73426b) == null)) {
                tnTextView2.setVisibility(8);
            }
            m1 m1Var3 = this.f69615a;
            if (!(m1Var3 == null || (group = m1Var3.f73428d) == null)) {
                group.setVisibility(0);
            }
        } else if (z10) {
            m1 m1Var4 = this.f69615a;
            if (!(m1Var4 == null || (tnTextView4 = m1Var4.f73426b) == null)) {
                tnTextView4.setVisibility(0);
            }
            m1 m1Var5 = this.f69615a;
            if (!(m1Var5 == null || (group3 = m1Var5.f73428d) == null)) {
                group3.setVisibility(8);
            }
        } else {
            m1 m1Var6 = this.f69615a;
            if (!(m1Var6 == null || (tnTextView3 = m1Var6.f73426b) == null)) {
                tnTextView3.setVisibility(8);
            }
            m1 m1Var7 = this.f69615a;
            if (!(m1Var7 == null || (group2 = m1Var7.f73428d) == null)) {
                group2.setVisibility(0);
            }
        }
        m1 m1Var8 = this.f69615a;
        if (!(m1Var8 == null || (constraintLayout = m1Var8.f73427c) == null)) {
            constraintLayout.setOnClickListener(new bx.c(function12));
        }
        m1 m1Var9 = this.f69615a;
        if (m1Var9 != null && (tnTextView = m1Var9.f73426b) != null) {
            tnTextView.setOnClickListener(new d(function12));
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public MyRoomView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public MyRoomView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
