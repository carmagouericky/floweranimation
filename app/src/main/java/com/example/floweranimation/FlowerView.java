package com.example.floweranimation;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import java.util.Random;

public class FlowerView extends View {

    private Paint paint;
    private Random random;

    public FlowerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        random = new Random();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // Draw random flowers
        for (int i = 0; i < 10; i++) {
            drawFlower(canvas, random.nextInt(getWidth()), random.nextInt(getHeight()));
        }
    }

    private void drawFlower(Canvas canvas, int x, int y) {
        paint.setColor(Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256)));

        // Draw petals
        for (int i = 0; i < 360; i += 45) {
            float angle = (float) Math.toRadians(i);
            float petalX = x + (float) (50 * Math.cos(angle));
            float petalY = y + (float) (50 * Math.sin(angle));
            canvas.drawCircle(petalX, petalY, 20, paint);
        }

        // Draw center of the flower
        paint.setColor(Color.YELLOW);
        canvas.drawCircle(x, y, 20, paint);
    }
}
