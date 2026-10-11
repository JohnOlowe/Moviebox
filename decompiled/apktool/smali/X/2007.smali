.class final LX/2007;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field private static final short:[S


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final dialog:Landroid/app/Dialog;

.field private final json:Lorg/json/JSONObject;

.field private final toggle:Landroid/widget/CompoundButton;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x47

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0x1f

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2007;->short:[S

    return-void

    :array_0
    .array-data 2
        0x972s
        0x97fs
        0x5ecs
        0x5ebs
        0x5f5s
        0x311s
        0x31es
        0x314s
        0x302s
        0x31fs
        0x319s
        0x314s
        0x35es
        0x319s
        0x31es
        0x304s
        0x315s
        0x31es
        0x304s
        0x35es
        0x311s
        0x313s
        0x304s
        0x319s
        0x31fs
        0x31es
        0x35es
        0x326s
        0x339s
        0x335s
        0x327s
    .end array-data
.end method

.method constructor <init>(Landroid/app/Activity;Lorg/json/JSONObject;Landroid/widget/CompoundButton;Landroid/app/Dialog;)V
    .locals 51

    move-object/from16 v4, p4

    move-object/from16 v3, p3

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2007;->activity:Landroid/app/Activity;

    iput-object v2, v0, LX/2007;->json:Lorg/json/JSONObject;

    iput-object v3, v0, LX/2007;->toggle:Landroid/widget/CompoundButton;

    iput-object v4, v0, LX/2007;->dialog:Landroid/app/Dialog;

    return-void
.end method

.method public static native coos()V
.end method

.method public static native ncsn()[S
.end method

.method public static native nsnn(Ljava/lang/Object;)Landroid/app/Dialog;
.end method

.method public static native ocon(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native scnn(Ljava/lang/Object;)Lorg/json/JSONObject;
.end method


# virtual methods
.method public native onClick(Landroid/view/View;)V
.end method
