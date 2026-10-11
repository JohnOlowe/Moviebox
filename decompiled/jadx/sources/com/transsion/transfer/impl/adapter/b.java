package com.transsion.transfer.impl.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.integration.bridge.NativeRequestBridge;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.transfer.R$id;
import com.transsion.transfer.R$layout;
import com.transsion.transfer.R$mipmap;
import com.transsion.transfer.R$string;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.web.api.WebConstants;
import ej.a;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import jg.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00132\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/transsion/transfer/impl/adapter/b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/transfer/impl/entity/FileData;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lkotlinx/coroutines/n0;", "scope", "", "isServer", "Ljava/util/concurrent/CopyOnWriteArrayList;", "data", "<init>", "(Lkotlinx/coroutines/n0;ZLjava/util/concurrent/CopyOnWriteArrayList;)V", "", "G1", "()I", "item", "F1", "(Lcom/transsion/transfer/impl/entity/FileData;)I", "Lkotlin/Function1;", "", "listener", "J1", "(Lkotlin/jvm/functions/Function1;)V", "H1", "()V", "", "filePath", "changeInfo", "I1", "(Ljava/lang/String;Lcom/transsion/transfer/impl/entity/FileData;)V", "holder", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/transfer/impl/entity/FileData;)V", "", "size", "E1", "(J)Ljava/lang/String;", "F", "Lkotlinx/coroutines/n0;", "G", "Z", "H", "Lkotlin/jvm/functions/Function1;", "retryClickListener", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class b extends BaseQuickAdapter {
    private final n0 F;
    private final boolean G;
    private Function1<? super FileData, Unit> H;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(n0 n0Var, boolean z10, CopyOnWriteArrayList<FileData> copyOnWriteArrayList) {
        super(R$layout.adapter_transfer_file_state, copyOnWriteArrayList);
        Intrinsics.h(n0Var, "scope");
        Intrinsics.h(copyOnWriteArrayList, "data");
        this.F = n0Var;
        this.G = z10;
    }

    /* access modifiers changed from: private */
    public static final void D1(b bVar, FileData fileData, View view) {
        Function1<? super FileData, Unit> function1 = bVar.H;
        if (function1 != null) {
            function1.invoke(fileData);
        }
    }

    @SuppressLint({"DefaultLocale"})
    private final int F1(FileData fileData) {
        try {
            return (int) ((((float) RangesKt.g(fileData.getDownloadSize(), 0)) / ((float) RangesKt.g(fileData.getFileSize(), 1))) * 100.0f);
        } catch (Exception unused) {
            return 0;
        }
    }

    private final int G1() {
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            return GravityCompat.END;
        }
        return GravityCompat.START;
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, FileData fileData) {
        String str;
        String str2;
        int i11;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(fileData, WebConstants.FIELD_ITEM);
        ShapeableImageView shapeableImageView = (ShapeableImageView) baseViewHolder.getView(R$id.file_image);
        if (!this.G) {
            File coverFile = fileData.getCoverFile();
            if (coverFile.exists()) {
                shapeableImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                a.a(shapeableImageView).load(coverFile).into((ImageView) shapeableImageView);
            } else if (fileData.getCoverUrl().length() <= 0 || !StringsKt.W(fileData.getCoverUrl(), "/", false, 2, (Object) null) || !new File(fileData.getCoverUrl()).exists()) {
                shapeableImageView.setScaleType(ImageView.ScaleType.CENTER);
                shapeableImageView.setImageResource(R$mipmap.transfer_img_loading_error);
                Unit unit = Unit.f74408a;
            } else {
                a.a(shapeableImageView).load(new File(fileData.getCoverUrl())).into((ImageView) shapeableImageView);
            }
        } else if (fileData.getCoverUrl().length() <= 0 || !new File(fileData.getCoverUrl()).exists()) {
            File coverFile2 = fileData.getCoverFile();
            if (coverFile2.exists()) {
                shapeableImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                a.a(shapeableImageView).load(coverFile2).into((ImageView) shapeableImageView);
            } else {
                shapeableImageView.setScaleType(ImageView.ScaleType.CENTER);
                shapeableImageView.setImageResource(R$mipmap.transfer_img_loading_error);
                Unit unit2 = Unit.f74408a;
            }
        } else {
            shapeableImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            if (StringsKt.W(fileData.getCoverUrl(), "/", false, 2, (Object) null)) {
                a.a(shapeableImageView).load(new File(fileData.getCoverUrl())).into((ImageView) shapeableImageView);
            } else {
                a.a(shapeableImageView).load(fileData.getCoverUrl()).into((ImageView) shapeableImageView);
            }
        }
        TextView textView = (TextView) baseViewHolder.getView(R$id.file_name);
        textView.setText(fileData.getFileShowName());
        textView.setGravity(G1());
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.file_trans_ratio);
        if (fileData.getState() == 2) {
            str = E1(fileData.getDownloadSize()) + "/" + E1(fileData.getFileSize());
        } else {
            str = E1(fileData.getFileSize());
        }
        textView2.setText(str);
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(R$id.file_trans_ratio_pb);
        progressBar.setProgress(F1(fileData));
        if (fileData.getState() == 4) {
            c.h(progressBar);
        } else {
            c.k(progressBar);
        }
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.file_trans_retry);
        if (fileData.getState() == 3) {
            c.k(imageView);
        } else {
            c.h(imageView);
        }
        imageView.setOnClickListener(new a(this, fileData));
        TextView textView3 = (TextView) baseViewHolder.getView(R$id.file_trans_state);
        int state = fileData.getState();
        if (state != 0) {
            switch (state) {
                case 2:
                    Context context = textView3.getContext();
                    if (this.G) {
                        i11 = R$string.transfer_server_transferring;
                    } else {
                        i11 = R$string.transfer_receiver_transferring;
                    }
                    str2 = context.getString(i11);
                    break;
                case 3:
                    str2 = textView3.getContext().getString(R$string.transfer_fail);
                    break;
                case 4:
                    str2 = textView3.getContext().getString(R$string.transfer_finished);
                    break;
                case 5:
                    str2 = textView3.getContext().getString(R$string.transfer_disconnect);
                    break;
                case 6:
                    str2 = textView3.getContext().getString(R$string.transfer_no_file);
                    break;
                case 7:
                    str2 = textView3.getContext().getString(R$string.transfer_space_limit);
                    break;
                default:
                    str2 = textView3.getContext().getString(R$string.transfer_connecting);
                    break;
            }
        } else {
            str2 = textView3.getContext().getString(R$string.transfer_connecting);
        }
        textView3.setText(str2);
        int state2 = fileData.getState();
        String str3 = "#2ADC66";
        if (state2 != 0) {
            switch (state2) {
                case 3:
                case 5:
                case 6:
                case 7:
                    str3 = "#F03930";
                    break;
                case 4:
                    str3 = "#8E8E8E";
                    break;
            }
        }
        textView3.setTextColor(Color.parseColor(str3));
    }

    @SuppressLint({"DefaultLocale"})
    public final String E1(long j11) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String format = String.format("%.1fMB", Arrays.copyOf(new Object[]{Double.valueOf(((double) RangesKt.g(j11, 1)) / 1048576.0d)}, 1));
        Intrinsics.g(format, "format(...)");
        return format;
    }

    public final void H1() {
        Iterator it = getData().iterator();
        while (it.hasNext()) {
            FileData fileData = (FileData) it.next();
            if (fileData.getState() != 4) {
                fileData.setState(5);
            }
        }
        notifyDataSetChanged();
    }

    public final void I1(String str, FileData fileData) {
        Object obj;
        Intrinsics.h(str, NativeRequestBridge.KEY_FILE_PATH);
        Intrinsics.h(fileData, "changeInfo");
        Iterator it = getData().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.c(((FileData) obj).getFileRemotePath(), str)) {
                break;
            }
        }
        FileData fileData2 = (FileData) obj;
        if (fileData2 != null) {
            int indexOf = getData().indexOf(fileData2);
            FileData fileData3 = (FileData) getData().get(indexOf);
            fileData3.setState(fileData.getState());
            fileData3.setDownloadSize(fileData.getDownloadSize());
            fileData3.setFileSize(fileData.getFileSize());
            notifyItemChanged(indexOf);
        }
    }

    public final void J1(Function1<? super FileData, Unit> function1) {
        this.H = function1;
    }
}
