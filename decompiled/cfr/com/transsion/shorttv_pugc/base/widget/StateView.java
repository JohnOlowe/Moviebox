/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.LinearLayoutCompat$a;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.R$styleable;
import com.transsion.shorttv_pugc.base.widget.StateView$a;
import com.transsion.shorttv_pugc.base.widget.l;
import ct.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.q;

public class StateView
extends FrameLayout {
    public static final StateView$a Companion;
    public static final int LOCATION_LABEL_FLOATING_LAYER = 3;
    public static final int LOCATION_LABEL_FULL_SCREEN = 1;
    public static final int LOCATION_LABEL_HALF_SCREEN = 2;
    public static final int LOCATION_LABEL_HALF_SCREEN_NONE = 5;
    public static final int LOCATION_LABEL_HALF_SCREEN_NONE_SMALL = 6;
    public static final int LOCATION_LABEL__FULL_SCREEN_WITH_STATUS_BAR = 4;
    public static final int STATE_TYPE_ERROR_DATA = 3;
    public static final int STATE_TYPE_NO_DATA = 2;
    public static final int STATE_TYPE_NO_DATA_WITH_RETRY = 4;
    public static final int STATE_TYPE_NO_NETWORK = 1;
    private q a;
    private int b;

    static {
        StateView$a stateView$a;
        Companion = stateView$a = new StateView$a(null);
    }

    public StateView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public StateView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public StateView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        Object object = LayoutInflater.from(this.getContext());
        int n9 = R$layout.short_tv_default_state_view_layout;
        object = ((LayoutInflater)object).inflate(n9, (ViewGroup)this);
        n9 = R$id.stateRoot;
        this.a = object = q.a((LinearLayoutCompat)((View)object).findViewById(n9));
        this.b = n8 = R$mipmap.short_tv_ic_no_content;
        this.b(context, attributeSet);
    }

    public static /* synthetic */ void a(Function0 function0, View view) {
        StateView.c(function0, view);
    }

    private static final void c(Function0 function0, View view) {
        function0.invoke();
    }

    private final void setDefaultImageMargin(int n8) {
        Object object = this.a;
        if (object != null) {
            object = ((q)object).b.getLayoutParams();
            int n9 = object instanceof LinearLayoutCompat$a;
            object = n9 != 0 ? (LinearLayoutCompat$a)object : null;
            n9 = 0;
            switch (n8) {
                default: {
                    break;
                }
                case 6: {
                    if (object != null) {
                        ((LinearLayout.LayoutParams)object).topMargin = 0;
                    }
                    if (object == null) break;
                    float f9 = 200.0f;
                    ((LinearLayout.LayoutParams)object).width = n8 = a0.a(f9);
                    break;
                }
                case 5: {
                    if (object == null) break;
                    ((LinearLayout.LayoutParams)object).topMargin = 0;
                    break;
                }
                case 4: {
                    if (object == null) break;
                    float f10 = 172.0f;
                    n8 = a0.a(f10);
                    n9 = d.c();
                    ((LinearLayout.LayoutParams)object).topMargin = n8 += n9;
                    break;
                }
                case 3: {
                    if (object == null) break;
                    float f11 = 48.0f;
                    ((LinearLayout.LayoutParams)object).topMargin = n8 = a0.a(f11);
                    break;
                }
                case 2: {
                    if (object == null) break;
                    float f12 = 72.0f;
                    ((LinearLayout.LayoutParams)object).topMargin = n8 = a0.a(f12);
                    break;
                }
                case 1: {
                    if (object == null) break;
                    float f13 = 128.0f;
                    ((LinearLayout.LayoutParams)object).topMargin = n8 = a0.a(f13);
                }
            }
        }
    }

    public static /* synthetic */ void showData$default(StateView object, int n8, int n9, boolean bl, String string2, String string3, int n10, Object object2) {
        if (object2 == null) {
            if ((n10 &= 0x10) != 0) {
                string3 = "";
            }
            ((StateView)object).showData(n8, n9, bl, string2, string3);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showData");
        throw object;
    }

    protected void b(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        int[] nArray = R$styleable.StateView;
        object = ((Context)object).obtainStyledAttributes(attributeSet, nArray);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n8 = R$styleable.StateView_screen_type;
        n8 = ((TypedArray)object).getInt(n8, 0);
        this.setDefaultImageMargin(n8);
        ((TypedArray)object).recycle();
    }

    protected final q getMViewBinding() {
        return this.a;
    }

    protected int getNoContentResId() {
        return this.b;
    }

    public final void retry(Function0 function0) {
        Intrinsics.h(function0, "onClick");
        Object object = this.a;
        if (object != null && (object = ((q)object).e) != null) {
            l l8 = new l(function0);
            ((View)object).setOnClickListener(l8);
        }
    }

    protected final void setMViewBinding(q q8) {
        this.a = q8;
    }

    protected void setNoContentResId(int n8) {
        this.b = n8;
    }

    public final void setReTryTxt(String string2) {
        Intrinsics.h(string2, "txt");
        Object object = this.a;
        if (object != null && (object = ((q)object).e) != null) {
            ((TextView)object).setText(string2);
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void showData(int n8, int n9, boolean bl, String string2, String string3) {
        String string4;
        void var4_12;
        Intrinsics.h(var4_12, "title");
        Intrinsics.h(string4, "desc");
        q q8 = this.a;
        if (q8 != null) {
            this.setDefaultImageMargin(n9);
            Object object = q8.b;
            int n10 = 1;
            if (n8 != n10) {
                n10 = 2;
                if (n8 != n10) {
                    n10 = 3;
                    if (n8 != n10) {
                        n10 = 4;
                        if (n8 == n10) {
                            n8 = this.getNoContentResId();
                            ((AppCompatImageView)object).setImageResource(n8);
                            Object object2 = q8.d;
                            boolean bl2 = TextUtils.isEmpty(string4);
                            if (bl2) {
                                object = ((View)object).getResources();
                                int n11 = R$string.short_tv_no_content;
                                string4 = ((Resources)object).getString(n11);
                            }
                            ((TextView)object2).setText(string4);
                            object2 = this.a;
                            if (object2 != null && (object2 = ((q)object2).e) != null) {
                                ct.b.d((View)object2);
                            }
                        }
                    } else {
                        n8 = R$mipmap.short_tv_ic_no_error;
                        ((AppCompatImageView)object).setImageResource(n8);
                        Object object3 = q8.d;
                        boolean bl3 = TextUtils.isEmpty(string4);
                        if (bl3) {
                            object = ((View)object).getResources();
                            int n12 = R$string.short_tv_no_network_toast;
                            string4 = ((Resources)object).getString(n12);
                        }
                        ((TextView)object3).setText(string4);
                        object3 = this.a;
                        if (object3 != null && (object3 = ((q)object3).e) != null) {
                            ct.b.d((View)object3);
                        }
                    }
                } else {
                    n8 = this.getNoContentResId();
                    ((AppCompatImageView)object).setImageResource(n8);
                    Object object4 = q8.d;
                    boolean bl4 = TextUtils.isEmpty(string4);
                    if (bl4) {
                        object = ((View)object).getResources();
                        int n13 = R$string.short_tv_no_content;
                        string4 = ((Resources)object).getString(n13);
                    }
                    ((TextView)object4).setText(string4);
                    object4 = this.a;
                    if (object4 != null && (object4 = ((q)object4).e) != null) {
                        ct.b.b((View)object4);
                    }
                }
            } else {
                n8 = R$mipmap.short_tv_ic_no_network;
                ((AppCompatImageView)object).setImageResource(n8);
                Object object5 = q8.d;
                boolean bl5 = TextUtils.isEmpty(string4);
                if (bl5) {
                    object = ((View)object).getResources();
                    int n14 = R$string.short_tv_no_network_toast;
                    string4 = ((Resources)object).getString(n14);
                }
                ((TextView)object5).setText(string4);
                object5 = this.a;
                if (object5 != null && (object5 = ((q)object5).e) != null) {
                    ct.b.d((View)object5);
                }
            }
        }
    }

    public final void upDateEmptyDescText(String string2) {
        Intrinsics.h(string2, "txt");
        Object object = this.a;
        if (object != null && (object = ((q)object).d) != null) {
            ((TextView)object).setText(string2);
        }
    }

    public final void updateNoContentResId(int n8) {
        this.setNoContentResId(n8);
    }
}

