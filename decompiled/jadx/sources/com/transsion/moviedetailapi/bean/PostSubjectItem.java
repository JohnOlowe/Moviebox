package com.transsion.moviedetailapi.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000u\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0003\b\u0001\b\b\u0018\u0000 É\u00012\u00020\u0001:\u0002Ê\u0001B\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0007\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010$\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%\u0012\b\b\u0002\u0010(\u001a\u00020\u0007\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\b\b\u0002\u0010+\u001a\u00020\u0007\u0012\b\b\u0002\u0010,\u001a\u00020\u0007\u0012\b\b\u0002\u0010-\u001a\u00020\u0007\u0012\b\b\u0002\u0010.\u001a\u00020\u0007\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00022\b\b\u0002\u00109\u001a\u00020\u0007¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010<\u001a\u00020\u0007¢\u0006\u0004\b=\u0010>J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010@J\u0012\u0010A\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bA\u0010@J\u0012\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bF\u0010EJ\u0012\u0010G\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\bG\u0010HJ\u0012\u0010I\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\bI\u0010JJ\u0012\u0010K\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bK\u0010@J\u0012\u0010L\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0012\u0010N\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\bN\u0010OJ\u0012\u0010P\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\bP\u0010QJ\u0012\u0010R\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\bR\u0010OJ\u0012\u0010S\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bS\u0010@J\u0012\u0010T\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bT\u0010@J\u0012\u0010U\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\bU\u0010VJ\u0012\u0010W\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bW\u0010@J\u0012\u0010X\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bX\u0010@J\u0012\u0010Y\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\bY\u0010OJ\u0012\u0010Z\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bZ\u0010@J\u0010\u0010[\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b[\u0010\\J\u0012\u0010]\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\b]\u0010^J\u0012\u0010_\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\b_\u0010^J\u0012\u0010`\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b`\u0010@J\u0012\u0010a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\ba\u0010@J\u0010\u0010b\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bb\u0010\\J\u0018\u0010c\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%HÆ\u0003¢\u0006\u0004\bc\u0010dJ\u0010\u0010e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\be\u0010\\J\u0012\u0010f\u001a\u0004\u0018\u00010)HÆ\u0003¢\u0006\u0004\bf\u0010gJ\u0010\u0010h\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bh\u0010\\J\u0010\u0010i\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bi\u0010\\J\u0010\u0010j\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bj\u0010\\J\u0010\u0010k\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bk\u0010\\J\u0012\u0010l\u001a\u0004\u0018\u00010/HÆ\u0003¢\u0006\u0004\bl\u0010mJ\u0003\u0010n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010$\u001a\u00020\u00072\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%2\b\b\u0002\u0010(\u001a\u00020\u00072\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010+\u001a\u00020\u00072\b\b\u0002\u0010,\u001a\u00020\u00072\b\b\u0002\u0010-\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020\u00072\n\b\u0002\u00100\u001a\u0004\u0018\u00010/HÆ\u0001¢\u0006\u0004\bn\u0010oJ\u0010\u0010p\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bp\u0010@R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010q\u001a\u0004\br\u0010@\"\u0004\bs\u0010tR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010q\u001a\u0004\bu\u0010@\"\u0004\bv\u0010tR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010w\u001a\u0004\bx\u0010C\"\u0004\by\u0010zR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010{\u001a\u0004\b|\u0010E\"\u0004\b}\u0010~R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010{\u001a\u0004\b\t\u0010E\"\u0004\b\u0010~R(\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u000b\u0010\u0001\u001a\u0005\b\u0001\u0010H\"\u0006\b\u0001\u0010\u0001R(\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\r\u0010\u0001\u001a\u0005\b\u0001\u0010J\"\u0006\b\u0001\u0010\u0001R&\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u000e\u0010q\u001a\u0005\b\u0001\u0010@\"\u0005\b\u0001\u0010tR(\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0010\u0010\u0001\u001a\u0005\b\u0001\u0010M\"\u0006\b\u0001\u0010\u0001R(\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0012\u0010\u0001\u001a\u0005\b\u0001\u0010O\"\u0006\b\u0001\u0010\u0001R(\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0014\u0010\u0001\u001a\u0005\b\u0001\u0010Q\"\u0006\b\u0001\u0010\u0001R'\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0015\u0010\u0001\u001a\u0005\b\u0001\u0010O\"\u0005\b\u0010\u0001R&\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u0016\u0010q\u001a\u0005\b\u0001\u0010@\"\u0005\b\u0001\u0010tR&\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u0017\u0010q\u001a\u0005\b\u0001\u0010@\"\u0005\b\u0001\u0010tR(\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010\u0001\u001a\u0005\b\u0001\u0010V\"\u0006\b\u0001\u0010\u0001R&\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001a\u0010q\u001a\u0005\b\u0001\u0010@\"\u0005\b \u0001\u0010tR&\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001b\u0010q\u001a\u0005\b¡\u0001\u0010@\"\u0005\b¢\u0001\u0010tR(\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010\u0001\u001a\u0005\b£\u0001\u0010O\"\u0006\b¤\u0001\u0010\u0001R&\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001d\u0010q\u001a\u0005\b¥\u0001\u0010@\"\u0005\b¦\u0001\u0010tR%\u0010\u001e\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u001e\u0010§\u0001\u001a\u0004\b\u001e\u0010\\\"\u0006\b¨\u0001\u0010©\u0001R(\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b \u0010ª\u0001\u001a\u0005\b«\u0001\u0010^\"\u0006\b¬\u0001\u0010­\u0001R(\u0010!\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b!\u0010ª\u0001\u001a\u0005\b®\u0001\u0010^\"\u0006\b¯\u0001\u0010­\u0001R&\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\"\u0010q\u001a\u0005\b°\u0001\u0010@\"\u0005\b±\u0001\u0010tR&\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b#\u0010q\u001a\u0005\b²\u0001\u0010@\"\u0005\b³\u0001\u0010tR%\u0010$\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b$\u0010§\u0001\u001a\u0004\b$\u0010\\\"\u0006\b´\u0001\u0010©\u0001R.\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b'\u0010µ\u0001\u001a\u0005\b¶\u0001\u0010d\"\u0006\b´\u0001\u0010·\u0001R%\u0010(\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b(\u0010§\u0001\u001a\u0004\b(\u0010\\\"\u0006\b¸\u0001\u0010©\u0001R(\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b*\u0010¹\u0001\u001a\u0005\bº\u0001\u0010g\"\u0006\b»\u0001\u0010¼\u0001R&\u0010+\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b+\u0010§\u0001\u001a\u0005\b½\u0001\u0010\\\"\u0006\b¾\u0001\u0010©\u0001R%\u0010,\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b,\u0010§\u0001\u001a\u0004\b,\u0010\\\"\u0006\b¿\u0001\u0010©\u0001R%\u0010-\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b-\u0010§\u0001\u001a\u0004\b-\u0010\\\"\u0006\bÀ\u0001\u0010©\u0001R%\u0010.\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b.\u0010§\u0001\u001a\u0004\b.\u0010\\\"\u0006\bÁ\u0001\u0010©\u0001R(\u00100\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b0\u0010Â\u0001\u001a\u0005\bÃ\u0001\u0010m\"\u0006\bÄ\u0001\u0010Å\u0001R\u0013\u0010Æ\u0001\u001a\u00020\u00078F¢\u0006\u0007\u001a\u0005\bÆ\u0001\u0010\\R\u0015\u0010È\u0001\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0007\u001a\u0005\bÇ\u0001\u0010@¨\u0006Ë\u0001"}, d2 = {"Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "Ljava/io/Serializable;", "", "content", "createdAt", "Lcom/transsion/moviedetailapi/bean/Group;", "group", "", "hasLike", "isSubjectRate", "Lcom/transsion/moviedetailapi/bean/Link;", "link", "Lcom/transsion/moviedetailapi/bean/Media;", "media", "postId", "Lcom/transsion/moviedetailapi/bean/Stat;", "stat", "", "status", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "subjectRate", "title", "updatedAt", "Lcom/transsion/moviedetailapi/bean/User;", "user", "ops", "itemType", "blur", "tran_ops", "isCache", "", "lon", "lat", "poiName", "distanceStr", "isRoomList", "", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "roomList", "isMore", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "nonAdDelegate", "builtIn", "isRoomCacheListStart", "isRoomCacheListEnd", "isRoomCache", "Lcom/transsion/moviedetailapi/bean/CommentBean;", "hotComment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Group;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/transsion/moviedetailapi/bean/Link;Lcom/transsion/moviedetailapi/bean/Media;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Stat;Ljava/lang/Integer;Lcom/transsion/moviedetailapi/bean/Subject;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/User;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;ZLcom/transsion/ad/bidding/nativead/BiddingNativeManager;ZZZZLcom/transsion/moviedetailapi/bean/CommentBean;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "isThumbnail", "getCoverUrl", "(Z)Ljava/lang/String;", "isHeight", "getCoverHeightWith", "(Z)Ljava/lang/Integer;", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/transsion/moviedetailapi/bean/Group;", "component4", "()Ljava/lang/Boolean;", "component5", "component6", "()Lcom/transsion/moviedetailapi/bean/Link;", "component7", "()Lcom/transsion/moviedetailapi/bean/Media;", "component8", "component9", "()Lcom/transsion/moviedetailapi/bean/Stat;", "component10", "()Ljava/lang/Integer;", "component11", "()Lcom/transsion/moviedetailapi/bean/Subject;", "component12", "component13", "component14", "component15", "()Lcom/transsion/moviedetailapi/bean/User;", "component16", "component17", "component18", "component19", "component20", "()Z", "component21", "()Ljava/lang/Float;", "component22", "component23", "component24", "component25", "component26", "()Ljava/util/List;", "component27", "component28", "()Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "component29", "component30", "component31", "component32", "component33", "()Lcom/transsion/moviedetailapi/bean/CommentBean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Group;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/transsion/moviedetailapi/bean/Link;Lcom/transsion/moviedetailapi/bean/Media;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Stat;Ljava/lang/Integer;Lcom/transsion/moviedetailapi/bean/Subject;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/User;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;ZLcom/transsion/ad/bidding/nativead/BiddingNativeManager;ZZZZLcom/transsion/moviedetailapi/bean/CommentBean;)Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "toString", "Ljava/lang/String;", "getContent", "setContent", "(Ljava/lang/String;)V", "getCreatedAt", "setCreatedAt", "Lcom/transsion/moviedetailapi/bean/Group;", "getGroup", "setGroup", "(Lcom/transsion/moviedetailapi/bean/Group;)V", "Ljava/lang/Boolean;", "getHasLike", "setHasLike", "(Ljava/lang/Boolean;)V", "setSubjectRate", "Lcom/transsion/moviedetailapi/bean/Link;", "getLink", "setLink", "(Lcom/transsion/moviedetailapi/bean/Link;)V", "Lcom/transsion/moviedetailapi/bean/Media;", "getMedia", "setMedia", "(Lcom/transsion/moviedetailapi/bean/Media;)V", "getPostId", "setPostId", "Lcom/transsion/moviedetailapi/bean/Stat;", "getStat", "setStat", "(Lcom/transsion/moviedetailapi/bean/Stat;)V", "Ljava/lang/Integer;", "getStatus", "setStatus", "(Ljava/lang/Integer;)V", "Lcom/transsion/moviedetailapi/bean/Subject;", "getSubject", "setSubject", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "getSubjectRate", "getTitle", "setTitle", "getUpdatedAt", "setUpdatedAt", "Lcom/transsion/moviedetailapi/bean/User;", "getUser", "setUser", "(Lcom/transsion/moviedetailapi/bean/User;)V", "getOps", "setOps", "getItemType", "setItemType", "getBlur", "setBlur", "getTran_ops", "setTran_ops", "Z", "setCache", "(Z)V", "Ljava/lang/Float;", "getLon", "setLon", "(Ljava/lang/Float;)V", "getLat", "setLat", "getPoiName", "setPoiName", "getDistanceStr", "setDistanceStr", "setRoomList", "Ljava/util/List;", "getRoomList", "(Ljava/util/List;)V", "setMore", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "getNonAdDelegate", "setNonAdDelegate", "(Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "getBuiltIn", "setBuiltIn", "setRoomCacheListStart", "setRoomCacheListEnd", "setRoomCache", "Lcom/transsion/moviedetailapi/bean/CommentBean;", "getHotComment", "setHotComment", "(Lcom/transsion/moviedetailapi/bean/CommentBean;)V", "isVideo", "getRec_ops", "rec_ops", "Companion", "a", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PostSubjectItem implements Serializable {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    @SerializedName("blur")
    private Integer blur;
    private boolean builtIn;
    @SerializedName("content")
    private String content;
    @SerializedName("createdAt")
    private String createdAt;
    private transient String distanceStr;
    @SerializedName("group")
    private Group group;
    @SerializedName("hasLike")
    private Boolean hasLike;
    private CommentBean hotComment;
    private boolean isCache;
    private transient boolean isMore;
    private boolean isRoomCache;
    private boolean isRoomCacheListEnd;
    private boolean isRoomCacheListStart;
    private transient boolean isRoomList;
    @SerializedName("isSubjectRate")
    private Boolean isSubjectRate;
    @SerializedName("itemType")
    private String itemType;
    private Float lat;
    @SerializedName("link")
    private Link link;
    private Float lon;
    @SerializedName("media")
    private Media media;
    private transient BiddingNativeManager nonAdDelegate;
    @SerializedName("ops")
    private String ops;
    @SerializedName("poiName")
    private String poiName;
    @SerializedName("postId")
    private String postId;
    private transient List<RoomItem> roomList;
    @SerializedName("stat")
    private Stat stat;
    @SerializedName("status")
    private Integer status;
    @SerializedName("subject")
    private Subject subject;
    @SerializedName("subjectRate")
    private Integer subjectRate;
    @SerializedName("title")
    private String title;
    private String tran_ops;
    @SerializedName("updatedAt")
    private String updatedAt;
    @SerializedName("user")
    private User user;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PostSubjectItem a(PostSubjectItem postSubjectItem) {
            Intrinsics.h(postSubjectItem, "data");
            return new PostSubjectItem(postSubjectItem.getContent(), postSubjectItem.getCreatedAt(), postSubjectItem.getGroup(), postSubjectItem.getHasLike(), postSubjectItem.isSubjectRate(), postSubjectItem.getLink(), postSubjectItem.getMedia(), postSubjectItem.getPostId(), postSubjectItem.getStat(), postSubjectItem.getStatus(), postSubjectItem.getSubject(), postSubjectItem.getSubjectRate(), postSubjectItem.getTitle(), postSubjectItem.getUpdatedAt(), postSubjectItem.getUser(), postSubjectItem.getOps(), postSubjectItem.getItemType(), postSubjectItem.getBlur(), postSubjectItem.getTran_ops(), postSubjectItem.isCache(), (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, postSubjectItem.getBuiltIn(), false, false, false, postSubjectItem.getHotComment(), -269484032, 0, (DefaultConstructorMarker) null);
        }

        private a() {
        }
    }

    public PostSubjectItem() {
        this((String) null, (String) null, (Group) null, (Boolean) null, (Boolean) null, (Link) null, (Media) null, (String) null, (Stat) null, (Integer) null, (Subject) null, (Integer) null, (String) null, (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, false, false, false, false, (CommentBean) null, -1, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ PostSubjectItem copy$default(PostSubjectItem postSubjectItem, String str, String str2, Group group2, Boolean bool, Boolean bool2, Link link2, Media media2, String str3, Stat stat2, Integer num, Subject subject2, Integer num2, String str4, String str5, User user2, String str6, String str7, Integer num3, String str8, boolean z10, Float f11, Float f12, String str9, String str10, boolean z11, List list, boolean z12, BiddingNativeManager biddingNativeManager, boolean z13, boolean z14, boolean z15, boolean z16, CommentBean commentBean, int i11, int i12, Object obj) {
        PostSubjectItem postSubjectItem2 = postSubjectItem;
        int i13 = i11;
        return postSubjectItem.copy((i13 & 1) != 0 ? postSubjectItem2.content : str, (i13 & 2) != 0 ? postSubjectItem2.createdAt : str2, (i13 & 4) != 0 ? postSubjectItem2.group : group2, (i13 & 8) != 0 ? postSubjectItem2.hasLike : bool, (i13 & 16) != 0 ? postSubjectItem2.isSubjectRate : bool2, (i13 & 32) != 0 ? postSubjectItem2.link : link2, (i13 & 64) != 0 ? postSubjectItem2.media : media2, (i13 & 128) != 0 ? postSubjectItem2.postId : str3, (i13 & 256) != 0 ? postSubjectItem2.stat : stat2, (i13 & 512) != 0 ? postSubjectItem2.status : num, (i13 & 1024) != 0 ? postSubjectItem2.subject : subject2, (i13 & 2048) != 0 ? postSubjectItem2.subjectRate : num2, (i13 & 4096) != 0 ? postSubjectItem2.title : str4, (i13 & 8192) != 0 ? postSubjectItem2.updatedAt : str5, (i13 & 16384) != 0 ? postSubjectItem2.user : user2, (i13 & 32768) != 0 ? postSubjectItem2.ops : str6, (i13 & 65536) != 0 ? postSubjectItem2.itemType : str7, (i13 & 131072) != 0 ? postSubjectItem2.blur : num3, (i13 & 262144) != 0 ? postSubjectItem2.tran_ops : str8, (i13 & 524288) != 0 ? postSubjectItem2.isCache : z10, (i13 & 1048576) != 0 ? postSubjectItem2.lon : f11, (i13 & 2097152) != 0 ? postSubjectItem2.lat : f12, (i13 & 4194304) != 0 ? postSubjectItem2.poiName : str9, (i13 & 8388608) != 0 ? postSubjectItem2.distanceStr : str10, (i13 & 16777216) != 0 ? postSubjectItem2.isRoomList : z11, (i13 & ASTNode.PCTX_STORED) != 0 ? postSubjectItem2.roomList : list, (i13 & 67108864) != 0 ? postSubjectItem2.isMore : z12, (i13 & ASTNode.NOJIT) != 0 ? postSubjectItem2.nonAdDelegate : biddingNativeManager, (i13 & ASTNode.DEOP) != 0 ? postSubjectItem2.builtIn : z13, (i13 & ASTNode.DISCARD) != 0 ? postSubjectItem2.isRoomCacheListStart : z14, (i13 & 1073741824) != 0 ? postSubjectItem2.isRoomCacheListEnd : z15, (i13 & Integer.MIN_VALUE) != 0 ? postSubjectItem2.isRoomCache : z16, (i12 & 1) != 0 ? postSubjectItem2.hotComment : commentBean);
    }

    public static /* synthetic */ Integer getCoverHeightWith$default(PostSubjectItem postSubjectItem, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        return postSubjectItem.getCoverHeightWith(z10);
    }

    public static /* synthetic */ String getCoverUrl$default(PostSubjectItem postSubjectItem, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        return postSubjectItem.getCoverUrl(z10);
    }

    public final String component1() {
        return this.content;
    }

    public final Integer component10() {
        return this.status;
    }

    public final Subject component11() {
        return this.subject;
    }

    public final Integer component12() {
        return this.subjectRate;
    }

    public final String component13() {
        return this.title;
    }

    public final String component14() {
        return this.updatedAt;
    }

    public final User component15() {
        return this.user;
    }

    public final String component16() {
        return this.ops;
    }

    public final String component17() {
        return this.itemType;
    }

    public final Integer component18() {
        return this.blur;
    }

    public final String component19() {
        return this.tran_ops;
    }

    public final String component2() {
        return this.createdAt;
    }

    public final boolean component20() {
        return this.isCache;
    }

    public final Float component21() {
        return this.lon;
    }

    public final Float component22() {
        return this.lat;
    }

    public final String component23() {
        return this.poiName;
    }

    public final String component24() {
        return this.distanceStr;
    }

    public final boolean component25() {
        return this.isRoomList;
    }

    public final List<RoomItem> component26() {
        return this.roomList;
    }

    public final boolean component27() {
        return this.isMore;
    }

    public final BiddingNativeManager component28() {
        return this.nonAdDelegate;
    }

    public final boolean component29() {
        return this.builtIn;
    }

    public final Group component3() {
        return this.group;
    }

    public final boolean component30() {
        return this.isRoomCacheListStart;
    }

    public final boolean component31() {
        return this.isRoomCacheListEnd;
    }

    public final boolean component32() {
        return this.isRoomCache;
    }

    public final CommentBean component33() {
        return this.hotComment;
    }

    public final Boolean component4() {
        return this.hasLike;
    }

    public final Boolean component5() {
        return this.isSubjectRate;
    }

    public final Link component6() {
        return this.link;
    }

    public final Media component7() {
        return this.media;
    }

    public final String component8() {
        return this.postId;
    }

    public final Stat component9() {
        return this.stat;
    }

    public final PostSubjectItem copy(String str, String str2, Group group2, Boolean bool, Boolean bool2, Link link2, Media media2, String str3, Stat stat2, Integer num, Subject subject2, Integer num2, String str4, String str5, User user2, String str6, String str7, Integer num3, String str8, boolean z10, Float f11, Float f12, String str9, String str10, boolean z11, List<RoomItem> list, boolean z12, BiddingNativeManager biddingNativeManager, boolean z13, boolean z14, boolean z15, boolean z16, CommentBean commentBean) {
        return new PostSubjectItem(str, str2, group2, bool, bool2, link2, media2, str3, stat2, num, subject2, num2, str4, str5, user2, str6, str7, num3, str8, z10, f11, f12, str9, str10, z11, list, z12, biddingNativeManager, z13, z14, z15, z16, commentBean);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        String str;
        String str2;
        String str3;
        if (this == obj) {
            return true;
        }
        String str4 = null;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.c(PostSubjectItem.class, cls)) {
            return false;
        }
        Intrinsics.f(obj, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.PostSubjectItem");
        PostSubjectItem postSubjectItem = (PostSubjectItem) obj;
        if (!TextUtils.equals(this.postId, postSubjectItem.postId)) {
            return false;
        }
        Subject subject2 = this.subject;
        if (subject2 != null) {
            str = subject2.getSubjectId();
        } else {
            str = null;
        }
        Subject subject3 = postSubjectItem.subject;
        if (subject3 != null) {
            str2 = subject3.getSubjectId();
        } else {
            str2 = null;
        }
        if (!TextUtils.equals(str, str2)) {
            return false;
        }
        Group group2 = this.group;
        if (group2 != null) {
            str3 = group2.getGroupId();
        } else {
            str3 = null;
        }
        Group group3 = postSubjectItem.group;
        if (group3 != null) {
            str4 = group3.getGroupId();
        }
        if (!TextUtils.equals(str3, str4)) {
            return false;
        }
        return true;
    }

    public final Integer getBlur() {
        return this.blur;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getContent() {
        return this.content;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002c, code lost:
        if (r3.equals("VIDEO") == false) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0060, code lost:
        if (r3.equals("AUDIO") == false) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0064, code lost:
        r0 = r2.getCover();
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0069, code lost:
        if (r0 == null) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006b, code lost:
        r0 = r0.getHeight();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0070, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0071, code lost:
        r2 = r2.getCover();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0075, code lost:
        if (r2 == null) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0077, code lost:
        r2 = r2.getWidth();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007c, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x007d, code lost:
        if (r0 == null) goto L_0x0089;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0083, code lost:
        if (r0.intValue() != 0) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0086, code lost:
        r1 = r0;
        r0 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0089, code lost:
        r0 = r8.subject;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008b, code lost:
        if (r0 == null) goto L_0x0098;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x008d, code lost:
        r0 = r0.getCover();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0091, code lost:
        if (r0 == null) goto L_0x0098;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0093, code lost:
        r0 = r0.getHeight();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0098, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0099, code lost:
        r2 = r8.subject;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x009b, code lost:
        if (r2 == null) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x009d, code lost:
        r2 = r2.getCover();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00a1, code lost:
        if (r2 == null) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00a3, code lost:
        r1 = r2.getWidth();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00a7, code lost:
        r7 = r1;
        r1 = r0;
        r0 = r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Integer getCoverHeightWith(boolean r9) {
        /*
            r8 = this;
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            com.transsion.moviedetailapi.bean.Media r2 = r8.media
            if (r2 == 0) goto L_0x00ae
            java.lang.String r3 = r2.getMediaType()
            java.lang.String r4 = "IMAGE"
            if (r3 != 0) goto L_0x0012
            r3 = r4
        L_0x0012:
            int r5 = r3.hashCode()
            r6 = 62628790(0x3bba3b6, float:1.1028458E-36)
            if (r5 == r6) goto L_0x005a
            r6 = 69775675(0x428b13b, float:1.9829685E-36)
            if (r5 == r6) goto L_0x002f
            r0 = 81665115(0x4de1c5b, float:5.221799E-36)
            if (r5 == r0) goto L_0x0026
            goto L_0x0062
        L_0x0026:
            java.lang.String r0 = "VIDEO"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0064
            goto L_0x0062
        L_0x002f:
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0036
            goto L_0x0062
        L_0x0036:
            java.util.List r2 = r2.getImage()
            if (r2 == 0) goto L_0x0062
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x0062
            java.lang.Object r1 = r2.get(r0)
            com.transsion.moviedetailapi.bean.Image r1 = (com.transsion.moviedetailapi.bean.Image) r1
            java.lang.Integer r1 = r1.getHeight()
            java.lang.Object r0 = r2.get(r0)
            com.transsion.moviedetailapi.bean.Image r0 = (com.transsion.moviedetailapi.bean.Image) r0
            java.lang.Integer r0 = r0.getWidth()
            goto L_0x00aa
        L_0x005a:
            java.lang.String r0 = "AUDIO"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0064
        L_0x0062:
            r0 = r1
            goto L_0x00aa
        L_0x0064:
            com.transsion.moviedetailapi.bean.Cover r0 = r2.getCover()
            r1 = 0
            if (r0 == 0) goto L_0x0070
            java.lang.Integer r0 = r0.getHeight()
            goto L_0x0071
        L_0x0070:
            r0 = r1
        L_0x0071:
            com.transsion.moviedetailapi.bean.Cover r2 = r2.getCover()
            if (r2 == 0) goto L_0x007c
            java.lang.Integer r2 = r2.getWidth()
            goto L_0x007d
        L_0x007c:
            r2 = r1
        L_0x007d:
            if (r0 == 0) goto L_0x0089
            int r3 = r0.intValue()
            if (r3 != 0) goto L_0x0086
            goto L_0x0089
        L_0x0086:
            r1 = r0
            r0 = r2
            goto L_0x00aa
        L_0x0089:
            com.transsion.moviedetailapi.bean.Subject r0 = r8.subject
            if (r0 == 0) goto L_0x0098
            com.transsion.moviedetailapi.bean.Cover r0 = r0.getCover()
            if (r0 == 0) goto L_0x0098
            java.lang.Integer r0 = r0.getHeight()
            goto L_0x0099
        L_0x0098:
            r0 = r1
        L_0x0099:
            com.transsion.moviedetailapi.bean.Subject r2 = r8.subject
            if (r2 == 0) goto L_0x00a7
            com.transsion.moviedetailapi.bean.Cover r2 = r2.getCover()
            if (r2 == 0) goto L_0x00a7
            java.lang.Integer r1 = r2.getWidth()
        L_0x00a7:
            r7 = r1
            r1 = r0
            r0 = r7
        L_0x00aa:
            r7 = r1
            r1 = r0
            r0 = r7
            goto L_0x00af
        L_0x00ae:
            r0 = r1
        L_0x00af:
            if (r9 == 0) goto L_0x00b2
            r1 = r0
        L_0x00b2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetailapi.bean.PostSubjectItem.getCoverHeightWith(boolean):java.lang.Integer");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002a, code lost:
        if (r2.equals("VIDEO") == false) goto L_0x00c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0084, code lost:
        if (r2.equals("AUDIO") == false) goto L_0x00c9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00d2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getCoverUrl(boolean r9) {
        /*
            r8 = this;
            com.transsion.moviedetailapi.bean.Media r0 = r8.media
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x00c9
            java.lang.String r2 = r0.getMediaType()
            java.lang.String r3 = "IMAGE"
            if (r2 != 0) goto L_0x000f
            r2 = r3
        L_0x000f:
            int r4 = r2.hashCode()
            r5 = 62628790(0x3bba3b6, float:1.1028458E-36)
            r6 = 0
            if (r4 == r5) goto L_0x007e
            r5 = 69775675(0x428b13b, float:1.9829685E-36)
            if (r4 == r5) goto L_0x002d
            r3 = 81665115(0x4de1c5b, float:5.221799E-36)
            if (r4 == r3) goto L_0x0024
            goto L_0x0086
        L_0x0024:
            java.lang.String r3 = "VIDEO"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0087
            goto L_0x0086
        L_0x002d:
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0034
            goto L_0x0086
        L_0x0034:
            java.util.List r0 = r0.getImage()
            if (r0 == 0) goto L_0x00c9
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x00c9
            r2 = 0
            java.lang.Object r3 = r0.get(r2)
            com.transsion.moviedetailapi.bean.Image r3 = (com.transsion.moviedetailapi.bean.Image) r3
            java.lang.String r3 = r3.getFormat()
            java.lang.String r4 = "gif"
            boolean r3 = android.text.TextUtils.equals(r3, r4)
            if (r3 == 0) goto L_0x0069
            java.lang.Object r0 = r0.get(r2)
            com.transsion.moviedetailapi.bean.Image r0 = (com.transsion.moviedetailapi.bean.Image) r0
            com.transsion.moviedetailapi.bean.GifBean r0 = r0.getGifBean()
            if (r0 == 0) goto L_0x0066
            java.lang.String r6 = r0.getFirstFrameUrl()
        L_0x0066:
            r0 = r1
            goto L_0x00cb
        L_0x0069:
            java.lang.Object r3 = r0.get(r2)
            com.transsion.moviedetailapi.bean.Image r3 = (com.transsion.moviedetailapi.bean.Image) r3
            java.lang.String r6 = r3.getUrl()
            java.lang.Object r0 = r0.get(r2)
            com.transsion.moviedetailapi.bean.Image r0 = (com.transsion.moviedetailapi.bean.Image) r0
            java.lang.String r0 = r0.getThumbnail()
            goto L_0x00cb
        L_0x007e:
            java.lang.String r3 = "AUDIO"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0087
        L_0x0086:
            goto L_0x00c9
        L_0x0087:
            com.transsion.moviedetailapi.bean.Cover r2 = r0.getCover()
            if (r2 == 0) goto L_0x0092
            java.lang.String r2 = r2.getUrl()
            goto L_0x0093
        L_0x0092:
            r2 = r6
        L_0x0093:
            com.transsion.moviedetailapi.bean.Cover r0 = r0.getCover()
            if (r0 == 0) goto L_0x009e
            java.lang.String r0 = r0.getThumbnail()
            goto L_0x009f
        L_0x009e:
            r0 = r6
        L_0x009f:
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L_0x00c7
            com.transsion.moviedetailapi.bean.Subject r0 = r8.subject
            if (r0 == 0) goto L_0x00b4
            com.transsion.moviedetailapi.bean.Cover r0 = r0.getCover()
            if (r0 == 0) goto L_0x00b4
            java.lang.String r0 = r0.getUrl()
            goto L_0x00b5
        L_0x00b4:
            r0 = r6
        L_0x00b5:
            com.transsion.moviedetailapi.bean.Subject r2 = r8.subject
            if (r2 == 0) goto L_0x00c3
            com.transsion.moviedetailapi.bean.Cover r2 = r2.getCover()
            if (r2 == 0) goto L_0x00c3
            java.lang.String r6 = r2.getThumbnail()
        L_0x00c3:
            r7 = r6
            r6 = r0
            r0 = r7
            goto L_0x00cb
        L_0x00c7:
            r6 = r2
            goto L_0x00cb
        L_0x00c9:
            r0 = r1
            r6 = r0
        L_0x00cb:
            if (r9 == 0) goto L_0x00d2
            if (r0 != 0) goto L_0x00d0
            goto L_0x00d6
        L_0x00d0:
            r1 = r0
            goto L_0x00d6
        L_0x00d2:
            if (r6 != 0) goto L_0x00d5
            goto L_0x00d6
        L_0x00d5:
            r1 = r6
        L_0x00d6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetailapi.bean.PostSubjectItem.getCoverUrl(boolean):java.lang.String");
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getDistanceStr() {
        return this.distanceStr;
    }

    public final Group getGroup() {
        return this.group;
    }

    public final Boolean getHasLike() {
        return this.hasLike;
    }

    public final CommentBean getHotComment() {
        return this.hotComment;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final Float getLat() {
        return this.lat;
    }

    public final Link getLink() {
        return this.link;
    }

    public final Float getLon() {
        return this.lon;
    }

    public final Media getMedia() {
        return this.media;
    }

    public final BiddingNativeManager getNonAdDelegate() {
        return this.nonAdDelegate;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getRec_ops() {
        if (TextUtils.isEmpty(this.ops)) {
            return this.tran_ops;
        }
        return this.ops;
    }

    public final List<RoomItem> getRoomList() {
        return this.roomList;
    }

    public final Stat getStat() {
        return this.stat;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public final Integer getSubjectRate() {
        return this.subjectRate;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTran_ops() {
        return this.tran_ops;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final User getUser() {
        return this.user;
    }

    public int hashCode() {
        String str = this.postId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final boolean isMore() {
        return this.isMore;
    }

    public final boolean isRoomCache() {
        return this.isRoomCache;
    }

    public final boolean isRoomCacheListEnd() {
        return this.isRoomCacheListEnd;
    }

    public final boolean isRoomCacheListStart() {
        return this.isRoomCacheListStart;
    }

    public final boolean isRoomList() {
        return this.isRoomList;
    }

    public final Boolean isSubjectRate() {
        return this.isSubjectRate;
    }

    public final boolean isVideo() {
        String str;
        Media media2 = this.media;
        if (media2 != null) {
            str = media2.getMediaType();
        } else {
            str = null;
        }
        return Intrinsics.c(str, MediaType.VIDEO.getValue());
    }

    public final void setBlur(Integer num) {
        this.blur = num;
    }

    public final void setBuiltIn(boolean z10) {
        this.builtIn = z10;
    }

    public final void setCache(boolean z10) {
        this.isCache = z10;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setCreatedAt(String str) {
        this.createdAt = str;
    }

    public final void setDistanceStr(String str) {
        this.distanceStr = str;
    }

    public final void setGroup(Group group2) {
        this.group = group2;
    }

    public final void setHasLike(Boolean bool) {
        this.hasLike = bool;
    }

    public final void setHotComment(CommentBean commentBean) {
        this.hotComment = commentBean;
    }

    public final void setItemType(String str) {
        this.itemType = str;
    }

    public final void setLat(Float f11) {
        this.lat = f11;
    }

    public final void setLink(Link link2) {
        this.link = link2;
    }

    public final void setLon(Float f11) {
        this.lon = f11;
    }

    public final void setMedia(Media media2) {
        this.media = media2;
    }

    public final void setMore(boolean z10) {
        this.isMore = z10;
    }

    public final void setNonAdDelegate(BiddingNativeManager biddingNativeManager) {
        this.nonAdDelegate = biddingNativeManager;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public final void setPostId(String str) {
        this.postId = str;
    }

    public final void setRoomCache(boolean z10) {
        this.isRoomCache = z10;
    }

    public final void setRoomCacheListEnd(boolean z10) {
        this.isRoomCacheListEnd = z10;
    }

    public final void setRoomCacheListStart(boolean z10) {
        this.isRoomCacheListStart = z10;
    }

    public final void setRoomList(boolean z10) {
        this.isRoomList = z10;
    }

    public final void setStat(Stat stat2) {
        this.stat = stat2;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setSubject(Subject subject2) {
        this.subject = subject2;
    }

    public final void setSubjectRate(Boolean bool) {
        this.isSubjectRate = bool;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTran_ops(String str) {
        this.tran_ops = str;
    }

    public final void setUpdatedAt(String str) {
        this.updatedAt = str;
    }

    public final void setUser(User user2) {
        this.user = user2;
    }

    public String toString() {
        String str = this.content;
        String str2 = this.createdAt;
        Group group2 = this.group;
        Boolean bool = this.hasLike;
        Boolean bool2 = this.isSubjectRate;
        Link link2 = this.link;
        Media media2 = this.media;
        String str3 = this.postId;
        Stat stat2 = this.stat;
        Integer num = this.status;
        Subject subject2 = this.subject;
        Integer num2 = this.subjectRate;
        String str4 = this.title;
        String str5 = this.updatedAt;
        User user2 = this.user;
        String str6 = this.ops;
        String str7 = this.itemType;
        Integer num3 = this.blur;
        String str8 = this.tran_ops;
        boolean z10 = this.isCache;
        Float f11 = this.lon;
        Float f12 = this.lat;
        String str9 = this.poiName;
        String str10 = this.distanceStr;
        boolean z11 = this.isRoomList;
        List<RoomItem> list = this.roomList;
        boolean z12 = this.isMore;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        boolean z13 = this.builtIn;
        boolean z14 = this.isRoomCacheListStart;
        boolean z15 = this.isRoomCacheListEnd;
        boolean z16 = this.isRoomCache;
        CommentBean commentBean = this.hotComment;
        return "PostSubjectItem(content=" + str + ", createdAt=" + str2 + ", group=" + group2 + ", hasLike=" + bool + ", isSubjectRate=" + bool2 + ", link=" + link2 + ", media=" + media2 + ", postId=" + str3 + ", stat=" + stat2 + ", status=" + num + ", subject=" + subject2 + ", subjectRate=" + num2 + ", title=" + str4 + ", updatedAt=" + str5 + ", user=" + user2 + ", ops=" + str6 + ", itemType=" + str7 + ", blur=" + num3 + ", tran_ops=" + str8 + ", isCache=" + z10 + ", lon=" + f11 + ", lat=" + f12 + ", poiName=" + str9 + ", distanceStr=" + str10 + ", isRoomList=" + z11 + ", roomList=" + list + ", isMore=" + z12 + ", nonAdDelegate=" + biddingNativeManager + ", builtIn=" + z13 + ", isRoomCacheListStart=" + z14 + ", isRoomCacheListEnd=" + z15 + ", isRoomCache=" + z16 + ", hotComment=" + commentBean + ")";
    }

    public PostSubjectItem(String str, String str2, Group group2, Boolean bool, Boolean bool2, Link link2, Media media2, String str3, Stat stat2, Integer num, Subject subject2, Integer num2, String str4, String str5, User user2, String str6, String str7, Integer num3, String str8, boolean z10, Float f11, Float f12, String str9, String str10, boolean z11, List<RoomItem> list, boolean z12, BiddingNativeManager biddingNativeManager, boolean z13, boolean z14, boolean z15, boolean z16, CommentBean commentBean) {
        this.content = str;
        this.createdAt = str2;
        this.group = group2;
        this.hasLike = bool;
        this.isSubjectRate = bool2;
        this.link = link2;
        this.media = media2;
        this.postId = str3;
        this.stat = stat2;
        this.status = num;
        this.subject = subject2;
        this.subjectRate = num2;
        this.title = str4;
        this.updatedAt = str5;
        this.user = user2;
        this.ops = str6;
        this.itemType = str7;
        this.blur = num3;
        this.tran_ops = str8;
        this.isCache = z10;
        this.lon = f11;
        this.lat = f12;
        this.poiName = str9;
        this.distanceStr = str10;
        this.isRoomList = z11;
        this.roomList = list;
        this.isMore = z12;
        this.nonAdDelegate = biddingNativeManager;
        this.builtIn = z13;
        this.isRoomCacheListStart = z14;
        this.isRoomCacheListEnd = z15;
        this.isRoomCache = z16;
        this.hotComment = commentBean;
    }

    public final void setRoomList(List<RoomItem> list) {
        this.roomList = list;
    }

    public final void setSubjectRate(Integer num) {
        this.subjectRate = num;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PostSubjectItem(java.lang.String r35, java.lang.String r36, com.transsion.moviedetailapi.bean.Group r37, java.lang.Boolean r38, java.lang.Boolean r39, com.transsion.moviedetailapi.bean.Link r40, com.transsion.moviedetailapi.bean.Media r41, java.lang.String r42, com.transsion.moviedetailapi.bean.Stat r43, java.lang.Integer r44, com.transsion.moviedetailapi.bean.Subject r45, java.lang.Integer r46, java.lang.String r47, java.lang.String r48, com.transsion.moviedetailapi.bean.User r49, java.lang.String r50, java.lang.String r51, java.lang.Integer r52, java.lang.String r53, boolean r54, java.lang.Float r55, java.lang.Float r56, java.lang.String r57, java.lang.String r58, boolean r59, java.util.List r60, boolean r61, com.transsion.ad.bidding.nativead.BiddingNativeManager r62, boolean r63, boolean r64, boolean r65, boolean r66, com.transsion.moviedetailapi.bean.CommentBean r67, int r68, int r69, kotlin.jvm.internal.DefaultConstructorMarker r70) {
        /*
            r34 = this;
            r0 = r68
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r35
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r36
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r37
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r38
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r39
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r40
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r41
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r42
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r43
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r44
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r45
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r46
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r47
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r48
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r49
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0084
            r16 = 0
            goto L_0x0086
        L_0x0084:
            r16 = r50
        L_0x0086:
            r17 = 65536(0x10000, float:9.1835E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x008f
            r17 = 0
            goto L_0x0091
        L_0x008f:
            r17 = r51
        L_0x0091:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009a
            r18 = 0
            goto L_0x009c
        L_0x009a:
            r18 = r52
        L_0x009c:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00a5
            r19 = 0
            goto L_0x00a7
        L_0x00a5:
            r19 = r53
        L_0x00a7:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            r21 = 0
            if (r20 == 0) goto L_0x00b2
            r20 = r21
            goto L_0x00b4
        L_0x00b2:
            r20 = r54
        L_0x00b4:
            r22 = 1048576(0x100000, float:1.469368E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00bd
            r22 = 0
            goto L_0x00bf
        L_0x00bd:
            r22 = r55
        L_0x00bf:
            r23 = 2097152(0x200000, float:2.938736E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00c8
            r23 = 0
            goto L_0x00ca
        L_0x00c8:
            r23 = r56
        L_0x00ca:
            r24 = 4194304(0x400000, float:5.877472E-39)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00d3
            r24 = 0
            goto L_0x00d5
        L_0x00d3:
            r24 = r57
        L_0x00d5:
            r25 = 8388608(0x800000, float:1.1754944E-38)
            r25 = r0 & r25
            if (r25 == 0) goto L_0x00de
            r25 = 0
            goto L_0x00e0
        L_0x00de:
            r25 = r58
        L_0x00e0:
            r26 = 16777216(0x1000000, float:2.3509887E-38)
            r26 = r0 & r26
            if (r26 == 0) goto L_0x00e9
            r26 = r21
            goto L_0x00eb
        L_0x00e9:
            r26 = r59
        L_0x00eb:
            r27 = 33554432(0x2000000, float:9.403955E-38)
            r27 = r0 & r27
            if (r27 == 0) goto L_0x00f4
            r27 = 0
            goto L_0x00f6
        L_0x00f4:
            r27 = r60
        L_0x00f6:
            r28 = 67108864(0x4000000, float:1.5046328E-36)
            r28 = r0 & r28
            if (r28 == 0) goto L_0x00ff
            r28 = r21
            goto L_0x0101
        L_0x00ff:
            r28 = r61
        L_0x0101:
            r29 = 134217728(0x8000000, float:3.85186E-34)
            r29 = r0 & r29
            if (r29 == 0) goto L_0x010a
            r29 = 0
            goto L_0x010c
        L_0x010a:
            r29 = r62
        L_0x010c:
            r30 = 268435456(0x10000000, float:2.524355E-29)
            r30 = r0 & r30
            if (r30 == 0) goto L_0x0115
            r30 = r21
            goto L_0x0117
        L_0x0115:
            r30 = r63
        L_0x0117:
            r31 = 536870912(0x20000000, float:1.0842022E-19)
            r31 = r0 & r31
            if (r31 == 0) goto L_0x0120
            r31 = r21
            goto L_0x0122
        L_0x0120:
            r31 = r64
        L_0x0122:
            r32 = 1073741824(0x40000000, float:2.0)
            r32 = r0 & r32
            if (r32 == 0) goto L_0x012b
            r32 = r21
            goto L_0x012d
        L_0x012b:
            r32 = r65
        L_0x012d:
            r33 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r33
            if (r0 == 0) goto L_0x0134
            goto L_0x0136
        L_0x0134:
            r21 = r66
        L_0x0136:
            r0 = r69 & 1
            if (r0 == 0) goto L_0x013c
            r0 = 0
            goto L_0x013e
        L_0x013c:
            r0 = r67
        L_0x013e:
            r35 = r34
            r36 = r1
            r37 = r3
            r38 = r4
            r39 = r5
            r40 = r6
            r41 = r7
            r42 = r8
            r43 = r9
            r44 = r10
            r45 = r11
            r46 = r12
            r47 = r13
            r48 = r14
            r49 = r15
            r50 = r2
            r51 = r16
            r52 = r17
            r53 = r18
            r54 = r19
            r55 = r20
            r56 = r22
            r57 = r23
            r58 = r24
            r59 = r25
            r60 = r26
            r61 = r27
            r62 = r28
            r63 = r29
            r64 = r30
            r65 = r31
            r66 = r32
            r67 = r21
            r68 = r0
            r35.<init>(r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetailapi.bean.PostSubjectItem.<init>(java.lang.String, java.lang.String, com.transsion.moviedetailapi.bean.Group, java.lang.Boolean, java.lang.Boolean, com.transsion.moviedetailapi.bean.Link, com.transsion.moviedetailapi.bean.Media, java.lang.String, com.transsion.moviedetailapi.bean.Stat, java.lang.Integer, com.transsion.moviedetailapi.bean.Subject, java.lang.Integer, java.lang.String, java.lang.String, com.transsion.moviedetailapi.bean.User, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, boolean, java.lang.Float, java.lang.Float, java.lang.String, java.lang.String, boolean, java.util.List, boolean, com.transsion.ad.bidding.nativead.BiddingNativeManager, boolean, boolean, boolean, boolean, com.transsion.moviedetailapi.bean.CommentBean, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
