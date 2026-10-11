/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.video;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.R$style;
import com.transsion.ad.bidding.video.n;
import com.transsion.ad.bidding.video.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import oi.a;

public final class BiddingCloseAdDialog
extends DialogFragment {
    private Function0 a;
    private Function0 b;
    private AppCompatTextView c;
    private AppCompatTextView d;

    public BiddingCloseAdDialog() {
        int n8 = R$layout.dialog_video_cloase_ad_layout;
        super(n8);
    }

    public static /* synthetic */ void X(BiddingCloseAdDialog biddingCloseAdDialog, View view) {
        BiddingCloseAdDialog.Z(biddingCloseAdDialog, view);
    }

    public static /* synthetic */ void Y(BiddingCloseAdDialog biddingCloseAdDialog, View view) {
        BiddingCloseAdDialog.a0(biddingCloseAdDialog, view);
    }

    private static final void Z(BiddingCloseAdDialog object, View view) {
        object = ((BiddingCloseAdDialog)object).b;
        if (object != null) {
            object = (Unit)object.invoke();
        }
    }

    private static final void a0(BiddingCloseAdDialog object, View view) {
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((BiddingCloseAdDialog)object).a;
        if (object != null) {
            object = (Unit)object.invoke();
        }
    }

    private final void d0(FragmentManager fragmentManager, String string2) {
        block6: {
            IllegalStateException illegalStateException2;
            block8: {
                Exception exception2;
                block7: {
                    block5: {
                        fragmentManager.g0();
                        boolean bl = this.isAdded();
                        if (bl) break block5;
                        Fragment fragment = fragmentManager.k0(string2);
                        if (fragment != null) break block5;
                        try {
                            this.show(fragmentManager, string2);
                            break block6;
                        }
                        catch (Exception exception2) {
                            break block7;
                        }
                        catch (IllegalStateException illegalStateException2) {
                            break block8;
                        }
                    }
                    return;
                }
                exception2.printStackTrace();
                break block6;
            }
            illegalStateException2.printStackTrace();
        }
    }

    public final BiddingCloseAdDialog b0(Function0 function0, Function0 function02) {
        Intrinsics.h(function0, "closeAdCallback");
        Intrinsics.h(function02, "resumeAdCallback");
        this.b = function0;
        this.a = function02;
        return this;
    }

    public final void c0(Context object, String string2) {
        block8: {
            boolean bl = object instanceof FragmentActivity;
            if (bl) {
                Object object2 = object;
                object2 = (FragmentActivity)object;
                boolean bl2 = ((Activity)object2).isFinishing();
                if (!bl2 && !(bl = ((Activity)object2).isDestroyed())) {
                    IllegalStateException illegalStateException2;
                    block10: {
                        object = (FragmentActivity)object;
                        object = ((FragmentActivity)object).getSupportFragmentManager();
                        object2 = "getSupportFragmentManager(...)";
                        Intrinsics.g(object, (String)object2);
                        try {
                            this.d0((FragmentManager)object, string2);
                            break block8;
                        }
                        catch (Exception exception) {
                        }
                        catch (IllegalStateException illegalStateException2) {
                            break block10;
                        }
                        exception.printStackTrace();
                        break block8;
                    }
                    illegalStateException2.printStackTrace();
                }
            }
        }
    }

    public final String getClassTag() {
        String string2 = BiddingCloseAdDialog.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = R$style.ad_center_DialogStyle;
        this.setStyle(0, n8);
        a a9 = oi.a.a;
        object = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> onCreate() --> \u89c2\u770b\u5e7f\u544a\u5f39\u7a97");
        String string2 = stringBuilder.toString();
        oi.a.o(a9, "ad_v", string2, 0, false, 4, null);
    }

    public void onViewCreated(View view, Bundle object) {
        int n8;
        Object object2 = "view";
        Intrinsics.h(view, (String)object2);
        super.onViewCreated(view, (Bundle)object);
        object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            n8 = -2;
            ((Window)object).setLayout(n8, n8);
        }
        if ((object = this.getDialog()) != null && (object = ((Dialog)object).getWindow()) != null) {
            n8 = 17;
            ((Window)object).setGravity(n8);
        }
        if ((object = this.getDialog()) != null) {
            n8 = 0;
            object2 = null;
            ((Dialog)object).setCancelable(false);
        }
        int n9 = R$id.tvCloseAd;
        this.d = object = (AppCompatTextView)view.findViewById(n9);
        if (object != null) {
            object2 = new n(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        n9 = R$id.tvResumeAd;
        view = (AppCompatTextView)view.findViewById(n9);
        this.c = view;
        if (view != null) {
            object = new o(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
    }
}

