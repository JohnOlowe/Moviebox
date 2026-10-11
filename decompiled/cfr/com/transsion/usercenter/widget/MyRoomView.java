/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.constraintlayout.widget.Group;
import bx.a;
import bx.b;
import bx.c;
import bx.d;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.util.h$a;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$mipmap;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.profile.bean.CoverUrl;
import com.transsion.usercenter.widget.MyRoomView$a;
import com.transsion.usercenter.widget.MyRoomView$b;
import ej.f;
import ej.f$a;
import ej.f$b;
import fw.m1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import oh.h;

public final class MyRoomView
extends ConstraintLayout {
    public static final MyRoomView$a Companion;
    public static final int LAYOUT_TYPE_DOWNLOADS = 2;
    public static final int LAYOUT_TYPE_MY_ROOM = 1;
    public static final int LAYOUT_TYPE_WATCHER_LATER = 3;
    public static final int ON_CLICK_TYPE_BTN = 5;
    public static final int ON_CLICK_TYPE_ITEM = 4;
    private m1 a;
    private int b;

    static {
        MyRoomView$a myRoomView$a;
        Companion = myRoomView$a = new MyRoomView$a(null);
    }

    public MyRoomView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public MyRoomView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public MyRoomView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.b = 1;
        int n9 = R$layout.view_my_room_layout;
        View.inflate((Context)object, n9, this);
        this.a = object = m1.a(this);
    }

    public static /* synthetic */ void h(Function0 function0, View view) {
        MyRoomView.s(function0, view);
    }

    public static /* synthetic */ void i(Function0 function0, View view) {
        MyRoomView.o(function0, view);
    }

    public static /* synthetic */ void j(Function1 function1, View view) {
        MyRoomView.t(function1, view);
    }

    public static /* synthetic */ void k(Function1 function1, View view) {
        MyRoomView.u(function1, view);
    }

    private final int l(int n8) {
        int n9 = 1;
        n8 = n8 != n9 ? (n8 != (n9 = 2) ? R$drawable.profile_shape_dotted_line_img : com.transsion.baseui.R$mipmap.ic_default_video) : com.transsion.baseui.R$mipmap.default_audio_ic_9_16;
        return n8;
    }

    private final void m(ImageView imageView, String object, int n8) {
        if (imageView != null) {
            Object object2 = f.a;
            Context context = imageView.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(context, string2);
            object2 = ((f$a)object2).m(context);
            if (object == null) {
                object = "";
            }
            object = ((f$b)object2).g((String)object).i(n8);
            h h9 = h.a;
            object2 = imageView.getContext();
            Intrinsics.g(object2, string2);
            float f9 = 26.0f;
            int n9 = h9.a((Context)object2, f9);
            object = ((f$b)object).m(n9);
            object2 = imageView.getContext();
            Intrinsics.g(object2, string2);
            n8 = h9.a((Context)object2, f9);
            object = ((f$b)object).c(n8);
            ((f$b)object).d(imageView);
        }
    }

    private final void n(Integer object) {
        Object object2 = this.a;
        if (object2 != null && (object2 = ((m1)object2).i) != null) {
            h$a h$a = com.transsion.baseui.util.h.a;
            object = String.valueOf(object);
            object = h$a.a((String)object);
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    private static final void o(Function0 function0, View view) {
        function0.invoke();
    }

    private final void p(String object, String string2, String string3, String string4, int n8) {
        Object object2 = this.a;
        ShapeableImageView shapeableImageView = null;
        object2 = object2 != null ? ((m1)object2).e : null;
        this.m((ImageView)object2, (String)object, n8);
        object = this.a;
        object = object != null ? ((m1)object).f : null;
        this.m((ImageView)object, string2, n8);
        object = this.a;
        object = object != null ? ((m1)object).g : null;
        this.m((ImageView)object, string3, n8);
        object = this.a;
        if (object != null) {
            shapeableImageView = ((m1)object).h;
        }
        this.m(shapeableImageView, string4, n8);
    }

    static /* synthetic */ void q(MyRoomView myRoomView, String string2, String string3, String string4, String string5, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        String string6 = "";
        if (n10 != 0) {
            string2 = string6;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = string6;
        }
        if ((n10 = n9 & 4) != 0) {
            string4 = string6;
        }
        if ((n10 = n9 & 8) != 0) {
            string5 = string6;
        }
        if ((n9 &= 0x10) != 0) {
            n8 = R$drawable.profile_shape_dotted_line_img;
        }
        myRoomView.p(string2, string3, string4, string5, n8);
    }

    private final void r(MyRoomView$b object, MyRoomView$b object2, MyRoomView$b object3) {
        int n8;
        int n9;
        int n10;
        Object object4;
        Object object5 = this.a;
        int n11 = 3;
        Object object6 = "ivUrl1?.url";
        String string2 = null;
        float f9 = 26.0f;
        String string3 = "getContext(...)";
        if (object5 != null && (object5 = ((m1)object5).e) != null) {
            if (object != null) {
                object4 = ((MyRoomView$b)object).b();
            } else {
                n10 = 0;
                object4 = null;
            }
            n10 = TextUtils.isEmpty((CharSequence)object4);
            if (n10 != 0 && object != null) {
                object4 = "ivUrl1.url";
                ((MyRoomView$b)object).c((String)object4);
            }
            object4 = f.a;
            Object object7 = ((View)object5).getContext();
            Intrinsics.g(object7, string3);
            object4 = ((f$a)object4).m((Context)object7);
            if (object == null || (object7 = ((MyRoomView$b)object).b()) == null) {
                object7 = object6;
            }
            object4 = ((f$b)object4).g((String)object7);
            int n12 = object != null ? ((MyRoomView$b)object).a() : n11;
            n12 = this.l(n12);
            object = ((f$b)object4).i(n12);
            object4 = h.a;
            object7 = ((View)object5).getContext();
            Intrinsics.g(object7, string3);
            int n13 = ((h)object4).a((Context)object7, f9);
            object = ((f$b)object).m(n13);
            object7 = ((View)object5).getContext();
            Intrinsics.g(object7, string3);
            n10 = ((h)object4).a((Context)object7, f9);
            object = ((f$b)object).c(n10);
            ((f$b)object).d((ImageView)object5);
        }
        if ((object = this.a) != null && (object = ((m1)object).f) != null) {
            if (object2 != null) {
                object5 = ((MyRoomView$b)object2).b();
            } else {
                n9 = 0;
                object5 = null;
            }
            n9 = TextUtils.isEmpty((CharSequence)object5);
            if (n9 != 0 && object2 != null) {
                object5 = "ivUrl2.url";
                ((MyRoomView$b)object2).c((String)object5);
            }
            object5 = f.a;
            object4 = ((View)object).getContext();
            Intrinsics.g(object4, string3);
            object5 = ((f$a)object5).m((Context)object4);
            if (object2 == null || (object4 = ((MyRoomView$b)object2).b()) == null) {
                object4 = object6;
            }
            object5 = ((f$b)object5).g((String)object4);
            n8 = object2 != null ? ((MyRoomView$b)object2).a() : n11;
            n8 = this.l(n8);
            object2 = ((f$b)object5).i(n8);
            object5 = h.a;
            object4 = ((View)object).getContext();
            Intrinsics.g(object4, string3);
            n10 = ((h)object5).a((Context)object4, f9);
            object2 = ((f$b)object2).m(n10);
            object4 = ((View)object).getContext();
            Intrinsics.g(object4, string3);
            n9 = ((h)object5).a((Context)object4, f9);
            object2 = ((f$b)object2).c(n9);
            ((f$b)object2).d((ImageView)object);
        }
        if ((object = this.a) != null && (object = ((m1)object).g) != null) {
            if (object3 != null) {
                string2 = ((MyRoomView$b)object3).b();
            }
            if ((n8 = TextUtils.isEmpty(string2)) != 0 && object3 != null) {
                object2 = "ivUrl3.url";
                ((MyRoomView$b)object3).c((String)object2);
            }
            object2 = f.a;
            object5 = ((View)object).getContext();
            Intrinsics.g(object5, string3);
            object2 = ((f$a)object2).m((Context)object5);
            if (object3 != null && (object5 = ((MyRoomView$b)object3).b()) != null) {
                object6 = object5;
            }
            object2 = ((f$b)object2).g((String)object6);
            if (object3 != null) {
                n11 = ((MyRoomView$b)object3).a();
            }
            int n14 = this.l(n11);
            object2 = ((f$b)object2).i(n14);
            object3 = h.a;
            object5 = ((View)object).getContext();
            Intrinsics.g(object5, string3);
            n9 = ((h)object3).a((Context)object5, f9);
            object2 = ((f$b)object2).m(n9);
            object5 = ((View)object).getContext();
            Intrinsics.g(object5, string3);
            n14 = ((h)object3).a((Context)object5, f9);
            object2 = ((f$b)object2).c(n14);
            ((f$b)object2).d((ImageView)object);
        }
    }

    private static final void s(Function0 function0, View view) {
        function0.invoke();
    }

    public static /* synthetic */ void showCollectionData$default(MyRoomView myRoomView, int n8, boolean bl, Integer n9, CoverUrl coverUrl, CoverUrl coverUrl2, CoverUrl coverUrl3, CoverUrl coverUrl4, Function0 function0, int n10, Object object) {
        Integer n11;
        int n12 = n10 & 2;
        boolean bl2 = n12 != 0 ? false : bl;
        n12 = n10 & 4;
        Integer n13 = n12 != 0 ? (n11 = Integer.valueOf(0)) : n9;
        n12 = n10 & 8;
        CoverUrl coverUrl5 = n12 != 0 ? null : coverUrl;
        n12 = n10 & 0x10;
        CoverUrl coverUrl6 = n12 != 0 ? null : coverUrl2;
        n12 = n10 & 0x20;
        CoverUrl coverUrl7 = n12 != 0 ? null : coverUrl3;
        n12 = n10 & 0x40;
        CoverUrl coverUrl8 = n12 != 0 ? null : coverUrl4;
        myRoomView.showCollectionData(n8, bl2, n13, coverUrl5, coverUrl6, coverUrl7, coverUrl8, function0);
    }

    public static /* synthetic */ void showDownloadsData$default(MyRoomView myRoomView, int n8, Integer n9, MyRoomView$b myRoomView$b, MyRoomView$b myRoomView$b2, MyRoomView$b myRoomView$b3, Function0 function0, int n10, Object object) {
        if ((n10 &= 2) != 0) {
            n9 = 0;
        }
        myRoomView.showDownloadsData(n8, n9, myRoomView$b, myRoomView$b2, myRoomView$b3, function0);
    }

    public static /* synthetic */ void showMyRoomData$default(MyRoomView myRoomView, int n8, boolean bl, Integer n9, String string2, String string3, String string4, String string5, Function1 function1, int n10, Object object) {
        Integer n11;
        int n12 = n10 & 2;
        String string6 = null;
        boolean bl2 = n12 != 0 ? false : bl;
        n12 = n10 & 4;
        Integer n13 = n12 != 0 ? (n11 = Integer.valueOf(0)) : n9;
        n12 = n10 & 8;
        string6 = "";
        String string7 = n12 != 0 ? string6 : string2;
        n12 = n10 & 0x10;
        String string8 = n12 != 0 ? string6 : string3;
        n12 = n10 & 0x20;
        String string9 = n12 != 0 ? string6 : string4;
        n12 = n10 & 0x40;
        String string10 = n12 != 0 ? string6 : string5;
        myRoomView.showMyRoomData(n8, bl2, n13, string7, string8, string9, string10, function1);
    }

    private static final void t(Function1 function1, View object) {
        object = 4;
        function1.invoke(object);
    }

    private static final void u(Function1 function1, View object) {
        object = 5;
        function1.invoke(object);
    }

    public final void resetUserUi() {
        int n8;
        Object object;
        Object object2;
        int n9;
        Object object3 = this.a;
        if (object3 != null && (object3 = ((m1)object3).h) != null) {
            jg.c.k((View)object3);
        }
        object3 = this.a;
        ViewGroup.LayoutParams layoutParams = null;
        if (object3 != null && (object3 = ((m1)object3).j) != null) {
            object3 = ((View)object3).getParent();
        } else {
            n9 = 0;
            object3 = null;
        }
        boolean bl = object3 instanceof ConstraintLayout;
        if (bl) {
            object3 = (ConstraintLayout)object3;
        } else {
            n9 = 0;
            object3 = null;
        }
        if (object3 != null) {
            object2 = ((View)object3).getLayoutParams();
            object = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams";
            Intrinsics.f(object2, (String)object);
            ((ViewGroup.LayoutParams)object2).width = n8 = dk.a.b(162);
            ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
        }
        if ((object3 = this.a) != null && (object3 = ((m1)object3).h) != null) {
            object3 = ((View)object3).getLayoutParams();
        } else {
            n9 = 0;
            object3 = null;
        }
        object2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
        Intrinsics.f(object3, (String)object2);
        object3 = (ConstraintLayout$b)object3;
        n8 = dk.a.b(32);
        ((ViewGroup.MarginLayoutParams)object3).setMarginEnd(n8);
        object = this.a;
        if (object != null && (object = ((m1)object).h) != null) {
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object3);
        }
        if ((object3 = this.a) != null && (object3 = ((m1)object3).i) != null) {
            object3 = ((View)object3).getLayoutParams();
        } else {
            n9 = 0;
            object3 = null;
        }
        Intrinsics.f(object3, (String)object2);
        object3 = (ConstraintLayout$b)object3;
        ((ConstraintLayout$b)object3).t = n8 = -1;
        ((ConstraintLayout$b)object3).j = n8;
        ((ConstraintLayout$b)object3).s = n8 = R$id.ivPlaceholder4;
        ((ConstraintLayout$b)object3).i = n8;
        ((ConstraintLayout$b)object3).l = n8;
        n8 = 0;
        ((ConstraintLayout$b)object3).v = 0;
        ((ViewGroup.MarginLayoutParams)object3).topMargin = 0;
        object = this.a;
        if (object != null && (object = ((m1)object).i) != null) {
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object3);
        }
        if ((object3 = this.a) != null && (object3 = ((m1)object3).e) != null) {
            object3 = ((View)object3).getLayoutParams();
        } else {
            n9 = 0;
            object3 = null;
        }
        Intrinsics.f(object3, (String)object2);
        object3 = (ConstraintLayout$b)object3;
        ((ConstraintLayout$b)object3).j = n8 = R$id.tvTitle;
        ((ViewGroup.MarginLayoutParams)object3).topMargin = n8 = dk.a.b(12);
        object = this.a;
        if (object != null && (object = ((m1)object).e) != null) {
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object3);
        }
        if ((object3 = this.a) != null && (object3 = ((m1)object3).b) != null) {
            layoutParams = ((View)object3).getLayoutParams();
        }
        Intrinsics.f(layoutParams, (String)object2);
        layoutParams = layoutParams;
        layoutParams.j = n9 = R$id.tvTitle;
        object3 = this.a;
        if (object3 != null && (object3 = ((m1)object3).b) != null) {
            ((View)object3).setLayoutParams(layoutParams);
        }
    }

    public final void setTitle(int n8) {
        Object object = this.a;
        if (object != null && (object = ((m1)object).j) != null) {
            ((TnTextView)object).setTextById(n8);
        }
    }

    public final void showCollectionData(int n8, boolean bl, Integer object, CoverUrl coverUrl, CoverUrl coverUrl2, CoverUrl coverUrl3, CoverUrl coverUrl4, Function0 function0) {
        int n9;
        int n10;
        Intrinsics.h(function0, "itemClick");
        this.b = n8;
        this.n((Integer)object);
        Object object2 = this.a;
        Object object3 = null;
        if (object2 != null) {
            object2 = ((m1)object2).e;
        } else {
            n8 = 0;
            object2 = null;
        }
        if (coverUrl != null) {
            object = coverUrl.getCoverUrl();
        } else {
            n10 = 0;
            object = null;
        }
        int n11 = 1;
        n9 = coverUrl != null && (n9 = coverUrl.getType()) == n11 ? R$mipmap.profile_staff_avatar_empty : R$drawable.profile_shape_dotted_line_img;
        this.m((ImageView)object2, (String)object, n9);
        object2 = this.a;
        if (object2 != null) {
            object2 = ((m1)object2).f;
        } else {
            n8 = 0;
            object2 = null;
        }
        if (coverUrl2 != null) {
            object = coverUrl2.getCoverUrl();
        } else {
            n10 = 0;
            object = null;
        }
        n9 = coverUrl2 != null && (n9 = coverUrl2.getType()) == n11 ? R$mipmap.profile_staff_avatar_empty : R$drawable.profile_shape_dotted_line_img;
        this.m((ImageView)object2, (String)object, n9);
        object2 = this.a;
        if (object2 != null) {
            object2 = ((m1)object2).g;
        } else {
            n8 = 0;
            object2 = null;
        }
        if (coverUrl3 != null) {
            object = coverUrl3.getCoverUrl();
        } else {
            n10 = 0;
            object = null;
        }
        n9 = coverUrl3 != null && (n9 = coverUrl3.getType()) == n11 ? R$mipmap.profile_staff_avatar_empty : R$drawable.profile_shape_dotted_line_img;
        this.m((ImageView)object2, (String)object, n9);
        object2 = this.a;
        if (object2 != null) {
            object2 = ((m1)object2).h;
        } else {
            n8 = 0;
            object2 = null;
        }
        if (coverUrl4 != null) {
            object3 = coverUrl4.getCoverUrl();
        }
        n10 = coverUrl4 != null && (n10 = coverUrl4.getType()) == n11 ? R$mipmap.profile_staff_avatar_empty : R$drawable.profile_shape_dotted_line_img;
        this.m((ImageView)object2, (String)object3, n10);
        object2 = this.a;
        if (object2 != null && (object2 = ((m1)object2).c) != null) {
            object3 = new b(function0);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        }
    }

    public final void showDownloadsData(int n8, Integer object, MyRoomView$b myRoomView$b, MyRoomView$b myRoomView$b2, MyRoomView$b myRoomView$b3, Function0 function0) {
        String string2 = "itemClick";
        Intrinsics.h(function0, string2);
        this.b = n8;
        this.n((Integer)object);
        this.r(myRoomView$b, myRoomView$b2, myRoomView$b3);
        Object object2 = this.a;
        if (object2 != null && (object2 = ((m1)object2).c) != null) {
            object = new a(function0);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
    }

    public final void showMyRoomData(int n8, boolean bl, Integer n9, String string2, String string3, String string4, String string5, Function1 function1) {
        int n10;
        MyRoomView myRoomView = this;
        Object object = n9;
        Function1 function12 = function1;
        Intrinsics.h(function1, "itemClick");
        this.b = n8;
        Object object2 = this.a;
        if (object2 != null && (object2 = ((m1)object2).b) != null) {
            int n11 = R$string.profile_add_room;
            ((TnTextView)object2).setTextById(n11);
        }
        this.n(n9);
        int n12 = 8;
        if (object != null && (n10 = n9.intValue()) == 0) {
            if (bl) {
                object = myRoomView.a;
                if (object != null && (object = ((m1)object).b) != null) {
                    ((View)object).setVisibility(0);
                }
                if ((object = myRoomView.a) != null && (object = ((m1)object).d) != null) {
                    ((Group)object).setVisibility(n12);
                }
            } else {
                object = myRoomView.a;
                if (object != null && (object = ((m1)object).b) != null) {
                    ((View)object).setVisibility(n12);
                }
                if ((object = myRoomView.a) != null && (object = ((m1)object).d) != null) {
                    ((Group)object).setVisibility(0);
                }
            }
        } else {
            int n13 = 16;
            object = this;
            object2 = string2;
            MyRoomView.q(this, string2, string3, string4, string5, 0, n13, null);
            object = myRoomView.a;
            if (object != null && (object = ((m1)object).b) != null) {
                ((View)object).setVisibility(n12);
            }
            if ((object = myRoomView.a) != null && (object = ((m1)object).d) != null) {
                ((Group)object).setVisibility(0);
            }
        }
        if ((object = myRoomView.a) != null && (object = ((m1)object).c) != null) {
            object2 = new c(function12);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = myRoomView.a) != null && (object = ((m1)object).b) != null) {
            object2 = new d(function12);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }
}

