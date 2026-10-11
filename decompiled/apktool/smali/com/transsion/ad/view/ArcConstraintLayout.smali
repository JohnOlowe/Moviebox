.class public final Lcom/transsion/ad/view/ArcConstraintLayout;
.super Landroidx/constraintlayout/widget/ConstraintLayout;
.source "source.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;,
        Lcom/transsion/ad/view/ArcConstraintLayout$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008*\u0018\u00002\u00020\u0001:\u0001WB\'\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\rJ/\u0010\u0010\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J\u001d\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u000c2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001f\u0010\rJ\u001d\u0010\"\u001a\u00020\u000c2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\"\u0010#R\u0014\u0010\'\u001a\u00020$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R\u0014\u0010)\u001a\u00020$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010&R\u0014\u0010+\u001a\u00020$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010&R\u0014\u0010-\u001a\u00020$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010&R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0014\u00103\u001a\u00020.8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00100R\u0014\u00105\u001a\u00020.8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00100R*\u0010<\u001a\u00020\u00172\u0006\u00106\u001a\u00020\u00178\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u00107\u001a\u0004\u00088\u00109\"\u0004\u0008:\u0010;R*\u0010C\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00198\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008=\u0010>\u001a\u0004\u0008?\u0010@\"\u0004\u0008A\u0010BR*\u0010J\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00068\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008D\u0010E\u001a\u0004\u0008F\u0010G\"\u0004\u0008H\u0010IR*\u0010N\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00068\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008K\u0010E\u001a\u0004\u0008L\u0010G\"\u0004\u0008M\u0010IR*\u0010R\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00068\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008O\u0010E\u001a\u0004\u0008P\u0010G\"\u0004\u0008Q\u0010IR*\u0010V\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00198\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010>\u001a\u0004\u0008T\u0010@\"\u0004\u0008U\u0010B\u00a8\u0006X"
    }
    d2 = {
        "Lcom/transsion/ad/view/ArcConstraintLayout;",
        "Landroidx/constraintlayout/widget/ConstraintLayout;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "w",
        "h",
        "",
        "(II)V",
        "oldw",
        "oldh",
        "onSizeChanged",
        "(IIII)V",
        "Landroid/graphics/Canvas;",
        "canvas",
        "onDraw",
        "(Landroid/graphics/Canvas;)V",
        "dispatchDraw",
        "Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;",
        "side",
        "",
        "depthPx",
        "setArc",
        "(Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;F)V",
        "mainColor",
        "areaColor",
        "setArcColors",
        "color",
        "widthPx",
        "setArcStroke",
        "(IF)V",
        "Landroid/graphics/Path;",
        "a",
        "Landroid/graphics/Path;",
        "contentClipPath",
        "b",
        "arcAreaPath",
        "c",
        "mainAreaPath",
        "d",
        "arcStrokePath",
        "Landroid/graphics/Paint;",
        "e",
        "Landroid/graphics/Paint;",
        "mainPaint",
        "f",
        "arcAreaPaint",
        "g",
        "arcStrokePaint",
        "value",
        "Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;",
        "getArcSide",
        "()Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;",
        "setArcSide",
        "(Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;)V",
        "arcSide",
        "i",
        "F",
        "getArcDepth",
        "()F",
        "setArcDepth",
        "(F)V",
        "arcDepth",
        "j",
        "I",
        "getArcMainBackgroundColor",
        "()I",
        "setArcMainBackgroundColor",
        "(I)V",
        "arcMainBackgroundColor",
        "k",
        "getArcAreaColor",
        "setArcAreaColor",
        "arcAreaColor",
        "l",
        "getArcStrokeColor",
        "setArcStrokeColor",
        "arcStrokeColor",
        "m",
        "getArcStrokeWidth",
        "setArcStrokeWidth",
        "arcStrokeWidth",
        "ArcSide",
        "lib_ad_gpRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Landroid/graphics/Path;

.field private final b:Landroid/graphics/Path;

.field private final c:Landroid/graphics/Path;

.field private final d:Landroid/graphics/Path;

.field private final e:Landroid/graphics/Paint;

.field private final f:Landroid/graphics/Paint;

.field private final g:Landroid/graphics/Paint;

.field private h:Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;

.field private i:F

.field private j:I

.field private k:I

.field private l:I

.field private m:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lcom/transsion/ad/view/ArcConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .line 2
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lcom/transsion/ad/view/ArcConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 4
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/widget/ConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 5
    new-instance p3, Landroid/graphics/Path;

    invoke-direct {p3}, Landroid/graphics/Path;-><init>()V

    iput-object p3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 6
    new-instance p3, Landroid/graphics/Path;

    invoke-direct {p3}, Landroid/graphics/Path;-><init>()V

    iput-object p3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 7
    new-instance p3, Landroid/graphics/Path;

    invoke-direct {p3}, Landroid/graphics/Path;-><init>()V

    iput-object p3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->c:Landroid/graphics/Path;

    .line 8
    new-instance p3, Landroid/graphics/Path;

    invoke-direct {p3}, Landroid/graphics/Path;-><init>()V

    iput-object p3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->d:Landroid/graphics/Path;

    .line 9
    new-instance p3, Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-direct {p3, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 10
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p3, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    const/4 v2, 0x0

    .line 11
    invoke-virtual {p3, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 12
    iput-object p3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->e:Landroid/graphics/Paint;

    .line 13
    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 14
    invoke-virtual {p3, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 15
    invoke-virtual {p3, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 16
    iput-object p3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->f:Landroid/graphics/Paint;

    .line 17
    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 18
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p3, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 19
    invoke-virtual {p3, v2}, Landroid/graphics/Paint;->setColor(I)V

    const/4 v1, 0x0

    .line 20
    invoke-virtual {p3, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 21
    sget-object v3, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {p3, v3}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 22
    sget-object v3, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    invoke-virtual {p3, v3}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 23
    invoke-virtual {p3, v0}, Landroid/graphics/Paint;->setDither(Z)V

    .line 24
    iput-object p3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->g:Landroid/graphics/Paint;

    .line 25
    sget-object p3, Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;->NONE:Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;

    iput-object p3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->h:Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;

    .line 26
    invoke-virtual {p0, v2}, Landroid/view/View;->setWillNotDraw(Z)V

    if-eqz p2, :cond_4

    .line 27
    sget-object v3, Lcom/transsion/ad/R$styleable;->ArcConstraintLayout:[I

    invoke-virtual {p1, p2, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    const-string p2, "obtainStyledAttributes(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    sget p2, Lcom/transsion/ad/R$styleable;->ArcConstraintLayout_aclArcSide:I

    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    if-eq p2, v0, :cond_3

    const/4 v0, 0x2

    if-eq p2, v0, :cond_2

    const/4 v0, 0x3

    if-eq p2, v0, :cond_1

    const/4 v0, 0x4

    if-eq p2, v0, :cond_0

    goto :goto_0

    .line 29
    :cond_0
    sget-object p3, Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;->RIGHT:Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;

    goto :goto_0

    .line 30
    :cond_1
    sget-object p3, Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;->LEFT:Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;

    goto :goto_0

    .line 31
    :cond_2
    sget-object p3, Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;->BOTTOM:Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;

    goto :goto_0

    .line 32
    :cond_3
    sget-object p3, Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;->TOP:Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;

    .line 33
    :goto_0
    invoke-virtual {p0, p3}, Lcom/transsion/ad/view/ArcConstraintLayout;->setArcSide(Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;)V

    .line 34
    sget p2, Lcom/transsion/ad/R$styleable;->ArcConstraintLayout_aclArcDepth:I

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    invoke-virtual {p0, p2}, Lcom/transsion/ad/view/ArcConstraintLayout;->setArcDepth(F)V

    .line 35
    sget p2, Lcom/transsion/ad/R$styleable;->ArcConstraintLayout_aclArcMainBackgroundColor:I

    .line 36
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/transsion/ad/view/ArcConstraintLayout;->setArcMainBackgroundColor(I)V

    .line 37
    sget p2, Lcom/transsion/ad/R$styleable;->ArcConstraintLayout_aclArcAreaColor:I

    .line 38
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/transsion/ad/view/ArcConstraintLayout;->setArcAreaColor(I)V

    .line 39
    sget p2, Lcom/transsion/ad/R$styleable;->ArcConstraintLayout_aclArcStrokeColor:I

    .line 40
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/transsion/ad/view/ArcConstraintLayout;->setArcStrokeColor(I)V

    .line 41
    sget p2, Lcom/transsion/ad/R$styleable;->ArcConstraintLayout_aclArcStrokeWidth:I

    .line 42
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    invoke-virtual {p0, p2}, Lcom/transsion/ad/view/ArcConstraintLayout;->setArcStrokeWidth(F)V

    .line 43
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_4
    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    .line 3
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/transsion/ad/view/ArcConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method private final h(II)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->c:Landroid/graphics/Path;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->d:Landroid/graphics/Path;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 19
    .line 20
    .line 21
    if-lez p1, :cond_6

    .line 22
    .line 23
    if-gtz p2, :cond_0

    .line 24
    .line 25
    goto/16 :goto_0

    .line 26
    .line 27
    :cond_0
    int-to-float p1, p1

    .line 28
    int-to-float p2, p2

    .line 29
    iget v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->i:F

    .line 30
    .line 31
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    const/high16 v2, 0x40000000    # 2.0f

    .line 36
    .line 37
    div-float/2addr v1, v2

    .line 38
    invoke-static {v0, v1}, Lkotlin/ranges/RangesKt;->h(FF)F

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iget v1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->m:F

    .line 43
    .line 44
    div-float/2addr v1, v2

    .line 45
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->h:Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;

    .line 46
    .line 47
    sget-object v4, Lcom/transsion/ad/view/ArcConstraintLayout$a;->a:[I

    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    aget v3, v4, v3

    .line 54
    .line 55
    const/4 v4, 0x1

    .line 56
    if-eq v3, v4, :cond_5

    .line 57
    .line 58
    const/4 v4, 0x2

    .line 59
    const/4 v5, 0x0

    .line 60
    if-eq v3, v4, :cond_4

    .line 61
    .line 62
    const/4 v4, 0x3

    .line 63
    if-eq v3, v4, :cond_3

    .line 64
    .line 65
    const/4 v4, 0x4

    .line 66
    if-eq v3, v4, :cond_2

    .line 67
    .line 68
    const/4 v4, 0x5

    .line 69
    if-ne v3, v4, :cond_1

    .line 70
    .line 71
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 72
    .line 73
    invoke-virtual {v3, v5, v5}, Landroid/graphics/Path;->moveTo(FF)V

    .line 74
    .line 75
    .line 76
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 77
    .line 78
    sub-float v4, p1, v0

    .line 79
    .line 80
    invoke-virtual {v3, v4, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 81
    .line 82
    .line 83
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 84
    .line 85
    add-float/2addr v0, p1

    .line 86
    div-float v2, p2, v2

    .line 87
    .line 88
    invoke-virtual {v3, v0, v2, v4, p2}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 89
    .line 90
    .line 91
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 92
    .line 93
    invoke-virtual {v3, v5, p2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 94
    .line 95
    .line 96
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 97
    .line 98
    invoke-virtual {v3}, Landroid/graphics/Path;->close()V

    .line 99
    .line 100
    .line 101
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->c:Landroid/graphics/Path;

    .line 102
    .line 103
    iget-object v6, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 104
    .line 105
    invoke-virtual {v3, v6}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 106
    .line 107
    .line 108
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 109
    .line 110
    invoke-virtual {v3, p1, v5}, Landroid/graphics/Path;->moveTo(FF)V

    .line 111
    .line 112
    .line 113
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 114
    .line 115
    invoke-virtual {v3, v4, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 116
    .line 117
    .line 118
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 119
    .line 120
    invoke-virtual {v3, v0, v2, v4, p2}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 121
    .line 122
    .line 123
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 124
    .line 125
    invoke-virtual {v3, p1, p2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 126
    .line 127
    .line 128
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 129
    .line 130
    invoke-virtual {p1}, Landroid/graphics/Path;->close()V

    .line 131
    .line 132
    .line 133
    sub-float/2addr v4, v1

    .line 134
    sub-float/2addr v0, v1

    .line 135
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->d:Landroid/graphics/Path;

    .line 136
    .line 137
    invoke-virtual {p1, v4, v1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 138
    .line 139
    .line 140
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->d:Landroid/graphics/Path;

    .line 141
    .line 142
    sub-float/2addr p2, v1

    .line 143
    invoke-virtual {p1, v0, v2, v4, p2}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 144
    .line 145
    .line 146
    goto/16 :goto_0

    .line 147
    .line 148
    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 149
    .line 150
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 151
    .line 152
    .line 153
    throw p1

    .line 154
    :cond_2
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 155
    .line 156
    invoke-virtual {v3, v0, v5}, Landroid/graphics/Path;->moveTo(FF)V

    .line 157
    .line 158
    .line 159
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 160
    .line 161
    invoke-virtual {v3, p1, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 162
    .line 163
    .line 164
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 165
    .line 166
    invoke-virtual {v3, p1, p2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 167
    .line 168
    .line 169
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 170
    .line 171
    invoke-virtual {p1, v0, p2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 172
    .line 173
    .line 174
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 175
    .line 176
    neg-float v3, v0

    .line 177
    div-float v2, p2, v2

    .line 178
    .line 179
    invoke-virtual {p1, v3, v2, v0, v5}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 180
    .line 181
    .line 182
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 183
    .line 184
    invoke-virtual {p1}, Landroid/graphics/Path;->close()V

    .line 185
    .line 186
    .line 187
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->c:Landroid/graphics/Path;

    .line 188
    .line 189
    iget-object v4, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 190
    .line 191
    invoke-virtual {p1, v4}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 192
    .line 193
    .line 194
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 195
    .line 196
    invoke-virtual {p1, v5, v5}, Landroid/graphics/Path;->moveTo(FF)V

    .line 197
    .line 198
    .line 199
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 200
    .line 201
    invoke-virtual {p1, v0, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 202
    .line 203
    .line 204
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 205
    .line 206
    invoke-virtual {p1, v3, v2, v0, p2}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 207
    .line 208
    .line 209
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 210
    .line 211
    invoke-virtual {p1, v5, p2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 212
    .line 213
    .line 214
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 215
    .line 216
    invoke-virtual {p1}, Landroid/graphics/Path;->close()V

    .line 217
    .line 218
    .line 219
    add-float/2addr v0, v1

    .line 220
    add-float/2addr v3, v1

    .line 221
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->d:Landroid/graphics/Path;

    .line 222
    .line 223
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 224
    .line 225
    .line 226
    iget-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->d:Landroid/graphics/Path;

    .line 227
    .line 228
    sub-float/2addr p2, v1

    .line 229
    invoke-virtual {p1, v3, v2, v0, p2}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 230
    .line 231
    .line 232
    goto/16 :goto_0

    .line 233
    .line 234
    :cond_3
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 235
    .line 236
    invoke-virtual {v3, v5, v5}, Landroid/graphics/Path;->moveTo(FF)V

    .line 237
    .line 238
    .line 239
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 240
    .line 241
    invoke-virtual {v3, p1, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 242
    .line 243
    .line 244
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 245
    .line 246
    sub-float v4, p2, v0

    .line 247
    .line 248
    invoke-virtual {v3, p1, v4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 249
    .line 250
    .line 251
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 252
    .line 253
    div-float v2, p1, v2

    .line 254
    .line 255
    add-float/2addr v0, p2

    .line 256
    invoke-virtual {v3, v2, v0, v5, v4}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 257
    .line 258
    .line 259
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 260
    .line 261
    invoke-virtual {v3}, Landroid/graphics/Path;->close()V

    .line 262
    .line 263
    .line 264
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->c:Landroid/graphics/Path;

    .line 265
    .line 266
    iget-object v6, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 267
    .line 268
    invoke-virtual {v3, v6}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 269
    .line 270
    .line 271
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 272
    .line 273
    invoke-virtual {v3, v5, p2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 274
    .line 275
    .line 276
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 277
    .line 278
    invoke-virtual {v3, v5, v4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 279
    .line 280
    .line 281
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 282
    .line 283
    invoke-virtual {v3, v2, v0, p1, v4}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 284
    .line 285
    .line 286
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 287
    .line 288
    invoke-virtual {v3, p1, p2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 289
    .line 290
    .line 291
    iget-object p2, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 292
    .line 293
    invoke-virtual {p2}, Landroid/graphics/Path;->close()V

    .line 294
    .line 295
    .line 296
    sub-float/2addr v4, v1

    .line 297
    sub-float/2addr v0, v1

    .line 298
    iget-object p2, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->d:Landroid/graphics/Path;

    .line 299
    .line 300
    invoke-virtual {p2, v1, v4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 301
    .line 302
    .line 303
    iget-object p2, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->d:Landroid/graphics/Path;

    .line 304
    .line 305
    sub-float/2addr p1, v1

    .line 306
    invoke-virtual {p2, v2, v0, p1, v4}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 307
    .line 308
    .line 309
    goto :goto_0

    .line 310
    :cond_4
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 311
    .line 312
    invoke-virtual {v3, v5, v0}, Landroid/graphics/Path;->moveTo(FF)V

    .line 313
    .line 314
    .line 315
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 316
    .line 317
    div-float v2, p1, v2

    .line 318
    .line 319
    neg-float v4, v0

    .line 320
    invoke-virtual {v3, v2, v4, p1, v0}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 321
    .line 322
    .line 323
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 324
    .line 325
    invoke-virtual {v3, p1, p2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 326
    .line 327
    .line 328
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 329
    .line 330
    invoke-virtual {v3, v5, p2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 331
    .line 332
    .line 333
    iget-object p2, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 334
    .line 335
    invoke-virtual {p2}, Landroid/graphics/Path;->close()V

    .line 336
    .line 337
    .line 338
    iget-object p2, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->c:Landroid/graphics/Path;

    .line 339
    .line 340
    iget-object v3, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 341
    .line 342
    invoke-virtual {p2, v3}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 343
    .line 344
    .line 345
    iget-object p2, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 346
    .line 347
    invoke-virtual {p2, v5, v5}, Landroid/graphics/Path;->moveTo(FF)V

    .line 348
    .line 349
    .line 350
    iget-object p2, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 351
    .line 352
    invoke-virtual {p2, v5, v0}, Landroid/graphics/Path;->lineTo(FF)V

    .line 353
    .line 354
    .line 355
    iget-object p2, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 356
    .line 357
    invoke-virtual {p2, v2, v4, p1, v0}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 358
    .line 359
    .line 360
    iget-object p2, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 361
    .line 362
    invoke-virtual {p2, p1, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 363
    .line 364
    .line 365
    iget-object p2, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 366
    .line 367
    invoke-virtual {p2}, Landroid/graphics/Path;->close()V

    .line 368
    .line 369
    .line 370
    add-float/2addr v0, v1

    .line 371
    add-float/2addr v4, v1

    .line 372
    iget-object p2, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->d:Landroid/graphics/Path;

    .line 373
    .line 374
    invoke-virtual {p2, v1, v0}, Landroid/graphics/Path;->moveTo(FF)V

    .line 375
    .line 376
    .line 377
    iget-object p2, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->d:Landroid/graphics/Path;

    .line 378
    .line 379
    sub-float/2addr p1, v1

    .line 380
    invoke-virtual {p2, v2, v4, p1, v0}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 381
    .line 382
    .line 383
    goto :goto_0

    .line 384
    :cond_5
    iget-object v1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 385
    .line 386
    sget-object v0, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 387
    .line 388
    const/4 v2, 0x0

    .line 389
    const/4 v3, 0x0

    .line 390
    move v4, p1

    .line 391
    move v5, p2

    .line 392
    move-object v6, v0

    .line 393
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Path;->addRect(FFFFLandroid/graphics/Path$Direction;)V

    .line 394
    .line 395
    .line 396
    iget-object v1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->c:Landroid/graphics/Path;

    .line 397
    .line 398
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Path;->addRect(FFFFLandroid/graphics/Path$Direction;)V

    .line 399
    .line 400
    .line 401
    :cond_6
    :goto_0
    return-void
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
.end method


# virtual methods
.method protected dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    const-string v0, "canvas"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/Path;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-super {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->a:Landroid/graphics/Path;

    .line 23
    .line 24
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 25
    .line 26
    .line 27
    invoke-super {p0, p1}, Landroidx/constraintlayout/widget/ConstraintLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 31
    .line 32
    .line 33
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
.end method

.method public final getArcAreaColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->k:I

    .line 2
    .line 3
    return v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method public final getArcDepth()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->i:F

    .line 2
    .line 3
    return v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method public final getArcMainBackgroundColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->j:I

    .line 2
    .line 3
    return v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method public final getArcSide()Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->h:Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method public final getArcStrokeColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->l:I

    .line 2
    .line 3
    return v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method public final getArcStrokeWidth()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->m:F

    .line 2
    .line 3
    return v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    const-string v0, "canvas"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->c:Landroid/graphics/Path;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/graphics/Path;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->c:Landroid/graphics/Path;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->e:Landroid/graphics/Paint;

    .line 17
    .line 18
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/graphics/Path;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->b:Landroid/graphics/Path;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->f:Landroid/graphics/Paint;

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->d:Landroid/graphics/Path;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/graphics/Path;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    iget v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->m:F

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    cmpl-float v0, v0, v1

    .line 48
    .line 49
    if-lez v0, :cond_2

    .line 50
    .line 51
    iget v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->l:I

    .line 52
    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->d:Landroid/graphics/Path;

    .line 56
    .line 57
    iget-object v1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->g:Landroid/graphics/Paint;

    .line 58
    .line 59
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onDraw(Landroid/graphics/Canvas;)V

    .line 63
    .line 64
    .line 65
    return-void
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
.end method

.method protected onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/transsion/ad/view/ArcConstraintLayout;->h(II)V

    .line 5
    .line 6
    .line 7
    return-void
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
.end method

.method public final setArc(Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;F)V
    .locals 1

    .line 1
    const-string v0, "side"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/transsion/ad/view/ArcConstraintLayout;->setArcSide(Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p2}, Lcom/transsion/ad/view/ArcConstraintLayout;->setArcDepth(F)V

    .line 10
    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
.end method

.method public final setArcAreaColor(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->k:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->k:I

    .line 7
    .line 8
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->f:Landroid/graphics/Paint;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 14
    .line 15
    .line 16
    return-void
    .line 17
    .line 18
    .line 19
    .line 20
.end method

.method public final setArcColors(II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/transsion/ad/view/ArcConstraintLayout;->setArcMainBackgroundColor(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lcom/transsion/ad/view/ArcConstraintLayout;->setArcAreaColor(I)V

    .line 5
    .line 6
    .line 7
    return-void
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
.end method

.method public final setArcDepth(F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, Lkotlin/ranges/RangesKt;->e(FF)F

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iget v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->i:F

    .line 7
    .line 8
    cmpg-float v0, v0, p1

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iput p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->i:F

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-direct {p0, p1, v0}, Lcom/transsion/ad/view/ArcConstraintLayout;->h(II)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 27
    .line 28
    .line 29
    return-void
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
.end method

.method public final setArcMainBackgroundColor(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->j:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->j:I

    .line 7
    .line 8
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->e:Landroid/graphics/Paint;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 14
    .line 15
    .line 16
    return-void
    .line 17
    .line 18
    .line 19
    .line 20
.end method

.method public final setArcSide(Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->h:Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;

    .line 7
    .line 8
    if-ne v0, p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iput-object p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->h:Lcom/transsion/ad/view/ArcConstraintLayout$ArcSide;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-direct {p0, p1, v0}, Lcom/transsion/ad/view/ArcConstraintLayout;->h(II)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 25
    .line 26
    .line 27
    return-void
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
.end method

.method public final setArcStroke(IF)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/transsion/ad/view/ArcConstraintLayout;->setArcStrokeColor(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lcom/transsion/ad/view/ArcConstraintLayout;->setArcStrokeWidth(F)V

    .line 5
    .line 6
    .line 7
    return-void
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
.end method

.method public final setArcStrokeColor(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->l:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->l:I

    .line 7
    .line 8
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->g:Landroid/graphics/Paint;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 14
    .line 15
    .line 16
    return-void
    .line 17
    .line 18
    .line 19
    .line 20
.end method

.method public final setArcStrokeWidth(F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, Lkotlin/ranges/RangesKt;->e(FF)F

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iget v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->m:F

    .line 7
    .line 8
    cmpg-float v0, v0, p1

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iput p1, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->m:F

    .line 14
    .line 15
    iget-object v0, p0, Lcom/transsion/ad/view/ArcConstraintLayout;->g:Landroid/graphics/Paint;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-direct {p0, p1, v0}, Lcom/transsion/ad/view/ArcConstraintLayout;->h(II)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 32
    .line 33
    .line 34
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
.end method
