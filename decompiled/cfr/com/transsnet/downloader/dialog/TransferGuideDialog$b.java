/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.dialog.TransferGuideDialog$b$a;
import kotlin.jvm.internal.Intrinsics;

public final class TransferGuideDialog$b
extends RecyclerView$Adapter {
    private final Integer[] a;

    public TransferGuideDialog$b(Integer[] integerArray) {
        Intrinsics.h(integerArray, "dataList");
        this.a = integerArray;
    }

    public void g(TransferGuideDialog$b$a object, int n8) {
        Intrinsics.h(object, "holder");
        Object object2 = this.a[n8];
        ((Integer)object2).intValue();
        object2 = Glide.with(((TransferGuideDialog$b$a)object).f()).load((Integer)object2);
        object = ((TransferGuideDialog$b$a)object).f();
        ((RequestBuilder)object2).into((ImageView)object);
    }

    public int getItemCount() {
        return this.a.length;
    }

    public TransferGuideDialog$b$a h(ViewGroup view, int n8) {
        Intrinsics.h(view, "parent");
        Object object = LayoutInflater.from(view.getContext());
        int n9 = R$layout.adapter_transfer_tips_dialog_item;
        view = ((LayoutInflater)object).inflate(n9, (ViewGroup)view, false);
        Intrinsics.g(view, "inflate(...)");
        object = new TransferGuideDialog$b$a(view);
        return object;
    }
}

