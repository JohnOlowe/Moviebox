/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.adapter;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.RequestBuilder;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.transfer.R$id;
import com.transsion.transfer.R$layout;
import com.transsion.transfer.R$mipmap;
import com.transsion.transfer.R$string;
import com.transsion.transfer.impl.adapter.a;
import com.transsion.transfer.impl.entity.FileData;
import ej.d;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;

public final class b
extends BaseQuickAdapter {
    private final n0 F;
    private final boolean G;
    private Function1 H;

    public b(n0 n02, boolean bl, CopyOnWriteArrayList copyOnWriteArrayList) {
        Intrinsics.h(n02, "scope");
        Intrinsics.h(copyOnWriteArrayList, "data");
        int n8 = R$layout.adapter_transfer_file_state;
        super(n8, copyOnWriteArrayList);
        this.F = n02;
        this.G = bl;
    }

    public static /* synthetic */ void B1(b b9, FileData fileData, View view) {
        b.D1(b9, fileData, view);
    }

    private static final void D1(b object, FileData fileData, View view) {
        object = ((b)object).H;
        if (object != null) {
            object.invoke(fileData);
        }
    }

    private final int F1(FileData fileData) {
        int n8;
        long l8 = fileData.getDownloadSize();
        long l9 = 0L;
        l8 = RangesKt.g(l8, l9);
        l9 = fileData.getFileSize();
        long l10 = 1L;
        try {
            l9 = RangesKt.g(l9, l10);
        }
        catch (Exception exception) {
            n8 = 0;
            float f9 = 0.0f;
            fileData = null;
        }
        float f10 = l8;
        float f11 = l9;
        f10 /= f11;
        f11 = 100.0f;
        n8 = (int)(f10 *= f11);
        return n8;
    }

    private final int G1() {
        int n8;
        Locale locale = Locale.getDefault();
        int n9 = TextUtils.getLayoutDirectionFromLocale(locale);
        n9 = n9 == (n8 = 1) ? 0x800005 : 0x800003;
        return n9;
    }

    protected void C1(BaseViewHolder object, FileData fileData) {
        Object object2;
        Intrinsics.h(object, "holder");
        Intrinsics.h(fileData, "item");
        int n8 = R$id.file_image;
        Object object3 = (ShapeableImageView)((BaseViewHolder)object).getView(n8);
        int n9 = this.G;
        boolean n10 = false;
        Object object4 = null;
        CharSequence charSequence = null;
        int n11 = 2;
        String string2 = "/";
        if (n9 != 0) {
            String string3;
            object2 = fileData.getCoverUrl();
            n9 = object2.length();
            if (n9 > 0 && (n9 = (int)(((File)(object2 = new File(string3 = fileData.getCoverUrl()))).exists() ? 1 : 0)) != 0) {
                object2 = ImageView.ScaleType.CENTER_CROP;
                ((ImageView)object3).setScaleType((ImageView.ScaleType)((Object)object2));
                object2 = fileData.getCoverUrl();
                n9 = StringsKt.W((String)object2, string2, false, n11, null) ? 1 : 0;
                if (n9 != 0) {
                    object2 = ej.a.a((View)object3);
                    charSequence = fileData.getCoverUrl();
                    object4 = new File((String)charSequence);
                    object2 = ((d)object2).n((File)object4);
                    ((RequestBuilder)object2).into((ImageView)object3);
                } else {
                    object2 = ej.a.a((View)object3);
                    object4 = fileData.getCoverUrl();
                    object2 = ((d)object2).q((String)object4);
                    ((RequestBuilder)object2).into((ImageView)object3);
                }
            } else {
                object2 = fileData.getCoverFile();
                boolean bl = ((File)object2).exists();
                if (bl) {
                    object4 = ImageView.ScaleType.CENTER_CROP;
                    ((ImageView)object3).setScaleType((ImageView.ScaleType)((Object)object4));
                    object4 = ej.a.a((View)object3);
                    object2 = ((d)object4).n((File)object2);
                    ((RequestBuilder)object2).into((ImageView)object3);
                } else {
                    object2 = ImageView.ScaleType.CENTER;
                    ((ImageView)object3).setScaleType((ImageView.ScaleType)((Object)object2));
                    n9 = R$mipmap.transfer_img_loading_error;
                    ((AppCompatImageView)object3).setImageResource(n9);
                    object3 = Unit.a;
                }
            }
        } else {
            object2 = fileData.getCoverFile();
            boolean bl = ((File)object2).exists();
            if (bl) {
                object4 = ImageView.ScaleType.CENTER_CROP;
                ((ImageView)object3).setScaleType((ImageView.ScaleType)((Object)object4));
                object4 = ej.a.a((View)object3);
                object2 = ((d)object4).n((File)object2);
                ((RequestBuilder)object2).into((ImageView)object3);
            } else {
                object2 = fileData.getCoverUrl();
                n9 = object2.length();
                if (n9 > 0 && (n9 = (int)(StringsKt.W((String)(object2 = fileData.getCoverUrl()), string2, false, n11, null) ? 1 : 0)) != 0 && (n9 = (int)(((File)(object2 = new File((String)(object4 = fileData.getCoverUrl())))).exists() ? 1 : 0)) != 0) {
                    object2 = ej.a.a((View)object3);
                    charSequence = fileData.getCoverUrl();
                    object4 = new File((String)charSequence);
                    object2 = ((d)object2).n((File)object4);
                    ((RequestBuilder)object2).into((ImageView)object3);
                } else {
                    object2 = ImageView.ScaleType.CENTER;
                    ((ImageView)object3).setScaleType((ImageView.ScaleType)((Object)object2));
                    n9 = R$mipmap.transfer_img_loading_error;
                    ((AppCompatImageView)object3).setImageResource(n9);
                    object3 = Unit.a;
                }
            }
        }
        n8 = R$id.file_name;
        object3 = (TextView)((BaseViewHolder)object).getView(n8);
        object2 = fileData.getFileShowName();
        ((TextView)object3).setText((CharSequence)object2);
        n9 = this.G1();
        ((TextView)object3).setGravity(n9);
        n8 = R$id.file_trans_ratio;
        object3 = (TextView)((BaseViewHolder)object).getView(n8);
        n9 = fileData.getState();
        if (n9 == n11) {
            long l8 = fileData.getDownloadSize();
            object2 = this.E1(l8);
            long l9 = fileData.getFileSize();
            object4 = this.E1(l9);
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object2);
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append((String)object4);
            object2 = ((StringBuilder)charSequence).toString();
        } else {
            long l10 = fileData.getFileSize();
            object2 = this.E1(l10);
        }
        ((TextView)object3).setText((CharSequence)object2);
        n8 = R$id.file_trans_ratio_pb;
        object3 = (ProgressBar)((BaseViewHolder)object).getView(n8);
        n9 = this.F1(fileData);
        ((ProgressBar)object3).setProgress(n9);
        n9 = fileData.getState();
        int n12 = 4;
        if (n9 == n12) {
            c.h((View)object3);
        } else {
            c.k((View)object3);
        }
        n8 = R$id.file_trans_retry;
        object3 = (ImageView)((BaseViewHolder)object).getView(n8);
        n9 = fileData.getState();
        int n13 = 3;
        if (n9 == n13) {
            c.k((View)object3);
        } else {
            c.h((View)object3);
        }
        object2 = new a(this, fileData);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
        n8 = R$id.file_trans_state;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        n8 = fileData.getState();
        if (n8 != 0) {
            switch (n8) {
                default: {
                    object3 = ((View)object).getContext();
                    n9 = R$string.transfer_connecting;
                    object3 = ((Context)object3).getString(n9);
                    break;
                }
                case 7: {
                    object3 = ((View)object).getContext();
                    n9 = R$string.transfer_space_limit;
                    object3 = ((Context)object3).getString(n9);
                    break;
                }
                case 6: {
                    object3 = ((View)object).getContext();
                    n9 = R$string.transfer_no_file;
                    object3 = ((Context)object3).getString(n9);
                    break;
                }
                case 5: {
                    object3 = ((View)object).getContext();
                    n9 = R$string.transfer_disconnect;
                    object3 = ((Context)object3).getString(n9);
                    break;
                }
                case 4: {
                    object3 = ((View)object).getContext();
                    n9 = R$string.transfer_finished;
                    object3 = ((Context)object3).getString(n9);
                    break;
                }
                case 3: {
                    object3 = ((View)object).getContext();
                    n9 = R$string.transfer_fail;
                    object3 = ((Context)object3).getString(n9);
                    break;
                }
                case 2: {
                    object3 = ((View)object).getContext();
                    n9 = this.G ? 1 : 0;
                    n9 = n9 != 0 ? R$string.transfer_server_transferring : R$string.transfer_receiver_transferring;
                    object3 = ((Context)object3).getString(n9);
                    break;
                }
            }
        } else {
            object3 = ((View)object).getContext();
            n9 = R$string.transfer_connecting;
            object3 = ((Context)object3).getString(n9);
        }
        ((TextView)object).setText((CharSequence)object3);
        int n14 = fileData.getState();
        object3 = "#2ADC66";
        if (n14 != 0) {
            object2 = "#F03930";
            switch (n14) {
                default: {
                    break;
                }
                case 3: 
                case 5: 
                case 6: 
                case 7: {
                    object3 = object2;
                    break;
                }
                case 4: {
                    object3 = "#8E8E8E";
                }
                case 2: 
            }
        }
        n14 = Color.parseColor((String)object3);
        ((TextView)object).setTextColor(n14);
    }

    public final String E1(long l8) {
        double d9 = (double)RangesKt.g(l8, 1L) / 1048576.0;
        Object[] objectArray = StringCompanionObject.a;
        Object object = Double.valueOf(d9);
        int n8 = 1;
        objectArray = new Object[n8];
        objectArray[0] = object;
        object = Arrays.copyOf(objectArray, n8);
        object = String.format("%.1fMB", object);
        Intrinsics.g(object, "format(...)");
        return object;
    }

    public final void H1() {
        boolean bl;
        Iterator iterator = ((Iterable)this.getData()).iterator();
        while (bl = iterator.hasNext()) {
            int n8;
            FileData fileData = (FileData)iterator.next();
            int n9 = fileData.getState();
            if (n9 == (n8 = 4)) continue;
            n9 = 5;
            fileData.setState(n9);
        }
        this.notifyDataSetChanged();
    }

    public final void I1(String object, FileData fileData) {
        Object object2;
        int n8;
        Object object3;
        block2: {
            Intrinsics.h(object, "filePath");
            Intrinsics.h(fileData, "changeInfo");
            object3 = ((Iterable)this.getData()).iterator();
            while ((n8 = object3.hasNext()) != 0) {
                Object object4 = object2 = object3.next();
                object4 = ((FileData)object2).getFileRemotePath();
                boolean bl = Intrinsics.c(object4, object);
                if (!bl) continue;
                break block2;
            }
            n8 = 0;
            object2 = null;
        }
        object2 = (FileData)object2;
        if (object2 != null) {
            object = this.getData();
            int n9 = object.indexOf(object2);
            object3 = (FileData)this.getData().get(n9);
            n8 = fileData.getState();
            ((FileData)object3).setState(n8);
            long l8 = fileData.getDownloadSize();
            ((FileData)object3).setDownloadSize(l8);
            l8 = fileData.getFileSize();
            ((FileData)object3).setFileSize(l8);
            this.notifyItemChanged(n9);
        }
    }

    public final void J1(Function1 function1) {
        this.H = function1;
    }
}

