/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import android.net.Network;
import android.net.NetworkCapabilities;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.bean.UGCFilterVideoItem;
import com.transsion.home.fragment.filter.UGCFilterFragment;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;
import r6.f;

public final class UGCFilterFragment$g
implements n {
    final /* synthetic */ UGCFilterFragment a;

    UGCFilterFragment$g(UGCFilterFragment uGCFilterFragment) {
        this.a = uGCFilterFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        boolean bl;
        Object object3 = "network";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "networkCapabilities");
        object = this.a;
        boolean bl2 = ((Fragment)object).isResumed();
        if (!bl2) {
            return;
        }
        object = UGCFilterFragment.N0(this.a);
        if (object != null) {
            c.g((View)object);
        }
        object = UGCFilterFragment.H0(this.a);
        boolean bl3 = false;
        object2 = null;
        if (object != null) {
            object = ((BaseQuickAdapter)object).getData();
        } else {
            bl2 = false;
            object = null;
        }
        object3 = object;
        object3 = (Collection)object;
        if (object3 != null && !(bl = object3.isEmpty())) {
            if ((object = (UGCFilterVideoItem)CollectionsKt.v0((List)object)) != null) {
                object3 = ((UGCFilterVideoItem)object).getChannelId();
            } else {
                bl = false;
                object3 = null;
            }
            Object object4 = UGCFilterFragment.I0(this.a);
            bl = Intrinsics.c(object3, object4);
            object4 = UGCFilterFragment.M0(this.a);
            if (object4 != null) {
                if (object != null) {
                    object2 = ((UGCFilterVideoItem)object).getSelectItems();
                }
                bl2 = Intrinsics.c(object2, object4);
            } else {
                bl2 = false;
                object = null;
            }
            if (bl && bl2) {
                object = UGCFilterFragment.H0(this.a);
                if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                    ((f)object).w();
                }
            } else {
                object = this.a;
                bl3 = true;
                UGCFilterFragment.T0((UGCFilterFragment)object, bl3);
            }
        } else {
            object = this.a;
            UGCFilterFragment.S0((UGCFilterFragment)object);
        }
    }

    public void onDisconnected() {
    }
}

