package com.transsion.shorttv_pugc.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ot.a;

@Metadata(d1 = {"\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0003\bª\u0001\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0005\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010&\u001a\u00020\u001b\u0012\b\b\u0002\u0010'\u001a\u00020\u001b\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010.\u001a\u00020\u001b\u0012\b\b\u0002\u0010/\u001a\u00020\u001b\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\b\b\u0002\u00104\u001a\u00020\u0005\u0012\b\b\u0002\u00105\u001a\u00020\u001b\u0012\b\b\u0002\u00106\u001a\u00020\u001b\u0012\b\b\u0002\u00107\u001a\u00020\u0019\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u0010\u0012\b\b\u0002\u0010;\u001a\u00020\u0019\u0012\u0010\b\u0002\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010 \u0012\b\b\u0002\u0010=\u001a\u00020\u0005\u0012\b\b\u0002\u0010>\u001a\u00020\u001b\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010@\u001a\u00020\u0005\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010 \u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010G\u001a\u00020\u001b\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u001b¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\u001b¢\u0006\u0004\bM\u0010LJ\r\u0010N\u001a\u00020\u0000¢\u0006\u0004\bN\u0010OR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010P\u001a\u0004\bZ\u0010R\"\u0004\b[\u0010TR$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010P\u001a\u0004\b\\\u0010R\"\u0004\b]\u0010TR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010P\u001a\u0004\bc\u0010R\"\u0004\bd\u0010TR$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010P\u001a\u0004\be\u0010R\"\u0004\bf\u0010TR$\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010P\u001a\u0004\bg\u0010R\"\u0004\bh\u0010TR$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010U\u001a\u0004\bi\u0010W\"\u0004\bj\u0010YR$\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010P\u001a\u0004\bk\u0010R\"\u0004\bl\u0010TR*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010P\u001a\u0004\br\u0010R\"\u0004\bs\u0010TR$\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010P\u001a\u0004\bt\u0010R\"\u0004\bu\u0010TR$\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010P\u001a\u0004\bv\u0010R\"\u0004\bw\u0010TR$\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010P\u001a\u0004\bx\u0010R\"\u0004\by\u0010TR$\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010U\u001a\u0004\bz\u0010W\"\u0004\b{\u0010YR*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010m\u001a\u0004\b|\u0010o\"\u0004\b}\u0010qR'\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0015\n\u0004\b\u001a\u0010~\u001a\u0005\b\u0010\u0001\"\u0006\b\u0001\u0010\u0001R)\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b\u001c\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R&\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u001d\u0010P\u001a\u0005\b\u0001\u0010R\"\u0005\b\u0001\u0010TR1\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u000e¢\u0006\u001f\n\u0005\b\u001f\u0010\u0001\u0012\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R4\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u001c\n\u0004\b\"\u0010m\u0012\u0006\b\u0001\u0010\u0001\u001a\u0005\b\u0001\u0010o\"\u0005\b\u0001\u0010qR&\u0010#\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b#\u0010^\u001a\u0005\b\u0001\u0010`\"\u0005\b\u0001\u0010bR)\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b%\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R&\u0010&\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b&\u0010\u0001\u001a\u0005\b\u0001\u0010L\"\u0006\b\u0001\u0010\u0001R&\u0010'\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b'\u0010\u0001\u001a\u0005\b\u0001\u0010L\"\u0006\b \u0001\u0010\u0001R)\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b)\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R&\u0010*\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b*\u0010P\u001a\u0005\b¦\u0001\u0010R\"\u0005\b§\u0001\u0010TR(\u0010+\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0016\n\u0004\b+\u0010~\u001a\u0006\b¨\u0001\u0010\u0001\"\u0006\b©\u0001\u0010\u0001R&\u0010,\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b,\u0010P\u001a\u0005\bª\u0001\u0010R\"\u0005\b«\u0001\u0010TR&\u0010-\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b-\u0010P\u001a\u0005\b¬\u0001\u0010R\"\u0005\b­\u0001\u0010TR&\u0010.\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b.\u0010\u0001\u001a\u0005\b®\u0001\u0010L\"\u0006\b¯\u0001\u0010\u0001R%\u0010/\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b/\u0010\u0001\u001a\u0004\b/\u0010L\"\u0006\b°\u0001\u0010\u0001R)\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b1\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R)\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b3\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001R'\u00104\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b4\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R&\u00105\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b5\u0010\u0001\u001a\u0005\bÀ\u0001\u0010L\"\u0006\bÁ\u0001\u0010\u0001R&\u00106\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b6\u0010\u0001\u001a\u0005\bÂ\u0001\u0010L\"\u0006\bÃ\u0001\u0010\u0001R'\u00107\u001a\u00020\u00198\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b7\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R&\u00108\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b8\u0010P\u001a\u0005\bÉ\u0001\u0010R\"\u0005\bÊ\u0001\u0010TR,\u0010:\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b:\u0010m\u001a\u0005\bË\u0001\u0010o\"\u0005\bÌ\u0001\u0010qR'\u0010;\u001a\u00020\u00198\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b;\u0010Ä\u0001\u001a\u0006\bÍ\u0001\u0010Æ\u0001\"\u0006\bÎ\u0001\u0010È\u0001R,\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b<\u0010m\u001a\u0005\bÏ\u0001\u0010o\"\u0005\bÐ\u0001\u0010qR'\u0010=\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b=\u0010»\u0001\u001a\u0006\bÑ\u0001\u0010½\u0001\"\u0006\bÒ\u0001\u0010¿\u0001R&\u0010>\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b>\u0010\u0001\u001a\u0005\bÓ\u0001\u0010L\"\u0006\bÔ\u0001\u0010\u0001R&\u0010?\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b?\u0010U\u001a\u0005\bÕ\u0001\u0010W\"\u0005\bÖ\u0001\u0010YR'\u0010@\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b@\u0010»\u0001\u001a\u0006\b×\u0001\u0010½\u0001\"\u0006\bØ\u0001\u0010¿\u0001R&\u0010A\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bA\u0010P\u001a\u0005\bÙ\u0001\u0010R\"\u0005\bÚ\u0001\u0010TR,\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bC\u0010m\u001a\u0005\bÛ\u0001\u0010o\"\u0005\bÜ\u0001\u0010qR&\u0010D\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bD\u0010P\u001a\u0005\bÝ\u0001\u0010R\"\u0005\bÞ\u0001\u0010TR&\u0010E\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bE\u0010P\u001a\u0005\bß\u0001\u0010R\"\u0005\bà\u0001\u0010TR(\u0010F\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0016\n\u0004\bF\u0010~\u001a\u0006\bá\u0001\u0010\u0001\"\u0006\bâ\u0001\u0010\u0001R&\u0010G\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\bG\u0010\u0001\u001a\u0005\bã\u0001\u0010L\"\u0006\bä\u0001\u0010\u0001R&\u0010H\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bH\u0010U\u001a\u0005\bå\u0001\u0010W\"\u0005\bæ\u0001\u0010YR\u0016\u0010é\u0001\u001a\u0004\u0018\u00010!8F¢\u0006\b\u001a\u0006\bç\u0001\u0010è\u0001R\u0014\u0010ë\u0001\u001a\u00020\u00198F¢\u0006\b\u001a\u0006\bê\u0001\u0010Æ\u0001¨\u0006ì\u0001"}, d2 = {"Lcom/transsion/shorttv_pugc/bean/Subject;", "Lot/a;", "Ljava/io/Serializable;", "", "subjectId", "", "subjectType", "title", "countryName", "Lcom/transsion/shorttv_pugc/bean/Cover;", "cover", "releaseDate", "description", "duration", "durationSeconds", "genre", "", "tags", "tag", "imdbRate", "language", "mySeeTime", "seenStatus", "Lcom/transsion/shorttv_pugc/bean/Staff;", "staffList", "", "wantToSeeCount", "", "hasResource", "ops", "Lcom/transsion/shorttv_pugc/bean/SubjectDl;", "download", "", "Lcom/transsion/shorttv_pugc/bean/ResourceDetectors;", "resourceDetectors", "stills", "Lcom/transsion/shorttv_pugc/bean/Trailer;", "trailer", "series", "correlation", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "nonAdDelegate", "postTitle", "viewers", "contentRating", "category", "builtIn", "isCache", "Lcom/transsion/shorttv_pugc/bean/ShortTVItem;", "shortTVFirstEp", "Lcom/transsion/shorttv_pugc/bean/ShortTVFavInfo;", "shortTVFavInfo", "totalEpisode", "loadCoverSuccess", "coverCache", "loadCoverDuration", "aka", "Lcom/transsion/shorttv_pugc/bean/ExplainBean;", "explains", "totalSize", "unlockedEps", "coinPerEp", "deleted", "seNum", "season", "subtitles", "Lcom/transsion/shorttv_pugc/bean/DubsInfo;", "dubs", "corner", "restrictLevel", "appointmentCnt", "showTitle", "likeStatus", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/Cover;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/SubjectDl;Ljava/util/List;Lcom/transsion/shorttv_pugc/bean/Cover;Lcom/transsion/shorttv_pugc/bean/Trailer;ZZLcom/transsion/ad/bidding/nativead/BiddingNativeManager;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;ZZLcom/transsion/shorttv_pugc/bean/ShortTVItem;Lcom/transsion/shorttv_pugc/bean/ShortTVFavInfo;IZZJLjava/lang/String;Ljava/util/List;JLjava/util/List;IZLjava/lang/Integer;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ZLjava/lang/Integer;)V", "isSeries", "()Z", "isShortTV", "copyData", "()Lcom/transsion/shorttv_pugc/bean/Subject;", "Ljava/lang/String;", "getSubjectId", "()Ljava/lang/String;", "setSubjectId", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "getSubjectType", "()Ljava/lang/Integer;", "setSubjectType", "(Ljava/lang/Integer;)V", "getTitle", "setTitle", "getCountryName", "setCountryName", "Lcom/transsion/shorttv_pugc/bean/Cover;", "getCover", "()Lcom/transsion/shorttv_pugc/bean/Cover;", "setCover", "(Lcom/transsion/shorttv_pugc/bean/Cover;)V", "getReleaseDate", "setReleaseDate", "getDescription", "setDescription", "getDuration", "setDuration", "getDurationSeconds", "setDurationSeconds", "getGenre", "setGenre", "Ljava/util/List;", "getTags", "()Ljava/util/List;", "setTags", "(Ljava/util/List;)V", "getTag", "setTag", "getImdbRate", "setImdbRate", "getLanguage", "setLanguage", "getMySeeTime", "setMySeeTime", "getSeenStatus", "setSeenStatus", "getStaffList", "setStaffList", "Ljava/lang/Long;", "getWantToSeeCount", "()Ljava/lang/Long;", "setWantToSeeCount", "(Ljava/lang/Long;)V", "Ljava/lang/Boolean;", "getHasResource", "()Ljava/lang/Boolean;", "setHasResource", "(Ljava/lang/Boolean;)V", "getOps", "setOps", "Lcom/transsion/shorttv_pugc/bean/SubjectDl;", "getDownload", "()Lcom/transsion/shorttv_pugc/bean/SubjectDl;", "setDownload", "(Lcom/transsion/shorttv_pugc/bean/SubjectDl;)V", "getDownload$annotations", "()V", "getResourceDetectors", "setResourceDetectors", "getResourceDetectors$annotations", "getStills", "setStills", "Lcom/transsion/shorttv_pugc/bean/Trailer;", "getTrailer", "()Lcom/transsion/shorttv_pugc/bean/Trailer;", "setTrailer", "(Lcom/transsion/shorttv_pugc/bean/Trailer;)V", "Z", "getSeries", "setSeries", "(Z)V", "getCorrelation", "setCorrelation", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "getNonAdDelegate", "()Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "setNonAdDelegate", "(Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "getPostTitle", "setPostTitle", "getViewers", "setViewers", "getContentRating", "setContentRating", "getCategory", "setCategory", "getBuiltIn", "setBuiltIn", "setCache", "Lcom/transsion/shorttv_pugc/bean/ShortTVItem;", "getShortTVFirstEp", "()Lcom/transsion/shorttv_pugc/bean/ShortTVItem;", "setShortTVFirstEp", "(Lcom/transsion/shorttv_pugc/bean/ShortTVItem;)V", "Lcom/transsion/shorttv_pugc/bean/ShortTVFavInfo;", "getShortTVFavInfo", "()Lcom/transsion/shorttv_pugc/bean/ShortTVFavInfo;", "setShortTVFavInfo", "(Lcom/transsion/shorttv_pugc/bean/ShortTVFavInfo;)V", "I", "getTotalEpisode", "()I", "setTotalEpisode", "(I)V", "getLoadCoverSuccess", "setLoadCoverSuccess", "getCoverCache", "setCoverCache", "J", "getLoadCoverDuration", "()J", "setLoadCoverDuration", "(J)V", "getAka", "setAka", "getExplains", "setExplains", "getTotalSize", "setTotalSize", "getUnlockedEps", "setUnlockedEps", "getCoinPerEp", "setCoinPerEp", "getDeleted", "setDeleted", "getSeNum", "setSeNum", "getSeason", "setSeason", "getSubtitles", "setSubtitles", "getDubs", "setDubs", "getCorner", "setCorner", "getRestrictLevel", "setRestrictLevel", "getAppointmentCnt", "setAppointmentCnt", "getShowTitle", "setShowTitle", "getLikeStatus", "setLikeStatus", "getResourceDetector", "()Lcom/transsion/shorttv_pugc/bean/ResourceDetectors;", "resourceDetector", "getResourceAboutDuration", "resourceAboutDuration", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
@Keep
/* compiled from: source */
public class Subject extends a implements Serializable {
    private String aka;
    @SerializedName("appointmentCnt")
    private Long appointmentCnt;
    private boolean builtIn;
    @SerializedName("category")
    private String category;
    private int coinPerEp;
    @SerializedName("contentRating")
    private String contentRating;
    @SerializedName("corner")
    private String corner;
    private transient boolean correlation;
    @SerializedName("countryName")
    private String countryName;
    @SerializedName("cover")
    private Cover cover;
    private transient boolean coverCache;
    private transient boolean deleted;
    @SerializedName("description")
    private String description;
    @SerializedName("dl")
    private SubjectDl download;
    private List<DubsInfo> dubs;
    @SerializedName("duration")
    private String duration;
    @SerializedName(alternate = {"durationSeconds"}, value = "seconds")
    private Integer durationSeconds;
    private List<ExplainBean> explains;
    @SerializedName("genre")
    private String genre;
    @SerializedName("hasResource")
    private Boolean hasResource;
    @SerializedName("imdbRatingValue")
    private String imdbRate;
    private boolean isCache;
    @SerializedName("language")
    private String language;
    @SerializedName("likeStatus")
    private Integer likeStatus;
    private transient long loadCoverDuration;
    private transient boolean loadCoverSuccess;
    @SerializedName("mySeeTime")
    private String mySeeTime;
    private transient BiddingNativeManager nonAdDelegate;
    @SerializedName("ops")
    private String ops;
    @SerializedName("postTitle")
    private String postTitle;
    @SerializedName("releaseDate")
    private String releaseDate;
    @SerializedName("resourceDetectors")
    private List<ResourceDetectors> resourceDetectors;
    private String restrictLevel;
    private Integer seNum;
    private int season;
    @SerializedName("seenStatus")
    private Integer seenStatus;
    private transient boolean series;
    @SerializedName("favInfo")
    private ShortTVFavInfo shortTVFavInfo;
    @SerializedName("firstEp")
    private ShortTVItem shortTVFirstEp;
    private transient boolean showTitle;
    @SerializedName("staffList")
    private List<? extends Staff> staffList;
    @SerializedName("stills")
    private Cover stills;
    @SerializedName("subjectId")
    private String subjectId;
    @SerializedName("subjectType")
    private Integer subjectType;
    private String subtitles;
    @SerializedName("tag")
    private String tag;
    @SerializedName("tags")
    private List<String> tags;
    @SerializedName("title")
    private String title;
    @SerializedName(alternate = {"shortsEpisode"}, value = "totalEpisode")
    private int totalEpisode;
    private long totalSize;
    @SerializedName("trailer")
    private Trailer trailer;
    private List<Integer> unlockedEps;
    @SerializedName("viewers")
    private Long viewers;
    @SerializedName("wantToSeeCount")
    private Long wantToSeeCount;

    public Subject() {
        this((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (String) null, (List) null, (String) null, (String) null, (Long) null, false, (Integer) null, -1, 4194303, (DefaultConstructorMarker) null);
    }

    public final Subject copyData() {
        return new Subject(this.subjectId, this.subjectType, this.title, this.countryName, this.cover, this.releaseDate, this.description, this.duration, this.durationSeconds, this.genre, this.tags, (String) null, this.imdbRate, this.language, this.mySeeTime, (Integer) null, (List) null, (Long) null, this.hasResource, this.ops, this.download, this.resourceDetectors, this.stills, this.trailer, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, this.builtIn, this.isCache, this.shortTVFirstEp, this.shortTVFavInfo, this.totalEpisode, false, false, 0, (String) null, (List) null, this.totalSize, this.unlockedEps, this.coinPerEp, false, (Integer) null, 0, (String) null, (List) null, (String) null, (String) null, (Long) null, false, (Integer) null, 2130937856, 4190704, (DefaultConstructorMarker) null);
    }

    public final String getAka() {
        return this.aka;
    }

    public final Long getAppointmentCnt() {
        return this.appointmentCnt;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getCategory() {
        return this.category;
    }

    public final int getCoinPerEp() {
        return this.coinPerEp;
    }

    public final String getContentRating() {
        return this.contentRating;
    }

    public final String getCorner() {
        return this.corner;
    }

    public final boolean getCorrelation() {
        return this.correlation;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final boolean getCoverCache() {
        return this.coverCache;
    }

    public final boolean getDeleted() {
        return this.deleted;
    }

    public final String getDescription() {
        return this.description;
    }

    public final SubjectDl getDownload() {
        return this.download;
    }

    public final List<DubsInfo> getDubs() {
        return this.dubs;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final Integer getDurationSeconds() {
        return this.durationSeconds;
    }

    public final List<ExplainBean> getExplains() {
        return this.explains;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final Boolean getHasResource() {
        return this.hasResource;
    }

    public final String getImdbRate() {
        return this.imdbRate;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final Integer getLikeStatus() {
        return this.likeStatus;
    }

    public final long getLoadCoverDuration() {
        return this.loadCoverDuration;
    }

    public final boolean getLoadCoverSuccess() {
        return this.loadCoverSuccess;
    }

    public final String getMySeeTime() {
        return this.mySeeTime;
    }

    public final BiddingNativeManager getNonAdDelegate() {
        return this.nonAdDelegate;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getPostTitle() {
        return this.postTitle;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0073 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long getResourceAboutDuration() {
        /*
            r8 = this;
            java.lang.Integer r0 = r8.durationSeconds
            r1 = 0
            if (r0 == 0) goto L_0x000a
            int r0 = r0.intValue()
            goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            r2 = 1000(0x3e8, double:4.94E-321)
            if (r0 <= 0) goto L_0x001a
            java.lang.Integer r0 = r8.durationSeconds
            if (r0 == 0) goto L_0x0017
            int r1 = r0.intValue()
        L_0x0017:
            long r0 = (long) r1
            long r0 = r0 * r2
            goto L_0x0075
        L_0x001a:
            java.lang.String r0 = r8.duration
            r4 = 1
            if (r0 == 0) goto L_0x002c
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0027
            r0 = r4
            goto L_0x0028
        L_0x0027:
            r0 = r1
        L_0x0028:
            if (r0 != r4) goto L_0x002c
            r0 = r4
            goto L_0x002d
        L_0x002c:
            r0 = r1
        L_0x002d:
            if (r0 == 0) goto L_0x0073
            java.lang.String r0 = "[^0-9]+"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.lang.String r5 = r8.duration
            kotlin.jvm.internal.Intrinsics.e(r5)
            java.lang.CharSequence r5 = kotlin.text.StringsKt.n1(r5)
            java.lang.String r5 = r5.toString()
            java.lang.String[] r0 = r0.split(r5)
            int r5 = r0.length
            r6 = 2
            java.lang.String r7 = "get(...)"
            if (r5 != r6) goto L_0x005f
            r1 = r0[r1]
            kotlin.jvm.internal.Intrinsics.g(r1, r7)
            int r1 = java.lang.Integer.parseInt(r1)
            r0 = r0[r4]
            kotlin.jvm.internal.Intrinsics.g(r0, r7)
            int r0 = java.lang.Integer.parseInt(r0)
            goto L_0x006d
        L_0x005f:
            int r5 = r0.length
            if (r5 != r4) goto L_0x006c
            r0 = r0[r1]
            kotlin.jvm.internal.Intrinsics.g(r0, r7)
            int r0 = java.lang.Integer.parseInt(r0)
            goto L_0x006d
        L_0x006c:
            r0 = r1
        L_0x006d:
            int r1 = r1 * 60
            int r1 = r1 + r0
            int r1 = r1 * 60
            goto L_0x0017
        L_0x0073:
            r0 = 0
        L_0x0075:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.bean.Subject.getResourceAboutDuration():long");
    }

    public final ResourceDetectors getResourceDetector() {
        String str;
        String str2;
        Long l11;
        String str3;
        ResourceDetectors resourceDetectors2;
        ResourceDetectors resourceDetectors3;
        List<DownloadItem> resolutionList;
        String str4;
        Integer num;
        Collection collection = this.resourceDetectors;
        String str5 = null;
        if (collection == null || collection.isEmpty()) {
            boolean isSeries = isSeries();
            SubjectDl subjectDl = this.download;
            if (subjectDl != null) {
                str = subjectDl.getResourceId();
            } else {
                str = null;
            }
            SubjectDl subjectDl2 = this.download;
            if (subjectDl2 != null) {
                str2 = subjectDl2.getUrl();
            } else {
                str2 = null;
            }
            SubjectDl subjectDl3 = this.download;
            if (subjectDl3 != null) {
                l11 = subjectDl3.getSize();
            } else {
                l11 = null;
            }
            SubjectDl subjectDl4 = this.download;
            if (subjectDl4 != null) {
                str3 = subjectDl4.getSourceUrl();
            } else {
                str3 = null;
            }
            SubjectDl subjectDl5 = this.download;
            if (subjectDl5 != null) {
                str5 = subjectDl5.getPostId();
            }
            return new ResourceDetectors(Integer.valueOf(isSeries ? 1 : 0), (Integer) null, l11, (String) null, (String) null, str3, str2, (String) null, str, (Long) null, str5, (List) null, (Integer) null, 6810, (DefaultConstructorMarker) null);
        }
        List<ResourceDetectors> list = this.resourceDetectors;
        if (list != null) {
            resourceDetectors2 = list.get(0);
        } else {
            resourceDetectors2 = null;
        }
        List<ResourceDetectors> list2 = this.resourceDetectors;
        if (list2 == null || (resourceDetectors3 = list2.get(0)) == null || (resolutionList = resourceDetectors3.getResolutionList()) == null) {
            return resourceDetectors2;
        }
        for (DownloadItem downloadItem : resolutionList) {
            String resourceId = downloadItem.getResourceId();
            if (resourceDetectors2 != null) {
                str4 = resourceDetectors2.getResourceId();
            } else {
                str4 = null;
            }
            if (Intrinsics.c(resourceId, str4)) {
                if (resourceDetectors2 != null) {
                    num = resourceDetectors2.getType();
                } else {
                    num = null;
                }
                resourceDetectors2 = new ResourceDetectors(num, (Integer) null, downloadItem.getSize(), (String) null, downloadItem.getUploadBy(), downloadItem.getSourceUrl(), downloadItem.getUrl(), (String) null, downloadItem.getResourceId(), (Long) null, downloadItem.getPostId(), (List) null, downloadItem.getResolution(), 2698, (DefaultConstructorMarker) null);
            }
        }
        return resourceDetectors2;
    }

    public final List<ResourceDetectors> getResourceDetectors() {
        return this.resourceDetectors;
    }

    public final String getRestrictLevel() {
        return this.restrictLevel;
    }

    public final Integer getSeNum() {
        return this.seNum;
    }

    public final int getSeason() {
        return this.season;
    }

    public final Integer getSeenStatus() {
        return this.seenStatus;
    }

    public final boolean getSeries() {
        return this.series;
    }

    public final ShortTVFavInfo getShortTVFavInfo() {
        return this.shortTVFavInfo;
    }

    public final ShortTVItem getShortTVFirstEp() {
        return this.shortTVFirstEp;
    }

    public final boolean getShowTitle() {
        return this.showTitle;
    }

    public final List<Staff> getStaffList() {
        return this.staffList;
    }

    public final Cover getStills() {
        return this.stills;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final Integer getSubjectType() {
        return this.subjectType;
    }

    public final String getSubtitles() {
        return this.subtitles;
    }

    public final String getTag() {
        return this.tag;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTotalEpisode() {
        return this.totalEpisode;
    }

    public final long getTotalSize() {
        return this.totalSize;
    }

    public final Trailer getTrailer() {
        return this.trailer;
    }

    public final List<Integer> getUnlockedEps() {
        return this.unlockedEps;
    }

    public final Long getViewers() {
        return this.viewers;
    }

    public final Long getWantToSeeCount() {
        return this.wantToSeeCount;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final boolean isSeries() {
        SubjectDl subjectDl;
        String str;
        if (!this.series && (subjectDl = this.download) != null) {
            if (subjectDl != null) {
                str = subjectDl.getUrl();
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean isShortTV() {
        Integer num = this.subjectType;
        if (num != null && num.intValue() == 7) {
            return true;
        }
        return false;
    }

    public final void setAka(String str) {
        this.aka = str;
    }

    public final void setAppointmentCnt(Long l11) {
        this.appointmentCnt = l11;
    }

    public final void setBuiltIn(boolean z10) {
        this.builtIn = z10;
    }

    public final void setCache(boolean z10) {
        this.isCache = z10;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setCoinPerEp(int i11) {
        this.coinPerEp = i11;
    }

    public final void setContentRating(String str) {
        this.contentRating = str;
    }

    public final void setCorner(String str) {
        this.corner = str;
    }

    public final void setCorrelation(boolean z10) {
        this.correlation = z10;
    }

    public final void setCountryName(String str) {
        this.countryName = str;
    }

    public final void setCover(Cover cover2) {
        this.cover = cover2;
    }

    public final void setCoverCache(boolean z10) {
        this.coverCache = z10;
    }

    public final void setDeleted(boolean z10) {
        this.deleted = z10;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDownload(SubjectDl subjectDl) {
        this.download = subjectDl;
    }

    public final void setDubs(List<DubsInfo> list) {
        this.dubs = list;
    }

    public final void setDuration(String str) {
        this.duration = str;
    }

    public final void setDurationSeconds(Integer num) {
        this.durationSeconds = num;
    }

    public final void setExplains(List<ExplainBean> list) {
        this.explains = list;
    }

    public final void setGenre(String str) {
        this.genre = str;
    }

    public final void setHasResource(Boolean bool) {
        this.hasResource = bool;
    }

    public final void setImdbRate(String str) {
        this.imdbRate = str;
    }

    public final void setLanguage(String str) {
        this.language = str;
    }

    public final void setLikeStatus(Integer num) {
        this.likeStatus = num;
    }

    public final void setLoadCoverDuration(long j11) {
        this.loadCoverDuration = j11;
    }

    public final void setLoadCoverSuccess(boolean z10) {
        this.loadCoverSuccess = z10;
    }

    public final void setMySeeTime(String str) {
        this.mySeeTime = str;
    }

    public final void setNonAdDelegate(BiddingNativeManager biddingNativeManager) {
        this.nonAdDelegate = biddingNativeManager;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPostTitle(String str) {
        this.postTitle = str;
    }

    public final void setReleaseDate(String str) {
        this.releaseDate = str;
    }

    public final void setResourceDetectors(List<ResourceDetectors> list) {
        this.resourceDetectors = list;
    }

    public final void setRestrictLevel(String str) {
        this.restrictLevel = str;
    }

    public final void setSeNum(Integer num) {
        this.seNum = num;
    }

    public final void setSeason(int i11) {
        this.season = i11;
    }

    public final void setSeenStatus(Integer num) {
        this.seenStatus = num;
    }

    public final void setSeries(boolean z10) {
        this.series = z10;
    }

    public final void setShortTVFavInfo(ShortTVFavInfo shortTVFavInfo2) {
        this.shortTVFavInfo = shortTVFavInfo2;
    }

    public final void setShortTVFirstEp(ShortTVItem shortTVItem) {
        this.shortTVFirstEp = shortTVItem;
    }

    public final void setShowTitle(boolean z10) {
        this.showTitle = z10;
    }

    public final void setStaffList(List<? extends Staff> list) {
        this.staffList = list;
    }

    public final void setStills(Cover cover2) {
        this.stills = cover2;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public final void setSubjectType(Integer num) {
        this.subjectType = num;
    }

    public final void setSubtitles(String str) {
        this.subtitles = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setTags(List<String> list) {
        this.tags = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTotalEpisode(int i11) {
        this.totalEpisode = i11;
    }

    public final void setTotalSize(long j11) {
        this.totalSize = j11;
    }

    public final void setTrailer(Trailer trailer2) {
        this.trailer = trailer2;
    }

    public final void setUnlockedEps(List<Integer> list) {
        this.unlockedEps = list;
    }

    public final void setViewers(Long l11) {
        this.viewers = l11;
    }

    public final void setWantToSeeCount(Long l11) {
        this.wantToSeeCount = l11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ Subject(java.lang.String r57, java.lang.Integer r58, java.lang.String r59, java.lang.String r60, com.transsion.shorttv_pugc.bean.Cover r61, java.lang.String r62, java.lang.String r63, java.lang.String r64, java.lang.Integer r65, java.lang.String r66, java.util.List r67, java.lang.String r68, java.lang.String r69, java.lang.String r70, java.lang.String r71, java.lang.Integer r72, java.util.List r73, java.lang.Long r74, java.lang.Boolean r75, java.lang.String r76, com.transsion.shorttv_pugc.bean.SubjectDl r77, java.util.List r78, com.transsion.shorttv_pugc.bean.Cover r79, com.transsion.shorttv_pugc.bean.Trailer r80, boolean r81, boolean r82, com.transsion.ad.bidding.nativead.BiddingNativeManager r83, java.lang.String r84, java.lang.Long r85, java.lang.String r86, java.lang.String r87, boolean r88, boolean r89, com.transsion.shorttv_pugc.bean.ShortTVItem r90, com.transsion.shorttv_pugc.bean.ShortTVFavInfo r91, int r92, boolean r93, boolean r94, long r95, java.lang.String r97, java.util.List r98, long r99, java.util.List r101, int r102, boolean r103, java.lang.Integer r104, int r105, java.lang.String r106, java.util.List r107, java.lang.String r108, java.lang.String r109, java.lang.Long r110, boolean r111, java.lang.Integer r112, int r113, int r114, kotlin.jvm.internal.DefaultConstructorMarker r115) {
        /*
            r56 = this;
            r0 = r113
            r1 = r114
            r2 = r0 & 1
            if (r2 == 0) goto L_0x000a
            r2 = 0
            goto L_0x000c
        L_0x000a:
            r2 = r57
        L_0x000c:
            r4 = r0 & 2
            r5 = 1
            if (r4 == 0) goto L_0x0016
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            goto L_0x0018
        L_0x0016:
            r4 = r58
        L_0x0018:
            r6 = r0 & 4
            if (r6 == 0) goto L_0x001e
            r6 = 0
            goto L_0x0020
        L_0x001e:
            r6 = r59
        L_0x0020:
            r7 = r0 & 8
            if (r7 == 0) goto L_0x0026
            r7 = 0
            goto L_0x0028
        L_0x0026:
            r7 = r60
        L_0x0028:
            r8 = r0 & 16
            if (r8 == 0) goto L_0x002e
            r8 = 0
            goto L_0x0030
        L_0x002e:
            r8 = r61
        L_0x0030:
            r9 = r0 & 32
            if (r9 == 0) goto L_0x0036
            r9 = 0
            goto L_0x0038
        L_0x0036:
            r9 = r62
        L_0x0038:
            r10 = r0 & 64
            if (r10 == 0) goto L_0x003e
            r10 = 0
            goto L_0x0040
        L_0x003e:
            r10 = r63
        L_0x0040:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L_0x0046
            r11 = 0
            goto L_0x0048
        L_0x0046:
            r11 = r64
        L_0x0048:
            r12 = r0 & 256(0x100, float:3.59E-43)
            r13 = 0
            if (r12 == 0) goto L_0x0052
            java.lang.Integer r12 = java.lang.Integer.valueOf(r13)
            goto L_0x0054
        L_0x0052:
            r12 = r65
        L_0x0054:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L_0x005a
            r14 = 0
            goto L_0x005c
        L_0x005a:
            r14 = r66
        L_0x005c:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L_0x0062
            r15 = 0
            goto L_0x0064
        L_0x0062:
            r15 = r67
        L_0x0064:
            r3 = r0 & 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L_0x006a
            r3 = 0
            goto L_0x006c
        L_0x006a:
            r3 = r68
        L_0x006c:
            r5 = r0 & 4096(0x1000, float:5.74E-42)
            if (r5 == 0) goto L_0x0072
            r5 = 0
            goto L_0x0074
        L_0x0072:
            r5 = r69
        L_0x0074:
            r13 = r0 & 8192(0x2000, float:1.148E-41)
            if (r13 == 0) goto L_0x007a
            r13 = 0
            goto L_0x007c
        L_0x007a:
            r13 = r70
        L_0x007c:
            r16 = r13
            r13 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r13 == 0) goto L_0x0084
            r13 = 0
            goto L_0x0086
        L_0x0084:
            r13 = r71
        L_0x0086:
            r17 = 32768(0x8000, float:4.5918E-41)
            r18 = r0 & r17
            if (r18 == 0) goto L_0x0094
            r18 = 0
            java.lang.Integer r19 = java.lang.Integer.valueOf(r18)
            goto L_0x0096
        L_0x0094:
            r19 = r72
        L_0x0096:
            r18 = 65536(0x10000, float:9.1835E-41)
            r20 = r0 & r18
            if (r20 == 0) goto L_0x009f
            r20 = 0
            goto L_0x00a1
        L_0x009f:
            r20 = r73
        L_0x00a1:
            r21 = 131072(0x20000, float:1.83671E-40)
            r22 = r0 & r21
            r23 = 0
            if (r22 == 0) goto L_0x00ae
            java.lang.Long r22 = java.lang.Long.valueOf(r23)
            goto L_0x00b0
        L_0x00ae:
            r22 = r74
        L_0x00b0:
            r25 = 262144(0x40000, float:3.67342E-40)
            r26 = r0 & r25
            if (r26 == 0) goto L_0x00b9
            r26 = 0
            goto L_0x00bb
        L_0x00b9:
            r26 = r75
        L_0x00bb:
            r27 = 524288(0x80000, float:7.34684E-40)
            r27 = r0 & r27
            if (r27 == 0) goto L_0x00c4
            r27 = 0
            goto L_0x00c6
        L_0x00c4:
            r27 = r76
        L_0x00c6:
            r28 = 1048576(0x100000, float:1.469368E-39)
            r28 = r0 & r28
            if (r28 == 0) goto L_0x00cf
            r28 = 0
            goto L_0x00d1
        L_0x00cf:
            r28 = r77
        L_0x00d1:
            r29 = 2097152(0x200000, float:2.938736E-39)
            r29 = r0 & r29
            if (r29 == 0) goto L_0x00da
            r29 = 0
            goto L_0x00dc
        L_0x00da:
            r29 = r78
        L_0x00dc:
            r30 = 4194304(0x400000, float:5.877472E-39)
            r30 = r0 & r30
            if (r30 == 0) goto L_0x00e5
            r30 = 0
            goto L_0x00e7
        L_0x00e5:
            r30 = r79
        L_0x00e7:
            r31 = 8388608(0x800000, float:1.1754944E-38)
            r31 = r0 & r31
            if (r31 == 0) goto L_0x00f0
            r31 = 0
            goto L_0x00f2
        L_0x00f0:
            r31 = r80
        L_0x00f2:
            r32 = 16777216(0x1000000, float:2.3509887E-38)
            r32 = r0 & r32
            if (r32 == 0) goto L_0x00fb
            r32 = 0
            goto L_0x00fd
        L_0x00fb:
            r32 = r81
        L_0x00fd:
            r33 = 33554432(0x2000000, float:9.403955E-38)
            r33 = r0 & r33
            if (r33 == 0) goto L_0x0106
            r33 = 0
            goto L_0x0108
        L_0x0106:
            r33 = r82
        L_0x0108:
            r34 = 67108864(0x4000000, float:1.5046328E-36)
            r34 = r0 & r34
            if (r34 == 0) goto L_0x0111
            r34 = 0
            goto L_0x0113
        L_0x0111:
            r34 = r83
        L_0x0113:
            r35 = 134217728(0x8000000, float:3.85186E-34)
            r35 = r0 & r35
            if (r35 == 0) goto L_0x011c
            r35 = 0
            goto L_0x011e
        L_0x011c:
            r35 = r84
        L_0x011e:
            r36 = 268435456(0x10000000, float:2.524355E-29)
            r36 = r0 & r36
            if (r36 == 0) goto L_0x0127
            r36 = 0
            goto L_0x0129
        L_0x0127:
            r36 = r85
        L_0x0129:
            r37 = 536870912(0x20000000, float:1.0842022E-19)
            r37 = r0 & r37
            if (r37 == 0) goto L_0x0132
            r37 = 0
            goto L_0x0134
        L_0x0132:
            r37 = r86
        L_0x0134:
            r38 = 1073741824(0x40000000, float:2.0)
            r38 = r0 & r38
            if (r38 == 0) goto L_0x013d
            r38 = 0
            goto L_0x013f
        L_0x013d:
            r38 = r87
        L_0x013f:
            r39 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r39
            if (r0 == 0) goto L_0x0147
            r0 = 0
            goto L_0x0149
        L_0x0147:
            r0 = r88
        L_0x0149:
            r39 = r1 & 1
            if (r39 == 0) goto L_0x0150
            r39 = 0
            goto L_0x0152
        L_0x0150:
            r39 = r89
        L_0x0152:
            r40 = r1 & 2
            if (r40 == 0) goto L_0x0159
            r40 = 0
            goto L_0x015b
        L_0x0159:
            r40 = r90
        L_0x015b:
            r41 = r1 & 4
            if (r41 == 0) goto L_0x0162
            r41 = 0
            goto L_0x0164
        L_0x0162:
            r41 = r91
        L_0x0164:
            r42 = r1 & 8
            if (r42 == 0) goto L_0x016b
            r42 = 0
            goto L_0x016d
        L_0x016b:
            r42 = r92
        L_0x016d:
            r43 = r1 & 16
            if (r43 == 0) goto L_0x0174
            r43 = 0
            goto L_0x0176
        L_0x0174:
            r43 = r93
        L_0x0176:
            r44 = r1 & 32
            if (r44 == 0) goto L_0x017d
            r44 = 0
            goto L_0x017f
        L_0x017d:
            r44 = r94
        L_0x017f:
            r45 = r1 & 64
            if (r45 == 0) goto L_0x0186
            r45 = r23
            goto L_0x0188
        L_0x0186:
            r45 = r95
        L_0x0188:
            r113 = r0
            r0 = r1 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x0190
            r0 = 0
            goto L_0x0192
        L_0x0190:
            r0 = r97
        L_0x0192:
            r47 = r0
            r0 = r1 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x019a
            r0 = 0
            goto L_0x019c
        L_0x019a:
            r0 = r98
        L_0x019c:
            r48 = r0
            r0 = r1 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L_0x01a5
            r49 = r23
            goto L_0x01a7
        L_0x01a5:
            r49 = r99
        L_0x01a7:
            r0 = r1 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x01ad
            r0 = 0
            goto L_0x01af
        L_0x01ad:
            r0 = r101
        L_0x01af:
            r51 = r0
            r0 = r1 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x01b7
            r0 = -1
            goto L_0x01b9
        L_0x01b7:
            r0 = r102
        L_0x01b9:
            r52 = r0
            r0 = r1 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L_0x01c1
            r0 = 0
            goto L_0x01c3
        L_0x01c1:
            r0 = r103
        L_0x01c3:
            r53 = r0
            r0 = r1 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L_0x01cf
            r0 = 0
            java.lang.Integer r54 = java.lang.Integer.valueOf(r0)
            goto L_0x01d1
        L_0x01cf:
            r54 = r104
        L_0x01d1:
            r0 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x01d7
            r0 = 1
            goto L_0x01d9
        L_0x01d7:
            r0 = r105
        L_0x01d9:
            r17 = r1 & r17
            if (r17 == 0) goto L_0x01e0
            r17 = 0
            goto L_0x01e2
        L_0x01e0:
            r17 = r106
        L_0x01e2:
            r18 = r1 & r18
            if (r18 == 0) goto L_0x01e9
            r18 = 0
            goto L_0x01eb
        L_0x01e9:
            r18 = r107
        L_0x01eb:
            r21 = r1 & r21
            if (r21 == 0) goto L_0x01f2
            r21 = 0
            goto L_0x01f4
        L_0x01f2:
            r21 = r108
        L_0x01f4:
            r25 = r1 & r25
            if (r25 == 0) goto L_0x01fb
            r25 = 0
            goto L_0x01fd
        L_0x01fb:
            r25 = r109
        L_0x01fd:
            r55 = 524288(0x80000, float:7.34684E-40)
            r55 = r1 & r55
            if (r55 == 0) goto L_0x0208
            java.lang.Long r23 = java.lang.Long.valueOf(r23)
            goto L_0x020a
        L_0x0208:
            r23 = r110
        L_0x020a:
            r24 = 1048576(0x100000, float:1.469368E-39)
            r24 = r1 & r24
            if (r24 == 0) goto L_0x0213
            r24 = 0
            goto L_0x0215
        L_0x0213:
            r24 = r111
        L_0x0215:
            r55 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r55
            if (r1 == 0) goto L_0x0221
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x0223
        L_0x0221:
            r1 = r112
        L_0x0223:
            r57 = r56
            r58 = r2
            r59 = r4
            r60 = r6
            r61 = r7
            r62 = r8
            r63 = r9
            r64 = r10
            r65 = r11
            r66 = r12
            r67 = r14
            r68 = r15
            r69 = r3
            r70 = r5
            r71 = r16
            r72 = r13
            r73 = r19
            r74 = r20
            r75 = r22
            r76 = r26
            r77 = r27
            r78 = r28
            r79 = r29
            r80 = r30
            r81 = r31
            r82 = r32
            r83 = r33
            r84 = r34
            r85 = r35
            r86 = r36
            r87 = r37
            r88 = r38
            r89 = r113
            r90 = r39
            r91 = r40
            r92 = r41
            r93 = r42
            r94 = r43
            r95 = r44
            r96 = r45
            r98 = r47
            r99 = r48
            r100 = r49
            r102 = r51
            r103 = r52
            r104 = r53
            r105 = r54
            r106 = r0
            r107 = r17
            r108 = r18
            r109 = r21
            r110 = r25
            r111 = r23
            r112 = r24
            r113 = r1
            r57.<init>(r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r98, r99, r100, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.bean.Subject.<init>(java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, com.transsion.shorttv_pugc.bean.Cover, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.util.List, java.lang.Long, java.lang.Boolean, java.lang.String, com.transsion.shorttv_pugc.bean.SubjectDl, java.util.List, com.transsion.shorttv_pugc.bean.Cover, com.transsion.shorttv_pugc.bean.Trailer, boolean, boolean, com.transsion.ad.bidding.nativead.BiddingNativeManager, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, boolean, boolean, com.transsion.shorttv_pugc.bean.ShortTVItem, com.transsion.shorttv_pugc.bean.ShortTVFavInfo, int, boolean, boolean, long, java.lang.String, java.util.List, long, java.util.List, int, boolean, java.lang.Integer, int, java.lang.String, java.util.List, java.lang.String, java.lang.String, java.lang.Long, boolean, java.lang.Integer, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public Subject(String str, Integer num, String str2, String str3, Cover cover2, String str4, String str5, String str6, Integer num2, String str7, List<String> list, String str8, String str9, String str10, String str11, Integer num3, List<? extends Staff> list2, Long l11, Boolean bool, String str12, SubjectDl subjectDl, List<ResourceDetectors> list3, Cover cover3, Trailer trailer2, boolean z10, boolean z11, BiddingNativeManager biddingNativeManager, String str13, Long l12, String str14, String str15, boolean z12, boolean z13, ShortTVItem shortTVItem, ShortTVFavInfo shortTVFavInfo2, int i11, boolean z14, boolean z15, long j11, String str16, List<ExplainBean> list4, long j12, List<Integer> list5, int i12, boolean z16, Integer num4, int i13, String str17, List<DubsInfo> list6, String str18, String str19, Long l13, boolean z17, Integer num5) {
        this.subjectId = str;
        this.subjectType = num;
        this.title = str2;
        this.countryName = str3;
        this.cover = cover2;
        this.releaseDate = str4;
        this.description = str5;
        this.duration = str6;
        this.durationSeconds = num2;
        this.genre = str7;
        this.tags = list;
        this.tag = str8;
        this.imdbRate = str9;
        this.language = str10;
        this.mySeeTime = str11;
        this.seenStatus = num3;
        this.staffList = list2;
        this.wantToSeeCount = l11;
        this.hasResource = bool;
        this.ops = str12;
        this.download = subjectDl;
        this.resourceDetectors = list3;
        this.stills = cover3;
        this.trailer = trailer2;
        this.series = z10;
        this.correlation = z11;
        this.nonAdDelegate = biddingNativeManager;
        this.postTitle = str13;
        this.viewers = l12;
        this.contentRating = str14;
        this.category = str15;
        this.builtIn = z12;
        this.isCache = z13;
        this.shortTVFirstEp = shortTVItem;
        this.shortTVFavInfo = shortTVFavInfo2;
        this.totalEpisode = i11;
        this.loadCoverSuccess = z14;
        this.coverCache = z15;
        this.loadCoverDuration = j11;
        this.aka = str16;
        this.explains = list4;
        this.totalSize = j12;
        this.unlockedEps = list5;
        this.coinPerEp = i12;
        this.deleted = z16;
        this.seNum = num4;
        this.season = i13;
        this.subtitles = str17;
        this.dubs = list6;
        this.corner = str18;
        this.restrictLevel = str19;
        this.appointmentCnt = l13;
        this.showTitle = z17;
        this.likeStatus = num5;
    }

    @Deprecated
    public static /* synthetic */ void getDownload$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getResourceDetectors$annotations() {
    }
}
