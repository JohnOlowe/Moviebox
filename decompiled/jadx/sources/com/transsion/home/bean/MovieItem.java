package com.transsion.home.bean;

import com.google.gson.annotations.SerializedName;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.PreVideoAddress;
import com.transsion.moviedetailapi.bean.Staff;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bk\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001Bã\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'¢\u0006\u0004\b(\u0010)J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010y\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u00109J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010}\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u00109J\u0011\u0010~\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003J\u000b\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u00109J\u0012\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0010HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010TJ\u0011\u0010\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u00109J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u00109J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0018\u0010\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010!HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010#HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010%HÆ\u0003J\f\u0010\u0001\u001a\u0004\u0018\u00010'HÆ\u0003Jì\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00102\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'HÆ\u0001¢\u0006\u0003\u0010\u0001J\u0016\u0010\u0001\u001a\u00020\u00192\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0001\u001a\u00020\nHÖ\u0001J\n\u0010\u0001\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010+\"\u0004\b5\u0010-R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010+\"\u0004\b7\u0010-R\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010+\"\u0004\b>\u0010-R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010+\"\u0004\b@\u0010-R \u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010+\"\u0004\bB\u0010-R\"\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\bC\u00109\"\u0004\bD\u0010;R&\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR \u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010/\"\u0004\bJ\u00101R \u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010+\"\u0004\bL\u0010-R\"\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\bM\u00109\"\u0004\bN\u0010;R&\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010F\"\u0004\bP\u0010HR \u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010+\"\u0004\bR\u0010-R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010W\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\bX\u00109\"\u0004\bY\u0010;R \u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010+\"\u0004\b[\u0010-R\"\u0010\u001c\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\b\\\u00109\"\u0004\b]\u0010;R \u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010+\"\u0004\b_\u0010-R \u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010+\"\u0004\ba\u0010-R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010+\"\u0004\bc\u0010-R(\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010!X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR \u0010$\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001c\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010q\"\u0004\br\u0010s¨\u0006\u0001"}, d2 = {"Lcom/transsion/home/bean/MovieItem;", "Ljava/io/Serializable;", "countryName", "", "cover", "Lcom/transsion/moviedetailapi/bean/Cover;", "description", "duration", "genre", "haveSeenCount", "", "imdbRatingValue", "language", "myScoreDate", "myScoreValue", "preVideoAddress", "", "Lcom/transsion/moviedetailapi/bean/PreVideoAddress;", "preVideoCover", "releaseDate", "seenStatus", "staffList", "Lcom/transsion/moviedetailapi/bean/Staff;", "subjectId", "hasResource", "", "subjectType", "title", "wantToSeeCount", "ops", "corner", "channelId", "selectItems", "", "nonAdDelegate", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "playUrl", "Lcom/transsion/moviedetailapi/bean/PlayUrl;", "vipInfo", "Lcom/transsion/baselib/db/download/VipInfo;", "<init>", "(Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;Lcom/transsion/moviedetailapi/bean/PlayUrl;Lcom/transsion/baselib/db/download/VipInfo;)V", "getCountryName", "()Ljava/lang/String;", "setCountryName", "(Ljava/lang/String;)V", "getCover", "()Lcom/transsion/moviedetailapi/bean/Cover;", "setCover", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "getDescription", "setDescription", "getDuration", "setDuration", "getGenre", "setGenre", "getHaveSeenCount", "()Ljava/lang/Integer;", "setHaveSeenCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getImdbRatingValue", "setImdbRatingValue", "getLanguage", "setLanguage", "getMyScoreDate", "setMyScoreDate", "getMyScoreValue", "setMyScoreValue", "getPreVideoAddress", "()Ljava/util/List;", "setPreVideoAddress", "(Ljava/util/List;)V", "getPreVideoCover", "setPreVideoCover", "getReleaseDate", "setReleaseDate", "getSeenStatus", "setSeenStatus", "getStaffList", "setStaffList", "getSubjectId", "setSubjectId", "getHasResource", "()Ljava/lang/Boolean;", "setHasResource", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSubjectType", "setSubjectType", "getTitle", "setTitle", "getWantToSeeCount", "setWantToSeeCount", "getOps", "setOps", "getCorner", "setCorner", "getChannelId", "setChannelId", "getSelectItems", "()Ljava/util/Map;", "setSelectItems", "(Ljava/util/Map;)V", "getNonAdDelegate", "()Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "setNonAdDelegate", "(Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "getPlayUrl", "()Lcom/transsion/moviedetailapi/bean/PlayUrl;", "setPlayUrl", "(Lcom/transsion/moviedetailapi/bean/PlayUrl;)V", "getVipInfo", "()Lcom/transsion/baselib/db/download/VipInfo;", "setVipInfo", "(Lcom/transsion/baselib/db/download/VipInfo;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "(Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;Lcom/transsion/moviedetailapi/bean/PlayUrl;Lcom/transsion/baselib/db/download/VipInfo;)Lcom/transsion/home/bean/MovieItem;", "equals", "other", "", "hashCode", "toString", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MovieItem implements Serializable {
    public static final int $stable = 8;
    private transient String channelId;
    @SerializedName("corner")
    private String corner;
    @SerializedName("countryName")
    private String countryName;
    @SerializedName("cover")
    private Cover cover;
    @SerializedName("description")
    private String description;
    @SerializedName("duration")
    private String duration;
    @SerializedName("genre")
    private String genre;
    @SerializedName("hasResource")
    private Boolean hasResource;
    @SerializedName("haveSeenCount")
    private Integer haveSeenCount;
    @SerializedName("imdbRatingValue")
    private String imdbRatingValue;
    @SerializedName("language")
    private String language;
    @SerializedName("myScoreDate")
    private String myScoreDate;
    @SerializedName("myScoreValue")
    private Integer myScoreValue;
    private transient BiddingNativeManager nonAdDelegate;
    @SerializedName("ops")
    private String ops;
    @SerializedName("playUrl")
    private PlayUrl playUrl;
    @SerializedName("preVideoAddress")
    private List<PreVideoAddress> preVideoAddress;
    @SerializedName("preVideoCover")
    private Cover preVideoCover;
    @SerializedName("releaseDate")
    private String releaseDate;
    @SerializedName("seenStatus")
    private Integer seenStatus;
    private transient Map<String, String> selectItems;
    @SerializedName("staffList")
    private List<? extends Staff> staffList;
    @SerializedName("subjectId")
    private String subjectId;
    @SerializedName("subjectType")
    private Integer subjectType;
    @SerializedName("title")
    private String title;
    private VipInfo vipInfo;
    @SerializedName("wantToSeeCount")
    private Integer wantToSeeCount;

    public MovieItem() {
        this((String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Cover) null, (String) null, (Integer) null, (List) null, (String) null, (Boolean) null, (Integer) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Map) null, (BiddingNativeManager) null, (PlayUrl) null, (VipInfo) null, 134217727, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MovieItem copy$default(MovieItem movieItem, String str, Cover cover2, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, Integer num2, List list, Cover cover3, String str8, Integer num3, List list2, String str9, Boolean bool, Integer num4, String str10, Integer num5, String str11, String str12, String str13, Map map, BiddingNativeManager biddingNativeManager, PlayUrl playUrl2, VipInfo vipInfo2, int i11, Object obj) {
        MovieItem movieItem2 = movieItem;
        int i12 = i11;
        return movieItem.copy((i12 & 1) != 0 ? movieItem2.countryName : str, (i12 & 2) != 0 ? movieItem2.cover : cover2, (i12 & 4) != 0 ? movieItem2.description : str2, (i12 & 8) != 0 ? movieItem2.duration : str3, (i12 & 16) != 0 ? movieItem2.genre : str4, (i12 & 32) != 0 ? movieItem2.haveSeenCount : num, (i12 & 64) != 0 ? movieItem2.imdbRatingValue : str5, (i12 & 128) != 0 ? movieItem2.language : str6, (i12 & 256) != 0 ? movieItem2.myScoreDate : str7, (i12 & 512) != 0 ? movieItem2.myScoreValue : num2, (i12 & 1024) != 0 ? movieItem2.preVideoAddress : list, (i12 & 2048) != 0 ? movieItem2.preVideoCover : cover3, (i12 & 4096) != 0 ? movieItem2.releaseDate : str8, (i12 & 8192) != 0 ? movieItem2.seenStatus : num3, (i12 & 16384) != 0 ? movieItem2.staffList : list2, (i12 & 32768) != 0 ? movieItem2.subjectId : str9, (i12 & 65536) != 0 ? movieItem2.hasResource : bool, (i12 & 131072) != 0 ? movieItem2.subjectType : num4, (i12 & 262144) != 0 ? movieItem2.title : str10, (i12 & 524288) != 0 ? movieItem2.wantToSeeCount : num5, (i12 & 1048576) != 0 ? movieItem2.ops : str11, (i12 & 2097152) != 0 ? movieItem2.corner : str12, (i12 & 4194304) != 0 ? movieItem2.channelId : str13, (i12 & 8388608) != 0 ? movieItem2.selectItems : map, (i12 & 16777216) != 0 ? movieItem2.nonAdDelegate : biddingNativeManager, (i12 & ASTNode.PCTX_STORED) != 0 ? movieItem2.playUrl : playUrl2, (i12 & 67108864) != 0 ? movieItem2.vipInfo : vipInfo2);
    }

    public final String component1() {
        return this.countryName;
    }

    public final Integer component10() {
        return this.myScoreValue;
    }

    public final List<PreVideoAddress> component11() {
        return this.preVideoAddress;
    }

    public final Cover component12() {
        return this.preVideoCover;
    }

    public final String component13() {
        return this.releaseDate;
    }

    public final Integer component14() {
        return this.seenStatus;
    }

    public final List<Staff> component15() {
        return this.staffList;
    }

    public final String component16() {
        return this.subjectId;
    }

    public final Boolean component17() {
        return this.hasResource;
    }

    public final Integer component18() {
        return this.subjectType;
    }

    public final String component19() {
        return this.title;
    }

    public final Cover component2() {
        return this.cover;
    }

    public final Integer component20() {
        return this.wantToSeeCount;
    }

    public final String component21() {
        return this.ops;
    }

    public final String component22() {
        return this.corner;
    }

    public final String component23() {
        return this.channelId;
    }

    public final Map<String, String> component24() {
        return this.selectItems;
    }

    public final BiddingNativeManager component25() {
        return this.nonAdDelegate;
    }

    public final PlayUrl component26() {
        return this.playUrl;
    }

    public final VipInfo component27() {
        return this.vipInfo;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.duration;
    }

    public final String component5() {
        return this.genre;
    }

    public final Integer component6() {
        return this.haveSeenCount;
    }

    public final String component7() {
        return this.imdbRatingValue;
    }

    public final String component8() {
        return this.language;
    }

    public final String component9() {
        return this.myScoreDate;
    }

    public final MovieItem copy(String str, Cover cover2, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, Integer num2, List<PreVideoAddress> list, Cover cover3, String str8, Integer num3, List<? extends Staff> list2, String str9, Boolean bool, Integer num4, String str10, Integer num5, String str11, String str12, String str13, Map<String, String> map, BiddingNativeManager biddingNativeManager, PlayUrl playUrl2, VipInfo vipInfo2) {
        return new MovieItem(str, cover2, str2, str3, str4, num, str5, str6, str7, num2, list, cover3, str8, num3, list2, str9, bool, num4, str10, num5, str11, str12, str13, map, biddingNativeManager, playUrl2, vipInfo2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MovieItem)) {
            return false;
        }
        MovieItem movieItem = (MovieItem) obj;
        if (Intrinsics.c(this.countryName, movieItem.countryName) && Intrinsics.c(this.cover, movieItem.cover) && Intrinsics.c(this.description, movieItem.description) && Intrinsics.c(this.duration, movieItem.duration) && Intrinsics.c(this.genre, movieItem.genre) && Intrinsics.c(this.haveSeenCount, movieItem.haveSeenCount) && Intrinsics.c(this.imdbRatingValue, movieItem.imdbRatingValue) && Intrinsics.c(this.language, movieItem.language) && Intrinsics.c(this.myScoreDate, movieItem.myScoreDate) && Intrinsics.c(this.myScoreValue, movieItem.myScoreValue) && Intrinsics.c(this.preVideoAddress, movieItem.preVideoAddress) && Intrinsics.c(this.preVideoCover, movieItem.preVideoCover) && Intrinsics.c(this.releaseDate, movieItem.releaseDate) && Intrinsics.c(this.seenStatus, movieItem.seenStatus) && Intrinsics.c(this.staffList, movieItem.staffList) && Intrinsics.c(this.subjectId, movieItem.subjectId) && Intrinsics.c(this.hasResource, movieItem.hasResource) && Intrinsics.c(this.subjectType, movieItem.subjectType) && Intrinsics.c(this.title, movieItem.title) && Intrinsics.c(this.wantToSeeCount, movieItem.wantToSeeCount) && Intrinsics.c(this.ops, movieItem.ops) && Intrinsics.c(this.corner, movieItem.corner) && Intrinsics.c(this.channelId, movieItem.channelId) && Intrinsics.c(this.selectItems, movieItem.selectItems) && Intrinsics.c(this.nonAdDelegate, movieItem.nonAdDelegate) && Intrinsics.c(this.playUrl, movieItem.playUrl) && Intrinsics.c(this.vipInfo, movieItem.vipInfo)) {
            return true;
        }
        return false;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getCorner() {
        return this.corner;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final Boolean getHasResource() {
        return this.hasResource;
    }

    public final Integer getHaveSeenCount() {
        return this.haveSeenCount;
    }

    public final String getImdbRatingValue() {
        return this.imdbRatingValue;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getMyScoreDate() {
        return this.myScoreDate;
    }

    public final Integer getMyScoreValue() {
        return this.myScoreValue;
    }

    public final BiddingNativeManager getNonAdDelegate() {
        return this.nonAdDelegate;
    }

    public final String getOps() {
        return this.ops;
    }

    public final PlayUrl getPlayUrl() {
        return this.playUrl;
    }

    public final List<PreVideoAddress> getPreVideoAddress() {
        return this.preVideoAddress;
    }

    public final Cover getPreVideoCover() {
        return this.preVideoCover;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final Integer getSeenStatus() {
        return this.seenStatus;
    }

    public final Map<String, String> getSelectItems() {
        return this.selectItems;
    }

    public final List<Staff> getStaffList() {
        return this.staffList;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final Integer getSubjectType() {
        return this.subjectType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final VipInfo getVipInfo() {
        return this.vipInfo;
    }

    public final Integer getWantToSeeCount() {
        return this.wantToSeeCount;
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
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        String str = this.countryName;
        int i37 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i38 = i11 * 31;
        Cover cover2 = this.cover;
        if (cover2 == null) {
            i12 = 0;
        } else {
            i12 = cover2.hashCode();
        }
        int i39 = (i38 + i12) * 31;
        String str2 = this.description;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i40 = (i39 + i13) * 31;
        String str3 = this.duration;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i41 = (i40 + i14) * 31;
        String str4 = this.genre;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i42 = (i41 + i15) * 31;
        Integer num = this.haveSeenCount;
        if (num == null) {
            i16 = 0;
        } else {
            i16 = num.hashCode();
        }
        int i43 = (i42 + i16) * 31;
        String str5 = this.imdbRatingValue;
        if (str5 == null) {
            i17 = 0;
        } else {
            i17 = str5.hashCode();
        }
        int i44 = (i43 + i17) * 31;
        String str6 = this.language;
        if (str6 == null) {
            i18 = 0;
        } else {
            i18 = str6.hashCode();
        }
        int i45 = (i44 + i18) * 31;
        String str7 = this.myScoreDate;
        if (str7 == null) {
            i19 = 0;
        } else {
            i19 = str7.hashCode();
        }
        int i46 = (i45 + i19) * 31;
        Integer num2 = this.myScoreValue;
        if (num2 == null) {
            i20 = 0;
        } else {
            i20 = num2.hashCode();
        }
        int i47 = (i46 + i20) * 31;
        List<PreVideoAddress> list = this.preVideoAddress;
        if (list == null) {
            i21 = 0;
        } else {
            i21 = list.hashCode();
        }
        int i48 = (i47 + i21) * 31;
        Cover cover3 = this.preVideoCover;
        if (cover3 == null) {
            i22 = 0;
        } else {
            i22 = cover3.hashCode();
        }
        int i49 = (i48 + i22) * 31;
        String str8 = this.releaseDate;
        if (str8 == null) {
            i23 = 0;
        } else {
            i23 = str8.hashCode();
        }
        int i50 = (i49 + i23) * 31;
        Integer num3 = this.seenStatus;
        if (num3 == null) {
            i24 = 0;
        } else {
            i24 = num3.hashCode();
        }
        int i51 = (i50 + i24) * 31;
        List<? extends Staff> list2 = this.staffList;
        if (list2 == null) {
            i25 = 0;
        } else {
            i25 = list2.hashCode();
        }
        int i52 = (i51 + i25) * 31;
        String str9 = this.subjectId;
        if (str9 == null) {
            i26 = 0;
        } else {
            i26 = str9.hashCode();
        }
        int i53 = (i52 + i26) * 31;
        Boolean bool = this.hasResource;
        if (bool == null) {
            i27 = 0;
        } else {
            i27 = bool.hashCode();
        }
        int i54 = (i53 + i27) * 31;
        Integer num4 = this.subjectType;
        if (num4 == null) {
            i28 = 0;
        } else {
            i28 = num4.hashCode();
        }
        int i55 = (i54 + i28) * 31;
        String str10 = this.title;
        if (str10 == null) {
            i29 = 0;
        } else {
            i29 = str10.hashCode();
        }
        int i56 = (i55 + i29) * 31;
        Integer num5 = this.wantToSeeCount;
        if (num5 == null) {
            i30 = 0;
        } else {
            i30 = num5.hashCode();
        }
        int i57 = (i56 + i30) * 31;
        String str11 = this.ops;
        if (str11 == null) {
            i31 = 0;
        } else {
            i31 = str11.hashCode();
        }
        int i58 = (i57 + i31) * 31;
        String str12 = this.corner;
        if (str12 == null) {
            i32 = 0;
        } else {
            i32 = str12.hashCode();
        }
        int i59 = (i58 + i32) * 31;
        String str13 = this.channelId;
        if (str13 == null) {
            i33 = 0;
        } else {
            i33 = str13.hashCode();
        }
        int i60 = (i59 + i33) * 31;
        Map<String, String> map = this.selectItems;
        if (map == null) {
            i34 = 0;
        } else {
            i34 = map.hashCode();
        }
        int i61 = (i60 + i34) * 31;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        if (biddingNativeManager == null) {
            i35 = 0;
        } else {
            i35 = biddingNativeManager.hashCode();
        }
        int i62 = (i61 + i35) * 31;
        PlayUrl playUrl2 = this.playUrl;
        if (playUrl2 == null) {
            i36 = 0;
        } else {
            i36 = playUrl2.hashCode();
        }
        int i63 = (i62 + i36) * 31;
        VipInfo vipInfo2 = this.vipInfo;
        if (vipInfo2 != null) {
            i37 = vipInfo2.hashCode();
        }
        return i63 + i37;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setCorner(String str) {
        this.corner = str;
    }

    public final void setCountryName(String str) {
        this.countryName = str;
    }

    public final void setCover(Cover cover2) {
        this.cover = cover2;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDuration(String str) {
        this.duration = str;
    }

    public final void setGenre(String str) {
        this.genre = str;
    }

    public final void setHasResource(Boolean bool) {
        this.hasResource = bool;
    }

    public final void setHaveSeenCount(Integer num) {
        this.haveSeenCount = num;
    }

    public final void setImdbRatingValue(String str) {
        this.imdbRatingValue = str;
    }

    public final void setLanguage(String str) {
        this.language = str;
    }

    public final void setMyScoreDate(String str) {
        this.myScoreDate = str;
    }

    public final void setMyScoreValue(Integer num) {
        this.myScoreValue = num;
    }

    public final void setNonAdDelegate(BiddingNativeManager biddingNativeManager) {
        this.nonAdDelegate = biddingNativeManager;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPlayUrl(PlayUrl playUrl2) {
        this.playUrl = playUrl2;
    }

    public final void setPreVideoAddress(List<PreVideoAddress> list) {
        this.preVideoAddress = list;
    }

    public final void setPreVideoCover(Cover cover2) {
        this.preVideoCover = cover2;
    }

    public final void setReleaseDate(String str) {
        this.releaseDate = str;
    }

    public final void setSeenStatus(Integer num) {
        this.seenStatus = num;
    }

    public final void setSelectItems(Map<String, String> map) {
        this.selectItems = map;
    }

    public final void setStaffList(List<? extends Staff> list) {
        this.staffList = list;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public final void setSubjectType(Integer num) {
        this.subjectType = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVipInfo(VipInfo vipInfo2) {
        this.vipInfo = vipInfo2;
    }

    public final void setWantToSeeCount(Integer num) {
        this.wantToSeeCount = num;
    }

    public String toString() {
        String str = this.countryName;
        Cover cover2 = this.cover;
        String str2 = this.description;
        String str3 = this.duration;
        String str4 = this.genre;
        Integer num = this.haveSeenCount;
        String str5 = this.imdbRatingValue;
        String str6 = this.language;
        String str7 = this.myScoreDate;
        Integer num2 = this.myScoreValue;
        List<PreVideoAddress> list = this.preVideoAddress;
        Cover cover3 = this.preVideoCover;
        String str8 = this.releaseDate;
        Integer num3 = this.seenStatus;
        List<? extends Staff> list2 = this.staffList;
        String str9 = this.subjectId;
        Boolean bool = this.hasResource;
        Integer num4 = this.subjectType;
        String str10 = this.title;
        Integer num5 = this.wantToSeeCount;
        String str11 = this.ops;
        String str12 = this.corner;
        String str13 = this.channelId;
        Map<String, String> map = this.selectItems;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        PlayUrl playUrl2 = this.playUrl;
        VipInfo vipInfo2 = this.vipInfo;
        return "MovieItem(countryName=" + str + ", cover=" + cover2 + ", description=" + str2 + ", duration=" + str3 + ", genre=" + str4 + ", haveSeenCount=" + num + ", imdbRatingValue=" + str5 + ", language=" + str6 + ", myScoreDate=" + str7 + ", myScoreValue=" + num2 + ", preVideoAddress=" + list + ", preVideoCover=" + cover3 + ", releaseDate=" + str8 + ", seenStatus=" + num3 + ", staffList=" + list2 + ", subjectId=" + str9 + ", hasResource=" + bool + ", subjectType=" + num4 + ", title=" + str10 + ", wantToSeeCount=" + num5 + ", ops=" + str11 + ", corner=" + str12 + ", channelId=" + str13 + ", selectItems=" + map + ", nonAdDelegate=" + biddingNativeManager + ", playUrl=" + playUrl2 + ", vipInfo=" + vipInfo2 + ")";
    }

    public MovieItem(String str, Cover cover2, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, Integer num2, List<PreVideoAddress> list, Cover cover3, String str8, Integer num3, List<? extends Staff> list2, String str9, Boolean bool, Integer num4, String str10, Integer num5, String str11, String str12, String str13, Map<String, String> map, BiddingNativeManager biddingNativeManager, PlayUrl playUrl2, VipInfo vipInfo2) {
        this.countryName = str;
        this.cover = cover2;
        this.description = str2;
        this.duration = str3;
        this.genre = str4;
        this.haveSeenCount = num;
        this.imdbRatingValue = str5;
        this.language = str6;
        this.myScoreDate = str7;
        this.myScoreValue = num2;
        this.preVideoAddress = list;
        this.preVideoCover = cover3;
        this.releaseDate = str8;
        this.seenStatus = num3;
        this.staffList = list2;
        this.subjectId = str9;
        this.hasResource = bool;
        this.subjectType = num4;
        this.title = str10;
        this.wantToSeeCount = num5;
        this.ops = str11;
        this.corner = str12;
        this.channelId = str13;
        this.selectItems = map;
        this.nonAdDelegate = biddingNativeManager;
        this.playUrl = playUrl2;
        this.vipInfo = vipInfo2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MovieItem(java.lang.String r29, com.transsion.moviedetailapi.bean.Cover r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.Integer r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.Integer r38, java.util.List r39, com.transsion.moviedetailapi.bean.Cover r40, java.lang.String r41, java.lang.Integer r42, java.util.List r43, java.lang.String r44, java.lang.Boolean r45, java.lang.Integer r46, java.lang.String r47, java.lang.Integer r48, java.lang.String r49, java.lang.String r50, java.lang.String r51, java.util.Map r52, com.transsion.ad.bidding.nativead.BiddingNativeManager r53, com.transsion.moviedetailapi.bean.PlayUrl r54, com.transsion.baselib.db.download.VipInfo r55, int r56, kotlin.jvm.internal.DefaultConstructorMarker r57) {
        /*
            r28 = this;
            r0 = r56
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r29
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r30
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r31
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r32
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r33
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r34
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r35
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r36
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r37
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r38
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r39
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r40
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r41
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r42
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r43
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0084
            r16 = 0
            goto L_0x0086
        L_0x0084:
            r16 = r44
        L_0x0086:
            r17 = 65536(0x10000, float:9.1835E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x008f
            r17 = 0
            goto L_0x0091
        L_0x008f:
            r17 = r45
        L_0x0091:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009a
            r18 = 0
            goto L_0x009c
        L_0x009a:
            r18 = r46
        L_0x009c:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00a5
            r19 = 0
            goto L_0x00a7
        L_0x00a5:
            r19 = r47
        L_0x00a7:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00b0
            r20 = 0
            goto L_0x00b2
        L_0x00b0:
            r20 = r48
        L_0x00b2:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00bb
            r21 = 0
            goto L_0x00bd
        L_0x00bb:
            r21 = r49
        L_0x00bd:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00c6
            r22 = 0
            goto L_0x00c8
        L_0x00c6:
            r22 = r50
        L_0x00c8:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00d1
            r23 = 0
            goto L_0x00d3
        L_0x00d1:
            r23 = r51
        L_0x00d3:
            r24 = 8388608(0x800000, float:1.1754944E-38)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00dc
            r24 = 0
            goto L_0x00de
        L_0x00dc:
            r24 = r52
        L_0x00de:
            r25 = 16777216(0x1000000, float:2.3509887E-38)
            r25 = r0 & r25
            if (r25 == 0) goto L_0x00e7
            r25 = 0
            goto L_0x00e9
        L_0x00e7:
            r25 = r53
        L_0x00e9:
            r26 = 33554432(0x2000000, float:9.403955E-38)
            r26 = r0 & r26
            if (r26 == 0) goto L_0x00f2
            r26 = 0
            goto L_0x00f4
        L_0x00f2:
            r26 = r54
        L_0x00f4:
            r27 = 67108864(0x4000000, float:1.5046328E-36)
            r0 = r0 & r27
            if (r0 == 0) goto L_0x00fc
            r0 = 0
            goto L_0x00fe
        L_0x00fc:
            r0 = r55
        L_0x00fe:
            r29 = r28
            r30 = r1
            r31 = r3
            r32 = r4
            r33 = r5
            r34 = r6
            r35 = r7
            r36 = r8
            r37 = r9
            r38 = r10
            r39 = r11
            r40 = r12
            r41 = r13
            r42 = r14
            r43 = r15
            r44 = r2
            r45 = r16
            r46 = r17
            r47 = r18
            r48 = r19
            r49 = r20
            r50 = r21
            r51 = r22
            r52 = r23
            r53 = r24
            r54 = r25
            r55 = r26
            r56 = r0
            r29.<init>(r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.bean.MovieItem.<init>(java.lang.String, com.transsion.moviedetailapi.bean.Cover, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.util.List, com.transsion.moviedetailapi.bean.Cover, java.lang.String, java.lang.Integer, java.util.List, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.util.Map, com.transsion.ad.bidding.nativead.BiddingNativeManager, com.transsion.moviedetailapi.bean.PlayUrl, com.transsion.baselib.db.download.VipInfo, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
