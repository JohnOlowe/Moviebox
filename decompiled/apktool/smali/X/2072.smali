.class final LX/2072;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field private final listener:Landroid/view/View$OnClickListener;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x12

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/view/View$OnClickListener;)V
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2072;->listener:Landroid/view/View$OnClickListener;

    return-void
.end method

.method public static native cnos(Ljava/lang/Object;)Landroid/view/View$OnClickListener;
.end method


# virtual methods
.method public native onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
.end method
