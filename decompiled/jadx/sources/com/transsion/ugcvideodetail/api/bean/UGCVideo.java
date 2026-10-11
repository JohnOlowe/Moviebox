package com.transsion.ugcvideodetail.api.bean;

import ak.l;
import android.content.Context;
import androidx.annotation.Keep;
import com.transsion.baseui.R$plurals;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.UGCPageStyle;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lj.i1;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0001\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bi\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002Bñ\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\b\u0002\u0010$\u001a\u00020\"\u0012\b\b\u0002\u0010&\u001a\u00020%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010'¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020%¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b0\u00101J\u0011\u00102\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b2\u00101J\u0011\u00103\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b3\u00101J\u0011\u00104\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b4\u00101J\u0011\u00105\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b5\u00101J\u0011\u00106\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b6\u00107J\u0011\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b9\u0010:J\u0011\u0010;\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b;\u00101J\u0011\u0010<\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b<\u00101J\u0011\u0010=\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b=\u00101J\u000f\u0010>\u001a\u00020\"H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020%H\u0016¢\u0006\u0004\b@\u0010/J\u0017\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u00020%H\u0016¢\u0006\u0004\bC\u0010DJ\u0015\u0010G\u001a\u00020\u00032\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010I\u001a\u0004\bJ\u00101\"\u0004\bK\u0010LR$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010I\u001a\u0004\bM\u00101\"\u0004\bN\u0010LR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010I\u001a\u0004\bO\u00101\"\u0004\bP\u0010LR*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010V\u001a\u0004\b[\u0010X\"\u0004\b\\\u0010ZR$\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010I\u001a\u0004\b]\u00101\"\u0004\b^\u0010LR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010_\u001a\u0004\b`\u00107\"\u0004\ba\u0010bR$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010I\u001a\u0004\bc\u00101\"\u0004\bd\u0010LR$\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010I\u001a\u0004\be\u00101\"\u0004\bf\u0010LR$\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010_\u001a\u0004\bg\u00107\"\u0004\bh\u0010bR$\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010I\u001a\u0004\bi\u00101\"\u0004\bj\u0010LR$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR$\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010I\u001a\u0004\bz\u00101\"\u0004\b{\u0010LR$\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010I\u001a\u0004\b|\u00101\"\u0004\b}\u0010LR*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010Q\u001a\u0004\b~\u0010S\"\u0004\b\u0010UR)\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b\u001e\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R&\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001f\u0010I\u001a\u0005\b\u0001\u00101\"\u0005\b\u0001\u0010LR&\u0010 \u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b \u0010I\u001a\u0005\b\u0001\u00101\"\u0005\b\u0001\u0010LR,\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b!\u0010Q\u001a\u0005\b\u0001\u0010S\"\u0005\b\u0001\u0010UR)\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b#\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R&\u0010$\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b$\u0010\u0001\u001a\u0005\b\u0001\u0010?\"\u0006\b\u0001\u0010\u0001R%\u0010&\u001a\u00020%8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b&\u0010\u0001\u001a\u0005\b\u0001\u0010/\"\u0005\b\u0001\u0010DR)\u0010(\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b(\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R)\u0010)\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b)\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R)\u0010*\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b*\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R)\u0010+\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b+\u0010\u0001\u001a\u0006\b \u0001\u0010\u0001\"\u0006\b¡\u0001\u0010\u0001R'\u0010¢\u0001\u001a\u00020%8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\b¢\u0001\u0010\u0001\u001a\u0005\b¢\u0001\u0010/\"\u0005\b£\u0001\u0010DR(\u0010¤\u0001\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\b¤\u0001\u0010\u0001\u001a\u0005\b¥\u0001\u0010?\"\u0006\b¦\u0001\u0010\u0001R\u0013\u0010§\u0001\u001a\u00020%8F¢\u0006\u0007\u001a\u0005\b§\u0001\u0010/R\u001b\u0010©\u0001\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078F¢\u0006\u0007\u001a\u0005\b¨\u0001\u0010SR\u0013\u0010ª\u0001\u001a\u00020%8F¢\u0006\u0007\u001a\u0005\bª\u0001\u0010/R\u0013\u0010«\u0001\u001a\u00020%8F¢\u0006\u0007\u001a\u0005\b«\u0001\u0010/R\u0013\u0010¬\u0001\u001a\u00020%8F¢\u0006\u0007\u001a\u0005\b¬\u0001\u0010/R\u0013\u0010­\u0001\u001a\u00020%8F¢\u0006\u0007\u001a\u0005\b­\u0001\u0010/¨\u0006®\u0001"}, d2 = {"Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "Ljava/io/Serializable;", "Llj/i1;", "", "ugcVideoId", "title", "description", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;", "hashTags", "Lcom/transsion/moviedetailapi/bean/Cover;", "cover", "coverVertical", "corner", "", "duration", "watchNum", "releaseDate", "publishTime", "category", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCreator;", "creator", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoInteractiveInfo;", "interactiveInfo", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoBelongToCollection;", "belongToCollection", "ops", "subjectId", "country", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDescImage;", "descImage", "epTitle", "videoStyle", "searchWord", "", "downloadStyle", "restrictKid", "", "builtIn", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCategory;", "cateLev1", "cateLev2", "cateLev3", "cateLev4", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Cover;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCreator;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoInteractiveInfo;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoBelongToCollection;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDescImage;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;IZLcom/transsion/ugcvideodetail/api/bean/UGCVideoCategory;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCategory;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCategory;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCategory;)V", "isFamilyModeIntercept", "()Z", "videoCoverUrl", "()Ljava/lang/String;", "videoThumbnail", "videoTitle", "videoEpTitle", "videoCorner", "videoDuration", "()Ljava/lang/Long;", "", "videoResourceId", "()Ljava/lang/Void;", "videoUGCId", "videoUGCType", "videoUGCWatchNum", "videoUGCPosition", "()I", "isVideoPlaying", "isPlaying", "", "setVideoIsPlaying", "(Z)V", "Landroid/content/Context;", "context", "getTimeOrCount", "(Landroid/content/Context;)Ljava/lang/String;", "Ljava/lang/String;", "getUgcVideoId", "setUgcVideoId", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getDescription", "setDescription", "Ljava/util/List;", "getHashTags", "()Ljava/util/List;", "setHashTags", "(Ljava/util/List;)V", "Lcom/transsion/moviedetailapi/bean/Cover;", "getCover", "()Lcom/transsion/moviedetailapi/bean/Cover;", "setCover", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "getCoverVertical", "setCoverVertical", "getCorner", "setCorner", "Ljava/lang/Long;", "getDuration", "setDuration", "(Ljava/lang/Long;)V", "getWatchNum", "setWatchNum", "getReleaseDate", "setReleaseDate", "getPublishTime", "setPublishTime", "getCategory", "setCategory", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCreator;", "getCreator", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCreator;", "setCreator", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCreator;)V", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoInteractiveInfo;", "getInteractiveInfo", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideoInteractiveInfo;", "setInteractiveInfo", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoInteractiveInfo;)V", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoBelongToCollection;", "getBelongToCollection", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideoBelongToCollection;", "setBelongToCollection", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoBelongToCollection;)V", "getOps", "setOps", "getSubjectId", "setSubjectId", "getCountry", "setCountry", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDescImage;", "getDescImage", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDescImage;", "setDescImage", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDescImage;)V", "getEpTitle", "setEpTitle", "getVideoStyle", "setVideoStyle", "getSearchWord", "setSearchWord", "Ljava/lang/Integer;", "getDownloadStyle", "()Ljava/lang/Integer;", "setDownloadStyle", "(Ljava/lang/Integer;)V", "I", "getRestrictKid", "setRestrictKid", "(I)V", "Z", "getBuiltIn", "setBuiltIn", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCategory;", "getCateLev1", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCategory;", "setCateLev1", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCategory;)V", "getCateLev2", "setCateLev2", "getCateLev3", "setCateLev3", "getCateLev4", "setCateLev4", "isSelected", "setSelected", "playListPosition", "getPlayListPosition", "setPlayListPosition", "isVerticalImmStyle", "getFilteredHashTags", "filteredHashTags", "isShortTv", "isEducation", "isTV", "isCollection", "UGCVideoDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
@Keep
/* compiled from: source */
public class UGCVideo implements Serializable, i1 {
    private UGCVideoBelongToCollection belongToCollection;
    private transient boolean builtIn;
    private UGCVideoCategory cateLev1;
    private UGCVideoCategory cateLev2;
    private UGCVideoCategory cateLev3;
    private UGCVideoCategory cateLev4;
    private String category;
    private String corner;
    private List<String> country;
    private Cover cover;
    private Cover coverVertical;
    private UGCVideoCreator creator;
    private UGCVideoDescImage descImage;
    private String description;
    private Integer downloadStyle;
    private Long duration;
    private String epTitle;
    private List<UGCVideoHashTag> hashTags;
    private UGCVideoInteractiveInfo interactiveInfo;
    private transient boolean isSelected;
    private String ops;
    private transient int playListPosition;
    private Long publishTime;
    private String releaseDate;
    private int restrictKid;
    private List<String> searchWord;
    private String subjectId;
    private String title;
    private String ugcVideoId;
    private String videoStyle;
    private String watchNum;

    public UGCVideo() {
        this((String) null, (String) null, (String) null, (List) null, (Cover) null, (Cover) null, (String) null, (Long) null, (String) null, (String) null, (Long) null, (String) null, (UGCVideoCreator) null, (UGCVideoInteractiveInfo) null, (UGCVideoBelongToCollection) null, (String) null, (String) null, (List) null, (UGCVideoDescImage) null, (String) null, (String) null, (List) null, (Integer) null, 0, false, (UGCVideoCategory) null, (UGCVideoCategory) null, (UGCVideoCategory) null, (UGCVideoCategory) null, 536870911, (DefaultConstructorMarker) null);
    }

    public final UGCVideoBelongToCollection getBelongToCollection() {
        return this.belongToCollection;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final UGCVideoCategory getCateLev1() {
        return this.cateLev1;
    }

    public final UGCVideoCategory getCateLev2() {
        return this.cateLev2;
    }

    public final UGCVideoCategory getCateLev3() {
        return this.cateLev3;
    }

    public final UGCVideoCategory getCateLev4() {
        return this.cateLev4;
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

    public final Cover getCoverVertical() {
        return this.coverVertical;
    }

    public final UGCVideoCreator getCreator() {
        return this.creator;
    }

    public final UGCVideoDescImage getDescImage() {
        return this.descImage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getDownloadStyle() {
        return this.downloadStyle;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final String getEpTitle() {
        return this.epTitle;
    }

    public final List<UGCVideoHashTag> getFilteredHashTags() {
        List<UGCVideoHashTag> list = this.hashTags;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            String title2 = ((UGCVideoHashTag) next).getTitle();
            if (!(title2 == null || title2.length() == 0)) {
                arrayList.add(next);
            }
        }
        return CollectionsKt.U0(arrayList);
    }

    public final List<UGCVideoHashTag> getHashTags() {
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

    public final Long getPublishTime() {
        return this.publishTime;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final int getRestrictKid() {
        return this.restrictKid;
    }

    public final List<String> getSearchWord() {
        return this.searchWord;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getTimeOrCount(Context context) {
        Integer num;
        int i11;
        int i12;
        Integer videoNum;
        Integer videoNum2;
        Intrinsics.h(context, "context");
        if (isEducation() || isShortTv() || isTV()) {
            UGCVideoBelongToCollection uGCVideoBelongToCollection = this.belongToCollection;
            if (uGCVideoBelongToCollection == null || (videoNum2 = uGCVideoBelongToCollection.getVideoNum()) == null) {
                i11 = 0;
            } else {
                i11 = videoNum2.intValue();
            }
            if (i11 > 0) {
                UGCVideoBelongToCollection uGCVideoBelongToCollection2 = this.belongToCollection;
                if (uGCVideoBelongToCollection2 == null || (videoNum = uGCVideoBelongToCollection2.getVideoNum()) == null) {
                    i12 = 0;
                } else {
                    i12 = videoNum.intValue();
                }
                String quantityString = context.getResources().getQuantityString(R$plurals.videos_count_text, i12, new Object[]{Integer.valueOf(i12)});
                Intrinsics.e(quantityString);
                return quantityString;
            }
        }
        Long l11 = this.duration;
        if (l11 != null) {
            num = Integer.valueOf((int) l11.longValue());
        } else {
            num = null;
        }
        return TimeUtilKt.a(num);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public final String getVideoStyle() {
        return this.videoStyle;
    }

    public final String getWatchNum() {
        return this.watchNum;
    }

    public final boolean isCollection() {
        String str;
        UGCVideoBelongToCollection uGCVideoBelongToCollection = this.belongToCollection;
        if (uGCVideoBelongToCollection != null) {
            if (uGCVideoBelongToCollection != null) {
                str = uGCVideoBelongToCollection.getCollectionId();
            } else {
                str = null;
            }
            if (str == null || str.length() == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean isEducation() {
        return Intrinsics.c(this.category, UGCVideoType.EDUCATION.getValue());
    }

    public final boolean isFamilyModeIntercept() {
        if (!l.a() || this.restrictKid != 1) {
            return false;
        }
        return true;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final boolean isShortTv() {
        return Intrinsics.c(this.category, UGCVideoType.SHORT_TV.getValue());
    }

    public final boolean isTV() {
        return Intrinsics.c(this.category, UGCVideoType.TV.getValue());
    }

    public final boolean isVerticalImmStyle() {
        return Intrinsics.c(this.videoStyle, UGCPageStyle.UGC_PAGE_STYLE_IMM_VERTICAL_VIDEO.getValue());
    }

    public boolean isVideoPlaying() {
        return this.isSelected;
    }

    public final void setBelongToCollection(UGCVideoBelongToCollection uGCVideoBelongToCollection) {
        this.belongToCollection = uGCVideoBelongToCollection;
    }

    public final void setBuiltIn(boolean z10) {
        this.builtIn = z10;
    }

    public final void setCateLev1(UGCVideoCategory uGCVideoCategory) {
        this.cateLev1 = uGCVideoCategory;
    }

    public final void setCateLev2(UGCVideoCategory uGCVideoCategory) {
        this.cateLev2 = uGCVideoCategory;
    }

    public final void setCateLev3(UGCVideoCategory uGCVideoCategory) {
        this.cateLev3 = uGCVideoCategory;
    }

    public final void setCateLev4(UGCVideoCategory uGCVideoCategory) {
        this.cateLev4 = uGCVideoCategory;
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

    public final void setCoverVertical(Cover cover2) {
        this.coverVertical = cover2;
    }

    public final void setCreator(UGCVideoCreator uGCVideoCreator) {
        this.creator = uGCVideoCreator;
    }

    public final void setDescImage(UGCVideoDescImage uGCVideoDescImage) {
        this.descImage = uGCVideoDescImage;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDownloadStyle(Integer num) {
        this.downloadStyle = num;
    }

    public final void setDuration(Long l11) {
        this.duration = l11;
    }

    public final void setEpTitle(String str) {
        this.epTitle = str;
    }

    public final void setHashTags(List<UGCVideoHashTag> list) {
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

    public final void setPublishTime(Long l11) {
        this.publishTime = l11;
    }

    public final void setReleaseDate(String str) {
        this.releaseDate = str;
    }

    public final void setRestrictKid(int i11) {
        this.restrictKid = i11;
    }

    public final void setSearchWord(List<String> list) {
        this.searchWord = list;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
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

    public final void setVideoStyle(String str) {
        this.videoStyle = str;
    }

    public final void setWatchNum(String str) {
        this.watchNum = str;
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

    public String videoEpTitle() {
        return this.epTitle;
    }

    public Void videoResourceId() {
        return null;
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
        UGCVideoBelongToCollection uGCVideoBelongToCollection = this.belongToCollection;
        if (uGCVideoBelongToCollection == null || (position = uGCVideoBelongToCollection.getPosition()) == null) {
            return this.playListPosition;
        }
        return position.intValue();
    }

    public String videoUGCType() {
        return this.category;
    }

    public String videoUGCWatchNum() {
        return this.watchNum;
    }

    public UGCVideo(String str, String str2, String str3, List<UGCVideoHashTag> list, Cover cover2, Cover cover3, String str4, Long l11, String str5, String str6, Long l12, String str7, UGCVideoCreator uGCVideoCreator, UGCVideoInteractiveInfo uGCVideoInteractiveInfo, UGCVideoBelongToCollection uGCVideoBelongToCollection, String str8, String str9, List<String> list2, UGCVideoDescImage uGCVideoDescImage, String str10, String str11, List<String> list3, Integer num, int i11, boolean z10, UGCVideoCategory uGCVideoCategory, UGCVideoCategory uGCVideoCategory2, UGCVideoCategory uGCVideoCategory3, UGCVideoCategory uGCVideoCategory4) {
        this.ugcVideoId = str;
        this.title = str2;
        this.description = str3;
        this.hashTags = list;
        this.cover = cover2;
        this.coverVertical = cover3;
        this.corner = str4;
        this.duration = l11;
        this.watchNum = str5;
        this.releaseDate = str6;
        this.publishTime = l12;
        this.category = str7;
        this.creator = uGCVideoCreator;
        this.interactiveInfo = uGCVideoInteractiveInfo;
        this.belongToCollection = uGCVideoBelongToCollection;
        this.ops = str8;
        this.subjectId = str9;
        this.country = list2;
        this.descImage = uGCVideoDescImage;
        this.epTitle = str10;
        this.videoStyle = str11;
        this.searchWord = list3;
        this.downloadStyle = num;
        this.restrictKid = i11;
        this.builtIn = z10;
        this.cateLev1 = uGCVideoCategory;
        this.cateLev2 = uGCVideoCategory2;
        this.cateLev3 = uGCVideoCategory3;
        this.cateLev4 = uGCVideoCategory4;
        this.playListPosition = -1;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UGCVideo(java.lang.String r31, java.lang.String r32, java.lang.String r33, java.util.List r34, com.transsion.moviedetailapi.bean.Cover r35, com.transsion.moviedetailapi.bean.Cover r36, java.lang.String r37, java.lang.Long r38, java.lang.String r39, java.lang.String r40, java.lang.Long r41, java.lang.String r42, com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r43, com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo r44, com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r45, java.lang.String r46, java.lang.String r47, java.util.List r48, com.transsion.ugcvideodetail.api.bean.UGCVideoDescImage r49, java.lang.String r50, java.lang.String r51, java.util.List r52, java.lang.Integer r53, int r54, boolean r55, com.transsion.ugcvideodetail.api.bean.UGCVideoCategory r56, com.transsion.ugcvideodetail.api.bean.UGCVideoCategory r57, com.transsion.ugcvideodetail.api.bean.UGCVideoCategory r58, com.transsion.ugcvideodetail.api.bean.UGCVideoCategory r59, int r60, kotlin.jvm.internal.DefaultConstructorMarker r61) {
        /*
            r30 = this;
            r0 = r60
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r31
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r32
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r33
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r34
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r35
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r36
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r37
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.8E-43)
            r10 = 0
            if (r9 == 0) goto L_0x0045
            java.lang.Long r9 = java.lang.Long.valueOf(r10)
            goto L_0x0047
        L_0x0045:
            r9 = r38
        L_0x0047:
            r12 = r0 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L_0x004d
            r12 = 0
            goto L_0x004f
        L_0x004d:
            r12 = r39
        L_0x004f:
            r13 = r0 & 512(0x200, float:7.17E-43)
            if (r13 == 0) goto L_0x0055
            r13 = 0
            goto L_0x0057
        L_0x0055:
            r13 = r40
        L_0x0057:
            r14 = r0 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L_0x0060
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            goto L_0x0062
        L_0x0060:
            r10 = r41
        L_0x0062:
            r11 = r0 & 2048(0x800, float:2.87E-42)
            if (r11 == 0) goto L_0x0068
            r11 = 0
            goto L_0x006a
        L_0x0068:
            r11 = r42
        L_0x006a:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0070
            r14 = 0
            goto L_0x0072
        L_0x0070:
            r14 = r43
        L_0x0072:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L_0x0078
            r15 = 0
            goto L_0x007a
        L_0x0078:
            r15 = r44
        L_0x007a:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0080
            r2 = 0
            goto L_0x0082
        L_0x0080:
            r2 = r45
        L_0x0082:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x008c
            r16 = 0
            goto L_0x008e
        L_0x008c:
            r16 = r46
        L_0x008e:
            r17 = 65536(0x10000, float:9.1835E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x0097
            r17 = 0
            goto L_0x0099
        L_0x0097:
            r17 = r47
        L_0x0099:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x00a2
            r18 = 0
            goto L_0x00a4
        L_0x00a2:
            r18 = r48
        L_0x00a4:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00ad
            r19 = 0
            goto L_0x00af
        L_0x00ad:
            r19 = r49
        L_0x00af:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00b8
            r20 = 0
            goto L_0x00ba
        L_0x00b8:
            r20 = r50
        L_0x00ba:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00c3
            r21 = 0
            goto L_0x00c5
        L_0x00c3:
            r21 = r51
        L_0x00c5:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00ce
            r22 = 0
            goto L_0x00d0
        L_0x00ce:
            r22 = r52
        L_0x00d0:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00d9
            r23 = 0
            goto L_0x00db
        L_0x00d9:
            r23 = r53
        L_0x00db:
            r24 = 8388608(0x800000, float:1.1754944E-38)
            r24 = r0 & r24
            r25 = 0
            if (r24 == 0) goto L_0x00e6
            r24 = r25
            goto L_0x00e8
        L_0x00e6:
            r24 = r54
        L_0x00e8:
            r26 = 16777216(0x1000000, float:2.3509887E-38)
            r26 = r0 & r26
            if (r26 == 0) goto L_0x00ef
            goto L_0x00f1
        L_0x00ef:
            r25 = r55
        L_0x00f1:
            r26 = 33554432(0x2000000, float:9.403955E-38)
            r26 = r0 & r26
            if (r26 == 0) goto L_0x00fa
            r26 = 0
            goto L_0x00fc
        L_0x00fa:
            r26 = r56
        L_0x00fc:
            r27 = 67108864(0x4000000, float:1.5046328E-36)
            r27 = r0 & r27
            if (r27 == 0) goto L_0x0105
            r27 = 0
            goto L_0x0107
        L_0x0105:
            r27 = r57
        L_0x0107:
            r28 = 134217728(0x8000000, float:3.85186E-34)
            r28 = r0 & r28
            if (r28 == 0) goto L_0x0110
            r28 = 0
            goto L_0x0112
        L_0x0110:
            r28 = r58
        L_0x0112:
            r29 = 268435456(0x10000000, float:2.524355E-29)
            r0 = r0 & r29
            if (r0 == 0) goto L_0x011a
            r0 = 0
            goto L_0x011c
        L_0x011a:
            r0 = r59
        L_0x011c:
            r31 = r30
            r32 = r1
            r33 = r3
            r34 = r4
            r35 = r5
            r36 = r6
            r37 = r7
            r38 = r8
            r39 = r9
            r40 = r12
            r41 = r13
            r42 = r10
            r43 = r11
            r44 = r14
            r45 = r15
            r46 = r2
            r47 = r16
            r48 = r17
            r49 = r18
            r50 = r19
            r51 = r20
            r52 = r21
            r53 = r22
            r54 = r23
            r55 = r24
            r56 = r25
            r57 = r26
            r58 = r27
            r59 = r28
            r60 = r0
            r31.<init>(r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.api.bean.UGCVideo.<init>(java.lang.String, java.lang.String, java.lang.String, java.util.List, com.transsion.moviedetailapi.bean.Cover, com.transsion.moviedetailapi.bean.Cover, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, com.transsion.ugcvideodetail.api.bean.UGCVideoCreator, com.transsion.ugcvideodetail.api.bean.UGCVideoInteractiveInfo, com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection, java.lang.String, java.lang.String, java.util.List, com.transsion.ugcvideodetail.api.bean.UGCVideoDescImage, java.lang.String, java.lang.String, java.util.List, java.lang.Integer, int, boolean, com.transsion.ugcvideodetail.api.bean.UGCVideoCategory, com.transsion.ugcvideodetail.api.bean.UGCVideoCategory, com.transsion.ugcvideodetail.api.bean.UGCVideoCategory, com.transsion.ugcvideodetail.api.bean.UGCVideoCategory, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
