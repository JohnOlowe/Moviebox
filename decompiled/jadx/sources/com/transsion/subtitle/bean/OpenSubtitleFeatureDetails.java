package com.transsion.subtitle.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014JN\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/transsion/subtitle/bean/OpenSubtitleFeatureDetails;", "", "featureId", "", "year", "se", "ep", "movieName", "", "imdbId", "<init>", "(IIIILjava/lang/String;Ljava/lang/Integer;)V", "getFeatureId", "()I", "getYear", "getSe", "getEp", "getMovieName", "()Ljava/lang/String;", "getImdbId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(IIIILjava/lang/String;Ljava/lang/Integer;)Lcom/transsion/subtitle/bean/OpenSubtitleFeatureDetails;", "equals", "", "other", "hashCode", "toString", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class OpenSubtitleFeatureDetails {
    @SerializedName("episode_number")

    /* renamed from: ep  reason: collision with root package name */
    private final int f66888ep;
    @SerializedName("feature_id")
    private final int featureId;
    @SerializedName("imdb_id")
    private final Integer imdbId;
    @SerializedName("movie_name")
    private final String movieName;
    @SerializedName("season_number")

    /* renamed from: se  reason: collision with root package name */
    private final int f66889se;
    private final int year;

    public OpenSubtitleFeatureDetails(int i11, int i12, int i13, int i14, String str, Integer num) {
        this.featureId = i11;
        this.year = i12;
        this.f66889se = i13;
        this.f66888ep = i14;
        this.movieName = str;
        this.imdbId = num;
    }

    public static /* synthetic */ OpenSubtitleFeatureDetails copy$default(OpenSubtitleFeatureDetails openSubtitleFeatureDetails, int i11, int i12, int i13, int i14, String str, Integer num, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = openSubtitleFeatureDetails.featureId;
        }
        if ((i15 & 2) != 0) {
            i12 = openSubtitleFeatureDetails.year;
        }
        int i16 = i12;
        if ((i15 & 4) != 0) {
            i13 = openSubtitleFeatureDetails.f66889se;
        }
        int i17 = i13;
        if ((i15 & 8) != 0) {
            i14 = openSubtitleFeatureDetails.f66888ep;
        }
        int i18 = i14;
        if ((i15 & 16) != 0) {
            str = openSubtitleFeatureDetails.movieName;
        }
        String str2 = str;
        if ((i15 & 32) != 0) {
            num = openSubtitleFeatureDetails.imdbId;
        }
        return openSubtitleFeatureDetails.copy(i11, i16, i17, i18, str2, num);
    }

    public final int component1() {
        return this.featureId;
    }

    public final int component2() {
        return this.year;
    }

    public final int component3() {
        return this.f66889se;
    }

    public final int component4() {
        return this.f66888ep;
    }

    public final String component5() {
        return this.movieName;
    }

    public final Integer component6() {
        return this.imdbId;
    }

    public final OpenSubtitleFeatureDetails copy(int i11, int i12, int i13, int i14, String str, Integer num) {
        return new OpenSubtitleFeatureDetails(i11, i12, i13, i14, str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenSubtitleFeatureDetails)) {
            return false;
        }
        OpenSubtitleFeatureDetails openSubtitleFeatureDetails = (OpenSubtitleFeatureDetails) obj;
        if (this.featureId == openSubtitleFeatureDetails.featureId && this.year == openSubtitleFeatureDetails.year && this.f66889se == openSubtitleFeatureDetails.f66889se && this.f66888ep == openSubtitleFeatureDetails.f66888ep && Intrinsics.c(this.movieName, openSubtitleFeatureDetails.movieName) && Intrinsics.c(this.imdbId, openSubtitleFeatureDetails.imdbId)) {
            return true;
        }
        return false;
    }

    public final int getEp() {
        return this.f66888ep;
    }

    public final int getFeatureId() {
        return this.featureId;
    }

    public final Integer getImdbId() {
        return this.imdbId;
    }

    public final String getMovieName() {
        return this.movieName;
    }

    public final int getSe() {
        return this.f66889se;
    }

    public final int getYear() {
        return this.year;
    }

    public int hashCode() {
        int i11;
        int i12 = ((((((this.featureId * 31) + this.year) * 31) + this.f66889se) * 31) + this.f66888ep) * 31;
        String str = this.movieName;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = (i12 + i11) * 31;
        Integer num = this.imdbId;
        if (num != null) {
            i13 = num.hashCode();
        }
        return i14 + i13;
    }

    public String toString() {
        int i11 = this.featureId;
        int i12 = this.year;
        int i13 = this.f66889se;
        int i14 = this.f66888ep;
        String str = this.movieName;
        Integer num = this.imdbId;
        return "OpenSubtitleFeatureDetails(featureId=" + i11 + ", year=" + i12 + ", se=" + i13 + ", ep=" + i14 + ", movieName=" + str + ", imdbId=" + num + ")";
    }
}
