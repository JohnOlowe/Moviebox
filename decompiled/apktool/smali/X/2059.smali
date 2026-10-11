.class public final LX/2059;
.super Landroid/widget/Switch;


# static fields
.field private static final short:[S


# instance fields
.field private final paint:Landroid/graphics/Paint;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x27

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0x15

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2059;->short:[S

    return-void

    :array_0
    .array-data 2
        0x240s
        0x257s
        0x252s
        0x255s
        0x25as
        0x226s
        0x252s
        0x5dbs
        0x5cbs
        0x5b9s
        0x5ccs
        0x5c8s
        0x5cds
        0x5ces
        0x653s
        0x636s
        0x636s
        0x636s
        0x636s
        0x636s
        0x636s
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 53

    move-object/from16 v3, p1

    move-object/from16 v2, p0

    invoke-direct {v2, v3}, Landroid/widget/Switch;-><init>(Landroid/content/Context;)V

    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, v2, LX/2059;->paint:Landroid/graphics/Paint;

    const/4 v0, 0x0

    invoke-static {v2, v0}, LX/2107;->nson(Ljava/lang/Object;Z)V

    invoke-static {v2, v1}, LX/2103;->csoo(Ljava/lang/Object;Z)V

    invoke-static {v2, v1}, LX/2103;->nonn(Ljava/lang/Object;Z)V

    return-void
.end method

.method public static native conn(Ljava/lang/Object;)Landroid/graphics/Paint;
.end method

.method public static native nnoc()[S
.end method

.method public static native nnos(Ljava/lang/Object;II)V
.end method


# virtual methods
.method protected native onDraw(Landroid/graphics/Canvas;)V
.end method

.method protected native onMeasure(II)V
.end method

.method public native setChecked(Z)V
.end method
