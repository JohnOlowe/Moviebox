/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.bean;

import androidx.compose.animation.core.r;
import com.transsion.moviedetailapi.bean.SubtitleItem;
import com.transsion.subtitle.bean.QueryParameters;
import kotlin.jvm.internal.Intrinsics;

public final class VlSubtitleBean {
    private final String IDMovie;
    private final String IDMovieImdb;
    private final String IDSubMovieFile;
    private final String IDSubtitle;
    private final String IDSubtitleFile;
    private final String ISO639;
    private final String InfoFormat;
    private final String InfoOther;
    private final String InfoReleaseGroup;
    private final String LanguageName;
    private final String MatchedBy;
    private final String MovieByteSize;
    private final String MovieFPS;
    private final String MovieHash;
    private final String MovieImdbRating;
    private final String MovieKind;
    private final String MovieName;
    private final Object MovieNameEng;
    private final String MovieReleaseName;
    private final String MovieTimeMS;
    private final String MovieYear;
    private final int QueryCached;
    private final String QueryNumber;
    private final QueryParameters QueryParameters;
    private final double Score;
    private final String SeriesEpisode;
    private final String SeriesIMDBParent;
    private final String SeriesSeason;
    private final String SubActualCD;
    private final String SubAddDate;
    private final String SubAuthorComment;
    private final String SubAutoTranslation;
    private final String SubBad;
    private final String SubComments;
    private final String SubDownloadLink;
    private final String SubDownloadsCnt;
    private final String SubEncoding;
    private final String SubFeatured;
    private final String SubFileName;
    private final String SubForeignPartsOnly;
    private final String SubFormat;
    private final String SubFromTrusted;
    private final String SubHD;
    private final String SubHash;
    private final String SubHearingImpaired;
    private final String SubLanguageID;
    private final String SubLastTS;
    private final String SubRating;
    private final String SubSize;
    private final String SubSumCD;
    private final String SubSumVotes;
    private final String SubTSGroup;
    private final String SubTSGroupHash;
    private final String SubTranslator;
    private final String SubtitlesLink;
    private final String UserID;
    private final String UserNickName;
    private final String UserRank;
    private final String ZipDownloadLink;

    public VlSubtitleBean(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, String string16, String string17, String string18, Object object, String string19, String string20, String string21, int n8, String string22, QueryParameters queryParameters, double d9, String string23, String string24, String string25, String string26, String string27, String string28, String string29, String string30, String string31, String string32, String string33, String string34, String string35, String string36, String string37, String string38, String string39, String string40, String string41, String string42, String string43, String string44, String string45, String string46, String string47, String string48, String string49, String string50, String string51, String string52, String string53, String string54, String string55, String string56) {
        Intrinsics.h(string2, "IDMovie");
        Intrinsics.h(string3, "IDMovieImdb");
        Intrinsics.h(string4, "IDSubMovieFile");
        Intrinsics.h(string5, "IDSubtitle");
        Intrinsics.h(string6, "IDSubtitleFile");
        Intrinsics.h(string7, "ISO639");
        Intrinsics.h(string8, "InfoFormat");
        Intrinsics.h(string9, "InfoOther");
        Intrinsics.h(string10, "InfoReleaseGroup");
        Intrinsics.h(string11, "LanguageName");
        Intrinsics.h(string12, "MatchedBy");
        Intrinsics.h(string13, "MovieByteSize");
        Intrinsics.h(string14, "MovieFPS");
        Intrinsics.h(string15, "MovieHash");
        Intrinsics.h(string16, "MovieImdbRating");
        Intrinsics.h(string17, "MovieKind");
        Intrinsics.h(string18, "MovieName");
        Intrinsics.h(object, "MovieNameEng");
        Intrinsics.h(string19, "MovieReleaseName");
        Intrinsics.h(string20, "MovieTimeMS");
        Intrinsics.h(string21, "MovieYear");
        Intrinsics.h(string22, "QueryNumber");
        Intrinsics.h(queryParameters, "QueryParameters");
        Intrinsics.h(string23, "SeriesEpisode");
        Intrinsics.h(string24, "SeriesIMDBParent");
        Intrinsics.h(string25, "SeriesSeason");
        Intrinsics.h(string26, "SubActualCD");
        Intrinsics.h(string27, "SubAddDate");
        Intrinsics.h(string28, "SubAuthorComment");
        Intrinsics.h(string29, "SubAutoTranslation");
        Intrinsics.h(string30, "SubBad");
        Intrinsics.h(string31, "SubComments");
        Intrinsics.h(string32, "SubDownloadLink");
        Intrinsics.h(string33, "SubDownloadsCnt");
        Intrinsics.h(string34, "SubEncoding");
        Intrinsics.h(string35, "SubFeatured");
        Intrinsics.h(string36, "SubFileName");
        Intrinsics.h(string37, "SubForeignPartsOnly");
        Intrinsics.h(string38, "SubFormat");
        Intrinsics.h(string39, "SubFromTrusted");
        Intrinsics.h(string40, "SubHD");
        Intrinsics.h(string41, "SubHash");
        Intrinsics.h(string42, "SubHearingImpaired");
        Intrinsics.h(string43, "SubLanguageID");
        Intrinsics.h(string44, "SubLastTS");
        Intrinsics.h(string45, "SubRating");
        Intrinsics.h(string46, "SubSize");
        Intrinsics.h(string47, "SubSumCD");
        Intrinsics.h(string48, "SubSumVotes");
        Intrinsics.h(string49, "SubTSGroup");
        Intrinsics.h(string50, "SubTSGroupHash");
        Intrinsics.h(string51, "SubTranslator");
        Intrinsics.h(string52, "SubtitlesLink");
        Intrinsics.h(string53, "UserID");
        Intrinsics.h(string54, "UserNickName");
        Intrinsics.h(string55, "UserRank");
        Intrinsics.h(string56, "ZipDownloadLink");
        this.IDMovie = string2;
        this.IDMovieImdb = string3;
        this.IDSubMovieFile = string4;
        this.IDSubtitle = string5;
        this.IDSubtitleFile = string6;
        this.ISO639 = string7;
        this.InfoFormat = string8;
        this.InfoOther = string9;
        this.InfoReleaseGroup = string10;
        this.LanguageName = string11;
        this.MatchedBy = string12;
        this.MovieByteSize = string13;
        this.MovieFPS = string14;
        this.MovieHash = string15;
        this.MovieImdbRating = string16;
        this.MovieKind = string17;
        this.MovieName = string18;
        this.MovieNameEng = object;
        this.MovieReleaseName = string19;
        this.MovieTimeMS = string20;
        this.MovieYear = string21;
        this.QueryCached = n8;
        this.QueryNumber = string22;
        this.QueryParameters = queryParameters;
        this.Score = d9;
        this.SeriesEpisode = string23;
        this.SeriesIMDBParent = string24;
        this.SeriesSeason = string25;
        this.SubActualCD = string26;
        this.SubAddDate = string27;
        this.SubAuthorComment = string28;
        this.SubAutoTranslation = string29;
        this.SubBad = string30;
        this.SubComments = string31;
        this.SubDownloadLink = string32;
        this.SubDownloadsCnt = string33;
        this.SubEncoding = string34;
        this.SubFeatured = string35;
        this.SubFileName = string36;
        this.SubForeignPartsOnly = string37;
        this.SubFormat = string38;
        this.SubFromTrusted = string39;
        this.SubHD = string40;
        this.SubHash = string41;
        this.SubHearingImpaired = string42;
        this.SubLanguageID = string43;
        this.SubLastTS = string44;
        this.SubRating = string45;
        this.SubSize = string46;
        this.SubSumCD = string47;
        this.SubSumVotes = string48;
        this.SubTSGroup = string49;
        this.SubTSGroupHash = string50;
        this.SubTranslator = string51;
        this.SubtitlesLink = string52;
        this.UserID = string53;
        this.UserNickName = string54;
        this.UserRank = string55;
        this.ZipDownloadLink = string56;
    }

    public static /* synthetic */ VlSubtitleBean copy$default(VlSubtitleBean vlSubtitleBean, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, String string16, String string17, String string18, Object object, String object2, String object3, String object4, int n8, String object5, QueryParameters object6, double d9, String string19, String object7, String object8, String object9, String object10, String object11, String string20, String string21, String string22, String string23, String string24, String string25, String string26, String string27, String string28, String string29, String string30, String string31, String string32, String string33, String string34, String string35, String string36, String string37, String string38, String string39, String string40, String string41, String string42, String string43, String string44, String string45, String string46, String string47, int n9, int n10, Object object12) {
        VlSubtitleBean vlSubtitleBean2 = vlSubtitleBean;
        int n11 = n9;
        int n12 = n10;
        int n13 = n9 & 1;
        String string48 = n13 != 0 ? vlSubtitleBean.IDMovie : string2;
        int n14 = n11 & 2;
        String string49 = n14 != 0 ? vlSubtitleBean2.IDMovieImdb : string3;
        int n15 = n11 & 4;
        String string50 = n15 != 0 ? vlSubtitleBean2.IDSubMovieFile : string4;
        int n16 = n11 & 8;
        String string51 = n16 != 0 ? vlSubtitleBean2.IDSubtitle : string5;
        int n17 = n11 & 0x10;
        String string52 = n17 != 0 ? vlSubtitleBean2.IDSubtitleFile : string6;
        int n18 = n11 & 0x20;
        String string53 = n18 != 0 ? vlSubtitleBean2.ISO639 : string7;
        int n19 = n11 & 0x40;
        String string54 = n19 != 0 ? vlSubtitleBean2.InfoFormat : string8;
        int n20 = n11 & 0x80;
        String string55 = n20 != 0 ? vlSubtitleBean2.InfoOther : string9;
        int n21 = n11 & 0x100;
        String string56 = n21 != 0 ? vlSubtitleBean2.InfoReleaseGroup : string10;
        int n22 = n11 & 0x200;
        String string57 = n22 != 0 ? vlSubtitleBean2.LanguageName : string11;
        int n23 = n11 & 0x400;
        String string58 = n23 != 0 ? vlSubtitleBean2.MatchedBy : string12;
        int n24 = n11 & 0x800;
        String string59 = n24 != 0 ? vlSubtitleBean2.MovieByteSize : string13;
        int n25 = n11 & 0x1000;
        Object object13 = n25 != 0 ? vlSubtitleBean2.MovieFPS : string14;
        string14 = object13;
        n25 = n11 & 0x2000;
        object13 = n25 != 0 ? vlSubtitleBean2.MovieHash : string15;
        string15 = object13;
        n25 = n11 & 0x4000;
        object13 = n25 != 0 ? vlSubtitleBean2.MovieImdbRating : string16;
        int n26 = 32768;
        int n27 = n11 & n26;
        string16 = object13;
        object13 = n27 != 0 ? vlSubtitleBean2.MovieKind : string17;
        n27 = 65536;
        int n28 = n11 & n27;
        string17 = object13;
        object13 = n28 != 0 ? vlSubtitleBean2.MovieName : string18;
        n28 = 131072;
        int n29 = n11 & n28;
        string18 = object13;
        object13 = n29 != 0 ? vlSubtitleBean2.MovieNameEng : object;
        n29 = 262144;
        int n30 = n11 & n29;
        object = object13;
        object13 = n30 != 0 ? vlSubtitleBean2.MovieReleaseName : object2;
        n30 = 524288;
        int n31 = n11 & n30;
        object2 = object13;
        object13 = n31 != 0 ? vlSubtitleBean2.MovieTimeMS : object3;
        n31 = 0x100000;
        int n32 = n11 & n31;
        object3 = object13;
        object13 = n32 != 0 ? vlSubtitleBean2.MovieYear : object4;
        n32 = 0x200000;
        int n33 = n11 & n32;
        object4 = object13;
        n25 = n33 != 0 ? vlSubtitleBean2.QueryCached : n8;
        n33 = n11 & 0x400000;
        n8 = n25;
        object13 = n33 != 0 ? vlSubtitleBean2.QueryNumber : object5;
        n33 = n11 & 0x800000;
        object5 = object13;
        object13 = n33 != 0 ? vlSubtitleBean2.QueryParameters : object6;
        n33 = n11 & 0x1000000;
        string13 = string59;
        object6 = object13;
        double d10 = n33 != 0 ? vlSubtitleBean2.Score : d9;
        n33 = n11 & 0x2000000;
        d9 = d10;
        string59 = n33 != 0 ? vlSubtitleBean2.SeriesEpisode : string19;
        n25 = 0x4000000 & n11;
        object13 = n25 != 0 ? vlSubtitleBean2.SeriesIMDBParent : object7;
        n33 = n11 & 0x8000000;
        object7 = object13;
        object13 = n33 != 0 ? vlSubtitleBean2.SeriesSeason : object8;
        n33 = n11 & 0x10000000;
        object8 = object13;
        object13 = n33 != 0 ? vlSubtitleBean2.SubActualCD : object9;
        n33 = n11 & 0x20000000;
        object9 = object13;
        object13 = n33 != 0 ? vlSubtitleBean2.SubAddDate : object10;
        n33 = n11 & 0x40000000;
        object10 = object13;
        object13 = n33 != 0 ? vlSubtitleBean2.SubAuthorComment : object11;
        n33 = -1 << -1;
        String string60 = (n11 &= n33) != 0 ? vlSubtitleBean2.SubAutoTranslation : string20;
        n33 = n12 & 1;
        string20 = string60;
        string60 = n33 != 0 ? vlSubtitleBean2.SubBad : string21;
        n33 = n12 & 2;
        string21 = string60;
        string60 = n33 != 0 ? vlSubtitleBean2.SubComments : string22;
        n33 = n12 & 4;
        string22 = string60;
        string60 = n33 != 0 ? vlSubtitleBean2.SubDownloadLink : string23;
        n33 = n12 & 8;
        string23 = string60;
        string60 = n33 != 0 ? vlSubtitleBean2.SubDownloadsCnt : string24;
        n33 = n12 & 0x10;
        string24 = string60;
        string60 = n33 != 0 ? vlSubtitleBean2.SubEncoding : string25;
        n33 = n12 & 0x20;
        string25 = string60;
        string60 = n33 != 0 ? vlSubtitleBean2.SubFeatured : string26;
        n33 = n12 & 0x40;
        string26 = string60;
        string60 = n33 != 0 ? vlSubtitleBean2.SubFileName : string27;
        string27 = string60;
        n11 = n12 & 0x80;
        string60 = n11 != 0 ? vlSubtitleBean2.SubForeignPartsOnly : string28;
        string28 = string60;
        n11 = n12 & 0x100;
        string60 = n11 != 0 ? vlSubtitleBean2.SubFormat : string29;
        string29 = string60;
        n11 = n12 & 0x200;
        string60 = n11 != 0 ? vlSubtitleBean2.SubFromTrusted : string30;
        string30 = string60;
        n11 = n12 & 0x400;
        string60 = n11 != 0 ? vlSubtitleBean2.SubHD : string31;
        string31 = string60;
        n11 = n12 & 0x800;
        string60 = n11 != 0 ? vlSubtitleBean2.SubHash : string32;
        string32 = string60;
        n11 = n12 & 0x1000;
        string60 = n11 != 0 ? vlSubtitleBean2.SubHearingImpaired : string33;
        string33 = string60;
        n11 = n12 & 0x2000;
        string60 = n11 != 0 ? vlSubtitleBean2.SubLanguageID : string34;
        string34 = string60;
        n11 = n12 & 0x4000;
        string60 = n11 != 0 ? vlSubtitleBean2.SubLastTS : string35;
        n26 = n12 & n26;
        string35 = string60;
        string60 = n26 != 0 ? vlSubtitleBean2.SubRating : string36;
        n26 = n12 & n27;
        string36 = string60;
        string60 = n26 != 0 ? vlSubtitleBean2.SubSize : string37;
        n26 = n12 & n28;
        string37 = string60;
        string60 = n26 != 0 ? vlSubtitleBean2.SubSumCD : string38;
        n26 = n12 & n29;
        string38 = string60;
        string60 = n26 != 0 ? vlSubtitleBean2.SubSumVotes : string39;
        n26 = n12 & n30;
        string39 = string60;
        string60 = n26 != 0 ? vlSubtitleBean2.SubTSGroup : string40;
        n26 = n12 & n31;
        string40 = string60;
        string60 = n26 != 0 ? vlSubtitleBean2.SubTSGroupHash : string41;
        n26 = n12 & n32;
        string41 = string60;
        string60 = n26 != 0 ? vlSubtitleBean2.SubTranslator : string42;
        n26 = n12 & 0x400000;
        string42 = string60;
        string60 = n26 != 0 ? vlSubtitleBean2.SubtitlesLink : string43;
        n26 = n12 & 0x800000;
        string43 = string60;
        string60 = n26 != 0 ? vlSubtitleBean2.UserID : string44;
        n26 = n12 & 0x1000000;
        string44 = string60;
        string60 = n26 != 0 ? vlSubtitleBean2.UserNickName : string45;
        n26 = n12 & 0x2000000;
        string45 = string60;
        string60 = n26 != 0 ? vlSubtitleBean2.UserRank : string46;
        n26 = 0x4000000;
        String string61 = (n12 &= n26) != 0 ? vlSubtitleBean2.ZipDownloadLink : string47;
        string2 = string48;
        string3 = string49;
        string4 = string50;
        string5 = string51;
        string6 = string52;
        string7 = string53;
        string8 = string54;
        string9 = string55;
        string10 = string56;
        string11 = string57;
        string12 = string58;
        string19 = string59;
        object11 = object13;
        string46 = string60;
        string47 = string61;
        return vlSubtitleBean.copy(string48, string49, string50, string51, string52, string53, string54, string55, string56, string57, string58, string13, string14, string15, string16, string17, string18, object, (String)object2, (String)object3, (String)object4, n8, (String)object5, (QueryParameters)object6, d9, string59, (String)object7, (String)object8, (String)object9, (String)object10, (String)object13, string20, string21, string22, string23, string24, string25, string26, string27, string28, string29, string30, string31, string32, string33, string34, string35, string36, string37, string38, string39, string40, string41, string42, string43, string44, string45, string60, string61);
    }

    public final String component1() {
        return this.IDMovie;
    }

    public final String component10() {
        return this.LanguageName;
    }

    public final String component11() {
        return this.MatchedBy;
    }

    public final String component12() {
        return this.MovieByteSize;
    }

    public final String component13() {
        return this.MovieFPS;
    }

    public final String component14() {
        return this.MovieHash;
    }

    public final String component15() {
        return this.MovieImdbRating;
    }

    public final String component16() {
        return this.MovieKind;
    }

    public final String component17() {
        return this.MovieName;
    }

    public final Object component18() {
        return this.MovieNameEng;
    }

    public final String component19() {
        return this.MovieReleaseName;
    }

    public final String component2() {
        return this.IDMovieImdb;
    }

    public final String component20() {
        return this.MovieTimeMS;
    }

    public final String component21() {
        return this.MovieYear;
    }

    public final int component22() {
        return this.QueryCached;
    }

    public final String component23() {
        return this.QueryNumber;
    }

    public final QueryParameters component24() {
        return this.QueryParameters;
    }

    public final double component25() {
        return this.Score;
    }

    public final String component26() {
        return this.SeriesEpisode;
    }

    public final String component27() {
        return this.SeriesIMDBParent;
    }

    public final String component28() {
        return this.SeriesSeason;
    }

    public final String component29() {
        return this.SubActualCD;
    }

    public final String component3() {
        return this.IDSubMovieFile;
    }

    public final String component30() {
        return this.SubAddDate;
    }

    public final String component31() {
        return this.SubAuthorComment;
    }

    public final String component32() {
        return this.SubAutoTranslation;
    }

    public final String component33() {
        return this.SubBad;
    }

    public final String component34() {
        return this.SubComments;
    }

    public final String component35() {
        return this.SubDownloadLink;
    }

    public final String component36() {
        return this.SubDownloadsCnt;
    }

    public final String component37() {
        return this.SubEncoding;
    }

    public final String component38() {
        return this.SubFeatured;
    }

    public final String component39() {
        return this.SubFileName;
    }

    public final String component4() {
        return this.IDSubtitle;
    }

    public final String component40() {
        return this.SubForeignPartsOnly;
    }

    public final String component41() {
        return this.SubFormat;
    }

    public final String component42() {
        return this.SubFromTrusted;
    }

    public final String component43() {
        return this.SubHD;
    }

    public final String component44() {
        return this.SubHash;
    }

    public final String component45() {
        return this.SubHearingImpaired;
    }

    public final String component46() {
        return this.SubLanguageID;
    }

    public final String component47() {
        return this.SubLastTS;
    }

    public final String component48() {
        return this.SubRating;
    }

    public final String component49() {
        return this.SubSize;
    }

    public final String component5() {
        return this.IDSubtitleFile;
    }

    public final String component50() {
        return this.SubSumCD;
    }

    public final String component51() {
        return this.SubSumVotes;
    }

    public final String component52() {
        return this.SubTSGroup;
    }

    public final String component53() {
        return this.SubTSGroupHash;
    }

    public final String component54() {
        return this.SubTranslator;
    }

    public final String component55() {
        return this.SubtitlesLink;
    }

    public final String component56() {
        return this.UserID;
    }

    public final String component57() {
        return this.UserNickName;
    }

    public final String component58() {
        return this.UserRank;
    }

    public final String component59() {
        return this.ZipDownloadLink;
    }

    public final String component6() {
        return this.ISO639;
    }

    public final String component7() {
        return this.InfoFormat;
    }

    public final String component8() {
        return this.InfoOther;
    }

    public final String component9() {
        return this.InfoReleaseGroup;
    }

    public final VlSubtitleBean copy(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, String string16, String string17, String string18, Object object, String string19, String string20, String string21, int n8, String string22, QueryParameters queryParameters, double d9, String string23, String string24, String string25, String string26, String string27, String string28, String string29, String string30, String string31, String string32, String string33, String string34, String string35, String string36, String string37, String string38, String string39, String string40, String string41, String string42, String string43, String string44, String string45, String string46, String string47, String string48, String string49, String string50, String string51, String string52, String string53, String string54, String string55, String string56) {
        Intrinsics.h(string2, "IDMovie");
        Intrinsics.h(string3, "IDMovieImdb");
        Intrinsics.h(string4, "IDSubMovieFile");
        Intrinsics.h(string5, "IDSubtitle");
        Intrinsics.h(string6, "IDSubtitleFile");
        Intrinsics.h(string7, "ISO639");
        Intrinsics.h(string8, "InfoFormat");
        Intrinsics.h(string9, "InfoOther");
        Intrinsics.h(string10, "InfoReleaseGroup");
        Intrinsics.h(string11, "LanguageName");
        Intrinsics.h(string12, "MatchedBy");
        Intrinsics.h(string13, "MovieByteSize");
        Intrinsics.h(string14, "MovieFPS");
        Intrinsics.h(string15, "MovieHash");
        Intrinsics.h(string16, "MovieImdbRating");
        Intrinsics.h(string17, "MovieKind");
        Intrinsics.h(string18, "MovieName");
        Intrinsics.h(object, "MovieNameEng");
        Intrinsics.h(string19, "MovieReleaseName");
        Intrinsics.h(string20, "MovieTimeMS");
        Intrinsics.h(string21, "MovieYear");
        Intrinsics.h(string22, "QueryNumber");
        Intrinsics.h(queryParameters, "QueryParameters");
        Intrinsics.h(string23, "SeriesEpisode");
        Intrinsics.h(string24, "SeriesIMDBParent");
        Intrinsics.h(string25, "SeriesSeason");
        Intrinsics.h(string26, "SubActualCD");
        Intrinsics.h(string27, "SubAddDate");
        Intrinsics.h(string28, "SubAuthorComment");
        Intrinsics.h(string29, "SubAutoTranslation");
        Intrinsics.h(string30, "SubBad");
        Intrinsics.h(string31, "SubComments");
        Intrinsics.h(string32, "SubDownloadLink");
        Intrinsics.h(string33, "SubDownloadsCnt");
        Intrinsics.h(string34, "SubEncoding");
        Intrinsics.h(string35, "SubFeatured");
        Intrinsics.h(string36, "SubFileName");
        Intrinsics.h(string37, "SubForeignPartsOnly");
        Intrinsics.h(string38, "SubFormat");
        Intrinsics.h(string39, "SubFromTrusted");
        Intrinsics.h(string40, "SubHD");
        Intrinsics.h(string41, "SubHash");
        Intrinsics.h(string42, "SubHearingImpaired");
        Intrinsics.h(string43, "SubLanguageID");
        Intrinsics.h(string44, "SubLastTS");
        Intrinsics.h(string45, "SubRating");
        Intrinsics.h(string46, "SubSize");
        Intrinsics.h(string47, "SubSumCD");
        Intrinsics.h(string48, "SubSumVotes");
        Intrinsics.h(string49, "SubTSGroup");
        Intrinsics.h(string50, "SubTSGroupHash");
        Intrinsics.h(string51, "SubTranslator");
        Intrinsics.h(string52, "SubtitlesLink");
        Intrinsics.h(string53, "UserID");
        Intrinsics.h(string54, "UserNickName");
        Intrinsics.h(string55, "UserRank");
        Intrinsics.h(string56, "ZipDownloadLink");
        VlSubtitleBean vlSubtitleBean = new VlSubtitleBean(string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, object, string19, string20, string21, n8, string22, queryParameters, d9, string23, string24, string25, string26, string27, string28, string29, string30, string31, string32, string33, string34, string35, string36, string37, string38, string39, string40, string41, string42, string43, string44, string45, string46, string47, string48, string49, string50, string51, string52, string53, string54, string55, string56);
        return vlSubtitleBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof VlSubtitleBean;
        if (n8 == 0) {
            return false;
        }
        object = (VlSubtitleBean)object;
        Object object2 = this.IDMovie;
        Object object3 = ((VlSubtitleBean)object).IDMovie;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.IDMovieImdb;
        object3 = ((VlSubtitleBean)object).IDMovieImdb;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.IDSubMovieFile;
        object3 = ((VlSubtitleBean)object).IDSubMovieFile;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.IDSubtitle;
        object3 = ((VlSubtitleBean)object).IDSubtitle;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.IDSubtitleFile;
        object3 = ((VlSubtitleBean)object).IDSubtitleFile;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.ISO639;
        object3 = ((VlSubtitleBean)object).ISO639;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.InfoFormat;
        object3 = ((VlSubtitleBean)object).InfoFormat;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.InfoOther;
        object3 = ((VlSubtitleBean)object).InfoOther;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.InfoReleaseGroup;
        object3 = ((VlSubtitleBean)object).InfoReleaseGroup;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.LanguageName;
        object3 = ((VlSubtitleBean)object).LanguageName;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.MatchedBy;
        object3 = ((VlSubtitleBean)object).MatchedBy;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.MovieByteSize;
        object3 = ((VlSubtitleBean)object).MovieByteSize;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.MovieFPS;
        object3 = ((VlSubtitleBean)object).MovieFPS;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.MovieHash;
        object3 = ((VlSubtitleBean)object).MovieHash;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.MovieImdbRating;
        object3 = ((VlSubtitleBean)object).MovieImdbRating;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.MovieKind;
        object3 = ((VlSubtitleBean)object).MovieKind;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.MovieName;
        object3 = ((VlSubtitleBean)object).MovieName;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.MovieNameEng;
        object3 = ((VlSubtitleBean)object).MovieNameEng;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.MovieReleaseName;
        object3 = ((VlSubtitleBean)object).MovieReleaseName;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.MovieTimeMS;
        object3 = ((VlSubtitleBean)object).MovieTimeMS;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.MovieYear;
        object3 = ((VlSubtitleBean)object).MovieYear;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.QueryCached;
        int n9 = ((VlSubtitleBean)object).QueryCached;
        if (n8 != n9) {
            return false;
        }
        object2 = this.QueryNumber;
        object3 = ((VlSubtitleBean)object).QueryNumber;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.QueryParameters;
        object3 = ((VlSubtitleBean)object).QueryParameters;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        double d9 = this.Score;
        double d10 = ((VlSubtitleBean)object).Score;
        n8 = Double.compare(d9, d10);
        if (n8 != 0) {
            return false;
        }
        object2 = this.SeriesEpisode;
        object3 = ((VlSubtitleBean)object).SeriesEpisode;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SeriesIMDBParent;
        object3 = ((VlSubtitleBean)object).SeriesIMDBParent;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SeriesSeason;
        object3 = ((VlSubtitleBean)object).SeriesSeason;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubActualCD;
        object3 = ((VlSubtitleBean)object).SubActualCD;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubAddDate;
        object3 = ((VlSubtitleBean)object).SubAddDate;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubAuthorComment;
        object3 = ((VlSubtitleBean)object).SubAuthorComment;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubAutoTranslation;
        object3 = ((VlSubtitleBean)object).SubAutoTranslation;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubBad;
        object3 = ((VlSubtitleBean)object).SubBad;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubComments;
        object3 = ((VlSubtitleBean)object).SubComments;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubDownloadLink;
        object3 = ((VlSubtitleBean)object).SubDownloadLink;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubDownloadsCnt;
        object3 = ((VlSubtitleBean)object).SubDownloadsCnt;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubEncoding;
        object3 = ((VlSubtitleBean)object).SubEncoding;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubFeatured;
        object3 = ((VlSubtitleBean)object).SubFeatured;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubFileName;
        object3 = ((VlSubtitleBean)object).SubFileName;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubForeignPartsOnly;
        object3 = ((VlSubtitleBean)object).SubForeignPartsOnly;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubFormat;
        object3 = ((VlSubtitleBean)object).SubFormat;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubFromTrusted;
        object3 = ((VlSubtitleBean)object).SubFromTrusted;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubHD;
        object3 = ((VlSubtitleBean)object).SubHD;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubHash;
        object3 = ((VlSubtitleBean)object).SubHash;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubHearingImpaired;
        object3 = ((VlSubtitleBean)object).SubHearingImpaired;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubLanguageID;
        object3 = ((VlSubtitleBean)object).SubLanguageID;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubLastTS;
        object3 = ((VlSubtitleBean)object).SubLastTS;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubRating;
        object3 = ((VlSubtitleBean)object).SubRating;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubSize;
        object3 = ((VlSubtitleBean)object).SubSize;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubSumCD;
        object3 = ((VlSubtitleBean)object).SubSumCD;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubSumVotes;
        object3 = ((VlSubtitleBean)object).SubSumVotes;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubTSGroup;
        object3 = ((VlSubtitleBean)object).SubTSGroup;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubTSGroupHash;
        object3 = ((VlSubtitleBean)object).SubTSGroupHash;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubTranslator;
        object3 = ((VlSubtitleBean)object).SubTranslator;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.SubtitlesLink;
        object3 = ((VlSubtitleBean)object).SubtitlesLink;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.UserID;
        object3 = ((VlSubtitleBean)object).UserID;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.UserNickName;
        object3 = ((VlSubtitleBean)object).UserNickName;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.UserRank;
        object3 = ((VlSubtitleBean)object).UserRank;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.ZipDownloadLink;
        object = ((VlSubtitleBean)object).ZipDownloadLink;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getIDMovie() {
        return this.IDMovie;
    }

    public final String getIDMovieImdb() {
        return this.IDMovieImdb;
    }

    public final String getIDSubMovieFile() {
        return this.IDSubMovieFile;
    }

    public final String getIDSubtitle() {
        return this.IDSubtitle;
    }

    public final String getIDSubtitleFile() {
        return this.IDSubtitleFile;
    }

    public final String getISO639() {
        return this.ISO639;
    }

    public final String getInfoFormat() {
        return this.InfoFormat;
    }

    public final String getInfoOther() {
        return this.InfoOther;
    }

    public final String getInfoReleaseGroup() {
        return this.InfoReleaseGroup;
    }

    public final String getLanguageName() {
        return this.LanguageName;
    }

    public final String getMatchedBy() {
        return this.MatchedBy;
    }

    public final String getMovieByteSize() {
        return this.MovieByteSize;
    }

    public final String getMovieFPS() {
        return this.MovieFPS;
    }

    public final String getMovieHash() {
        return this.MovieHash;
    }

    public final String getMovieImdbRating() {
        return this.MovieImdbRating;
    }

    public final String getMovieKind() {
        return this.MovieKind;
    }

    public final String getMovieName() {
        return this.MovieName;
    }

    public final Object getMovieNameEng() {
        return this.MovieNameEng;
    }

    public final String getMovieReleaseName() {
        return this.MovieReleaseName;
    }

    public final String getMovieTimeMS() {
        return this.MovieTimeMS;
    }

    public final String getMovieYear() {
        return this.MovieYear;
    }

    public final int getQueryCached() {
        return this.QueryCached;
    }

    public final String getQueryNumber() {
        return this.QueryNumber;
    }

    public final QueryParameters getQueryParameters() {
        return this.QueryParameters;
    }

    public final double getScore() {
        return this.Score;
    }

    public final String getSeriesEpisode() {
        return this.SeriesEpisode;
    }

    public final String getSeriesIMDBParent() {
        return this.SeriesIMDBParent;
    }

    public final String getSeriesSeason() {
        return this.SeriesSeason;
    }

    public final String getSubActualCD() {
        return this.SubActualCD;
    }

    public final String getSubAddDate() {
        return this.SubAddDate;
    }

    public final String getSubAuthorComment() {
        return this.SubAuthorComment;
    }

    public final String getSubAutoTranslation() {
        return this.SubAutoTranslation;
    }

    public final String getSubBad() {
        return this.SubBad;
    }

    public final String getSubComments() {
        return this.SubComments;
    }

    public final String getSubDownloadLink() {
        return this.SubDownloadLink;
    }

    public final String getSubDownloadsCnt() {
        return this.SubDownloadsCnt;
    }

    public final String getSubEncoding() {
        return this.SubEncoding;
    }

    public final String getSubFeatured() {
        return this.SubFeatured;
    }

    public final String getSubFileName() {
        return this.SubFileName;
    }

    public final String getSubForeignPartsOnly() {
        return this.SubForeignPartsOnly;
    }

    public final String getSubFormat() {
        return this.SubFormat;
    }

    public final String getSubFromTrusted() {
        return this.SubFromTrusted;
    }

    public final String getSubHD() {
        return this.SubHD;
    }

    public final String getSubHash() {
        return this.SubHash;
    }

    public final String getSubHearingImpaired() {
        return this.SubHearingImpaired;
    }

    public final String getSubLanguageID() {
        return this.SubLanguageID;
    }

    public final String getSubLastTS() {
        return this.SubLastTS;
    }

    public final String getSubRating() {
        return this.SubRating;
    }

    public final String getSubSize() {
        return this.SubSize;
    }

    public final String getSubSumCD() {
        return this.SubSumCD;
    }

    public final String getSubSumVotes() {
        return this.SubSumVotes;
    }

    public final String getSubTSGroup() {
        return this.SubTSGroup;
    }

    public final String getSubTSGroupHash() {
        return this.SubTSGroupHash;
    }

    public final String getSubTranslator() {
        return this.SubTranslator;
    }

    public final String getSubtitlesLink() {
        return this.SubtitlesLink;
    }

    public final String getUserID() {
        return this.UserID;
    }

    public final String getUserNickName() {
        return this.UserNickName;
    }

    public final String getUserRank() {
        return this.UserRank;
    }

    public final String getZipDownloadLink() {
        return this.ZipDownloadLink;
    }

    public int hashCode() {
        int n8 = this.IDMovie.hashCode() * 31;
        int n9 = this.IDMovieImdb.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.IDSubMovieFile.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.IDSubtitle.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.IDSubtitleFile.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.ISO639.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.InfoFormat.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.InfoOther.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.InfoReleaseGroup.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.LanguageName.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.MatchedBy.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.MovieByteSize.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.MovieFPS.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.MovieHash.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.MovieImdbRating.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.MovieKind.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.MovieName.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.MovieNameEng.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.MovieReleaseName.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.MovieTimeMS.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.MovieYear.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.QueryCached;
        n8 = (n8 + n9) * 31;
        n9 = this.QueryNumber.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.QueryParameters.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = r.a(this.Score);
        n8 = (n8 + n9) * 31;
        n9 = this.SeriesEpisode.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SeriesIMDBParent.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SeriesSeason.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubActualCD.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubAddDate.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubAuthorComment.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubAutoTranslation.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubBad.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubComments.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubDownloadLink.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubDownloadsCnt.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubEncoding.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubFeatured.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubFileName.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubForeignPartsOnly.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubFormat.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubFromTrusted.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubHD.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubHash.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubHearingImpaired.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubLanguageID.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubLastTS.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubRating.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubSize.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubSumCD.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubSumVotes.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubTSGroup.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubTSGroupHash.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubTranslator.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.SubtitlesLink.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.UserID.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.UserNickName.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.UserRank.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.ZipDownloadLink.hashCode();
        return n8 + n9;
    }

    public String toString() {
        Object object = this;
        Object object2 = this.IDMovie;
        String string2 = this.IDMovieImdb;
        String string3 = this.IDSubMovieFile;
        String string4 = this.IDSubtitle;
        String string5 = this.IDSubtitleFile;
        String string6 = this.ISO639;
        String string7 = this.InfoFormat;
        String string8 = this.InfoOther;
        String string9 = this.InfoReleaseGroup;
        String string10 = this.LanguageName;
        String string11 = this.MatchedBy;
        String string12 = this.MovieByteSize;
        String string13 = this.MovieFPS;
        String string14 = this.MovieHash;
        String string15 = this.MovieImdbRating;
        String string16 = this.MovieKind;
        String string17 = this.MovieName;
        Object object3 = this.MovieNameEng;
        String string18 = this.MovieReleaseName;
        String string19 = this.MovieTimeMS;
        String string20 = this.MovieYear;
        int n8 = this.QueryCached;
        String string21 = this.QueryNumber;
        Object object4 = this.QueryParameters;
        String string22 = string14;
        QueryParameters queryParameters = object4;
        double d9 = this.Score;
        string14 = this.SeriesEpisode;
        String string23 = this.SeriesIMDBParent;
        String string24 = this.SeriesSeason;
        String string25 = this.SubActualCD;
        String string26 = this.SubAddDate;
        String string27 = this.SubAuthorComment;
        String string28 = this.SubAutoTranslation;
        String string29 = this.SubBad;
        String string30 = this.SubComments;
        String string31 = this.SubDownloadLink;
        String string32 = this.SubDownloadsCnt;
        String string33 = this.SubEncoding;
        String string34 = this.SubFeatured;
        String string35 = this.SubFileName;
        String string36 = this.SubForeignPartsOnly;
        String string37 = this.SubFormat;
        String string38 = this.SubFromTrusted;
        String string39 = this.SubHD;
        String string40 = this.SubHash;
        String string41 = this.SubHearingImpaired;
        String string42 = this.SubLanguageID;
        String string43 = this.SubLastTS;
        String string44 = this.SubRating;
        String string45 = this.SubSize;
        String string46 = this.SubSumCD;
        String string47 = this.SubSumVotes;
        String string48 = this.SubTSGroup;
        String string49 = this.SubTSGroupHash;
        String string50 = this.SubTranslator;
        String string51 = this.SubtitlesLink;
        String string52 = this.UserID;
        String string53 = this.UserNickName;
        String string54 = this.UserRank;
        object4 = this.ZipDownloadLink;
        object = new StringBuilder();
        ((StringBuilder)object).append("VlSubtitleBean(IDMovie=");
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(", IDMovieImdb=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", IDSubMovieFile=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", IDSubtitle=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", IDSubtitleFile=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", ISO639=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", InfoFormat=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", InfoOther=");
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", InfoReleaseGroup=");
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", LanguageName=");
        ((StringBuilder)object).append(string10);
        ((StringBuilder)object).append(", MatchedBy=");
        ((StringBuilder)object).append(string11);
        ((StringBuilder)object).append(", MovieByteSize=");
        ((StringBuilder)object).append(string12);
        ((StringBuilder)object).append(", MovieFPS=");
        ((StringBuilder)object).append(string13);
        ((StringBuilder)object).append(", MovieHash=");
        object2 = string22;
        ((StringBuilder)object).append(string22);
        ((StringBuilder)object).append(", MovieImdbRating=");
        object2 = string15;
        ((StringBuilder)object).append(string15);
        ((StringBuilder)object).append(", MovieKind=");
        object2 = string16;
        ((StringBuilder)object).append(string16);
        ((StringBuilder)object).append(", MovieName=");
        object2 = string17;
        ((StringBuilder)object).append(string17);
        ((StringBuilder)object).append(", MovieNameEng=");
        object2 = object3;
        ((StringBuilder)object).append(object3);
        ((StringBuilder)object).append(", MovieReleaseName=");
        object2 = string18;
        ((StringBuilder)object).append(string18);
        ((StringBuilder)object).append(", MovieTimeMS=");
        object2 = string19;
        ((StringBuilder)object).append(string19);
        ((StringBuilder)object).append(", MovieYear=");
        object2 = string20;
        ((StringBuilder)object).append(string20);
        ((StringBuilder)object).append(", QueryCached=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", QueryNumber=");
        object2 = string21;
        ((StringBuilder)object).append(string21);
        ((StringBuilder)object).append(", QueryParameters=");
        object2 = queryParameters;
        ((StringBuilder)object).append(queryParameters);
        ((StringBuilder)object).append(", Score=");
        ((StringBuilder)object).append(d9);
        ((StringBuilder)object).append(", SeriesEpisode=");
        ((StringBuilder)object).append(string14);
        ((StringBuilder)object).append(", SeriesIMDBParent=");
        object2 = string23;
        ((StringBuilder)object).append(string23);
        ((StringBuilder)object).append(", SeriesSeason=");
        object2 = string24;
        ((StringBuilder)object).append(string24);
        ((StringBuilder)object).append(", SubActualCD=");
        object2 = string25;
        ((StringBuilder)object).append(string25);
        ((StringBuilder)object).append(", SubAddDate=");
        object2 = string26;
        ((StringBuilder)object).append(string26);
        ((StringBuilder)object).append(", SubAuthorComment=");
        object2 = string27;
        ((StringBuilder)object).append(string27);
        ((StringBuilder)object).append(", SubAutoTranslation=");
        object2 = string28;
        ((StringBuilder)object).append(string28);
        ((StringBuilder)object).append(", SubBad=");
        object2 = string29;
        ((StringBuilder)object).append(string29);
        ((StringBuilder)object).append(", SubComments=");
        object2 = string30;
        ((StringBuilder)object).append(string30);
        ((StringBuilder)object).append(", SubDownloadLink=");
        object2 = string31;
        ((StringBuilder)object).append(string31);
        ((StringBuilder)object).append(", SubDownloadsCnt=");
        object2 = string32;
        ((StringBuilder)object).append(string32);
        ((StringBuilder)object).append(", SubEncoding=");
        object2 = string33;
        ((StringBuilder)object).append(string33);
        ((StringBuilder)object).append(", SubFeatured=");
        object2 = string34;
        ((StringBuilder)object).append(string34);
        ((StringBuilder)object).append(", SubFileName=");
        object2 = string35;
        ((StringBuilder)object).append(string35);
        ((StringBuilder)object).append(", SubForeignPartsOnly=");
        object2 = string36;
        ((StringBuilder)object).append(string36);
        ((StringBuilder)object).append(", SubFormat=");
        object2 = string37;
        ((StringBuilder)object).append(string37);
        ((StringBuilder)object).append(", SubFromTrusted=");
        object2 = string38;
        ((StringBuilder)object).append(string38);
        ((StringBuilder)object).append(", SubHD=");
        object2 = string39;
        ((StringBuilder)object).append(string39);
        ((StringBuilder)object).append(", SubHash=");
        object2 = string40;
        ((StringBuilder)object).append(string40);
        ((StringBuilder)object).append(", SubHearingImpaired=");
        object2 = string41;
        ((StringBuilder)object).append(string41);
        ((StringBuilder)object).append(", SubLanguageID=");
        object2 = string42;
        ((StringBuilder)object).append(string42);
        ((StringBuilder)object).append(", SubLastTS=");
        object2 = string43;
        ((StringBuilder)object).append(string43);
        ((StringBuilder)object).append(", SubRating=");
        object2 = string44;
        ((StringBuilder)object).append(string44);
        ((StringBuilder)object).append(", SubSize=");
        object2 = string45;
        ((StringBuilder)object).append(string45);
        ((StringBuilder)object).append(", SubSumCD=");
        object2 = string46;
        ((StringBuilder)object).append(string46);
        ((StringBuilder)object).append(", SubSumVotes=");
        object2 = string47;
        ((StringBuilder)object).append(string47);
        ((StringBuilder)object).append(", SubTSGroup=");
        object2 = string48;
        ((StringBuilder)object).append(string48);
        ((StringBuilder)object).append(", SubTSGroupHash=");
        object2 = string49;
        ((StringBuilder)object).append(string49);
        ((StringBuilder)object).append(", SubTranslator=");
        object2 = string50;
        ((StringBuilder)object).append(string50);
        ((StringBuilder)object).append(", SubtitlesLink=");
        object2 = string51;
        ((StringBuilder)object).append(string51);
        ((StringBuilder)object).append(", UserID=");
        object2 = string52;
        ((StringBuilder)object).append(string52);
        ((StringBuilder)object).append(", UserNickName=");
        object2 = string53;
        ((StringBuilder)object).append(string53);
        ((StringBuilder)object).append(", UserRank=");
        object2 = string54;
        ((StringBuilder)object).append(string54);
        ((StringBuilder)object).append(", ZipDownloadLink=");
        object2 = object4;
        ((StringBuilder)object).append((String)object4);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }

    public final SubtitleItem toSubtitleBean() {
        SubtitleItem subtitleItem;
        int n8;
        long l8;
        String string2 = this.IDSubtitle;
        String string3 = this.ISO639;
        String string4 = this.LanguageName;
        String string5 = this.SubFileName;
        String string6 = this.SubDownloadLink;
        long l9 = 0L;
        Object object = this.SubSize;
        try {
            l8 = Long.parseLong((String)object);
        }
        catch (Exception exception) {
            l8 = l9;
        }
        Number number = l8;
        Long l10 = l9;
        object = this.SeriesSeason;
        try {
            n8 = Integer.parseInt((String)object);
        }
        catch (Exception exception) {
            object = this.QueryParameters.getSeason();
            n8 = Integer.parseInt((String)object);
        }
        Integer n9 = n8;
        object = this.SeriesEpisode;
        try {
            n8 = Integer.parseInt((String)object);
        }
        catch (Exception exception) {
            object = this.QueryParameters.getEpisode();
            n8 = Integer.parseInt((String)object);
        }
        Integer n10 = n8;
        Integer n11 = 0;
        Integer n12 = 4;
        object = subtitleItem;
        Long l11 = number;
        number = n9;
        n9 = n10;
        n10 = n11;
        n11 = n12;
        subtitleItem = new SubtitleItem(string2, string3, string4, string5, string6, l11, l10, (Integer)number, n9, n10, n12);
        return subtitleItem;
    }
}

