package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.annotations.SerializedName;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.GifBean;
import com.transsion.shorttv_pugc.bean.Pager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class ShorttvModel {

    /* renamed from: a  reason: collision with root package name */
    public static final ShorttvModel f65932a = new ShorttvModel();

    @Keep
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0006\u0010&\u001a\u00020\u0005J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\u0005HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u00062"}, d2 = {"Lcom/transsion/shorttv_pugc/ShorttvModel$FirstImage;", "Landroid/os/Parcelable;", "url", "", "width", "", "height", "size", "format", "thumbnail", "gif", "Lcom/transsion/shorttv_pugc/bean/GifBean;", "averageHueLight", "averageHueDark", "<init>", "(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/GifBean;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getWidth", "()I", "getHeight", "getSize", "getFormat", "getThumbnail", "getGif", "()Lcom/transsion/shorttv_pugc/bean/GifBean;", "getAverageHueLight", "getAverageHueDark", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class FirstImage implements Parcelable {
        public static final Parcelable.Creator<FirstImage> CREATOR = new a();
        private final String averageHueDark;
        private final String averageHueLight;
        private final String format;
        private final GifBean gif;
        private final int height;
        private final int size;
        private final String thumbnail;
        private final String url;
        private final int width;

        /* compiled from: source */
        public static final class a implements Parcelable.Creator {
            /* renamed from: a */
            public final FirstImage createFromParcel(Parcel parcel) {
                Intrinsics.h(parcel, "parcel");
                return new FirstImage(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), (GifBean) parcel.readSerializable(), parcel.readString(), parcel.readString());
            }

            /* renamed from: b */
            public final FirstImage[] newArray(int i11) {
                return new FirstImage[i11];
            }
        }

        public FirstImage(String str, int i11, int i12, int i13, String str2, String str3, GifBean gifBean, String str4, String str5) {
            Intrinsics.h(str, "url");
            Intrinsics.h(str2, "format");
            Intrinsics.h(str3, "thumbnail");
            Intrinsics.h(gifBean, "gif");
            Intrinsics.h(str4, "averageHueLight");
            Intrinsics.h(str5, "averageHueDark");
            this.url = str;
            this.width = i11;
            this.height = i12;
            this.size = i13;
            this.format = str2;
            this.thumbnail = str3;
            this.gif = gifBean;
            this.averageHueLight = str4;
            this.averageHueDark = str5;
        }

        public static /* synthetic */ FirstImage copy$default(FirstImage firstImage, String str, int i11, int i12, int i13, String str2, String str3, GifBean gifBean, String str4, String str5, int i14, Object obj) {
            String str6;
            int i15;
            int i16;
            int i17;
            String str7;
            String str8;
            GifBean gifBean2;
            String str9;
            String str10;
            FirstImage firstImage2 = firstImage;
            int i18 = i14;
            if ((i18 & 1) != 0) {
                str6 = firstImage2.url;
            } else {
                str6 = str;
            }
            if ((i18 & 2) != 0) {
                i15 = firstImage2.width;
            } else {
                i15 = i11;
            }
            if ((i18 & 4) != 0) {
                i16 = firstImage2.height;
            } else {
                i16 = i12;
            }
            if ((i18 & 8) != 0) {
                i17 = firstImage2.size;
            } else {
                i17 = i13;
            }
            if ((i18 & 16) != 0) {
                str7 = firstImage2.format;
            } else {
                str7 = str2;
            }
            if ((i18 & 32) != 0) {
                str8 = firstImage2.thumbnail;
            } else {
                str8 = str3;
            }
            if ((i18 & 64) != 0) {
                gifBean2 = firstImage2.gif;
            } else {
                gifBean2 = gifBean;
            }
            if ((i18 & 128) != 0) {
                str9 = firstImage2.averageHueLight;
            } else {
                str9 = str4;
            }
            if ((i18 & 256) != 0) {
                str10 = firstImage2.averageHueDark;
            } else {
                str10 = str5;
            }
            return firstImage.copy(str6, i15, i16, i17, str7, str8, gifBean2, str9, str10);
        }

        public final String component1() {
            return this.url;
        }

        public final int component2() {
            return this.width;
        }

        public final int component3() {
            return this.height;
        }

        public final int component4() {
            return this.size;
        }

        public final String component5() {
            return this.format;
        }

        public final String component6() {
            return this.thumbnail;
        }

        public final GifBean component7() {
            return this.gif;
        }

        public final String component8() {
            return this.averageHueLight;
        }

        public final String component9() {
            return this.averageHueDark;
        }

        public final FirstImage copy(String str, int i11, int i12, int i13, String str2, String str3, GifBean gifBean, String str4, String str5) {
            Intrinsics.h(str, "url");
            String str6 = str2;
            Intrinsics.h(str6, "format");
            String str7 = str3;
            Intrinsics.h(str7, "thumbnail");
            GifBean gifBean2 = gifBean;
            Intrinsics.h(gifBean2, "gif");
            String str8 = str4;
            Intrinsics.h(str8, "averageHueLight");
            String str9 = str5;
            Intrinsics.h(str9, "averageHueDark");
            return new FirstImage(str, i11, i12, i13, str6, str7, gifBean2, str8, str9);
        }

        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FirstImage)) {
                return false;
            }
            FirstImage firstImage = (FirstImage) obj;
            if (Intrinsics.c(this.url, firstImage.url) && this.width == firstImage.width && this.height == firstImage.height && this.size == firstImage.size && Intrinsics.c(this.format, firstImage.format) && Intrinsics.c(this.thumbnail, firstImage.thumbnail) && Intrinsics.c(this.gif, firstImage.gif) && Intrinsics.c(this.averageHueLight, firstImage.averageHueLight) && Intrinsics.c(this.averageHueDark, firstImage.averageHueDark)) {
                return true;
            }
            return false;
        }

        public final String getAverageHueDark() {
            return this.averageHueDark;
        }

        public final String getAverageHueLight() {
            return this.averageHueLight;
        }

        public final String getFormat() {
            return this.format;
        }

        public final GifBean getGif() {
            return this.gif;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getSize() {
            return this.size;
        }

        public final String getThumbnail() {
            return this.thumbnail;
        }

        public final String getUrl() {
            return this.url;
        }

        public final int getWidth() {
            return this.width;
        }

        public int hashCode() {
            return (((((((((((((((this.url.hashCode() * 31) + this.width) * 31) + this.height) * 31) + this.size) * 31) + this.format.hashCode()) * 31) + this.thumbnail.hashCode()) * 31) + this.gif.hashCode()) * 31) + this.averageHueLight.hashCode()) * 31) + this.averageHueDark.hashCode();
        }

        public String toString() {
            String str = this.url;
            int i11 = this.width;
            int i12 = this.height;
            int i13 = this.size;
            String str2 = this.format;
            String str3 = this.thumbnail;
            GifBean gifBean = this.gif;
            String str4 = this.averageHueLight;
            String str5 = this.averageHueDark;
            return "FirstImage(url=" + str + ", width=" + i11 + ", height=" + i12 + ", size=" + i13 + ", format=" + str2 + ", thumbnail=" + str3 + ", gif=" + gifBean + ", averageHueLight=" + str4 + ", averageHueDark=" + str5 + ")";
        }

        public final void writeToParcel(Parcel parcel, int i11) {
            Intrinsics.h(parcel, "dest");
            parcel.writeString(this.url);
            parcel.writeInt(this.width);
            parcel.writeInt(this.height);
            parcel.writeInt(this.size);
            parcel.writeString(this.format);
            parcel.writeString(this.thumbnail);
            parcel.writeSerializable(this.gif);
            parcel.writeString(this.averageHueLight);
            parcel.writeString(this.averageHueDark);
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/transsion/shorttv_pugc/ShorttvModel$PlayMultiDto;", "Landroid/os/Parcelable;", "items", "", "Lcom/transsion/shorttv_pugc/ShorttvModel$PlayStreamItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class PlayMultiDto implements Parcelable {
        public static final Parcelable.Creator<PlayMultiDto> CREATOR = new a();
        private final List<PlayStreamItem> items;

        /* compiled from: source */
        public static final class a implements Parcelable.Creator {
            /* renamed from: a */
            public final PlayMultiDto createFromParcel(Parcel parcel) {
                Intrinsics.h(parcel, "parcel");
                int readInt = parcel.readInt();
                ArrayList arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(PlayStreamItem.CREATOR.createFromParcel(parcel));
                }
                return new PlayMultiDto(arrayList);
            }

            /* renamed from: b */
            public final PlayMultiDto[] newArray(int i11) {
                return new PlayMultiDto[i11];
            }
        }

        public PlayMultiDto(List<PlayStreamItem> list) {
            Intrinsics.h(list, "items");
            this.items = list;
        }

        public static /* synthetic */ PlayMultiDto copy$default(PlayMultiDto playMultiDto, List<PlayStreamItem> list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = playMultiDto.items;
            }
            return playMultiDto.copy(list);
        }

        public final List<PlayStreamItem> component1() {
            return this.items;
        }

        public final PlayMultiDto copy(List<PlayStreamItem> list) {
            Intrinsics.h(list, "items");
            return new PlayMultiDto(list);
        }

        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof PlayMultiDto) && Intrinsics.c(this.items, ((PlayMultiDto) obj).items)) {
                return true;
            }
            return false;
        }

        public final List<PlayStreamItem> getItems() {
            return this.items;
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        public String toString() {
            List<PlayStreamItem> list = this.items;
            return "PlayMultiDto(items=" + list + ")";
        }

        public final void writeToParcel(Parcel parcel, int i11) {
            Intrinsics.h(parcel, "dest");
            List<PlayStreamItem> list = this.items;
            parcel.writeInt(list.size());
            for (PlayStreamItem writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/transsion/shorttv_pugc/ShorttvModel$PlayStreamItem;", "Landroid/os/Parcelable;", "ugcVideoId", "", "resources", "", "Lcom/transsion/shorttv_pugc/ShorttvModel$StreamInfo;", "firstImage", "Lcom/transsion/shorttv_pugc/ShorttvModel$FirstImage;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/transsion/shorttv_pugc/ShorttvModel$FirstImage;)V", "getUgcVideoId", "()Ljava/lang/String;", "getResources", "()Ljava/util/List;", "getFirstImage", "()Lcom/transsion/shorttv_pugc/ShorttvModel$FirstImage;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class PlayStreamItem implements Parcelable {
        public static final Parcelable.Creator<PlayStreamItem> CREATOR = new a();
        private final FirstImage firstImage;
        private final List<StreamInfo> resources;
        private final String ugcVideoId;

        /* compiled from: source */
        public static final class a implements Parcelable.Creator {
            /* renamed from: a */
            public final PlayStreamItem createFromParcel(Parcel parcel) {
                Intrinsics.h(parcel, "parcel");
                String readString = parcel.readString();
                int readInt = parcel.readInt();
                ArrayList arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(StreamInfo.CREATOR.createFromParcel(parcel));
                }
                return new PlayStreamItem(readString, arrayList, FirstImage.CREATOR.createFromParcel(parcel));
            }

            /* renamed from: b */
            public final PlayStreamItem[] newArray(int i11) {
                return new PlayStreamItem[i11];
            }
        }

        public PlayStreamItem(String str, List<StreamInfo> list, FirstImage firstImage2) {
            Intrinsics.h(str, "ugcVideoId");
            Intrinsics.h(list, "resources");
            Intrinsics.h(firstImage2, "firstImage");
            this.ugcVideoId = str;
            this.resources = list;
            this.firstImage = firstImage2;
        }

        public static /* synthetic */ PlayStreamItem copy$default(PlayStreamItem playStreamItem, String str, List<StreamInfo> list, FirstImage firstImage2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = playStreamItem.ugcVideoId;
            }
            if ((i11 & 2) != 0) {
                list = playStreamItem.resources;
            }
            if ((i11 & 4) != 0) {
                firstImage2 = playStreamItem.firstImage;
            }
            return playStreamItem.copy(str, list, firstImage2);
        }

        public final String component1() {
            return this.ugcVideoId;
        }

        public final List<StreamInfo> component2() {
            return this.resources;
        }

        public final FirstImage component3() {
            return this.firstImage;
        }

        public final PlayStreamItem copy(String str, List<StreamInfo> list, FirstImage firstImage2) {
            Intrinsics.h(str, "ugcVideoId");
            Intrinsics.h(list, "resources");
            Intrinsics.h(firstImage2, "firstImage");
            return new PlayStreamItem(str, list, firstImage2);
        }

        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlayStreamItem)) {
                return false;
            }
            PlayStreamItem playStreamItem = (PlayStreamItem) obj;
            if (Intrinsics.c(this.ugcVideoId, playStreamItem.ugcVideoId) && Intrinsics.c(this.resources, playStreamItem.resources) && Intrinsics.c(this.firstImage, playStreamItem.firstImage)) {
                return true;
            }
            return false;
        }

        public final FirstImage getFirstImage() {
            return this.firstImage;
        }

        public final List<StreamInfo> getResources() {
            return this.resources;
        }

        public final String getUgcVideoId() {
            return this.ugcVideoId;
        }

        public int hashCode() {
            return (((this.ugcVideoId.hashCode() * 31) + this.resources.hashCode()) * 31) + this.firstImage.hashCode();
        }

        public String toString() {
            String str = this.ugcVideoId;
            List<StreamInfo> list = this.resources;
            FirstImage firstImage2 = this.firstImage;
            return "PlayStreamItem(ugcVideoId=" + str + ", resources=" + list + ", firstImage=" + firstImage2 + ")";
        }

        public final void writeToParcel(Parcel parcel, int i11) {
            Intrinsics.h(parcel, "dest");
            parcel.writeString(this.ugcVideoId);
            List<StreamInfo> list = this.resources;
            parcel.writeInt(list.size());
            for (StreamInfo writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
            this.firstImage.writeToParcel(parcel, i11);
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jz\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0006\u0010(\u001a\u00020)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020)HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020)R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0010\"\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010¨\u00065"}, d2 = {"Lcom/transsion/shorttv_pugc/ShorttvModel$StreamInfo;", "Landroid/os/Parcelable;", "format", "", "id", "url", "resolutions", "size", "duration", "", "codecName", "signCookie", "idType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFormat", "()Ljava/lang/String;", "getId", "getUrl", "setUrl", "(Ljava/lang/String;)V", "getResolutions", "getSize", "getDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCodecName", "getSignCookie", "getIdType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/shorttv_pugc/ShorttvModel$StreamInfo;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class StreamInfo implements Parcelable {
        public static final Parcelable.Creator<StreamInfo> CREATOR = new a();
        private final String codecName;
        private final Long duration;
        private final String format;

        /* renamed from: id  reason: collision with root package name */
        private final String f65933id;
        private final String idType;
        private final String resolutions;
        private final String signCookie;
        private final String size;
        private String url;

        /* compiled from: source */
        public static final class a implements Parcelable.Creator {
            /* renamed from: a */
            public final StreamInfo createFromParcel(Parcel parcel) {
                Long valueOf;
                Intrinsics.h(parcel, "parcel");
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                if (parcel.readInt() == 0) {
                    valueOf = null;
                } else {
                    valueOf = Long.valueOf(parcel.readLong());
                }
                return new StreamInfo(readString, readString2, readString3, readString4, readString5, valueOf, parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* renamed from: b */
            public final StreamInfo[] newArray(int i11) {
                return new StreamInfo[i11];
            }
        }

        public StreamInfo(String str, String str2, String str3, String str4, String str5, Long l11, String str6, String str7, String str8) {
            this.format = str;
            this.f65933id = str2;
            this.url = str3;
            this.resolutions = str4;
            this.size = str5;
            this.duration = l11;
            this.codecName = str6;
            this.signCookie = str7;
            this.idType = str8;
        }

        public static /* synthetic */ StreamInfo copy$default(StreamInfo streamInfo, String str, String str2, String str3, String str4, String str5, Long l11, String str6, String str7, String str8, int i11, Object obj) {
            String str9;
            String str10;
            String str11;
            String str12;
            String str13;
            Long l12;
            String str14;
            String str15;
            String str16;
            StreamInfo streamInfo2 = streamInfo;
            int i12 = i11;
            if ((i12 & 1) != 0) {
                str9 = streamInfo2.format;
            } else {
                str9 = str;
            }
            if ((i12 & 2) != 0) {
                str10 = streamInfo2.f65933id;
            } else {
                str10 = str2;
            }
            if ((i12 & 4) != 0) {
                str11 = streamInfo2.url;
            } else {
                str11 = str3;
            }
            if ((i12 & 8) != 0) {
                str12 = streamInfo2.resolutions;
            } else {
                str12 = str4;
            }
            if ((i12 & 16) != 0) {
                str13 = streamInfo2.size;
            } else {
                str13 = str5;
            }
            if ((i12 & 32) != 0) {
                l12 = streamInfo2.duration;
            } else {
                l12 = l11;
            }
            if ((i12 & 64) != 0) {
                str14 = streamInfo2.codecName;
            } else {
                str14 = str6;
            }
            if ((i12 & 128) != 0) {
                str15 = streamInfo2.signCookie;
            } else {
                str15 = str7;
            }
            if ((i12 & 256) != 0) {
                str16 = streamInfo2.idType;
            } else {
                str16 = str8;
            }
            return streamInfo.copy(str9, str10, str11, str12, str13, l12, str14, str15, str16);
        }

        public final String component1() {
            return this.format;
        }

        public final String component2() {
            return this.f65933id;
        }

        public final String component3() {
            return this.url;
        }

        public final String component4() {
            return this.resolutions;
        }

        public final String component5() {
            return this.size;
        }

        public final Long component6() {
            return this.duration;
        }

        public final String component7() {
            return this.codecName;
        }

        public final String component8() {
            return this.signCookie;
        }

        public final String component9() {
            return this.idType;
        }

        public final StreamInfo copy(String str, String str2, String str3, String str4, String str5, Long l11, String str6, String str7, String str8) {
            return new StreamInfo(str, str2, str3, str4, str5, l11, str6, str7, str8);
        }

        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StreamInfo)) {
                return false;
            }
            StreamInfo streamInfo = (StreamInfo) obj;
            if (Intrinsics.c(this.format, streamInfo.format) && Intrinsics.c(this.f65933id, streamInfo.f65933id) && Intrinsics.c(this.url, streamInfo.url) && Intrinsics.c(this.resolutions, streamInfo.resolutions) && Intrinsics.c(this.size, streamInfo.size) && Intrinsics.c(this.duration, streamInfo.duration) && Intrinsics.c(this.codecName, streamInfo.codecName) && Intrinsics.c(this.signCookie, streamInfo.signCookie) && Intrinsics.c(this.idType, streamInfo.idType)) {
                return true;
            }
            return false;
        }

        public final String getCodecName() {
            return this.codecName;
        }

        public final Long getDuration() {
            return this.duration;
        }

        public final String getFormat() {
            return this.format;
        }

        public final String getId() {
            return this.f65933id;
        }

        public final String getIdType() {
            return this.idType;
        }

        public final String getResolutions() {
            return this.resolutions;
        }

        public final String getSignCookie() {
            return this.signCookie;
        }

        public final String getSize() {
            return this.size;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            int i18;
            String str = this.format;
            int i19 = 0;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            int i20 = i11 * 31;
            String str2 = this.f65933id;
            if (str2 == null) {
                i12 = 0;
            } else {
                i12 = str2.hashCode();
            }
            int i21 = (i20 + i12) * 31;
            String str3 = this.url;
            if (str3 == null) {
                i13 = 0;
            } else {
                i13 = str3.hashCode();
            }
            int i22 = (i21 + i13) * 31;
            String str4 = this.resolutions;
            if (str4 == null) {
                i14 = 0;
            } else {
                i14 = str4.hashCode();
            }
            int i23 = (i22 + i14) * 31;
            String str5 = this.size;
            if (str5 == null) {
                i15 = 0;
            } else {
                i15 = str5.hashCode();
            }
            int i24 = (i23 + i15) * 31;
            Long l11 = this.duration;
            if (l11 == null) {
                i16 = 0;
            } else {
                i16 = l11.hashCode();
            }
            int i25 = (i24 + i16) * 31;
            String str6 = this.codecName;
            if (str6 == null) {
                i17 = 0;
            } else {
                i17 = str6.hashCode();
            }
            int i26 = (i25 + i17) * 31;
            String str7 = this.signCookie;
            if (str7 == null) {
                i18 = 0;
            } else {
                i18 = str7.hashCode();
            }
            int i27 = (i26 + i18) * 31;
            String str8 = this.idType;
            if (str8 != null) {
                i19 = str8.hashCode();
            }
            return i27 + i19;
        }

        public final void setUrl(String str) {
            this.url = str;
        }

        public String toString() {
            String str = this.format;
            String str2 = this.f65933id;
            String str3 = this.url;
            String str4 = this.resolutions;
            String str5 = this.size;
            Long l11 = this.duration;
            String str6 = this.codecName;
            String str7 = this.signCookie;
            String str8 = this.idType;
            return "StreamInfo(format=" + str + ", id=" + str2 + ", url=" + str3 + ", resolutions=" + str4 + ", size=" + str5 + ", duration=" + l11 + ", codecName=" + str6 + ", signCookie=" + str7 + ", idType=" + str8 + ")";
        }

        public final void writeToParcel(Parcel parcel, int i11) {
            Intrinsics.h(parcel, "dest");
            parcel.writeString(this.format);
            parcel.writeString(this.f65933id);
            parcel.writeString(this.url);
            parcel.writeString(this.resolutions);
            parcel.writeString(this.size);
            Long l11 = this.duration;
            if (l11 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeLong(l11.longValue());
            }
            parcel.writeString(this.codecName);
            parcel.writeString(this.signCookie);
            parcel.writeString(this.idType);
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b{\b\b\u0018\u00002\u00020\u00012\u00020\u0002B¹\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\b\b\u0002\u0010#\u001a\u00020\"\u0012\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$\u0012\b\b\u0002\u0010'\u001a\u00020\"¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b,\u0010+J\u0011\u0010-\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b-\u0010+J\u0011\u0010.\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b.\u0010+J\u0011\u0010/\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b1\u0010+J\u0011\u00102\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b2\u0010+J\u000f\u00103\u001a\u00020 H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\"H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u00020\"H\u0016¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\"¢\u0006\u0004\b;\u00106J\u0017\u0010>\u001a\u0002082\b\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b>\u0010?J\u001d\u0010C\u001a\u0002082\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020 ¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020 ¢\u0006\u0004\bE\u00104J\u0012\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bF\u0010+J\u0012\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bG\u0010+J\u0012\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bH\u0010+J\u0018\u0010I\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bI\u0010JJ\u0012\u0010K\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0012\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bM\u0010+J\u0012\u0010N\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bN\u00100J\u0012\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bO\u0010+J\u0012\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bP\u0010+J\u0012\u0010Q\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\bQ\u00100J\u0012\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bR\u0010+J\u0018\u0010S\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bS\u0010JJ\u0012\u0010T\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\bT\u0010UJ\u0012\u0010V\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bV\u0010WJ\u0012\u0010X\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\bX\u0010YJ\u0012\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\bZ\u0010+J\u0018\u0010[\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b[\u0010JJ\u0012\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\\\u0010+J\u0012\u0010]\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\b]\u0010^J\u0012\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b_\u0010+J\u0010\u0010`\u001a\u00020 HÆ\u0003¢\u0006\u0004\b`\u00104J\u0010\u0010a\u001a\u00020\"HÆ\u0003¢\u0006\u0004\ba\u00106J\u0018\u0010b\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$HÆ\u0003¢\u0006\u0004\bb\u0010JJ\u0010\u0010c\u001a\u00020\"HÆ\u0003¢\u0006\u0004\bc\u00106JÂ\u0002\u0010d\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$2\b\b\u0002\u0010'\u001a\u00020\"HÆ\u0001¢\u0006\u0004\bd\u0010eJ\u0010\u0010f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\bf\u0010+J\u0010\u0010g\u001a\u00020 HÖ\u0001¢\u0006\u0004\bg\u00104J\u001a\u0010i\u001a\u00020\"2\b\u0010h\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bi\u0010jR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010k\u001a\u0004\bl\u0010+\"\u0004\bm\u0010nR$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010k\u001a\u0004\bo\u0010+\"\u0004\bp\u0010nR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010k\u001a\u0004\bq\u0010+\"\u0004\br\u0010nR*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010s\u001a\u0004\bt\u0010J\"\u0004\bu\u0010vR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010w\u001a\u0004\bx\u0010L\"\u0004\by\u0010zR$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010k\u001a\u0004\b{\u0010+\"\u0004\b|\u0010nR%\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0013\n\u0004\b\u000e\u0010}\u001a\u0004\b~\u00100\"\u0005\b\u0010\u0001R&\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u000f\u0010k\u001a\u0005\b\u0001\u0010+\"\u0005\b\u0001\u0010nR&\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u0010\u0010k\u001a\u0005\b\u0001\u0010+\"\u0005\b\u0001\u0010nR'\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0004\b\u0011\u0010}\u001a\u0005\b\u0001\u00100\"\u0006\b\u0001\u0010\u0001R&\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u0012\u0010k\u001a\u0005\b\u0001\u0010+\"\u0005\b\u0001\u0010nR,\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u0013\u0010s\u001a\u0005\b\u0001\u0010J\"\u0005\b\u0001\u0010vR(\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0015\u0010\u0001\u001a\u0005\b\u0001\u0010U\"\u0006\b\u0001\u0010\u0001R(\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0017\u0010\u0001\u001a\u0005\b\u0001\u0010W\"\u0006\b\u0001\u0010\u0001R(\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010\u0001\u001a\u0005\b\u0001\u0010Y\"\u0006\b\u0001\u0010\u0001R&\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001a\u0010k\u001a\u0005\b\u0001\u0010+\"\u0005\b\u0001\u0010nR,\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001b\u0010s\u001a\u0005\b\u0001\u0010J\"\u0005\b\u0001\u0010vR&\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001c\u0010k\u001a\u0005\b\u0001\u0010+\"\u0005\b\u0001\u0010nR(\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u001e\u0010\u0001\u001a\u0005\b\u0001\u0010^\"\u0006\b\u0001\u0010 \u0001R&\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001f\u0010k\u001a\u0005\b¡\u0001\u0010+\"\u0005\b¢\u0001\u0010nR&\u0010!\u001a\u00020 8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b!\u0010£\u0001\u001a\u0005\b¤\u0001\u00104\"\u0006\b¥\u0001\u0010¦\u0001R%\u0010#\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b#\u0010§\u0001\u001a\u0005\b¨\u0001\u00106\"\u0005\b©\u0001\u0010:R,\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b&\u0010s\u001a\u0005\bª\u0001\u0010J\"\u0005\b«\u0001\u0010vR$\u0010'\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u0014\n\u0005\b'\u0010§\u0001\u001a\u0004\b'\u00106\"\u0005\b¬\u0001\u0010:R(\u0010­\u0001\u001a\u00020 8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\b­\u0001\u0010£\u0001\u001a\u0005\b®\u0001\u00104\"\u0006\b¯\u0001\u0010¦\u0001R(\u0010°\u0001\u001a\u0004\u0018\u00010\u00038F@\u0006X\u000e¢\u0006\u0015\n\u0005\b°\u0001\u0010k\u001a\u0005\b±\u0001\u0010+\"\u0005\b²\u0001\u0010nR)\u0010³\u0001\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R\u0013\u0010º\u0001\u001a\u00020 8F¢\u0006\u0007\u001a\u0005\b¹\u0001\u00104¨\u0006»\u0001"}, d2 = {"Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;", "", "Landroid/os/Parcelable;", "", "ugcVideoId", "title", "description", "", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoHasTag;", "hashTags", "Lcom/transsion/shorttv_pugc/bean/Cover;", "cover", "corner", "", "duration", "watchNum", "releaseDate", "publishTime", "category", "genres", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCreator;", "creator", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoInteractiveInfo;", "interactiveInfo", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCollection;", "belongToCollection", "ops", "country", "subjectId", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoResourceInfo;", "resourceInfo", "epTitle", "", "restrictKid", "", "builtIn", "", "Lcom/transsion/shorttv_pugc/ShorttvModel$StreamInfo;", "streams", "isSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/transsion/shorttv_pugc/bean/Cover;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCreator;Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoInteractiveInfo;Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCollection;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoResourceInfo;Ljava/lang/String;IZLjava/util/List;Z)V", "videoCoverUrl", "()Ljava/lang/String;", "videoThumbnail", "videoTitle", "videoCorner", "videoDuration", "()Ljava/lang/Long;", "videoUGCId", "videoUGCType", "videoUGCPosition", "()I", "isVideoPlaying", "()Z", "isPlaying", "", "setVideoIsPlaying", "(Z)V", "isDataNotComplete", "Lcom/transsion/shorttv_pugc/ShorttvModel$FirstImage;", "firstImage", "overrideCoverByFirstImage", "(Lcom/transsion/shorttv_pugc/ShorttvModel$FirstImage;)V", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "component1", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "()Lcom/transsion/shorttv_pugc/bean/Cover;", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCreator;", "component14", "()Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoInteractiveInfo;", "component15", "()Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCollection;", "component16", "component17", "component18", "component19", "()Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoResourceInfo;", "component20", "component21", "component22", "component23", "component24", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/transsion/shorttv_pugc/bean/Cover;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCreator;Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoInteractiveInfo;Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCollection;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoResourceInfo;Ljava/lang/String;IZLjava/util/List;Z)Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUgcVideoId", "setUgcVideoId", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getDescription", "setDescription", "Ljava/util/List;", "getHashTags", "setHashTags", "(Ljava/util/List;)V", "Lcom/transsion/shorttv_pugc/bean/Cover;", "getCover", "setCover", "(Lcom/transsion/shorttv_pugc/bean/Cover;)V", "getCorner", "setCorner", "Ljava/lang/Long;", "getDuration", "setDuration", "(Ljava/lang/Long;)V", "getWatchNum", "setWatchNum", "getReleaseDate", "setReleaseDate", "getPublishTime", "setPublishTime", "getCategory", "setCategory", "getGenres", "setGenres", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCreator;", "getCreator", "setCreator", "(Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCreator;)V", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoInteractiveInfo;", "getInteractiveInfo", "setInteractiveInfo", "(Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoInteractiveInfo;)V", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCollection;", "getBelongToCollection", "setBelongToCollection", "(Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCollection;)V", "getOps", "setOps", "getCountry", "setCountry", "getSubjectId", "setSubjectId", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoResourceInfo;", "getResourceInfo", "setResourceInfo", "(Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoResourceInfo;)V", "getEpTitle", "setEpTitle", "I", "getRestrictKid", "setRestrictKid", "(I)V", "Z", "getBuiltIn", "setBuiltIn", "getStreams", "setStreams", "setSelected", "playListPosition", "getPlayListPosition", "setPlayListPosition", "playUrl", "getPlayUrl", "setPlayUrl", "durationMillis", "J", "getDurationMillis", "()J", "setDurationMillis", "(J)V", "getEp", "ep", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class UGCVideo implements Parcelable {
        public static final Parcelable.Creator<UGCVideo> CREATOR = new a();
        private UGCVideoCollection belongToCollection;
        private transient boolean builtIn;
        private String category;
        private String corner;
        private List<String> country;
        private Cover cover;
        private UGCVideoCreator creator;
        private String description;
        private Long duration;
        private long durationMillis;
        private String epTitle;
        private List<String> genres;
        private List<UGCVideoHasTag> hashTags;
        private UGCVideoInteractiveInfo interactiveInfo;
        private transient boolean isSelected;
        private String ops;
        private transient int playListPosition;
        private String playUrl;
        private Long publishTime;
        private String releaseDate;
        private UGCVideoResourceInfo resourceInfo;
        private int restrictKid;
        private List<StreamInfo> streams;
        private String subjectId;
        private String title;
        private String ugcVideoId;
        private String watchNum;

        /* compiled from: source */
        public static final class a implements Parcelable.Creator {
            /* renamed from: a */
            public final UGCVideo createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                Long l11;
                Long l12;
                UGCVideoCollection uGCVideoCollection;
                boolean z10;
                ArrayList arrayList2;
                UGCVideoCreator uGCVideoCreator;
                boolean z11;
                Parcel parcel2 = parcel;
                Intrinsics.h(parcel2, "parcel");
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                String readString3 = parcel.readString();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int readInt = parcel.readInt();
                    arrayList = new ArrayList(readInt);
                    for (int i11 = 0; i11 != readInt; i11++) {
                        arrayList.add(UGCVideoHasTag.CREATOR.createFromParcel(parcel2));
                    }
                }
                Cover cover = (Cover) parcel.readSerializable();
                String readString4 = parcel.readString();
                if (parcel.readInt() == 0) {
                    l11 = null;
                } else {
                    l11 = Long.valueOf(parcel.readLong());
                }
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                if (parcel.readInt() == 0) {
                    l12 = null;
                } else {
                    l12 = Long.valueOf(parcel.readLong());
                }
                String readString7 = parcel.readString();
                ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                UGCVideoCreator uGCVideoCreator2 = (UGCVideoCreator) parcel.readSerializable();
                UGCVideoInteractiveInfo uGCVideoInteractiveInfo = (UGCVideoInteractiveInfo) parcel.readSerializable();
                if (parcel.readInt() == 0) {
                    uGCVideoCollection = null;
                } else {
                    uGCVideoCollection = UGCVideoCollection.CREATOR.createFromParcel(parcel2);
                }
                UGCVideoCollection uGCVideoCollection2 = uGCVideoCollection;
                String readString8 = parcel.readString();
                ArrayList<String> createStringArrayList2 = parcel.createStringArrayList();
                String readString9 = parcel.readString();
                UGCVideoResourceInfo uGCVideoResourceInfo = (UGCVideoResourceInfo) parcel.readSerializable();
                String readString10 = parcel.readString();
                int readInt2 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (parcel.readInt() == 0) {
                    arrayList2 = null;
                    uGCVideoCreator = uGCVideoCreator2;
                } else {
                    int readInt3 = parcel.readInt();
                    ArrayList arrayList3 = new ArrayList(readInt3);
                    uGCVideoCreator = uGCVideoCreator2;
                    int i12 = 0;
                    while (i12 != readInt3) {
                        arrayList3.add(StreamInfo.CREATOR.createFromParcel(parcel2));
                        i12++;
                        readInt3 = readInt3;
                    }
                    arrayList2 = arrayList3;
                }
                if (parcel.readInt() != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                return new UGCVideo(readString, readString2, readString3, arrayList, cover, readString4, l11, readString5, readString6, l12, readString7, createStringArrayList, uGCVideoCreator, uGCVideoInteractiveInfo, uGCVideoCollection2, readString8, createStringArrayList2, readString9, uGCVideoResourceInfo, readString10, readInt2, z10, arrayList2, z11);
            }

            /* renamed from: b */
            public final UGCVideo[] newArray(int i11) {
                return new UGCVideo[i11];
            }
        }

        public UGCVideo() {
            this((String) null, (String) null, (String) null, (List) null, (Cover) null, (String) null, (Long) null, (String) null, (String) null, (Long) null, (String) null, (List) null, (UGCVideoCreator) null, (UGCVideoInteractiveInfo) null, (UGCVideoCollection) null, (String) null, (List) null, (String) null, (UGCVideoResourceInfo) null, (String) null, 0, false, (List) null, false, 16777215, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ UGCVideo copy$default(UGCVideo uGCVideo, String str, String str2, String str3, List list, Cover cover2, String str4, Long l11, String str5, String str6, Long l12, String str7, List list2, UGCVideoCreator uGCVideoCreator, UGCVideoInteractiveInfo uGCVideoInteractiveInfo, UGCVideoCollection uGCVideoCollection, String str8, List list3, String str9, UGCVideoResourceInfo uGCVideoResourceInfo, String str10, int i11, boolean z10, List list4, boolean z11, int i12, Object obj) {
            UGCVideo uGCVideo2 = uGCVideo;
            int i13 = i12;
            return uGCVideo.copy((i13 & 1) != 0 ? uGCVideo2.ugcVideoId : str, (i13 & 2) != 0 ? uGCVideo2.title : str2, (i13 & 4) != 0 ? uGCVideo2.description : str3, (i13 & 8) != 0 ? uGCVideo2.hashTags : list, (i13 & 16) != 0 ? uGCVideo2.cover : cover2, (i13 & 32) != 0 ? uGCVideo2.corner : str4, (i13 & 64) != 0 ? uGCVideo2.duration : l11, (i13 & 128) != 0 ? uGCVideo2.watchNum : str5, (i13 & 256) != 0 ? uGCVideo2.releaseDate : str6, (i13 & 512) != 0 ? uGCVideo2.publishTime : l12, (i13 & 1024) != 0 ? uGCVideo2.category : str7, (i13 & 2048) != 0 ? uGCVideo2.genres : list2, (i13 & 4096) != 0 ? uGCVideo2.creator : uGCVideoCreator, (i13 & 8192) != 0 ? uGCVideo2.interactiveInfo : uGCVideoInteractiveInfo, (i13 & 16384) != 0 ? uGCVideo2.belongToCollection : uGCVideoCollection, (i13 & 32768) != 0 ? uGCVideo2.ops : str8, (i13 & 65536) != 0 ? uGCVideo2.country : list3, (i13 & 131072) != 0 ? uGCVideo2.subjectId : str9, (i13 & 262144) != 0 ? uGCVideo2.resourceInfo : uGCVideoResourceInfo, (i13 & 524288) != 0 ? uGCVideo2.epTitle : str10, (i13 & 1048576) != 0 ? uGCVideo2.restrictKid : i11, (i13 & 2097152) != 0 ? uGCVideo2.builtIn : z10, (i13 & 4194304) != 0 ? uGCVideo2.streams : list4, (i13 & 8388608) != 0 ? uGCVideo2.isSelected : z11);
        }

        public final String component1() {
            return this.ugcVideoId;
        }

        public final Long component10() {
            return this.publishTime;
        }

        public final String component11() {
            return this.category;
        }

        public final List<String> component12() {
            return this.genres;
        }

        public final UGCVideoCreator component13() {
            return this.creator;
        }

        public final UGCVideoInteractiveInfo component14() {
            return this.interactiveInfo;
        }

        public final UGCVideoCollection component15() {
            return this.belongToCollection;
        }

        public final String component16() {
            return this.ops;
        }

        public final List<String> component17() {
            return this.country;
        }

        public final String component18() {
            return this.subjectId;
        }

        public final UGCVideoResourceInfo component19() {
            return this.resourceInfo;
        }

        public final String component2() {
            return this.title;
        }

        public final String component20() {
            return this.epTitle;
        }

        public final int component21() {
            return this.restrictKid;
        }

        public final boolean component22() {
            return this.builtIn;
        }

        public final List<StreamInfo> component23() {
            return this.streams;
        }

        public final boolean component24() {
            return this.isSelected;
        }

        public final String component3() {
            return this.description;
        }

        public final List<UGCVideoHasTag> component4() {
            return this.hashTags;
        }

        public final Cover component5() {
            return this.cover;
        }

        public final String component6() {
            return this.corner;
        }

        public final Long component7() {
            return this.duration;
        }

        public final String component8() {
            return this.watchNum;
        }

        public final String component9() {
            return this.releaseDate;
        }

        public final UGCVideo copy(String str, String str2, String str3, List<UGCVideoHasTag> list, Cover cover2, String str4, Long l11, String str5, String str6, Long l12, String str7, List<String> list2, UGCVideoCreator uGCVideoCreator, UGCVideoInteractiveInfo uGCVideoInteractiveInfo, UGCVideoCollection uGCVideoCollection, String str8, List<String> list3, String str9, UGCVideoResourceInfo uGCVideoResourceInfo, String str10, int i11, boolean z10, List<StreamInfo> list4, boolean z11) {
            return new UGCVideo(str, str2, str3, list, cover2, str4, l11, str5, str6, l12, str7, list2, uGCVideoCreator, uGCVideoInteractiveInfo, uGCVideoCollection, str8, list3, str9, uGCVideoResourceInfo, str10, i11, z10, list4, z11);
        }

        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UGCVideo)) {
                return false;
            }
            UGCVideo uGCVideo = (UGCVideo) obj;
            if (Intrinsics.c(this.ugcVideoId, uGCVideo.ugcVideoId) && Intrinsics.c(this.title, uGCVideo.title) && Intrinsics.c(this.description, uGCVideo.description) && Intrinsics.c(this.hashTags, uGCVideo.hashTags) && Intrinsics.c(this.cover, uGCVideo.cover) && Intrinsics.c(this.corner, uGCVideo.corner) && Intrinsics.c(this.duration, uGCVideo.duration) && Intrinsics.c(this.watchNum, uGCVideo.watchNum) && Intrinsics.c(this.releaseDate, uGCVideo.releaseDate) && Intrinsics.c(this.publishTime, uGCVideo.publishTime) && Intrinsics.c(this.category, uGCVideo.category) && Intrinsics.c(this.genres, uGCVideo.genres) && Intrinsics.c(this.creator, uGCVideo.creator) && Intrinsics.c(this.interactiveInfo, uGCVideo.interactiveInfo) && Intrinsics.c(this.belongToCollection, uGCVideo.belongToCollection) && Intrinsics.c(this.ops, uGCVideo.ops) && Intrinsics.c(this.country, uGCVideo.country) && Intrinsics.c(this.subjectId, uGCVideo.subjectId) && Intrinsics.c(this.resourceInfo, uGCVideo.resourceInfo) && Intrinsics.c(this.epTitle, uGCVideo.epTitle) && this.restrictKid == uGCVideo.restrictKid && this.builtIn == uGCVideo.builtIn && Intrinsics.c(this.streams, uGCVideo.streams) && this.isSelected == uGCVideo.isSelected) {
                return true;
            }
            return false;
        }

        public final UGCVideoCollection getBelongToCollection() {
            return this.belongToCollection;
        }

        public final boolean getBuiltIn() {
            return this.builtIn;
        }

        public final String getCategory() {
            return this.category;
        }

        public final String getCorner() {
            return this.corner;
        }

        public final List<String> getCountry() {
            return this.country;
        }

        public final Cover getCover() {
            return this.cover;
        }

        public final UGCVideoCreator getCreator() {
            return this.creator;
        }

        public final String getDescription() {
            return this.description;
        }

        public final Long getDuration() {
            return this.duration;
        }

        public final long getDurationMillis() {
            return this.durationMillis;
        }

        public final int getEp() {
            return videoUGCPosition();
        }

        public final String getEpTitle() {
            return this.epTitle;
        }

        public final List<String> getGenres() {
            return this.genres;
        }

        public final List<UGCVideoHasTag> getHashTags() {
            return this.hashTags;
        }

        public final UGCVideoInteractiveInfo getInteractiveInfo() {
            return this.interactiveInfo;
        }

        public final String getOps() {
            return this.ops;
        }

        public final int getPlayListPosition() {
            return this.playListPosition;
        }

        public final String getPlayUrl() {
            String str;
            StreamInfo streamInfo;
            if (this.playUrl == null) {
                List<StreamInfo> list = this.streams;
                if (list == null || (streamInfo = (StreamInfo) CollectionsKt.k0(list)) == null) {
                    str = null;
                } else {
                    str = streamInfo.getUrl();
                }
                this.playUrl = str;
            }
            return this.playUrl;
        }

        public final Long getPublishTime() {
            return this.publishTime;
        }

        public final String getReleaseDate() {
            return this.releaseDate;
        }

        public final UGCVideoResourceInfo getResourceInfo() {
            return this.resourceInfo;
        }

        public final int getRestrictKid() {
            return this.restrictKid;
        }

        public final List<StreamInfo> getStreams() {
            return this.streams;
        }

        public final String getSubjectId() {
            return this.subjectId;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUgcVideoId() {
            return this.ugcVideoId;
        }

        public final String getWatchNum() {
            return this.watchNum;
        }

        public int hashCode() {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            int i18;
            int i19;
            int i20;
            int i21;
            int i22;
            int i23;
            int i24;
            int i25;
            int i26;
            int i27;
            int i28;
            int i29;
            int i30;
            String str = this.ugcVideoId;
            int i31 = 0;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            int i32 = i11 * 31;
            String str2 = this.title;
            if (str2 == null) {
                i12 = 0;
            } else {
                i12 = str2.hashCode();
            }
            int i33 = (i32 + i12) * 31;
            String str3 = this.description;
            if (str3 == null) {
                i13 = 0;
            } else {
                i13 = str3.hashCode();
            }
            int i34 = (i33 + i13) * 31;
            List<UGCVideoHasTag> list = this.hashTags;
            if (list == null) {
                i14 = 0;
            } else {
                i14 = list.hashCode();
            }
            int i35 = (i34 + i14) * 31;
            Cover cover2 = this.cover;
            if (cover2 == null) {
                i15 = 0;
            } else {
                i15 = cover2.hashCode();
            }
            int i36 = (i35 + i15) * 31;
            String str4 = this.corner;
            if (str4 == null) {
                i16 = 0;
            } else {
                i16 = str4.hashCode();
            }
            int i37 = (i36 + i16) * 31;
            Long l11 = this.duration;
            if (l11 == null) {
                i17 = 0;
            } else {
                i17 = l11.hashCode();
            }
            int i38 = (i37 + i17) * 31;
            String str5 = this.watchNum;
            if (str5 == null) {
                i18 = 0;
            } else {
                i18 = str5.hashCode();
            }
            int i39 = (i38 + i18) * 31;
            String str6 = this.releaseDate;
            if (str6 == null) {
                i19 = 0;
            } else {
                i19 = str6.hashCode();
            }
            int i40 = (i39 + i19) * 31;
            Long l12 = this.publishTime;
            if (l12 == null) {
                i20 = 0;
            } else {
                i20 = l12.hashCode();
            }
            int i41 = (i40 + i20) * 31;
            String str7 = this.category;
            if (str7 == null) {
                i21 = 0;
            } else {
                i21 = str7.hashCode();
            }
            int i42 = (i41 + i21) * 31;
            List<String> list2 = this.genres;
            if (list2 == null) {
                i22 = 0;
            } else {
                i22 = list2.hashCode();
            }
            int i43 = (i42 + i22) * 31;
            UGCVideoCreator uGCVideoCreator = this.creator;
            if (uGCVideoCreator == null) {
                i23 = 0;
            } else {
                i23 = uGCVideoCreator.hashCode();
            }
            int i44 = (i43 + i23) * 31;
            UGCVideoInteractiveInfo uGCVideoInteractiveInfo = this.interactiveInfo;
            if (uGCVideoInteractiveInfo == null) {
                i24 = 0;
            } else {
                i24 = uGCVideoInteractiveInfo.hashCode();
            }
            int i45 = (i44 + i24) * 31;
            UGCVideoCollection uGCVideoCollection = this.belongToCollection;
            if (uGCVideoCollection == null) {
                i25 = 0;
            } else {
                i25 = uGCVideoCollection.hashCode();
            }
            int i46 = (i45 + i25) * 31;
            String str8 = this.ops;
            if (str8 == null) {
                i26 = 0;
            } else {
                i26 = str8.hashCode();
            }
            int i47 = (i46 + i26) * 31;
            List<String> list3 = this.country;
            if (list3 == null) {
                i27 = 0;
            } else {
                i27 = list3.hashCode();
            }
            int i48 = (i47 + i27) * 31;
            String str9 = this.subjectId;
            if (str9 == null) {
                i28 = 0;
            } else {
                i28 = str9.hashCode();
            }
            int i49 = (i48 + i28) * 31;
            UGCVideoResourceInfo uGCVideoResourceInfo = this.resourceInfo;
            if (uGCVideoResourceInfo == null) {
                i29 = 0;
            } else {
                i29 = uGCVideoResourceInfo.hashCode();
            }
            int i50 = (i49 + i29) * 31;
            String str10 = this.epTitle;
            if (str10 == null) {
                i30 = 0;
            } else {
                i30 = str10.hashCode();
            }
            int a11 = (((((i50 + i30) * 31) + this.restrictKid) * 31) + e.a(this.builtIn)) * 31;
            List<StreamInfo> list4 = this.streams;
            if (list4 != null) {
                i31 = list4.hashCode();
            }
            return ((a11 + i31) * 31) + e.a(this.isSelected);
        }

        public final boolean isDataNotComplete() {
            String str = this.ugcVideoId;
            if (str == null || str.length() == 0) {
                return true;
            }
            return false;
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        public boolean isVideoPlaying() {
            return this.isSelected;
        }

        public final void overrideCoverByFirstImage(FirstImage firstImage) {
            if (firstImage != null) {
                Cover cover2 = this.cover;
                if (cover2 != null) {
                    cover2.setUrl(firstImage.getUrl());
                }
                Cover cover3 = this.cover;
                if (cover3 != null) {
                    cover3.setThumbnail(firstImage.getThumbnail());
                }
                Cover cover4 = this.cover;
                if (cover4 != null) {
                    cover4.setHeight(Integer.valueOf(firstImage.getHeight()));
                }
                Cover cover5 = this.cover;
                if (cover5 != null) {
                    cover5.setWidth(Integer.valueOf(firstImage.getWidth()));
                }
                Cover cover6 = this.cover;
                if (cover6 != null) {
                    cover6.setFormat(firstImage.getFormat());
                }
                Cover cover7 = this.cover;
                if (cover7 != null) {
                    cover7.setSize(Integer.valueOf(firstImage.getSize()));
                }
                Cover cover8 = this.cover;
                if (cover8 != null) {
                    cover8.setAverageHueDark(firstImage.getAverageHueDark());
                }
                Cover cover9 = this.cover;
                if (cover9 != null) {
                    cover9.setAverageHueLight(firstImage.getAverageHueLight());
                }
                Cover cover10 = this.cover;
                if (cover10 != null) {
                    cover10.setGifBean(firstImage.getGif());
                }
            }
        }

        public final void setBelongToCollection(UGCVideoCollection uGCVideoCollection) {
            this.belongToCollection = uGCVideoCollection;
        }

        public final void setBuiltIn(boolean z10) {
            this.builtIn = z10;
        }

        public final void setCategory(String str) {
            this.category = str;
        }

        public final void setCorner(String str) {
            this.corner = str;
        }

        public final void setCountry(List<String> list) {
            this.country = list;
        }

        public final void setCover(Cover cover2) {
            this.cover = cover2;
        }

        public final void setCreator(UGCVideoCreator uGCVideoCreator) {
            this.creator = uGCVideoCreator;
        }

        public final void setDescription(String str) {
            this.description = str;
        }

        public final void setDuration(Long l11) {
            this.duration = l11;
        }

        public final void setDurationMillis(long j11) {
            this.durationMillis = j11;
        }

        public final void setEpTitle(String str) {
            this.epTitle = str;
        }

        public final void setGenres(List<String> list) {
            this.genres = list;
        }

        public final void setHashTags(List<UGCVideoHasTag> list) {
            this.hashTags = list;
        }

        public final void setInteractiveInfo(UGCVideoInteractiveInfo uGCVideoInteractiveInfo) {
            this.interactiveInfo = uGCVideoInteractiveInfo;
        }

        public final void setOps(String str) {
            this.ops = str;
        }

        public final void setPlayListPosition(int i11) {
            this.playListPosition = i11;
        }

        public final void setPlayUrl(String str) {
            this.playUrl = str;
        }

        public final void setPublishTime(Long l11) {
            this.publishTime = l11;
        }

        public final void setReleaseDate(String str) {
            this.releaseDate = str;
        }

        public final void setResourceInfo(UGCVideoResourceInfo uGCVideoResourceInfo) {
            this.resourceInfo = uGCVideoResourceInfo;
        }

        public final void setRestrictKid(int i11) {
            this.restrictKid = i11;
        }

        public final void setSelected(boolean z10) {
            this.isSelected = z10;
        }

        public final void setStreams(List<StreamInfo> list) {
            this.streams = list;
        }

        public final void setSubjectId(String str) {
            this.subjectId = str;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public final void setUgcVideoId(String str) {
            this.ugcVideoId = str;
        }

        public void setVideoIsPlaying(boolean z10) {
            this.isSelected = z10;
        }

        public final void setWatchNum(String str) {
            this.watchNum = str;
        }

        public String toString() {
            String str = this.ugcVideoId;
            String str2 = this.title;
            String str3 = this.description;
            List<UGCVideoHasTag> list = this.hashTags;
            Cover cover2 = this.cover;
            String str4 = this.corner;
            Long l11 = this.duration;
            String str5 = this.watchNum;
            String str6 = this.releaseDate;
            Long l12 = this.publishTime;
            String str7 = this.category;
            List<String> list2 = this.genres;
            UGCVideoCreator uGCVideoCreator = this.creator;
            UGCVideoInteractiveInfo uGCVideoInteractiveInfo = this.interactiveInfo;
            UGCVideoCollection uGCVideoCollection = this.belongToCollection;
            String str8 = this.ops;
            List<String> list3 = this.country;
            String str9 = this.subjectId;
            UGCVideoResourceInfo uGCVideoResourceInfo = this.resourceInfo;
            String str10 = this.epTitle;
            int i11 = this.restrictKid;
            boolean z10 = this.builtIn;
            List<StreamInfo> list4 = this.streams;
            boolean z11 = this.isSelected;
            return "UGCVideo(ugcVideoId=" + str + ", title=" + str2 + ", description=" + str3 + ", hashTags=" + list + ", cover=" + cover2 + ", corner=" + str4 + ", duration=" + l11 + ", watchNum=" + str5 + ", releaseDate=" + str6 + ", publishTime=" + l12 + ", category=" + str7 + ", genres=" + list2 + ", creator=" + uGCVideoCreator + ", interactiveInfo=" + uGCVideoInteractiveInfo + ", belongToCollection=" + uGCVideoCollection + ", ops=" + str8 + ", country=" + list3 + ", subjectId=" + str9 + ", resourceInfo=" + uGCVideoResourceInfo + ", epTitle=" + str10 + ", restrictKid=" + i11 + ", builtIn=" + z10 + ", streams=" + list4 + ", isSelected=" + z11 + ")";
        }

        public String videoCorner() {
            return this.corner;
        }

        public String videoCoverUrl() {
            Cover cover2 = this.cover;
            if (cover2 != null) {
                return cover2.getUrl();
            }
            return null;
        }

        public Long videoDuration() {
            return this.duration;
        }

        public String videoThumbnail() {
            Cover cover2 = this.cover;
            if (cover2 != null) {
                return cover2.getThumbnail();
            }
            return null;
        }

        public String videoTitle() {
            return this.title;
        }

        public String videoUGCId() {
            return this.ugcVideoId;
        }

        public int videoUGCPosition() {
            Integer position;
            UGCVideoCollection uGCVideoCollection = this.belongToCollection;
            if (uGCVideoCollection == null || (position = uGCVideoCollection.getPosition()) == null) {
                return this.playListPosition;
            }
            return position.intValue();
        }

        public String videoUGCType() {
            return this.category;
        }

        public final void writeToParcel(Parcel parcel, int i11) {
            Intrinsics.h(parcel, "dest");
            parcel.writeString(this.ugcVideoId);
            parcel.writeString(this.title);
            parcel.writeString(this.description);
            List<UGCVideoHasTag> list = this.hashTags;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list.size());
                for (UGCVideoHasTag writeToParcel : list) {
                    writeToParcel.writeToParcel(parcel, i11);
                }
            }
            parcel.writeSerializable(this.cover);
            parcel.writeString(this.corner);
            Long l11 = this.duration;
            if (l11 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeLong(l11.longValue());
            }
            parcel.writeString(this.watchNum);
            parcel.writeString(this.releaseDate);
            Long l12 = this.publishTime;
            if (l12 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeLong(l12.longValue());
            }
            parcel.writeString(this.category);
            parcel.writeStringList(this.genres);
            parcel.writeSerializable(this.creator);
            parcel.writeSerializable(this.interactiveInfo);
            UGCVideoCollection uGCVideoCollection = this.belongToCollection;
            if (uGCVideoCollection == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                uGCVideoCollection.writeToParcel(parcel, i11);
            }
            parcel.writeString(this.ops);
            parcel.writeStringList(this.country);
            parcel.writeString(this.subjectId);
            parcel.writeSerializable(this.resourceInfo);
            parcel.writeString(this.epTitle);
            parcel.writeInt(this.restrictKid);
            parcel.writeInt(this.builtIn ? 1 : 0);
            List<StreamInfo> list2 = this.streams;
            if (list2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list2.size());
                for (StreamInfo writeToParcel2 : list2) {
                    writeToParcel2.writeToParcel(parcel, i11);
                }
            }
            parcel.writeInt(this.isSelected ? 1 : 0);
        }

        public UGCVideo(String str, String str2, String str3, List<UGCVideoHasTag> list, Cover cover2, String str4, Long l11, String str5, String str6, Long l12, String str7, List<String> list2, UGCVideoCreator uGCVideoCreator, UGCVideoInteractiveInfo uGCVideoInteractiveInfo, UGCVideoCollection uGCVideoCollection, String str8, List<String> list3, String str9, UGCVideoResourceInfo uGCVideoResourceInfo, String str10, int i11, boolean z10, List<StreamInfo> list4, boolean z11) {
            this.ugcVideoId = str;
            this.title = str2;
            this.description = str3;
            this.hashTags = list;
            this.cover = cover2;
            this.corner = str4;
            this.duration = l11;
            this.watchNum = str5;
            this.releaseDate = str6;
            this.publishTime = l12;
            this.category = str7;
            this.genres = list2;
            this.creator = uGCVideoCreator;
            this.interactiveInfo = uGCVideoInteractiveInfo;
            this.belongToCollection = uGCVideoCollection;
            this.ops = str8;
            this.country = list3;
            this.subjectId = str9;
            this.resourceInfo = uGCVideoResourceInfo;
            this.epTitle = str10;
            this.restrictKid = i11;
            this.builtIn = z10;
            this.streams = list4;
            this.isSelected = z11;
            this.playListPosition = -1;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ UGCVideo(java.lang.String r27, java.lang.String r28, java.lang.String r29, java.util.List r30, com.transsion.shorttv_pugc.bean.Cover r31, java.lang.String r32, java.lang.Long r33, java.lang.String r34, java.lang.String r35, java.lang.Long r36, java.lang.String r37, java.util.List r38, com.transsion.shorttv_pugc.ShorttvModel.UGCVideoCreator r39, com.transsion.shorttv_pugc.ShorttvModel.UGCVideoInteractiveInfo r40, com.transsion.shorttv_pugc.ShorttvModel.UGCVideoCollection r41, java.lang.String r42, java.util.List r43, java.lang.String r44, com.transsion.shorttv_pugc.ShorttvModel.UGCVideoResourceInfo r45, java.lang.String r46, int r47, boolean r48, java.util.List r49, boolean r50, int r51, kotlin.jvm.internal.DefaultConstructorMarker r52) {
            /*
                r26 = this;
                r0 = r51
                r1 = r0 & 1
                if (r1 == 0) goto L_0x0008
                r1 = 0
                goto L_0x000a
            L_0x0008:
                r1 = r27
            L_0x000a:
                r3 = r0 & 2
                if (r3 == 0) goto L_0x0010
                r3 = 0
                goto L_0x0012
            L_0x0010:
                r3 = r28
            L_0x0012:
                r4 = r0 & 4
                if (r4 == 0) goto L_0x0018
                r4 = 0
                goto L_0x001a
            L_0x0018:
                r4 = r29
            L_0x001a:
                r5 = r0 & 8
                if (r5 == 0) goto L_0x0020
                r5 = 0
                goto L_0x0022
            L_0x0020:
                r5 = r30
            L_0x0022:
                r6 = r0 & 16
                if (r6 == 0) goto L_0x0028
                r6 = 0
                goto L_0x002a
            L_0x0028:
                r6 = r31
            L_0x002a:
                r7 = r0 & 32
                if (r7 == 0) goto L_0x0030
                r7 = 0
                goto L_0x0032
            L_0x0030:
                r7 = r32
            L_0x0032:
                r8 = r0 & 64
                r9 = 0
                if (r8 == 0) goto L_0x003d
                java.lang.Long r8 = java.lang.Long.valueOf(r9)
                goto L_0x003f
            L_0x003d:
                r8 = r33
            L_0x003f:
                r11 = r0 & 128(0x80, float:1.8E-43)
                if (r11 == 0) goto L_0x0045
                r11 = 0
                goto L_0x0047
            L_0x0045:
                r11 = r34
            L_0x0047:
                r12 = r0 & 256(0x100, float:3.59E-43)
                if (r12 == 0) goto L_0x004d
                r12 = 0
                goto L_0x004f
            L_0x004d:
                r12 = r35
            L_0x004f:
                r13 = r0 & 512(0x200, float:7.17E-43)
                if (r13 == 0) goto L_0x0058
                java.lang.Long r9 = java.lang.Long.valueOf(r9)
                goto L_0x005a
            L_0x0058:
                r9 = r36
            L_0x005a:
                r10 = r0 & 1024(0x400, float:1.435E-42)
                if (r10 == 0) goto L_0x0060
                r10 = 0
                goto L_0x0062
            L_0x0060:
                r10 = r37
            L_0x0062:
                r13 = r0 & 2048(0x800, float:2.87E-42)
                if (r13 == 0) goto L_0x0068
                r13 = 0
                goto L_0x006a
            L_0x0068:
                r13 = r38
            L_0x006a:
                r14 = r0 & 4096(0x1000, float:5.74E-42)
                if (r14 == 0) goto L_0x0070
                r14 = 0
                goto L_0x0072
            L_0x0070:
                r14 = r39
            L_0x0072:
                r15 = r0 & 8192(0x2000, float:1.148E-41)
                if (r15 == 0) goto L_0x0078
                r15 = 0
                goto L_0x007a
            L_0x0078:
                r15 = r40
            L_0x007a:
                r2 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r2 == 0) goto L_0x0080
                r2 = 0
                goto L_0x0082
            L_0x0080:
                r2 = r41
            L_0x0082:
                r16 = 32768(0x8000, float:4.5918E-41)
                r16 = r0 & r16
                if (r16 == 0) goto L_0x008c
                r16 = 0
                goto L_0x008e
            L_0x008c:
                r16 = r42
            L_0x008e:
                r17 = 65536(0x10000, float:9.1835E-41)
                r17 = r0 & r17
                if (r17 == 0) goto L_0x0097
                r17 = 0
                goto L_0x0099
            L_0x0097:
                r17 = r43
            L_0x0099:
                r18 = 131072(0x20000, float:1.83671E-40)
                r18 = r0 & r18
                if (r18 == 0) goto L_0x00a2
                r18 = 0
                goto L_0x00a4
            L_0x00a2:
                r18 = r44
            L_0x00a4:
                r19 = 262144(0x40000, float:3.67342E-40)
                r19 = r0 & r19
                if (r19 == 0) goto L_0x00ad
                r19 = 0
                goto L_0x00af
            L_0x00ad:
                r19 = r45
            L_0x00af:
                r20 = 524288(0x80000, float:7.34684E-40)
                r20 = r0 & r20
                if (r20 == 0) goto L_0x00b8
                r20 = 0
                goto L_0x00ba
            L_0x00b8:
                r20 = r46
            L_0x00ba:
                r21 = 1048576(0x100000, float:1.469368E-39)
                r21 = r0 & r21
                r22 = 0
                if (r21 == 0) goto L_0x00c5
                r21 = r22
                goto L_0x00c7
            L_0x00c5:
                r21 = r47
            L_0x00c7:
                r23 = 2097152(0x200000, float:2.938736E-39)
                r23 = r0 & r23
                if (r23 == 0) goto L_0x00d0
                r23 = r22
                goto L_0x00d2
            L_0x00d0:
                r23 = r48
            L_0x00d2:
                r24 = 4194304(0x400000, float:5.877472E-39)
                r24 = r0 & r24
                if (r24 == 0) goto L_0x00db
                r24 = 0
                goto L_0x00dd
            L_0x00db:
                r24 = r49
            L_0x00dd:
                r25 = 8388608(0x800000, float:1.1754944E-38)
                r0 = r0 & r25
                if (r0 == 0) goto L_0x00e4
                goto L_0x00e6
            L_0x00e4:
                r22 = r50
            L_0x00e6:
                r27 = r26
                r28 = r1
                r29 = r3
                r30 = r4
                r31 = r5
                r32 = r6
                r33 = r7
                r34 = r8
                r35 = r11
                r36 = r12
                r37 = r9
                r38 = r10
                r39 = r13
                r40 = r14
                r41 = r15
                r42 = r2
                r43 = r16
                r44 = r17
                r45 = r18
                r46 = r19
                r47 = r20
                r48 = r21
                r49 = r23
                r50 = r24
                r51 = r22
                r27.<init>(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ShorttvModel.UGCVideo.<init>(java.lang.String, java.lang.String, java.lang.String, java.util.List, com.transsion.shorttv_pugc.bean.Cover, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, java.util.List, com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCreator, com.transsion.shorttv_pugc.ShorttvModel$UGCVideoInteractiveInfo, com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection, java.lang.String, java.util.List, java.lang.String, com.transsion.shorttv_pugc.ShorttvModel$UGCVideoResourceInfo, java.lang.String, int, boolean, java.util.List, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    @Keep
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0005J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\r¨\u0006)"}, d2 = {"Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCollection;", "Landroid/os/Parcelable;", "collectionId", "", "videoNum", "", "position", "collectionName", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getCollectionId", "()Ljava/lang/String;", "setCollectionId", "(Ljava/lang/String;)V", "getVideoNum", "()Ljava/lang/Integer;", "setVideoNum", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPosition", "setPosition", "getCollectionName", "setCollectionName", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCollection;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class UGCVideoCollection implements Parcelable {
        public static final Parcelable.Creator<UGCVideoCollection> CREATOR = new a();
        private String collectionId;
        private String collectionName;
        private Integer position;
        private Integer videoNum;

        /* compiled from: source */
        public static final class a implements Parcelable.Creator {
            /* renamed from: a */
            public final UGCVideoCollection createFromParcel(Parcel parcel) {
                Integer num;
                Intrinsics.h(parcel, "parcel");
                String readString = parcel.readString();
                Integer num2 = null;
                if (parcel.readInt() == 0) {
                    num = null;
                } else {
                    num = Integer.valueOf(parcel.readInt());
                }
                if (parcel.readInt() != 0) {
                    num2 = Integer.valueOf(parcel.readInt());
                }
                return new UGCVideoCollection(readString, num, num2, parcel.readString());
            }

            /* renamed from: b */
            public final UGCVideoCollection[] newArray(int i11) {
                return new UGCVideoCollection[i11];
            }
        }

        public UGCVideoCollection() {
            this((String) null, (Integer) null, (Integer) null, (String) null, 15, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ UGCVideoCollection copy$default(UGCVideoCollection uGCVideoCollection, String str, Integer num, Integer num2, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = uGCVideoCollection.collectionId;
            }
            if ((i11 & 2) != 0) {
                num = uGCVideoCollection.videoNum;
            }
            if ((i11 & 4) != 0) {
                num2 = uGCVideoCollection.position;
            }
            if ((i11 & 8) != 0) {
                str2 = uGCVideoCollection.collectionName;
            }
            return uGCVideoCollection.copy(str, num, num2, str2);
        }

        public final String component1() {
            return this.collectionId;
        }

        public final Integer component2() {
            return this.videoNum;
        }

        public final Integer component3() {
            return this.position;
        }

        public final String component4() {
            return this.collectionName;
        }

        public final UGCVideoCollection copy(String str, Integer num, Integer num2, String str2) {
            return new UGCVideoCollection(str, num, num2, str2);
        }

        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UGCVideoCollection)) {
                return false;
            }
            UGCVideoCollection uGCVideoCollection = (UGCVideoCollection) obj;
            if (Intrinsics.c(this.collectionId, uGCVideoCollection.collectionId) && Intrinsics.c(this.videoNum, uGCVideoCollection.videoNum) && Intrinsics.c(this.position, uGCVideoCollection.position) && Intrinsics.c(this.collectionName, uGCVideoCollection.collectionName)) {
                return true;
            }
            return false;
        }

        public final String getCollectionId() {
            return this.collectionId;
        }

        public final String getCollectionName() {
            return this.collectionName;
        }

        public final Integer getPosition() {
            return this.position;
        }

        public final Integer getVideoNum() {
            return this.videoNum;
        }

        public int hashCode() {
            int i11;
            int i12;
            int i13;
            String str = this.collectionId;
            int i14 = 0;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            int i15 = i11 * 31;
            Integer num = this.videoNum;
            if (num == null) {
                i12 = 0;
            } else {
                i12 = num.hashCode();
            }
            int i16 = (i15 + i12) * 31;
            Integer num2 = this.position;
            if (num2 == null) {
                i13 = 0;
            } else {
                i13 = num2.hashCode();
            }
            int i17 = (i16 + i13) * 31;
            String str2 = this.collectionName;
            if (str2 != null) {
                i14 = str2.hashCode();
            }
            return i17 + i14;
        }

        public final void setCollectionId(String str) {
            this.collectionId = str;
        }

        public final void setCollectionName(String str) {
            this.collectionName = str;
        }

        public final void setPosition(Integer num) {
            this.position = num;
        }

        public final void setVideoNum(Integer num) {
            this.videoNum = num;
        }

        public String toString() {
            String str = this.collectionId;
            Integer num = this.videoNum;
            Integer num2 = this.position;
            String str2 = this.collectionName;
            return "UGCVideoCollection(collectionId=" + str + ", videoNum=" + num + ", position=" + num2 + ", collectionName=" + str2 + ")";
        }

        public final void writeToParcel(Parcel parcel, int i11) {
            Intrinsics.h(parcel, "dest");
            parcel.writeString(this.collectionId);
            Integer num = this.videoNum;
            if (num == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            }
            Integer num2 = this.position;
            if (num2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num2.intValue());
            }
            parcel.writeString(this.collectionName);
        }

        public UGCVideoCollection(String str, Integer num, Integer num2, String str2) {
            this.collectionId = str;
            this.videoNum = num;
            this.position = num2;
            this.collectionName = str2;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ UGCVideoCollection(String str, Integer num, Integer num2, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? 0 : num, (i11 & 4) != 0 ? 0 : num2, (i11 & 8) != 0 ? null : str2);
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J>\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCreator;", "Ljava/io/Serializable;", "uid", "", "nickname", "avatar", "hasSubscribe", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getUid", "()Ljava/lang/String;", "setUid", "(Ljava/lang/String;)V", "getNickname", "setNickname", "getAvatar", "setAvatar", "getHasSubscribe", "()Ljava/lang/Boolean;", "setHasSubscribe", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoCreator;", "equals", "other", "", "hashCode", "", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class UGCVideoCreator implements Serializable {
        private String avatar;
        private Boolean hasSubscribe;
        private String nickname;
        private String uid;

        public UGCVideoCreator() {
            this((String) null, (String) null, (String) null, (Boolean) null, 15, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ UGCVideoCreator copy$default(UGCVideoCreator uGCVideoCreator, String str, String str2, String str3, Boolean bool, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = uGCVideoCreator.uid;
            }
            if ((i11 & 2) != 0) {
                str2 = uGCVideoCreator.nickname;
            }
            if ((i11 & 4) != 0) {
                str3 = uGCVideoCreator.avatar;
            }
            if ((i11 & 8) != 0) {
                bool = uGCVideoCreator.hasSubscribe;
            }
            return uGCVideoCreator.copy(str, str2, str3, bool);
        }

        public final String component1() {
            return this.uid;
        }

        public final String component2() {
            return this.nickname;
        }

        public final String component3() {
            return this.avatar;
        }

        public final Boolean component4() {
            return this.hasSubscribe;
        }

        public final UGCVideoCreator copy(String str, String str2, String str3, Boolean bool) {
            return new UGCVideoCreator(str, str2, str3, bool);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UGCVideoCreator)) {
                return false;
            }
            UGCVideoCreator uGCVideoCreator = (UGCVideoCreator) obj;
            if (Intrinsics.c(this.uid, uGCVideoCreator.uid) && Intrinsics.c(this.nickname, uGCVideoCreator.nickname) && Intrinsics.c(this.avatar, uGCVideoCreator.avatar) && Intrinsics.c(this.hasSubscribe, uGCVideoCreator.hasSubscribe)) {
                return true;
            }
            return false;
        }

        public final String getAvatar() {
            return this.avatar;
        }

        public final Boolean getHasSubscribe() {
            return this.hasSubscribe;
        }

        public final String getNickname() {
            return this.nickname;
        }

        public final String getUid() {
            return this.uid;
        }

        public int hashCode() {
            int i11;
            int i12;
            int i13;
            String str = this.uid;
            int i14 = 0;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            int i15 = i11 * 31;
            String str2 = this.nickname;
            if (str2 == null) {
                i12 = 0;
            } else {
                i12 = str2.hashCode();
            }
            int i16 = (i15 + i12) * 31;
            String str3 = this.avatar;
            if (str3 == null) {
                i13 = 0;
            } else {
                i13 = str3.hashCode();
            }
            int i17 = (i16 + i13) * 31;
            Boolean bool = this.hasSubscribe;
            if (bool != null) {
                i14 = bool.hashCode();
            }
            return i17 + i14;
        }

        public final void setAvatar(String str) {
            this.avatar = str;
        }

        public final void setHasSubscribe(Boolean bool) {
            this.hasSubscribe = bool;
        }

        public final void setNickname(String str) {
            this.nickname = str;
        }

        public final void setUid(String str) {
            this.uid = str;
        }

        public String toString() {
            String str = this.uid;
            String str2 = this.nickname;
            String str3 = this.avatar;
            Boolean bool = this.hasSubscribe;
            return "UGCVideoCreator(uid=" + str + ", nickname=" + str2 + ", avatar=" + str3 + ", hasSubscribe=" + bool + ")";
        }

        public UGCVideoCreator(String str, String str2, String str3, Boolean bool) {
            this.uid = str;
            this.nickname = str2;
            this.avatar = str3;
            this.hasSubscribe = bool;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ UGCVideoCreator(String str, String str2, String str3, Boolean bool, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? Boolean.FALSE : bool);
        }
    }

    @Keep
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006%"}, d2 = {"Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoHasTag;", "Landroid/os/Parcelable;", "tag", "", "title", "tagType", "referId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "setTag", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getTagType", "setTagType", "getReferId", "setReferId", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class UGCVideoHasTag implements Parcelable {
        public static final Parcelable.Creator<UGCVideoHasTag> CREATOR = new a();
        @SerializedName("referId")
        private String referId;
        @SerializedName("tag")
        private String tag;
        @SerializedName("tagType")
        private String tagType;
        @SerializedName("title")
        private String title;

        /* compiled from: source */
        public static final class a implements Parcelable.Creator {
            /* renamed from: a */
            public final UGCVideoHasTag createFromParcel(Parcel parcel) {
                Intrinsics.h(parcel, "parcel");
                return new UGCVideoHasTag(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* renamed from: b */
            public final UGCVideoHasTag[] newArray(int i11) {
                return new UGCVideoHasTag[i11];
            }
        }

        public UGCVideoHasTag() {
            this((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ UGCVideoHasTag copy$default(UGCVideoHasTag uGCVideoHasTag, String str, String str2, String str3, String str4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = uGCVideoHasTag.tag;
            }
            if ((i11 & 2) != 0) {
                str2 = uGCVideoHasTag.title;
            }
            if ((i11 & 4) != 0) {
                str3 = uGCVideoHasTag.tagType;
            }
            if ((i11 & 8) != 0) {
                str4 = uGCVideoHasTag.referId;
            }
            return uGCVideoHasTag.copy(str, str2, str3, str4);
        }

        public final String component1() {
            return this.tag;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.tagType;
        }

        public final String component4() {
            return this.referId;
        }

        public final UGCVideoHasTag copy(String str, String str2, String str3, String str4) {
            return new UGCVideoHasTag(str, str2, str3, str4);
        }

        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UGCVideoHasTag)) {
                return false;
            }
            UGCVideoHasTag uGCVideoHasTag = (UGCVideoHasTag) obj;
            if (Intrinsics.c(this.tag, uGCVideoHasTag.tag) && Intrinsics.c(this.title, uGCVideoHasTag.title) && Intrinsics.c(this.tagType, uGCVideoHasTag.tagType) && Intrinsics.c(this.referId, uGCVideoHasTag.referId)) {
                return true;
            }
            return false;
        }

        public final String getReferId() {
            return this.referId;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getTagType() {
            return this.tagType;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int i11;
            int i12;
            int i13;
            String str = this.tag;
            int i14 = 0;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            int i15 = i11 * 31;
            String str2 = this.title;
            if (str2 == null) {
                i12 = 0;
            } else {
                i12 = str2.hashCode();
            }
            int i16 = (i15 + i12) * 31;
            String str3 = this.tagType;
            if (str3 == null) {
                i13 = 0;
            } else {
                i13 = str3.hashCode();
            }
            int i17 = (i16 + i13) * 31;
            String str4 = this.referId;
            if (str4 != null) {
                i14 = str4.hashCode();
            }
            return i17 + i14;
        }

        public final void setReferId(String str) {
            this.referId = str;
        }

        public final void setTag(String str) {
            this.tag = str;
        }

        public final void setTagType(String str) {
            this.tagType = str;
        }

        public final void setTitle(String str) {
            this.title = str;
        }

        public String toString() {
            String str = this.tag;
            String str2 = this.title;
            String str3 = this.tagType;
            String str4 = this.referId;
            return "UGCVideoHasTag(tag=" + str + ", title=" + str2 + ", tagType=" + str3 + ", referId=" + str4 + ")";
        }

        public final void writeToParcel(Parcel parcel, int i11) {
            Intrinsics.h(parcel, "dest");
            parcel.writeString(this.tag);
            parcel.writeString(this.title);
            parcel.writeString(this.tagType);
            parcel.writeString(this.referId);
        }

        public UGCVideoHasTag(String str, String str2, String str3, String str4) {
            this.tag = str;
            this.title = str2;
            this.tagType = str3;
            this.referId = str4;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ UGCVideoHasTag(String str, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4);
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000e\"\u0004\b\u001d\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010¨\u0006/"}, d2 = {"Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoInteractiveInfo;", "Ljava/io/Serializable;", "likeNum", "", "favoriteNum", "shareNum", "hasLike", "", "hasFavorite", "viewNum", "commentNum", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getLikeNum", "()Ljava/lang/String;", "setLikeNum", "(Ljava/lang/String;)V", "getFavoriteNum", "setFavoriteNum", "getShareNum", "setShareNum", "getHasLike", "()Ljava/lang/Boolean;", "setHasLike", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getHasFavorite", "setHasFavorite", "getViewNum", "setViewNum", "getCommentNum", "setCommentNum", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoInteractiveInfo;", "equals", "other", "", "hashCode", "", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class UGCVideoInteractiveInfo implements Serializable {
        private String commentNum;
        private String favoriteNum;
        private Boolean hasFavorite;
        private Boolean hasLike;
        private String likeNum;
        private String shareNum;
        private String viewNum;

        public UGCVideoInteractiveInfo() {
            this((String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ UGCVideoInteractiveInfo copy$default(UGCVideoInteractiveInfo uGCVideoInteractiveInfo, String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, String str5, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = uGCVideoInteractiveInfo.likeNum;
            }
            if ((i11 & 2) != 0) {
                str2 = uGCVideoInteractiveInfo.favoriteNum;
            }
            String str6 = str2;
            if ((i11 & 4) != 0) {
                str3 = uGCVideoInteractiveInfo.shareNum;
            }
            String str7 = str3;
            if ((i11 & 8) != 0) {
                bool = uGCVideoInteractiveInfo.hasLike;
            }
            Boolean bool3 = bool;
            if ((i11 & 16) != 0) {
                bool2 = uGCVideoInteractiveInfo.hasFavorite;
            }
            Boolean bool4 = bool2;
            if ((i11 & 32) != 0) {
                str4 = uGCVideoInteractiveInfo.viewNum;
            }
            String str8 = str4;
            if ((i11 & 64) != 0) {
                str5 = uGCVideoInteractiveInfo.commentNum;
            }
            return uGCVideoInteractiveInfo.copy(str, str6, str7, bool3, bool4, str8, str5);
        }

        public final String component1() {
            return this.likeNum;
        }

        public final String component2() {
            return this.favoriteNum;
        }

        public final String component3() {
            return this.shareNum;
        }

        public final Boolean component4() {
            return this.hasLike;
        }

        public final Boolean component5() {
            return this.hasFavorite;
        }

        public final String component6() {
            return this.viewNum;
        }

        public final String component7() {
            return this.commentNum;
        }

        public final UGCVideoInteractiveInfo copy(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, String str5) {
            return new UGCVideoInteractiveInfo(str, str2, str3, bool, bool2, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UGCVideoInteractiveInfo)) {
                return false;
            }
            UGCVideoInteractiveInfo uGCVideoInteractiveInfo = (UGCVideoInteractiveInfo) obj;
            if (Intrinsics.c(this.likeNum, uGCVideoInteractiveInfo.likeNum) && Intrinsics.c(this.favoriteNum, uGCVideoInteractiveInfo.favoriteNum) && Intrinsics.c(this.shareNum, uGCVideoInteractiveInfo.shareNum) && Intrinsics.c(this.hasLike, uGCVideoInteractiveInfo.hasLike) && Intrinsics.c(this.hasFavorite, uGCVideoInteractiveInfo.hasFavorite) && Intrinsics.c(this.viewNum, uGCVideoInteractiveInfo.viewNum) && Intrinsics.c(this.commentNum, uGCVideoInteractiveInfo.commentNum)) {
                return true;
            }
            return false;
        }

        public final String getCommentNum() {
            return this.commentNum;
        }

        public final String getFavoriteNum() {
            return this.favoriteNum;
        }

        public final Boolean getHasFavorite() {
            return this.hasFavorite;
        }

        public final Boolean getHasLike() {
            return this.hasLike;
        }

        public final String getLikeNum() {
            return this.likeNum;
        }

        public final String getShareNum() {
            return this.shareNum;
        }

        public final String getViewNum() {
            return this.viewNum;
        }

        public int hashCode() {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            String str = this.likeNum;
            int i17 = 0;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            int i18 = i11 * 31;
            String str2 = this.favoriteNum;
            if (str2 == null) {
                i12 = 0;
            } else {
                i12 = str2.hashCode();
            }
            int i19 = (i18 + i12) * 31;
            String str3 = this.shareNum;
            if (str3 == null) {
                i13 = 0;
            } else {
                i13 = str3.hashCode();
            }
            int i20 = (i19 + i13) * 31;
            Boolean bool = this.hasLike;
            if (bool == null) {
                i14 = 0;
            } else {
                i14 = bool.hashCode();
            }
            int i21 = (i20 + i14) * 31;
            Boolean bool2 = this.hasFavorite;
            if (bool2 == null) {
                i15 = 0;
            } else {
                i15 = bool2.hashCode();
            }
            int i22 = (i21 + i15) * 31;
            String str4 = this.viewNum;
            if (str4 == null) {
                i16 = 0;
            } else {
                i16 = str4.hashCode();
            }
            int i23 = (i22 + i16) * 31;
            String str5 = this.commentNum;
            if (str5 != null) {
                i17 = str5.hashCode();
            }
            return i23 + i17;
        }

        public final void setCommentNum(String str) {
            this.commentNum = str;
        }

        public final void setFavoriteNum(String str) {
            this.favoriteNum = str;
        }

        public final void setHasFavorite(Boolean bool) {
            this.hasFavorite = bool;
        }

        public final void setHasLike(Boolean bool) {
            this.hasLike = bool;
        }

        public final void setLikeNum(String str) {
            this.likeNum = str;
        }

        public final void setShareNum(String str) {
            this.shareNum = str;
        }

        public final void setViewNum(String str) {
            this.viewNum = str;
        }

        public String toString() {
            String str = this.likeNum;
            String str2 = this.favoriteNum;
            String str3 = this.shareNum;
            Boolean bool = this.hasLike;
            Boolean bool2 = this.hasFavorite;
            String str4 = this.viewNum;
            String str5 = this.commentNum;
            return "UGCVideoInteractiveInfo(likeNum=" + str + ", favoriteNum=" + str2 + ", shareNum=" + str3 + ", hasLike=" + bool + ", hasFavorite=" + bool2 + ", viewNum=" + str4 + ", commentNum=" + str5 + ")";
        }

        public UGCVideoInteractiveInfo(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, String str5) {
            this.likeNum = str;
            this.favoriteNum = str2;
            this.shareNum = str3;
            this.hasLike = bool;
            this.hasFavorite = bool2;
            this.viewNum = str4;
            this.commentNum = str5;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ UGCVideoInteractiveInfo(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.Boolean r10, java.lang.Boolean r11, java.lang.String r12, java.lang.String r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
            /*
                r6 = this;
                r15 = r14 & 1
                r0 = 0
                if (r15 == 0) goto L_0x0007
                r15 = r0
                goto L_0x0008
            L_0x0007:
                r15 = r7
            L_0x0008:
                r7 = r14 & 2
                if (r7 == 0) goto L_0x000e
                r1 = r0
                goto L_0x000f
            L_0x000e:
                r1 = r8
            L_0x000f:
                r7 = r14 & 4
                if (r7 == 0) goto L_0x0015
                r2 = r0
                goto L_0x0016
            L_0x0015:
                r2 = r9
            L_0x0016:
                r7 = r14 & 8
                if (r7 == 0) goto L_0x001c
                java.lang.Boolean r10 = java.lang.Boolean.FALSE
            L_0x001c:
                r3 = r10
                r7 = r14 & 16
                if (r7 == 0) goto L_0x0023
                java.lang.Boolean r11 = java.lang.Boolean.FALSE
            L_0x0023:
                r4 = r11
                r7 = r14 & 32
                if (r7 == 0) goto L_0x002a
                r5 = r0
                goto L_0x002b
            L_0x002a:
                r5 = r12
            L_0x002b:
                r7 = r14 & 64
                if (r7 == 0) goto L_0x0031
                r14 = r0
                goto L_0x0032
            L_0x0031:
                r14 = r13
            L_0x0032:
                r7 = r6
                r8 = r15
                r9 = r1
                r10 = r2
                r11 = r3
                r12 = r4
                r13 = r5
                r7.<init>(r8, r9, r10, r11, r12, r13, r14)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ShorttvModel.UGCVideoInteractiveInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Boolean, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B5\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J?\u0010#\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0006\u0010$\u001a\u00020%J\u0013\u0010&\u001a\u00020\u001b2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020%HÖ\u0001J\t\u0010*\u001a\u00020\bHÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020%R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u00060"}, d2 = {"Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoList;", "Landroid/os/Parcelable;", "items", "", "Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideo;", "pager", "Lcom/transsion/shorttv_pugc/bean/Pager;", "ops", "", "corner", "<init>", "(Ljava/util/List;Lcom/transsion/shorttv_pugc/bean/Pager;Ljava/lang/String;Ljava/lang/String;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getPager", "()Lcom/transsion/shorttv_pugc/bean/Pager;", "setPager", "(Lcom/transsion/shorttv_pugc/bean/Pager;)V", "getOps", "()Ljava/lang/String;", "setOps", "(Ljava/lang/String;)V", "getCorner", "setCorner", "isLoadDown", "", "()Z", "setLoadDown", "(Z)V", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class UGCVideoList implements Parcelable {
        public static final Parcelable.Creator<UGCVideoList> CREATOR = new a();
        @SerializedName("corner")
        private String corner;
        private boolean isLoadDown;
        @SerializedName("items")
        private List<UGCVideo> items;
        @SerializedName("ops")
        private String ops;
        @SerializedName("pager")
        private Pager pager;

        /* compiled from: source */
        public static final class a implements Parcelable.Creator {
            /* renamed from: a */
            public final UGCVideoList createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                Intrinsics.h(parcel, "parcel");
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int readInt = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(readInt);
                    for (int i11 = 0; i11 != readInt; i11++) {
                        arrayList2.add(UGCVideo.CREATOR.createFromParcel(parcel));
                    }
                    arrayList = arrayList2;
                }
                return new UGCVideoList(arrayList, (Pager) parcel.readSerializable(), parcel.readString(), parcel.readString());
            }

            /* renamed from: b */
            public final UGCVideoList[] newArray(int i11) {
                return new UGCVideoList[i11];
            }
        }

        public UGCVideoList(List<UGCVideo> list, Pager pager2, String str, String str2) {
            this.items = list;
            this.pager = pager2;
            this.ops = str;
            this.corner = str2;
        }

        public static /* synthetic */ UGCVideoList copy$default(UGCVideoList uGCVideoList, List<UGCVideo> list, Pager pager2, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = uGCVideoList.items;
            }
            if ((i11 & 2) != 0) {
                pager2 = uGCVideoList.pager;
            }
            if ((i11 & 4) != 0) {
                str = uGCVideoList.ops;
            }
            if ((i11 & 8) != 0) {
                str2 = uGCVideoList.corner;
            }
            return uGCVideoList.copy(list, pager2, str, str2);
        }

        public final List<UGCVideo> component1() {
            return this.items;
        }

        public final Pager component2() {
            return this.pager;
        }

        public final String component3() {
            return this.ops;
        }

        public final String component4() {
            return this.corner;
        }

        public final UGCVideoList copy(List<UGCVideo> list, Pager pager2, String str, String str2) {
            return new UGCVideoList(list, pager2, str, str2);
        }

        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UGCVideoList)) {
                return false;
            }
            UGCVideoList uGCVideoList = (UGCVideoList) obj;
            if (Intrinsics.c(this.items, uGCVideoList.items) && Intrinsics.c(this.pager, uGCVideoList.pager) && Intrinsics.c(this.ops, uGCVideoList.ops) && Intrinsics.c(this.corner, uGCVideoList.corner)) {
                return true;
            }
            return false;
        }

        public final String getCorner() {
            return this.corner;
        }

        public final List<UGCVideo> getItems() {
            return this.items;
        }

        public final String getOps() {
            return this.ops;
        }

        public final Pager getPager() {
            return this.pager;
        }

        public int hashCode() {
            int i11;
            int i12;
            int i13;
            List<UGCVideo> list = this.items;
            int i14 = 0;
            if (list == null) {
                i11 = 0;
            } else {
                i11 = list.hashCode();
            }
            int i15 = i11 * 31;
            Pager pager2 = this.pager;
            if (pager2 == null) {
                i12 = 0;
            } else {
                i12 = pager2.hashCode();
            }
            int i16 = (i15 + i12) * 31;
            String str = this.ops;
            if (str == null) {
                i13 = 0;
            } else {
                i13 = str.hashCode();
            }
            int i17 = (i16 + i13) * 31;
            String str2 = this.corner;
            if (str2 != null) {
                i14 = str2.hashCode();
            }
            return i17 + i14;
        }

        public final boolean isLoadDown() {
            return this.isLoadDown;
        }

        public final void setCorner(String str) {
            this.corner = str;
        }

        public final void setItems(List<UGCVideo> list) {
            this.items = list;
        }

        public final void setLoadDown(boolean z10) {
            this.isLoadDown = z10;
        }

        public final void setOps(String str) {
            this.ops = str;
        }

        public final void setPager(Pager pager2) {
            this.pager = pager2;
        }

        public String toString() {
            List<UGCVideo> list = this.items;
            Pager pager2 = this.pager;
            String str = this.ops;
            String str2 = this.corner;
            return "UGCVideoList(items=" + list + ", pager=" + pager2 + ", ops=" + str + ", corner=" + str2 + ")";
        }

        public final void writeToParcel(Parcel parcel, int i11) {
            Intrinsics.h(parcel, "dest");
            List<UGCVideo> list = this.items;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list.size());
                for (UGCVideo writeToParcel : list) {
                    writeToParcel.writeToParcel(parcel, i11);
                }
            }
            parcel.writeSerializable(this.pager);
            parcel.writeString(this.ops);
            parcel.writeString(this.corner);
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017JV\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\bHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006+"}, d2 = {"Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoResourceInfo;", "Ljava/io/Serializable;", "ugcVideoId", "", "videoId", "type", "subjectId", "se", "", "ep", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getUgcVideoId", "()Ljava/lang/String;", "setUgcVideoId", "(Ljava/lang/String;)V", "getVideoId", "setVideoId", "getType", "setType", "getSubjectId", "setSubjectId", "getSe", "()Ljava/lang/Integer;", "setSe", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getEp", "setEp", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoResourceInfo;", "equals", "", "other", "", "hashCode", "toString", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class UGCVideoResourceInfo implements Serializable {

        /* renamed from: ep  reason: collision with root package name */
        private Integer f65934ep;

        /* renamed from: se  reason: collision with root package name */
        private Integer f65935se;
        private String subjectId;
        private String type;
        private String ugcVideoId;
        private String videoId;

        public UGCVideoResourceInfo() {
            this((String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, 63, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ UGCVideoResourceInfo copy$default(UGCVideoResourceInfo uGCVideoResourceInfo, String str, String str2, String str3, String str4, Integer num, Integer num2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = uGCVideoResourceInfo.ugcVideoId;
            }
            if ((i11 & 2) != 0) {
                str2 = uGCVideoResourceInfo.videoId;
            }
            String str5 = str2;
            if ((i11 & 4) != 0) {
                str3 = uGCVideoResourceInfo.type;
            }
            String str6 = str3;
            if ((i11 & 8) != 0) {
                str4 = uGCVideoResourceInfo.subjectId;
            }
            String str7 = str4;
            if ((i11 & 16) != 0) {
                num = uGCVideoResourceInfo.f65935se;
            }
            Integer num3 = num;
            if ((i11 & 32) != 0) {
                num2 = uGCVideoResourceInfo.f65934ep;
            }
            return uGCVideoResourceInfo.copy(str, str5, str6, str7, num3, num2);
        }

        public final String component1() {
            return this.ugcVideoId;
        }

        public final String component2() {
            return this.videoId;
        }

        public final String component3() {
            return this.type;
        }

        public final String component4() {
            return this.subjectId;
        }

        public final Integer component5() {
            return this.f65935se;
        }

        public final Integer component6() {
            return this.f65934ep;
        }

        public final UGCVideoResourceInfo copy(String str, String str2, String str3, String str4, Integer num, Integer num2) {
            return new UGCVideoResourceInfo(str, str2, str3, str4, num, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UGCVideoResourceInfo)) {
                return false;
            }
            UGCVideoResourceInfo uGCVideoResourceInfo = (UGCVideoResourceInfo) obj;
            if (Intrinsics.c(this.ugcVideoId, uGCVideoResourceInfo.ugcVideoId) && Intrinsics.c(this.videoId, uGCVideoResourceInfo.videoId) && Intrinsics.c(this.type, uGCVideoResourceInfo.type) && Intrinsics.c(this.subjectId, uGCVideoResourceInfo.subjectId) && Intrinsics.c(this.f65935se, uGCVideoResourceInfo.f65935se) && Intrinsics.c(this.f65934ep, uGCVideoResourceInfo.f65934ep)) {
                return true;
            }
            return false;
        }

        public final Integer getEp() {
            return this.f65934ep;
        }

        public final Integer getSe() {
            return this.f65935se;
        }

        public final String getSubjectId() {
            return this.subjectId;
        }

        public final String getType() {
            return this.type;
        }

        public final String getUgcVideoId() {
            return this.ugcVideoId;
        }

        public final String getVideoId() {
            return this.videoId;
        }

        public int hashCode() {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            String str = this.ugcVideoId;
            int i16 = 0;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            int i17 = i11 * 31;
            String str2 = this.videoId;
            if (str2 == null) {
                i12 = 0;
            } else {
                i12 = str2.hashCode();
            }
            int i18 = (i17 + i12) * 31;
            String str3 = this.type;
            if (str3 == null) {
                i13 = 0;
            } else {
                i13 = str3.hashCode();
            }
            int i19 = (i18 + i13) * 31;
            String str4 = this.subjectId;
            if (str4 == null) {
                i14 = 0;
            } else {
                i14 = str4.hashCode();
            }
            int i20 = (i19 + i14) * 31;
            Integer num = this.f65935se;
            if (num == null) {
                i15 = 0;
            } else {
                i15 = num.hashCode();
            }
            int i21 = (i20 + i15) * 31;
            Integer num2 = this.f65934ep;
            if (num2 != null) {
                i16 = num2.hashCode();
            }
            return i21 + i16;
        }

        public final void setEp(Integer num) {
            this.f65934ep = num;
        }

        public final void setSe(Integer num) {
            this.f65935se = num;
        }

        public final void setSubjectId(String str) {
            this.subjectId = str;
        }

        public final void setType(String str) {
            this.type = str;
        }

        public final void setUgcVideoId(String str) {
            this.ugcVideoId = str;
        }

        public final void setVideoId(String str) {
            this.videoId = str;
        }

        public String toString() {
            String str = this.ugcVideoId;
            String str2 = this.videoId;
            String str3 = this.type;
            String str4 = this.subjectId;
            Integer num = this.f65935se;
            Integer num2 = this.f65934ep;
            return "UGCVideoResourceInfo(ugcVideoId=" + str + ", videoId=" + str2 + ", type=" + str3 + ", subjectId=" + str4 + ", se=" + num + ", ep=" + num2 + ")";
        }

        public UGCVideoResourceInfo(String str, String str2, String str3, String str4, Integer num, Integer num2) {
            this.ugcVideoId = str;
            this.videoId = str2;
            this.type = str3;
            this.subjectId = str4;
            this.f65935se = num;
            this.f65934ep = num2;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ UGCVideoResourceInfo(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.Integer r9, java.lang.Integer r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            /*
                r4 = this;
                r12 = r11 & 1
                r0 = 0
                if (r12 == 0) goto L_0x0007
                r12 = r0
                goto L_0x0008
            L_0x0007:
                r12 = r5
            L_0x0008:
                r5 = r11 & 2
                if (r5 == 0) goto L_0x000e
                r1 = r0
                goto L_0x000f
            L_0x000e:
                r1 = r6
            L_0x000f:
                r5 = r11 & 4
                if (r5 == 0) goto L_0x0015
                r2 = r0
                goto L_0x0016
            L_0x0015:
                r2 = r7
            L_0x0016:
                r5 = r11 & 8
                if (r5 == 0) goto L_0x001b
                goto L_0x001c
            L_0x001b:
                r0 = r8
            L_0x001c:
                r5 = r11 & 16
                r6 = 0
                if (r5 == 0) goto L_0x0025
                java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            L_0x0025:
                r3 = r9
                r5 = r11 & 32
                if (r5 == 0) goto L_0x002e
                java.lang.Integer r10 = java.lang.Integer.valueOf(r6)
            L_0x002e:
                r11 = r10
                r5 = r4
                r6 = r12
                r7 = r1
                r8 = r2
                r9 = r0
                r10 = r3
                r5.<init>(r6, r7, r8, r9, r10, r11)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ShorttvModel.UGCVideoResourceInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/transsion/shorttv_pugc/ShorttvModel$UGCVideoType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MOVIE", "TV", "EDUCATION", "MUSIC", "SHORT_TV", "SPORT", "ROOM", "NOVEL", "LIVE", "KIDS", "BREAKDOWN", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum UGCVideoType {
        MOVIE("movie"),
        TV("tv"),
        EDUCATION("education"),
        MUSIC("music"),
        SHORT_TV("short_tv"),
        SPORT("sport"),
        ROOM(PlaceTypes.ROOM),
        NOVEL("novel"),
        LIVE("live"),
        KIDS("kids"),
        BREAKDOWN("Breakdown");
        
        private final String value;

        static {
            UGCVideoType[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        private UGCVideoType(String str) {
            this.value = str;
        }

        public static EnumEntries<UGCVideoType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    private ShorttvModel() {
    }

    public final int a() {
        return R$mipmap.short_tv_ic_short_tv;
    }
}
